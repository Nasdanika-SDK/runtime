package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.example.policy.Policy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.Goal;
import org.nasdanika.sdk.runtime.models.core.PainPoint;
import org.nasdanika.sdk.runtime.models.core.Section;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.chart.Bar;
import org.nasdanika.sdk.runtime.models.core.chart.BarChart;
import org.nasdanika.sdk.runtime.models.core.chart.ChartFactory;
import org.nasdanika.sdk.runtime.models.core.chart.Layout;
import org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine;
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
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseFactory;
import org.nasdanika.sdk.runtime.models.core.enterprise.Format;
import org.nasdanika.sdk.runtime.models.core.enterprise.Influence;
import org.nasdanika.sdk.runtime.models.core.enterprise.Message;
import org.nasdanika.sdk.runtime.models.core.enterprise.Part;
import org.nasdanika.sdk.runtime.models.core.enterprise.ViewReference;
import org.nasdanika.sdk.runtime.models.core.enterprise.Viewpoint;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementFactory;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;
import org.nasdanika.sdk.runtime.models.document.asciidoc.AsciiDocWriter;
import org.nasdanika.sdk.runtime.models.svg.Svg;
import org.nasdanika.sdk.runtime.models.svg.chart.ChartSvgWriter;
import org.nasdanika.sdk.runtime.models.svg.resource.SvgFormat;

/**
 * Who is shown what, the document they are shown, and a chart in it.
 */
class EnterpriseTests {

	static Format format(String id) {
		Format format = EnterpriseFactory.eINSTANCE.createFormat();
		format.setId(id);
		return format;
	}

	static Channel channel(String name, Format... accepts) {
		Channel channel = EnterpriseFactory.eINSTANCE.createChannel();
		channel.setName(name);
		channel.getAccepts().addAll(List.of(accepts));
		return channel;
	}

	// tag::deliverable[]
	/** The formats that the stakeholder takes and the channel accepts, the preferred one first. */
	static List<Format> deliverable(Stakeholder stakeholder, Channel channel) {
		List<Format> formats = new ArrayList<>(stakeholder.getFormats());
		formats.retainAll(channel.getAccepts());
		return formats;
	}
	// end::deliverable[]

	@Test
	void aPersona() {
		// tag::persona[]
		Stakeholder clerk = CoreFactory.eINSTANCE.createStakeholder();
		clerk.setName("Records clerk");
		clerk.setDocumentation("Works for the records team, and gets forty requests a day."); // <1>
		Goal sameDay = CoreFactory.eINSTANCE.createGoal();
		sameDay.setName("Answer a request on the day it arrives");
		PainPoint paper = CoreFactory.eINSTANCE.createPainPoint();
		paper.setName("Records arrive as paper");
		clerk.getConcerns().addAll(List.of(sameDay, paper));

		Influence influence = EnterpriseFactory.eINSTANCE.createInfluence(); // <2>
		influence.setTarget(sameDay);
		influence.setHinders(true);
		paper.getRelationships().add(influence);
		// end::persona[]

		// tag::asked[]
		assertThat(paper.getVerdict()).isNull(); // <1>
		Verification interviews = RequirementFactory.eINSTANCE.createVerification();
		interviews.setDate(LocalDate.parse("2026-11-20"));
		interviews.setPassed(true);
		interviews.setDocumentation("Six of the seven clerks said so before they were asked."); // <2>
		paper.getVerifications().add(interviews);
		assertThat(paper.getVerdict()).isTrue();
		// end::asked[]
		assertThat(paper.getInfluences()).containsExactly(influence);
	}

	@Test
	void whoIsShownWhat() {
		// tag::enterprise[]
		Format html = format("html");
		Format pdf = format("pdf");
		Format markdown = format("markdown");
		Channel intranet = channel("Intranet", html, pdf); // <1>
		Channel mcp = channel("MCP", markdown);

		Stakeholder employee = CoreFactory.eINSTANCE.createStakeholder();
		employee.setName("Employee");
		employee.getFormats().addAll(List.of(html, pdf)); // <2>
		Concern keep = CoreFactory.eINSTANCE.createConcern();
		keep.setName("How long do I have to keep this?");
		employee.getConcerns().add(keep);

		Stakeholder assistant = CoreFactory.eINSTANCE.createStakeholder();
		assistant.setName("Records assistant");
		assistant.getFormats().add(markdown);

		Viewpoint schedule = EnterpriseFactory.eINSTANCE.createViewpoint();
		schedule.setName("Retention schedule");
		schedule.setDocumentation("One row for each rule. Find what you have, and read how long."); // <3>
		schedule.getFrames().add(keep);
		schedule.getElementKinds().add(DocumentPackage.Literals.TABLE); // <4>
		// end::enterprise[]

		assertThat(deliverable(employee, intranet)).containsExactly(html, pdf);
		assertThat(deliverable(assistant, mcp)).containsExactly(markdown);
		assertThat(deliverable(assistant, intranet)).isEmpty();
		assertThat(keep.getStakeholder()).isSameAs(employee);
	}

	private static Column column(String name, String label, DataType type, List<String> values) {
		Column column = DocumentFactory.eINSTANCE.createColumn();
		column.setName(name);
		column.setLabel(label);
		column.setType(type);
		column.getValues().addAll(values);
		return column;
	}

	// tag::frame[]
	static Frame schedule(Policy policy) {
		Frame frame = DocumentFactory.eINSTANCE.createFrame();
		frame.setDocumentation("The rules of the policy, one row for each."); // <1>
		frame.getColumns().add(column("rule", "Rule", DataType.TEXT,
				policy.getRules().stream().map(rule -> rule.getName()).toList()));
		frame.getColumns().add(column("retention", "Kept for", DataType.TEXT,
				policy.getRules().stream().map(rule -> rule.getRetention()).toList()));
		return frame;
	}
	// end::frame[]

	// tag::document[]
	static Document document(Policy policy) {
		Text introduction = DocumentFactory.eINSTANCE.createText();
		introduction.setText(policy.getDocumentationText());
		introduction.setFormat("markdown"); // <1>

		Table table = DocumentFactory.eINSTANCE.createTable();
		table.setData(schedule(policy)); // <2>

		Section section = CoreFactory.eINSTANCE.createSection();
		section.setId("schedule");
		section.setTitle("Schedule");
		section.getRepresents().add(policy); // <3>
		section.getElements().addAll(List.of(introduction, table));

		Document document = CoreFactory.eINSTANCE.createDocument();
		document.setName(policy.getName());
		document.getRepresentations().add(section);
		return document;
	}
	// end::document[]

	@Test
	void aDocumentIsWrittenAsAsciiDoc() throws IOException {
		// tag::write[]
		String asciiDoc = new AsciiDocWriter().write(document(Retention.policy()));
		// end::write[]
		try (InputStream expected = getClass().getResourceAsStream("schedule.adoc")) {
			assertThat(asciiDoc).isEqualToNormalizingNewlines(new String(expected.readAllBytes(), StandardCharsets.UTF_8));
		}
	}

	private static Part part(AbstractView view, Format format) {
		Part part = EnterpriseFactory.eINSTANCE.createPart();
		part.setView(view);
		part.setFormat(format);
		return part;
	}

	private static ViewReference reference(Document document) {
		ViewReference reference = EnterpriseFactory.eINSTANCE.createViewReference();
		reference.setTarget(document);
		return reference;
	}

	@Test
	void oneViewGoesOutInTwoMessages() {
		Document schedule = document(Retention.policy());
		Format html = format("html");
		Format pdf = format("pdf");
		Stakeholder employee = CoreFactory.eINSTANCE.createStakeholder();
		// tag::messages[]
		Message page = EnterpriseFactory.eINSTANCE.createMessage(); // <1>
		page.setChannel(channel("Intranet", html, pdf));
		page.getParts().add(part(schedule, html));
		page.getParts().add(part(reference(schedule), pdf)); // <2>

		Message email = EnterpriseFactory.eINSTANCE.createMessage(); // <3>
		email.setChannel(channel("E-mail", html, pdf));
		email.getParts().add(part(reference(schedule), pdf));

		Delivery january = EnterpriseFactory.eINSTANCE.createDelivery(); // <4>
		january.setAt(Date.from(Instant.parse("2027-01-04T08:00:00Z")));
		january.getRecipients().add(employee);
		email.getDeliveries().add(january);
		// end::messages[]
		assertThat(schedule.eContainer().eContainer()).isSameAs(page);
		assertThat(((ViewReference) email.getParts().get(0).getView()).getTarget()).isSameAs(schedule);
		assertThat(january.getMessage()).isSameAs(email);
	}

	@Test
	void aTableAndAChartShowOneFrame(@TempDir Path directory) throws IOException {
		// tag::chart[]
		Frame boxes = DocumentFactory.eINSTANCE.createFrame();
		boxes.setDocumentation("Counted in the archive in December 2026.");
		boxes.getColumns().add(column("year", "Due", DataType.TEXT,
				List.of("2027", "2028", "2029", "2030")));
		boxes.getColumns().add(column("boxes", "Boxes", DataType.NUMBER,
				List.of("310", "270", "420", "190")));

		Document report = CoreFactory.eINSTANCE.createDocument();
		report.setName("What is due for destruction");
		report.getFrames().add(boxes); // <1>

		Bar due = ChartFactory.eINSTANCE.createBar();
		due.setDataKey("boxes"); // <2>
		ReferenceLine capacity = ChartFactory.eINSTANCE.createReferenceLine();
		capacity.setY("300");
		capacity.setLabel("Limit");
		BarChart chart = ChartFactory.eINSTANCE.createBarChart();
		chart.setId("boxes");
		chart.setTitle("Boxes due for destruction");
		chart.setAlternativeText( // <3>
				"2027 and 2029 are over the 300 boxes that the service takes in a year.");
		chart.setData(reference(boxes));
		chart.getSeries().add(due);
		chart.getReferenceLines().add(capacity);

		Table table = DocumentFactory.eINSTANCE.createTable();
		table.setData(reference(boxes)); // <4>

		Section section = CoreFactory.eINSTANCE.createSection();
		section.setTitle("By year");
		section.getElements().addAll(List.of(chart, table));
		report.getRepresentations().add(section);
		// end::chart[]
		assertThat(chart.getXAxis()).isNull();
		assertThat(chart.getLayout()).isEqualTo(Layout.HORIZONTAL);

		// tag::draw[]
		Svg drawing = new ChartSvgWriter().write(chart); // <1>
		String svg = SvgFormat.toString(drawing); // <2>
		// end::draw[]
		assertThat(svg).contains(chart.getAlternativeText());
		Files.createDirectories(FigureTests.DIRECTORY);
		Files.writeString(FigureTests.DIRECTORY.resolve("boxes-by-year.svg"), svg);

		// tag::write-chart[]
		Path file = directory.resolve("report.adoc");
		new AsciiDocWriter().write(report, file);
		// end::write-chart[]
		try (InputStream expected = getClass().getResourceAsStream("report.adoc")) {
			assertThat(Files.readString(file)).isEqualToNormalizingNewlines(new String(expected.readAllBytes(), StandardCharsets.UTF_8));
		}
		assertThat(directory.resolve("report-boxes.svg")).hasContent(svg);

		// tag::frame-file[]
		ResourceSet resourceSet = Retention.resourceSet();
		Resource reportFile = resourceSet.createResource(Retention.uri(directory, "report.xmi"));
		reportFile.getContents().add(report);
		Resource boxesFile = resourceSet.createResource(Retention.uri(directory, "boxes.xmi"));
		boxesFile.getContents().add(boxes); // <1>
		reportFile.save(null);
		boxesFile.save(null);

		Resource loaded = Retention.resourceSet().getResource(reportFile.getURI(), true);
		Frame loadedBoxes = ((Document) loaded.getContents().get(0)).getFrames().get(0); // <2>
		// end::frame-file[]
		assertThat(boxes.eContainer()).isSameAs(report);
		assertThat(loadedBoxes.eResource().getURI().lastSegment()).isEqualTo("boxes.xmi");
		assertThat(loadedBoxes.getColumns().get(1).getValues()).containsExactly("310", "270", "420", "190");
	}

	private static FrameReference reference(Frame frame) {
		FrameReference reference = DocumentFactory.eINSTANCE.createFrameReference();
		reference.setTarget(frame);
		return reference;
	}

	@Test
	void aChartIsNotWrittenYet() {
		// What the chapters on documents and charts say. Fails when the writer learns to write a chart
		Section section = CoreFactory.eINSTANCE.createSection();
		section.setTitle("A chart");
		section.getElements().add(ChartFactory.eINSTANCE.createBarChart());
		Document document = CoreFactory.eINSTANCE.createDocument();
		document.setName("Report");
		document.getRepresentations().add(section);
		assertThatThrownBy(() -> new AsciiDocWriter().write(document)).isInstanceOf(UnsupportedOperationException.class);
	}

}
