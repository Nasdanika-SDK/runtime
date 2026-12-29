package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.Section;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.change.ChangeFactory;
import org.nasdanika.sdk.runtime.models.core.change.ChangeMode;
import org.nasdanika.sdk.runtime.models.core.change.SetChange;
import org.nasdanika.sdk.runtime.models.core.chart.Bar;
import org.nasdanika.sdk.runtime.models.core.chart.BarChart;
import org.nasdanika.sdk.runtime.models.core.chart.CartesianChart;
import org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries;
import org.nasdanika.sdk.runtime.models.core.chart.Cell;
import org.nasdanika.sdk.runtime.models.core.chart.ChartFactory;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.ComposedChart;
import org.nasdanika.sdk.runtime.models.core.chart.Layout;
import org.nasdanika.sdk.runtime.models.core.chart.Line;
import org.nasdanika.sdk.runtime.models.core.chart.LineChart;
import org.nasdanika.sdk.runtime.models.core.chart.Pie;
import org.nasdanika.sdk.runtime.models.core.chart.PieChart;
import org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine;
import org.nasdanika.sdk.runtime.models.core.chart.YAxis;
import org.nasdanika.sdk.runtime.models.core.document.Column;
import org.nasdanika.sdk.runtime.models.core.document.DataType;
import org.nasdanika.sdk.runtime.models.core.document.DocumentFactory;
import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;
import org.nasdanika.sdk.runtime.models.core.document.Frame;
import org.nasdanika.sdk.runtime.models.core.document.FrameReference;
import org.nasdanika.sdk.runtime.models.core.document.Table;
import org.nasdanika.sdk.runtime.models.core.document.Text;
import org.nasdanika.sdk.runtime.models.core.enterprise.AbstractView;
import org.nasdanika.sdk.runtime.models.core.enterprise.Channel;
import org.nasdanika.sdk.runtime.models.core.enterprise.Concern;
import org.nasdanika.sdk.runtime.models.core.enterprise.Delivery;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseCatalog;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseFactory;
import org.nasdanika.sdk.runtime.models.core.enterprise.Format;
import org.nasdanika.sdk.runtime.models.core.enterprise.Message;
import org.nasdanika.sdk.runtime.models.core.enterprise.Part;
import org.nasdanika.sdk.runtime.models.core.enterprise.View;
import org.nasdanika.sdk.runtime.models.core.enterprise.ViewReference;
import org.nasdanika.sdk.runtime.models.core.enterprise.Viewpoint;
import org.nasdanika.sdk.runtime.models.core.example.Example;
import org.nasdanika.sdk.runtime.models.core.example.ExampleFactory;
import org.nasdanika.sdk.runtime.models.core.example.Payload;
import org.nasdanika.sdk.runtime.models.core.kind.Classification;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.occupancy.Transition;

/**
 * The nano-models instantiated: enough to show what each one says and that they fit together.
 */
class NanoModelTests {

	static Format format(String id) {
		Format format = EnterpriseFactory.eINSTANCE.createFormat();
		format.setId(id);
		format.setName(id);
		return format;
	}

	static Channel channel(String name, Format... accepts) {
		Channel channel = EnterpriseFactory.eINSTANCE.createChannel();
		channel.setName(name);
		channel.getAccepts().addAll(List.of(accepts));
		return channel;
	}

	/** The formats a stakeholder can be sent over a channel: the ones both take, in the order of the stakeholder. */
	static List<Format> deliverable(Stakeholder stakeholder, Channel channel) {
		List<Format> formats = new ArrayList<>(stakeholder.getFormats());
		formats.retainAll(channel.getAccepts());
		return formats;
	}

	@Test
	void theFirstModelOfAnEffort() {
		Format markdown = format("markdown");
		Format html = format("html");
		Format pdf = format("pdf");
		Channel email = channel("E-mail", html, pdf);
		Channel mcp = channel("MCP", markdown);

		Stakeholder customer = CoreFactory.eINSTANCE.createStakeholder();
		customer.setName("Customer");
		customer.getFormats().addAll(List.of(pdf, html));
		customer.getChannels().add(email);
		Concern finances = CoreFactory.eINSTANCE.createConcern();
		finances.setName("What is the state of my finances?");
		customer.getConcerns().add(finances);

		Stakeholder agent = CoreFactory.eINSTANCE.createStakeholder();
		agent.setName("Assistant");
		agent.getFormats().add(markdown);
		agent.getChannels().add(mcp);

		Viewpoint statement = EnterpriseFactory.eINSTANCE.createViewpoint();
		statement.setName("Monthly statement");
		statement.setDocumentation("Opening balance, transactions by date, closing balance.");
		statement.getFrames().add(finances);
		statement.getElementKinds().add(DocumentPackage.Literals.TABLE);

		assertThat(deliverable(customer, email)).containsExactly(pdf, html);
		assertThat(deliverable(agent, mcp)).containsExactly(markdown);
		assertThat(deliverable(agent, email)).isEmpty();
		assertThat(finances.getStakeholder()).isSameAs(customer);
	}

	@Test
	void aDocumentIsAViewAndASectionIsARepresentation() {
		Viewpoint statement = EnterpriseFactory.eINSTANCE.createViewpoint();
		statement.setName("Monthly statement");

		Document november = CoreFactory.eINSTANCE.createDocument();
		november.setName("Statement for November 2026");
		november.setViewpoint(statement);

		Section transactions = CoreFactory.eINSTANCE.createSection();
		transactions.setTitle("Transactions");
		Text note = DocumentFactory.eINSTANCE.createText();
		note.setText("No fees were charged in **November**.");
		note.setFormat("markdown");
		transactions.getElements().add(note);
		november.getRepresentations().add(transactions);

		Message message = EnterpriseFactory.eINSTANCE.createMessage();
		message.getParts().add(part(november, format("pdf")));

		assertThat(november.getViewpoint().getName()).isEqualTo("Monthly statement");
		assertThat(november.getRepresentations().get(0).getElements()).containsExactly(note);
		assertThat(viewOf(message.getParts().get(0))).isSameAs(november);
	}

	@Test
	void aMessageHasPartsThatAreViewsInFormats() {
		Viewpoint runtimeBook = EnterpriseFactory.eINSTANCE.createViewpoint();
		runtimeBook.setName("Nasdanika SDK Runtime");
		View edition = EnterpriseFactory.eINSTANCE.createView();
		edition.setName("Nasdanika SDK Runtime 2026.11.0");
		edition.setViewpoint(runtimeBook);

		Format html = format("html");
		Format pdf = format("pdf");
		Format epub = format("epub");

		Message site = EnterpriseFactory.eINSTANCE.createMessage();
		site.setChannel(channel("Web site", html, pdf, epub));
		site.getParts().add(part(edition, html));
		site.getParts().add(part(reference(edition), pdf));
		site.getParts().add(part(reference(edition), epub));

		Message leanpub = EnterpriseFactory.eINSTANCE.createMessage();
		leanpub.setChannel(channel("Leanpub", pdf, epub));
		leanpub.getParts().add(part(reference(edition), pdf));
		leanpub.getParts().add(part(reference(edition), epub));

		assertThat(edition.eContainer().eContainer()).isSameAs(site);
		assertThat(leanpub.getParts()).allSatisfy(part -> {
			assertThat(viewOf(part)).isSameAs(edition);
			assertThat(leanpub.getChannel().getAccepts()).contains(part.getFormat());
		});
	}

	@Test
	void aMessageIsDeliveredAtTimesAndMayCopyAnother() {
		Stakeholder architect = CoreFactory.eINSTANCE.createStakeholder();
		architect.setName("Architect");
		Stakeholder developer = CoreFactory.eINSTANCE.createStakeholder();
		developer.setName("Developer");

		View story = EnterpriseFactory.eINSTANCE.createView();
		story.setName("Occupancy");

		Message original = EnterpriseFactory.eINSTANCE.createMessage();
		original.setChannel(channel("nasdanika.com", format("html")));
		original.getParts().add(part(story, format("html")));
		original.getDeliveries().add(delivery("2026-11-30", architect, developer));
		original.getDeliveries().add(delivery("2026-12-15", architect, developer));

		Message copy = EnterpriseFactory.eINSTANCE.createMessage();
		copy.setChannel(channel("dev.to", format("markdown")));
		copy.getParts().add(part(reference(story), format("markdown")));
		copy.setOriginal(original);
		copy.getDeliveries().add(delivery("2026-12-02", developer));

		assertThat(original.getDeliveries()).hasSize(2);
		assertThat(viewOf(copy.getParts().get(0))).isSameAs(story);
		assertThat(copy.getDeliveries().get(0).getRecipients()).containsExactly(developer);
	}

	/** The view of a part, whether the part contains it or refers to it. */
	static View viewOf(Part part) {
		return part.getView() instanceof ViewReference reference ? reference.getTarget() : (View) part.getView();
	}

	private static Part part(AbstractView view, Format format) {
		Part part = EnterpriseFactory.eINSTANCE.createPart();
		part.setView(view);
		part.setFormat(format);
		return part;
	}

	private static ViewReference reference(View view) {
		ViewReference reference = EnterpriseFactory.eINSTANCE.createViewReference();
		reference.setTarget(view);
		return reference;
	}

	private static Delivery delivery(String date, Stakeholder... recipients) {
		Delivery delivery = EnterpriseFactory.eINSTANCE.createDelivery();
		delivery.setAt(Date.from(LocalDate.parse(date).atStartOfDay(ZoneOffset.UTC).toInstant()));
		delivery.getRecipients().addAll(List.of(recipients));
		return delivery;
	}

	@Test
	void aKindLivesInACatalogAndCarriesChanges(@TempDir Path directory) throws IOException {
		SetChange memory = ChangeFactory.eINSTANCE.createSetChange();
		memory.setFeature("memory");
		memory.setLiteral("16");
		memory.setMode(ChangeMode.CONSTRAINT);

		Kind large = KindFactory.eINSTANCE.createKind();
		large.setId("large");
		large.setName("Large");
		large.getChanges().add(memory);

		KindCatalog catalog = KindFactory.eINSTANCE.createKindCatalog();
		catalog.setName("Machine sizes");
		catalog.getKinds().add(large);

		KindReference reference = KindFactory.eINSTANCE.createKindReference();
		reference.setTarget(large);
		Classification classification = KindFactory.eINSTANCE.createClassification();
		classification.setKind(reference);

		ResourceSet resourceSet = resourceSet();
		Resource catalogResource = resourceSet.createResource(URI.createFileURI(directory.resolve("sizes.xmi").toString()));
		catalogResource.getContents().add(catalog);
		Resource machineResource = resourceSet.createResource(URI.createFileURI(directory.resolve("machine.xmi").toString()));
		machineResource.getContents().add(classification);
		catalogResource.save(null);
		machineResource.save(null);

		Resource loaded = resourceSet().getResource(machineResource.getURI(), true);
		Classification loadedClassification = (Classification) loaded.getContents().get(0);
		Kind loadedKind = ((KindReference) loadedClassification.getKind()).getTarget();

		assertThat(loadedKind.getName()).isEqualTo("Large");
		assertThat(loadedKind.eResource().getURI().lastSegment()).isEqualTo("sizes.xmi");
		assertThat(((SetChange) loadedKind.getChanges().get(0)).getLiteral()).isEqualTo("16");
	}

	private static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		return resourceSet;
	}

	@Test
	void anOccupancyIsABoxAndATransitionSaysWhatChanges() {
		Dimension time = OccupancyFactory.eINSTANCE.createDimension();
		time.setName("Calendar time");
		time.setComparator("iso8601");

		Occupancy draft = occupancy(time, "2026-11-01", "2026-11-11");
		Occupancy published = occupancy(time, "2026-11-11", null);
		published.getPredecessors().add(draft);

		Transition publish = OccupancyFactory.eINSTANCE.createTransition();
		publish.setName("publish");
		publish.setTarget(published);
		SetChange status = ChangeFactory.eINSTANCE.createSetChange();
		status.setFeature("status");
		status.setLiteral("published");
		publish.getChanges().add(status);
		draft.getRelationships().add(publish);

		assertThat(publish.getSource()).isSameAs(draft);
		assertThat(published.getExtents().get(0).getEnd()).isNull();
		assertThat(draft.getExtents().get(0).isEndExclusive()).isTrue();
	}

	private static Occupancy occupancy(Dimension dimension, String start, String end) {
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		extent.setDimension(dimension);
		extent.setStart(coordinate(dimension, start));
		if (end != null) {
			extent.setEnd(coordinate(dimension, end));
			extent.setEndExclusive(true);
		}
		Occupancy occupancy = OccupancyFactory.eINSTANCE.createOccupancy();
		occupancy.getExtents().add(extent);
		return occupancy;
	}

	private static Coordinate coordinate(Dimension dimension, String value) {
		Coordinate coordinate = OccupancyFactory.eINSTANCE.createCoordinate();
		coordinate.setDimension(dimension);
		coordinate.setValue(value);
		return coordinate;
	}

	@Test
	void anExampleIsAnInputItsOutputAndWhy() {
		Example example = ExampleFactory.eINSTANCE.createExample();
		example.setName("A transfer between own accounts");
		example.setInput(payload("{ \"from\": \"checking\", \"to\": \"savings\", \"amount\": 100 }"));
		example.setOutput(payload("{ \"status\": \"completed\", \"fee\": 0 }"));
		example.setRationale("Transfers between accounts of one customer have no fee.");

		assertThat(Map.of(example.getInput().getFormat(), example.getOutput().getText()))
				.containsEntry("json", "{ \"status\": \"completed\", \"fee\": 0 }");
	}

	private static Payload payload(String text) {
		Payload payload = ExampleFactory.eINSTANCE.createPayload();
		payload.setText(text);
		payload.setFormat("json");
		return payload;
	}

	static Column column(String name, DataType type, String... values) {
		Column column = DocumentFactory.eINSTANCE.createColumn();
		column.setName(name);
		column.setType(type);
		column.getValues().addAll(List.of(values));
		return column;
	}

	/** Results of an evaluation suite, one row per version of a prompt. */
	static Frame results() {
		Frame results = DocumentFactory.eINSTANCE.createFrame();
		results.setDocumentation("Eval suite of 120 cases, one run per prompt version.");
		results.getColumns().add(column("version", DataType.TEXT, "v1", "v2", "v3", "v4"));
		Column passRate = column("passRate", DataType.NUMBER, "72", "81", "86", "84");
		passRate.setLabel("Pass rate");
		results.getColumns().add(passRate);
		return results;
	}

	@Test
	void anEvaluationIsABarChartInADocument() {
		Bar passRate = ChartFactory.eINSTANCE.createBar();
		passRate.setDataKey("passRate");
		passRate.setFill("#898781");
		Cell shipped = ChartFactory.eINSTANCE.createCell();
		shipped.setCategory("v3");
		shipped.setFill("#2a78d6");
		passRate.getCells().add(shipped);

		YAxis percent = ChartFactory.eINSTANCE.createYAxis();
		percent.setUnit("%");
		percent.setMax("100");
		ReferenceLine threshold = ChartFactory.eINSTANCE.createReferenceLine();
		threshold.setY("80");
		threshold.setLabel("Release threshold");
		threshold.setStrokeDasharray("3 3");

		BarChart chart = ChartFactory.eINSTANCE.createBarChart();
		chart.setTitle("Pass rate by prompt version");
		chart.setAlternativeText("v3 passes 86% of cases, the most of four versions."
				+ " v2, v3 and v4 are above the release threshold of 80%.");
		chart.setData(results());
		chart.getSeries().add(passRate);
		chart.getYAxes().add(percent);
		chart.getReferenceLines().add(threshold);

		Section evaluation = CoreFactory.eINSTANCE.createSection();
		evaluation.setTitle("Evaluation");
		evaluation.getElements().add(chart);

		assertThat(evaluation.getElements()).containsExactly(chart);
		assertThat(chart.getXAxis()).isNull();
		assertThat(chart.getLayout()).isEqualTo(Layout.HORIZONTAL);
		assertThat(chart.getBarCategoryGap()).isEqualTo("10%");
		assertThat(chart.getWidth()).isEqualTo(640);
	}

	@Test
	void costAndPassRateAsTwoSmallCharts() {
		Frame results = results();
		results.getColumns().add(column("cost", DataType.NUMBER, "1.2", "1.4", "2.1", "1.4"));
		Document report = CoreFactory.eINSTANCE.createDocument();
		report.getFrames().add(results);

		Bar cost = ChartFactory.eINSTANCE.createBar();
		cost.setDataKey("cost");
		YAxis cents = ChartFactory.eINSTANCE.createYAxis();
		cents.setLabel("Cents per case");
		BarChart costs = ChartFactory.eINSTANCE.createBarChart();
		costs.setTitle("Cost per case by prompt version");
		costs.getSeries().add(cost);
		costs.getYAxes().add(cents);

		Line passRate = ChartFactory.eINSTANCE.createLine();
		passRate.setDataKey("passRate");
		YAxis percent = ChartFactory.eINSTANCE.createYAxis();
		percent.setLabel("Pass rate");
		percent.setUnit("%");
		percent.setMax("100");
		LineChart passRates = ChartFactory.eINSTANCE.createLineChart();
		passRates.setTitle("Pass rate by prompt version");
		passRates.getSeries().add(passRate);
		passRates.getYAxes().add(percent);

		Section evaluation = CoreFactory.eINSTANCE.createSection();
		for (CartesianChart<?> chart : List.<CartesianChart<?>>of(costs, passRates)) {
			chart.setData(reference(results));
			chart.setHeight(200);
			chart.getYAxes().getFirst().setWidth(64);
			evaluation.getElements().add(chart);
		}

		assertThat(evaluation.getElements()).containsExactly(costs, passRates);
		assertThat(((FrameReference) passRates.getData()).getTarget()).isSameAs(results);
	}

	@Test
	void outcomesAsARing() {
		Frame outcomes = DocumentFactory.eINSTANCE.createFrame();
		outcomes.getColumns().add(column("outcome", DataType.TEXT, "passed", "failed", "errored"));
		outcomes.getColumns().add(column("cases", DataType.NUMBER, "103", "13", "4"));

		Pie pie = ChartFactory.eINSTANCE.createPie();
		pie.setDataKey("cases");
		pie.setInnerRadius("60%");
		pie.setLabel(true);

		PieChart chart = ChartFactory.eINSTANCE.createPieChart();
		chart.setTitle("Outcomes of v3");
		chart.setData(outcomes);
		chart.getSeries().add(pie);

		assertThat(pie.getNameKey()).isNull();
		assertThat(pie.getOuterRadius()).isEqualTo("80%");
		assertThat(List.of(pie.getStartAngle(), pie.getEndAngle())).containsExactly(0, 360);
	}

	@Test
	void aChartIsSavedAndLoadedWithItsDocument(@TempDir Path directory) throws IOException {
		// A viewpoint can name the kind of chart it is made of, since each kind is a class
		Viewpoint evaluations = EnterpriseFactory.eINSTANCE.createViewpoint();
		evaluations.setName("Evaluation report");
		evaluations.getElementKinds().add(ChartPackage.Literals.COMPOSED_CHART);

		// Bars of the pass rate of each version, and a line of the baseline they are compared with
		Frame results = results();
		results.getColumns().add(column("baseline", DataType.NUMBER, "75", "75", "75", "75"));
		YAxis percent = ChartFactory.eINSTANCE.createYAxis();
		percent.setUnit("%");
		Line line = ChartFactory.eINSTANCE.createLine();
		line.setDataKey("baseline");
		line.setYAxis(percent);
		Bar bar = ChartFactory.eINSTANCE.createBar();
		bar.setDataKey("passRate");
		ComposedChart chart = ChartFactory.eINSTANCE.createComposedChart();
		chart.setData(results);
		chart.getYAxes().add(percent);
		chart.getSeries().addAll(List.<CartesianSeries>of(bar, line));

		Section section = CoreFactory.eINSTANCE.createSection();
		section.getElements().add(chart);
		Document document = CoreFactory.eINSTANCE.createDocument();
		document.setViewpoint(evaluations);
		document.getRepresentations().add(section);

		ResourceSet resourceSet = resourceSet();
		Resource resource = resourceSet.createResource(URI.createFileURI(directory.resolve("report.xmi").toString()));
		resource.getContents().addAll(List.of(evaluations, document));
		resource.save(null);

		Resource loaded = resourceSet().getResource(resource.getURI(), true);
		Document loadedDocument = (Document) loaded.getContents().get(1);
		ComposedChart loadedChart = (ComposedChart) loadedDocument.getRepresentations().get(0).getElements().get(0);
		assertThat(loadedChart.getSeries()).hasSize(2);
		assertThat(loadedChart.getSeries().get(0)).isInstanceOf(Bar.class);
		assertThat(loadedChart.getSeries().get(1)).isInstanceOf(Line.class);
		assertThat(loadedChart.getSeries().get(1).getYAxis()).isSameAs(loadedChart.getYAxes().getFirst());
		assertThat(loadedChart.getYAxes().getFirst().getUnit()).isEqualTo("%");
		assertThat(((Frame) loadedChart.getData()).getColumns().get(1).getValues()).containsExactly("72", "81", "86", "84");
		assertThat(loadedDocument.getViewpoint().getElementKinds()).containsExactly(ChartPackage.Literals.COMPOSED_CHART);
	}

	static FrameReference reference(Frame frame) {
		FrameReference reference = DocumentFactory.eINSTANCE.createFrameReference();
		reference.setTarget(frame);
		return reference;
	}

	@Test
	void aTableAndAChartShowOneFrame(@TempDir Path directory) throws IOException {
		Frame results = results();
		Document report = CoreFactory.eINSTANCE.createDocument();
		report.setName("Evaluation of the prompt");
		report.getFrames().add(results);

		Table table = DocumentFactory.eINSTANCE.createTable();
		table.setData(reference(results));
		Line passRate = ChartFactory.eINSTANCE.createLine();
		passRate.setDataKey("passRate");
		LineChart chart = ChartFactory.eINSTANCE.createLineChart();
		chart.setData(reference(results));
		chart.getSeries().add(passRate);

		Section evaluation = CoreFactory.eINSTANCE.createSection();
		evaluation.getElements().addAll(List.of(table, chart));
		report.getRepresentations().add(evaluation);

		ResourceSet resourceSet = resourceSet();
		Resource reportResource = resourceSet.createResource(uri(directory, "report.xmi"));
		reportResource.getContents().add(report);
		Resource resultsResource = resourceSet.createResource(uri(directory, "results.xmi"));
		resultsResource.getContents().add(results);
		reportResource.save(null);
		resultsResource.save(null);

		Resource loaded = resourceSet().getResource(reportResource.getURI(), true);
		Document loadedReport = (Document) loaded.getContents().get(0);
		Frame loadedResults = loadedReport.getFrames().get(0);
		List<?> blocks = loadedReport.getRepresentations().get(0).getElements();
		Frame tableData = ((FrameReference) ((Table) blocks.get(0)).getData()).getTarget();
		Frame chartData = ((FrameReference) ((LineChart) blocks.get(1)).getData()).getTarget();

		assertThat(results.eContainer()).isSameAs(report);
		assertThat(loadedResults.eResource().getURI().lastSegment()).isEqualTo("results.xmi");
		assertThat(tableData).isSameAs(loadedResults).isSameAs(chartData);
	}

	private static URI uri(Path directory, String name) {
		return URI.createFileURI(directory.resolve(name).toString());
	}

	@Test
	void everyNanoModelIsRegisteredAsAService() {
		// The module descriptor says which providers it offers; a resource set that uses EPackage services finds them
		List<String> providers = NanoModelTests.class.getModule().getDescriptor().provides().stream()
				.filter(provides -> provides.service().equals(EPackage.class.getName()))
				.flatMap(provides -> provides.providers().stream())
				.toList();
		assertThat(providers).hasSize(21); // The thirteen nano-models, those that are built on them, from requirement to capability, and the core model on top

		assertThat(providers).allSatisfy(provider -> {
			EPackage ePackage = (EPackage) Class.forName(provider).getMethod("provider").invoke(null);
			assertThat(ePackage.getNsURI()).startsWith("https://runtime.sdk.nasdanika.org/models/core");
			assertThat(EPackage.Registry.INSTANCE.getEPackage(ePackage.getNsURI())).isSameAs(ePackage);
		});
	}

}
