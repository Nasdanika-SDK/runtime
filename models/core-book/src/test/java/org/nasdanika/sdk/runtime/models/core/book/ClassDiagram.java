package org.nasdanika.sdk.runtime.models.core.book;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EcorePackage;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.diagram.Bounds;
import org.nasdanika.sdk.runtime.models.diagram.Connectable;
import org.nasdanika.sdk.runtime.models.diagram.Connection;
import org.nasdanika.sdk.runtime.models.diagram.Diagram;
import org.nasdanika.sdk.runtime.models.diagram.DiagramElement;
import org.nasdanika.sdk.runtime.models.diagram.DiagramFactory;
import org.nasdanika.sdk.runtime.models.diagram.Label;
import org.nasdanika.sdk.runtime.models.diagram.Node;
import org.nasdanika.sdk.runtime.models.diagram.Point;
import org.nasdanika.sdk.runtime.models.diagram.Port;
import org.nasdanika.sdk.runtime.models.diagram.elk.ElkLayout;
import org.nasdanika.sdk.runtime.models.diagram.elk.TextMeasurer;
import org.nasdanika.sdk.runtime.models.svg.Container;
import org.nasdanika.sdk.runtime.models.svg.Defs;
import org.nasdanika.sdk.runtime.models.svg.G;
import org.nasdanika.sdk.runtime.models.svg.Marker;
import org.nasdanika.sdk.runtime.models.svg.Path;
import org.nasdanika.sdk.runtime.models.svg.Polyline;
import org.nasdanika.sdk.runtime.models.svg.Rect;
import org.nasdanika.sdk.runtime.models.svg.Svg;
import org.nasdanika.sdk.runtime.models.svg.SvgFactory;
import org.nasdanika.sdk.runtime.models.svg.Text;

/**
 * The figures of the book: classes of a package with their features, and the packages with what each
 * builds on. A figure is a diagram of the diagram model, laid out with ELK and drawn with the SVG model.
 *
 * <p>
 * What a class has from a class that is not on the figure is in its box as text, so a figure shows a few
 * classes and still says what they are made of. Supertypes from the base package are left out,
 * since nearly every class has one, unless the class specializes one under the same name.
 */
final class ClassDiagram {

	private static final String FONT = "Noto Sans, Helvetica, Arial, sans-serif";
	private static final double NAME_SIZE = 12;
	private static final double FEATURE_SIZE = 10;
	private static final double LINE = 15;
	private static final double PADDING = 8;
	private static final double MARGIN = 4;

	/** The room for a figure on a page of the book, at the size where its text is as large as this book's captions. */
	private static final double PAGE_WIDTH = 560;
	private static final double PAGE_HEIGHT = 720;

	private static final String INK = "#333333";
	private static final String BORDER = "#1B8EC6";
	private static final String FILL = "#F2F7FA";

	private static final TextMeasurer LABELS = TextMeasurer.estimate(5.8, 13);

	private final DiagramFactory diagrams = DiagramFactory.eINSTANCE;
	private final SvgFactory svgs = SvgFactory.eINSTANCE;
	private final Diagram diagram = diagrams.createDiagram();
	private final Map<Object, Node> nodes = new LinkedHashMap<>();
	private final Map<Node, List<String>> lines = new LinkedHashMap<>();

	private final boolean up;

	private ClassDiagram(String direction) {
		up = !"RIGHT".equals(direction);
		diagram.setId("figure");
		diagram.getAttributes().put("elk.algorithm", "layered");
		diagram.getAttributes().put("elk.direction", direction);
		diagram.getAttributes().put("elk.edgeRouting", "ORTHOGONAL");
		diagram.getAttributes().put("elk.layered.spacing.nodeNodeBetweenLayers", "32");
		diagram.getAttributes().put("elk.spacing.nodeNode", "20");
		diagram.getAttributes().put("elk.spacing.edgeLabel", "3");
	}

	/**
	 * Classes, what they extend and refer to among themselves, and their other features as text. Superclasses
	 * are above or to the right, whichever leaves the text larger on a page.
	 */
	static Svg classes(Collection<EClass> classes) {
		Svg up = classes(classes, "UP");
		Svg right = classes(classes, "RIGHT");
		return scale(up) >= scale(right) ? up : right;
	}

	/** How much of its size a figure keeps on a page. */
	static double scale(Svg svg) {
		return Math.min(1, Math.min(PAGE_WIDTH / Double.parseDouble(svg.getWidth()), PAGE_HEIGHT / Double.parseDouble(svg.getHeight())));
	}

	private static Svg classes(Collection<EClass> classes, String direction) {
		ClassDiagram figure = new ClassDiagram(direction);
		classes.forEach(type -> figure.node(type, classes));
		classes.forEach(figure::generalizations);
		figure.references(classes);
		return figure.draw();
	}

	/**
	 * Packages and what each of them builds on, without what follows from the rest.
	 */
	static Svg packages(Collection<EPackage> packages) {
		ClassDiagram figure = new ClassDiagram("DOWN");
		packages.forEach(ePackage -> figure.node(ePackage, ePackage.getName(), List.of(), false));
		Map<EPackage, Set<EPackage>> uses = new LinkedHashMap<>();
		packages.forEach(ePackage -> uses.put(ePackage, uses(ePackage, packages)));
		uses.forEach((from, targets) -> targets.stream()
				.filter(target -> targets.stream().noneMatch(other -> other != target && reaches(other, target, uses)))
				.forEach(target -> figure.connection(figure.nodes.get(from), figure.nodes.get(target), "uses")));
		return figure.draw();
	}

	static Set<EPackage> uses(EPackage ePackage, Collection<EPackage> among) {
		Set<EPackage> uses = new HashSet<>();
		for (var classifier: ePackage.getEClassifiers()) {
			if (classifier instanceof EClass eClass) {
				eClass.getESuperTypes().forEach(superType -> uses.add(superType.getEPackage()));
				eClass.getEStructuralFeatures().forEach(feature -> uses.add(feature.getEType().getEPackage()));
			}
		}
		uses.retainAll(among);
		uses.remove(ePackage);
		return uses;
	}

	private static boolean reaches(EPackage from, EPackage target, Map<EPackage, Set<EPackage>> uses) {
		return uses.get(from).contains(target) || uses.get(from).stream().anyMatch(next -> reaches(next, target, uses));
	}

	// The diagram

	private void node(EClass eClass, Collection<EClass> figure) {
		List<String> text = new ArrayList<>();
		for (EClass superType: eClass.getESuperTypes()) {
			EPackage ePackage = superType.getEPackage();
			if (ePackage != eClass.getEPackage() && (ePackage != BasePackage.eINSTANCE || superType.getName().equals(eClass.getName()))) {
				text.add("extends " + ePackage.getName() + "." + superType.getName());
			}
		}
		for (EStructuralFeature feature: eClass.getEStructuralFeatures()) {
			if (!(feature instanceof EReference reference) || !reference.isContainer() && !figure.contains(reference.getEReferenceType())) {
				text.add(feature.getName() + ": " + type(feature, eClass.getEPackage()) + (feature.isMany() ? " *" : ""));
			}
		}
		node(eClass, eClass.getName(), text, eClass.isAbstract());
	}

	private static String type(EStructuralFeature feature, EPackage from) {
		EPackage ePackage = feature.getEType().getEPackage();
		String name = feature.getEType().getName();
		if (ePackage == EcorePackage.eINSTANCE) {
			return feature instanceof EReference ? name : feature.getEType().getInstanceClass().getSimpleName();
		}
		return ePackage == from ? name : ePackage.getName() + "." + name;
	}

	private void node(Object of, String name, List<String> text, boolean isAbstract) {
		Node node = diagrams.createNode();
		node.setId(name);
		node.setName(name);
		if (isAbstract) {
			node.getAttributes().put("abstract", "true");
		}
		double width = name.length() * 7.4;
		for (String line: text) {
			width = Math.max(width, line.length() * 5.5);
		}
		Bounds bounds = diagrams.createBounds();
		bounds.setWidth(Math.max(60, width + 2 * PADDING));
		bounds.setHeight(LINE + 2 * PADDING - 3 + (text.isEmpty() ? 0 : text.size() * LINE + PADDING));
		node.setBounds(bounds);
		diagram.getChildren().add(node);
		nodes.put(of, node);
		lines.put(node, text);
	}

	private void generalizations(EClass eClass) {
		for (EClass superType: eClass.getESuperTypes()) {
			if (nodes.containsKey(superType)) {
				connection(port(nodes.get(eClass), "sub"), port(nodes.get(superType), "super"), "extends");
			}
		}
	}

	/** Where lines to superclasses leave, or where those from subclasses arrive: one point, so that they merge. */
	private Port port(Node node, String id) {
		for (Port port: node.getPorts()) {
			if (id.equals(port.getId())) {
				return port;
			}
		}
		Port port = diagrams.createPort();
		port.setId(id);
		Point location = diagrams.createPoint();
		location.setX(up ? 0.5 : "sub".equals(id) ? 1 : 0);
		location.setY(!up ? 0.5 : "sub".equals(id) ? 0 : 1);
		port.setLocation(location);
		node.getPorts().add(port);
		return port;
	}

	private void references(Collection<EClass> classes) {
		Set<EReference> done = new HashSet<>();
		for (EClass eClass: classes) {
			for (EReference reference: eClass.getEReferences()) {
				if (!nodes.containsKey(reference.getEReferenceType()) || reference.isContainer() || !done.add(reference)) {
					continue;
				}
				Connection connection = connection(nodes.get(eClass), nodes.get(reference.getEReferenceType()), reference.isContainment() ? "contains" : "refers");
				Label label = diagrams.createLabel();
				label.setText(reference.getName() + (reference.isMany() ? " *" : ""));
				connection.getChildren().add(label);
			}
		}
	}

	private Connection connection(Connectable source, Connectable target, String kind) {
		Connection connection = diagrams.createConnection();
		connection.setSource(source);
		connection.setTarget(target);
		connection.getAttributes().put("kind", kind);
		diagram.getChildren().add(connection);
		return connection;
	}

	// The drawing

	private Svg draw() {
		new ElkLayout().textMeasurer(LABELS).layout(diagram);
		double[] extent = { 0, 0 };
		for (DiagramElement element: diagram.getChildren()) {
			if (element instanceof Node node) {
				extend(extent, node.getBounds());
			} else if (element instanceof Connection connection) {
				connection.getWaypoints().forEach(point -> {
					extent[0] = Math.max(extent[0], point.getX());
					extent[1] = Math.max(extent[1], point.getY());
				});
				connection.getChildren().forEach(label -> extend(extent, ((Label) label).getBounds()));
			}
		}
		double width = extent[0] + 2 * MARGIN;
		double height = extent[1] + 2 * MARGIN;
		Svg svg = svgs.createSvg();
		svg.setWidth(number(width));
		svg.setHeight(number(height));
		svg.setViewBox("0 0 " + number(width) + " " + number(height));
		svg.setFontFamily(FONT);
		Defs defs = svg.add(svgs.createDefs());
		marker(defs, "extends", 12, "M 0 0 L 12 6 L 0 12 Z", "#ffffff", 12);
		marker(defs, "refers", 10, "M 0 1 L 10 6 L 0 11", "none", 10);
		marker(defs, "contains", 16, "M 0 6 L 8 2 L 16 6 L 8 10 Z", INK, 0);

		G content = svg.add(svgs.createG());
		content.setTransform("translate(" + number(MARGIN) + "," + number(MARGIN) + ")");
		diagram.getChildren().stream().filter(Connection.class::isInstance).forEach(connection -> draw((Connection) connection, content));
		nodes.values().forEach(node -> draw(node, content));
		diagram.getChildren().stream().filter(Connection.class::isInstance)
				.flatMap(connection -> connection.getChildren().stream()).forEach(label -> draw((Label) label, content));
		return svg;
	}

	private static void extend(double[] extent, Bounds bounds) {
		extent[0] = Math.max(extent[0], bounds.getX() + bounds.getWidth());
		extent[1] = Math.max(extent[1], bounds.getY() + bounds.getHeight());
	}

	private void marker(Defs defs, String id, double width, String path, String fill, double at) {
		Marker marker = defs.add(svgs.createMarker());
		marker.setId(id);
		marker.setViewBox("-1 -1 " + number(width + 2) + " 14");
		marker.setRefX(number(at));
		marker.setRefY("6");
		marker.setMarkerWidth(number(width + 2));
		marker.setMarkerHeight("14");
		marker.setMarkerUnits("userSpaceOnUse");
		marker.setOrient("auto");
		Path shape = marker.add(svgs.createPath());
		shape.setD(path);
		shape.setFill(fill);
		shape.setStroke(INK);
	}

	private void draw(Connection connection, Container parent) {
		StringBuilder points = new StringBuilder();
		connection.getWaypoints().forEach(point -> points.append(number(point.getX())).append(',').append(number(point.getY())).append(' '));
		Polyline line = parent.add(svgs.createPolyline());
		line.setPoints(points.toString().strip());
		line.setFill("none");
		line.setStroke(INK);
		String kind = connection.getAttributes().get("kind");
		line.setMarkerEnd("extends".equals(kind) ? "url(#extends)" : "url(#refers)");
		if ("contains".equals(kind)) {
			line.setMarkerStart("url(#contains)");
		}
	}

	private void draw(Node node, Container parent) {
		Bounds bounds = node.getBounds();
		boolean isAbstract = node.getAttributes().containsKey("abstract");
		Rect rect = parent.add(svgs.createRect());
		rect.setX(bounds.getX());
		rect.setY(bounds.getY());
		rect.setWidth(bounds.getWidth());
		rect.setHeight(bounds.getHeight());
		rect.setRx(3);
		rect.setFill(isAbstract ? "#ffffff" : FILL);
		rect.setStroke(BORDER);
		Text name = text(parent, node.getName(), bounds.getX() + bounds.getWidth() / 2, bounds.getY() + PADDING + 10, NAME_SIZE);
		name.setTextAnchor("middle");
		name.setFontWeight("bold");
		if (isAbstract) {
			name.setFontStyle("italic");
		}
		double y = bounds.getY() + LINE + 2 * PADDING - 3;
		if (!lines.get(node).isEmpty()) {
			Polyline separator = parent.add(svgs.createPolyline());
			separator.setPoints(number(bounds.getX()) + "," + number(y) + " " + number(bounds.getX() + bounds.getWidth()) + "," + number(y));
			separator.setStroke(BORDER);
			separator.setFill("none");
		}
		for (String line: lines.get(node)) {
			y += LINE;
			text(parent, line, bounds.getX() + PADDING, y, FEATURE_SIZE);
		}
	}

	private void draw(Label label, Container parent) {
		Bounds bounds = label.getBounds();
		text(parent, label.getText(), bounds.getX() + bounds.getWidth() / 2, bounds.getY() + bounds.getHeight() / 2 + 3.5, FEATURE_SIZE).setTextAnchor("middle");
	}

	private Text text(Container parent, String value, double x, double y, double size) {
		Text text = parent.add(svgs.createText());
		text.setX(number(x));
		text.setY(number(y));
		text.setFontSize(number(size));
		text.setFill(INK);
		text.addText(value);
		return text;
	}

	private static String number(double value) {
		return value == Math.rint(value) ? Long.toString((long) value) : String.format(Locale.ROOT, "%.1f", value);
	}

}
