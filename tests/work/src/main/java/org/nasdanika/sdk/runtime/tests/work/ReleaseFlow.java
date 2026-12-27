package org.nasdanika.sdk.runtime.tests.work;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;

import org.eclipse.emf.common.util.EList;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.base.Marker;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;

/**
 * How the Nasdanika SDK Runtime is released. It is a real flow, next to the made-up ones, and a
 * <em>draft</em>: it was put together from the build files, the README of the SDK book, the field note
 * on publishing, and what the history of the repositories says about the release of 2026.11.0. The
 * order of the steps and who does them are a proposal.
 *
 * <p>So each step says how much is known about it:
 *
 * <ul>
 * <li>Its markers say where it comes from, and on which day it was last done, if there is a trace of
 * that.</li>
 * <li>The attribute {@value #QUESTION} is what only the maintainer can answer. A step without one
 * can be wrong too.</li>
 * <li>The attribute {@value #COMMAND} is what to run, where a command does the step.</li>
 * </ul>
 *
 * <p>The kinds tell the steps apart by what they take. A {@linkplain #kinds() publication} cannot be
 * taken back, so what can go wrong is checked before the first of them.
 */
public final class ReleaseFlow extends FlowBuilder {

	/** The attribute with the command that does a step. */
	public static final String COMMAND = "command";

	/** The attribute with what is still to be confirmed about a step. */
	public static final String QUESTION = "question";

	private static final String BOOK_README = "doc/book/README.md";
	private static final String WORKFLOW = ".github/workflows/maven-publish.yml_";
	private static final String FIELD_NOTE = "field-notes: recipes/publishing/src/docs/asciidoc/article.adoc";

	private ReleaseFlow() {
		super(kinds());
	}

	/** The flow. Its kinds are a catalog of its own, which it refers to. */
	public static Flow create() {
		return new ReleaseFlow().build();
	}

	/** What the steps of a release are. */
	private static KindCatalog kinds() {
		KindCatalog kinds = KindFactory.eINSTANCE.createKindCatalog();
		kinds.setName("Kinds of release work");
		kind(kinds, "Release", "All of it, once.");
		kind(kinds, "Phase", "Steps that are done together.");
		kind(kinds, "Decision", "Somebody has to say so.");
		kind(kinds, "Task", "It can be done again if it is wrong.");
		kind(kinds, "Check", "It finds what is wrong, and changes nothing.");
		kind(kinds, "Publication", "Others have it afterwards, so it cannot be taken back, or not quietly.");
		AccountingSupport.identify(kinds);
		return kinds;
	}

	private static void kind(KindCatalog catalog, String name, String documentation) {
		Kind kind = KindFactory.eINSTANCE.createKind();
		kind.setName(name);
		kind.setId(DemoProject.slug(name));
		kind.setDocumentation(documentation);
		catalog.getKinds().add(kind);
	}

	private Flow build() {
		position("maintainer", "Maintainer", "Decides what is released and when, reads the books, and holds the accounts and the keys.");
		position("assistant", "Coding assistant", "An AI assistant: responsible for drafts and checks, and accountable for nothing. It has no account and no key.");
		position("build", "Build", "Maven, on the maintainer's machine or in a workflow.");
		position("readers", "Readers", "Those who use the modules and read the books.");

		describe(flow, "Release of the SDK Runtime", "release", "A:maintainer R:maintainer,assistant,build I:readers", """
				From a main branch that has everything meant for the release to modules on Maven Central, \
				books where readers find them, and a main branch on the next version. A draft: the steps \
				are from the repositories, and their order is a proposal.""");
		Flow prepare = prepare();
		Flow books = books();
		Flow build = buildAndCheck();
		Flow artifacts = artifacts();
		Flow channels = channels();
		Flow next = next();

		pass(flow, "Development version", prepare, "Development version");
		pass(prepare, "Release candidate", books, "Release candidate");
		pass(prepare, "Release candidate", build, "Release candidate");
		pass(books, "Texts", build, "Texts");
		pass(build, "Release build", artifacts, "Release build");
		pass(build, "Release build", channels, "Release build");
		pass(artifacts, "Released version", channels, "Released version");
		pass(books, "Texts", channels, "Texts");
		pass(artifacts, "Released version", next, "Released version");
		pass(artifacts, "Released version", flow, "Release/Modules");
		pass(channels, "Published books", flow, "Release/Books");
		pass(next, "Next development version", flow, "Release/Next development version");

		AccountingSupport.identify(flow);
		return flow;
	}

	// --- Phases --------------------------------------------------------------------------------

	private Flow prepare() {
		Flow phase = phase("Decide and prepare", "A:maintainer R:maintainer,assistant", """
				What is in the release, and whether the code is ready for it. After this phase the code \
				changes only to correct something.""");

		Activity scope = step(phase, "Scope, version and date", "decision", "A:maintainer R:maintainer C:assistant", """
				What is in, and what waits. The version is the year and the month of the release, so a \
				release that moves to another month gets another version, and the development version is \
				renamed.""");
		from(scope, "pom.xml", "The versions so far: 2026.11.0 and 2027.2.0-SNAPSHOT", "2026-11-06");
		ask(scope, "When is there a patch release, such as 2027.2.1, and which of these steps does it need?");

		Activity dependencies = step(phase, "Dependencies and plugins", "task", "A:maintainer R:assistant,build", """
				Newer versions of the dependencies and the Maven plugins, before the books are written \
				about them. Pinned versions stay, where a comment in the build file says why.""");
		from(dependencies, "Commit 614b699", "Dependencies and plugins version upgrades", "2026-12-23");

		Activity names = step(phase, "Names that will be permanent", "check", "A:maintainer R:assistant", """
				Maven Central keeps what it gets, so a name that is released is a name forever. For each \
				module that is new since the previous release: its Maven coordinates, its Java module and \
				its packages, the namespace URIs of its models, and whether the BOM has it, or its build \
				skips publishing.""");
		from(names, "https://roadmap.sdk.nasdanika.org", "The chapter on taking part: a module moves to the runtime when its names are settled", null);
		Activity rename = step(phase, "Rename, or hold back", "task", "A:maintainer R:assistant", """
				A module with a name that is not settled gets another one, or its build skips publishing \
				until it has one.""");

		Activity changes = step(phase, "Changes since the previous release", "task", "A:maintainer R:assistant", """
				What the books and the release notes have to catch up with: the difference from the tag of \
				the previous release, by module.""");
		run(changes, "git diff --stat rel-PREVIOUS -- . ':!doc'");
		from(changes, BOOK_README, "Keeping the book in step with the runtime", null);

		pass(phase, "Development version", scope, "Development version");
		pass(scope, "Scope", dependencies, "Scope");
		pass(scope, "Scope", names, "Scope");
		pass(dependencies, "Dependencies", changes, "Dependencies");
		pass(names, "Settled", changes, "Names");
		pass(names, "Not settled", rename, "Names");
		pass(rename, "Names", names, "Scope");
		pass(scope, "Scope", phase, "Release candidate/Version");
		pass(changes, "Changes", phase, "Release candidate/Changes");
		return phase;
	}

	private Flow books() {
		Flow phase = phase("Books and release notes", "A:maintainer R:maintainer,assistant", """
				The books are released with the code and carry its version, and what is released is not \
				corrected in place. It is the longest phase, because of the reading.""");

		Activity book = step(phase, "SDK book", "task", "A:maintainer R:assistant C:maintainer", """
				Every module is in the module reference, in the module map and in the lists of the \
				at-a-glance chapter, and every Zephyr Book is in the preface. The numbers in "Built with an \
				AI assistant" are counted again. What is planned and what is a sketch is labeled, and the \
				labels are removed from what has been built since.""");
		from(book, BOOK_README, "Keeping the book in step with the runtime: the checklist and how to count", null);

		Activity zephyr = step(phase, "Zephyr Books", "task", "A:maintainer R:assistant C:maintainer", """
				The books of the modules that changed, and the books that mention them as planned.""");
		from(zephyr, "doc/zephyr/README.md", "What a Zephyr Book is, and its rules", null);

		Activity notes = step(phase, "Release notes", "task", "A:maintainer R:assistant C:maintainer", """
				What is new, for those who use the runtime already. The GitHub release and the mail to \
				the readers on Leanpub are made from it.""");
		from(notes, BOOK_README, "Step 4 of Publishing on Leanpub mentions them", null);
		ask(notes, "Where are the release notes kept? There are none of 2026.11.0 in the repository.");

		Activity reading = step(phase, "Reading", "check", "A:maintainer R:maintainer", """
				Somebody who answers for the books reads them, on paper or on a screen. The build finds \
				listings that do not compile and references that lead nowhere, and it does not find what \
				is not true.""");
		from(reading, "Commits d35594f to 10f3323", "Book review in progress, for ten days, and then Book reviewed", "2026-11-06");
		ask(reading, "What is read for a release: the SDK book only, all of the Zephyr Books, or what has changed since the previous release?");
		Activity corrections = step(phase, "Corrections", "task", "A:maintainer R:assistant", """
				Of the texts, and of the code where the text was right.""");

		pass(phase, "Release candidate", book, "Release candidate");
		pass(phase, "Release candidate", zephyr, "Release candidate");
		pass(phase, "Release candidate", notes, "Release candidate");
		pass(book, "SDK book", reading, "Texts/SDK book");
		pass(zephyr, "Zephyr Books", reading, "Texts/Zephyr Books");
		pass(notes, "Release notes", reading, "Texts/Release notes");
		pass(reading, "Accepted", phase, "Texts");
		pass(reading, "Remarks", corrections, "Remarks");
		pass(corrections, "Texts", reading, "Texts");
		return phase;
	}

	private Flow buildAndCheck() {
		Flow phase = phase("Build and check", "A:maintainer R:build,maintainer,assistant", """
				What the books print has to exist before they are built: the version, the DOI and the ISBN. \
				Nothing leaves the machine in this phase, so it can be done as often as it takes.""");

		Activity doi = step(phase, "DOI", "task", "A:maintainer R:maintainer", """
				A draft record on Zenodo with a reserved DOI, which the SDK book prints in its colophon. The \
				record is published later, with the books in it.""");
		from(doi, BOOK_README, "Step 8 of Publishing on Leanpub, once there is a script for it", null);
		from(doi, FIELD_NOTE, "Reserve the DOI", null);
		ask(doi, "The SDK book of 2026.11.0 prints 10.5281/zenodo.23740338. Is it the DOI of that version, or the one of all versions, which would stay? The build gives it to the Zephyr Books too, and none of them prints it: should they?");

		Activity isbn = step(phase, "ISBN", "decision", "A:maintainer R:maintainer", """
				Only the print edition has one. A printed edition whose content has changed needs a new \
				one, and the image of its barcode for the cover.""");
		from(isbn, BOOK_README, "Building, and The cover", null);
		ask(isbn, "Is there a print edition of each release, or of some of them?");

		Activity version = step(phase, "Version and identifiers", "task", "A:maintainer R:assistant,build", """
				The version of every module, without backup files: those of 2026.11.0 were committed, 75 of \
				them, and are still there. The DOI is in two places, the header of book.adoc and the \
				zephyr-book profile of the root build file. The ISBN is in the header of book.adoc, and its \
				barcode in the property book.lulu.barcode of the manuscript.""");
		run(version, "mvn versions:set -DnewVersion=VERSION -DgenerateBackupPoms=false");
		from(version, "Commit 10f3323", "Book reviewed, version bump", "2026-11-06");

		Activity build = step(phase, "Release build", "check", "A:maintainer R:build", """
				Everything but the upload: tests, sources, Javadoc, the books without the editor's notes, \
				and signatures, for which the key has to be there. The profile leaves the notes out of the \
				Zephyr Books, and the property does it for the SDK book. Any other build leaves them in. \
				The build goes on when Javadoc fails, so somebody has to see that no Javadoc jar is empty.""");
		run(build, "mvn clean verify -Pcentral -Dbook.editor-notes=false");
		from(build, "pom.xml", "The profile central", "2026-11-06");
		Activity fix = step(phase, "Fix", "task", "A:maintainer R:assistant", "What the build or a look at the books has found.");

		Activity books = step(phase, "Look at the books", "check", "A:maintainer R:assistant,maintainer", """
				What nobody notices until it is too late: that no editor's note is left, the version and the \
				DOI in the colophon, the size of the page, embedded fonts, and links that work. Of the 18 \
				books of 2026.11.0 on the web sites, 17 have editor's notes.""");
		from(books, FIELD_NOTE, "Check: not automated yet", null);
		ask(books, "Is it worth a program? It could check all of this but some of the links.");

		Activity copy = step(phase, "Copies of the books", "task", "A:maintainer R:assistant", """
				The PDF, the EPUB and the HTML of every book from the release build, and from no other, in \
				one directory, for all the places they go to. It has to be done before the print edition is built, which writes a PDF of the same \
				name to the same directory.""");
		from(copy, "doc/book/manuscript/pom.xml", "The execution pdf writes ${book.name}.pdf for the screen and for print", null);

		Activity print = step(phase, "Print edition", "task", "A:maintainer R:build", """
				The SDK book again, laid out for print, with the cover of the coil-bound edition.""");
		run(print, "mvn verify -Dbook.media=prepress -Dbook.editor-notes=false");
		from(print, BOOK_README, "Building: from doc/book/manuscript", "2026-11-08");

		pass(phase, "Release candidate", version, "Version");
		pass(phase, "Texts", version, "Texts");
		pass(phase, "Release candidate", isbn, "Release candidate");
		pass(phase, "Release candidate", doi, "Version");
		pass(doi, "DOI", version, "DOI");
		pass(isbn, "ISBN", version, "ISBN");
		optional(version.getInputs(), "ISBN");
		pass(version, "Sources", build, "Sources");
		pass(build, "Artifacts and books", books, "Books");
		fail(build, "Failure", fix, "Findings");
		pass(books, "Good", copy, "Books");
		pass(books, "Findings", fix, "Findings");
		pass(fix, "Sources", build, "Sources");
		pass(copy, "Copies", print, "Copies");
		pass(version, "Sources", phase, "Release build/Sources");
		pass(copy, "Copies", phase, "Release build/Books");
		pass(print, "Print edition", phase, "Release build/Print edition");
		optional(phase.getOutputs(), "Release build/Print edition");
		return phase;
	}

	private Flow artifacts() {
		Flow phase = phase("Tag and Maven Central", "A:maintainer R:maintainer,build I:readers", """
				The point of no return. The tag is not pushed until Maven Central has accepted the \
				release, so a release that is refused leaves no trace.""");

		Activity tag = step(phase, "Commit and tag", "task", "A:maintainer R:maintainer", """
				The sources that the release is built from, in the local repository. What is built from \
				anything else is not the release.""");
		run(tag, "git commit -a -m \"Release VERSION\"; git tag -a rel-VERSION -m VERSION");
		from(tag, "Tag rel-2026.11.0", "An annotated tag, 17 minutes after the commit with the version", "2026-11-06");

		Activity central = step(phase, "Maven Central", "publication", "A:maintainer R:maintainer,build", """
				The build again, from the tag, and the upload. The profile has autoPublish on, so what \
				passes the validation is published, and there is no moment to think again. The tests, the \
				examples and the SDK book are not published. The Zephyr Books are, with the classifier \
				book.""");
		run(central, "mvn clean deploy -Pcentral -Dbook.editor-notes=false");
		from(central, "pom.xml", "The profile central", "2026-11-06");
		from(central, WORKFLOW, "The other way to do it: a workflow that a GitHub release starts, off since 2026-12-11", null);
		ask(central, "By hand, or by the workflow? The workflow takes the tags VERSION and vVERSION, and refuses rel-VERSION. It also starts with the GitHub release, which would then have to come before this step.");
		Activity refused = step(phase, "Correct what was refused", "task", "A:maintainer R:assistant", """
				The validation of Maven Central has found something, such as a module without a \
				description. The local tag is removed, and made again.""");

		Activity push = step(phase, "Push", "publication", "A:maintainer R:maintainer", "The commit and the tag.");
		run(push, "git push --follow-tags");

		pass(phase, "Release build/Sources", tag, "Sources");
		pass(tag, "Tagged sources", central, "Tagged sources");
		pass(central, "Published", push, "Published");
		fail(central, "Refused", refused, "Findings");
		pass(refused, "Sources", tag, "Sources");
		pass(push, "Tag", phase, "Released version");
		return phase;
	}

	private Flow channels() {
		Flow phase = phase("Books and announcement", "A:maintainer R:maintainer,assistant I:readers", """
				The same files to every place where readers look. Each place can be corrected on its own, \
				and none of them waits for another, except for the announcement, which links to them.""");

		Activity github = step(phase, "GitHub release", "publication", "A:maintainer R:maintainer C:assistant", """
				Of the tag, with the release notes, and with the books attached: the PDF, the EPUB and the \
				HTML of the SDK book, and the PDF and the HTML of each Zephyr Book.""");
		from(github, BOOK_README, "Step 7 of Publishing on Leanpub", null);
		ask(github, "Is there a GitHub release of 2026.11.0? The local repositories do not say.");

		Activity zenodo = step(phase, "Zenodo", "publication", "A:maintainer R:maintainer", """
				The books and the source archive go to the draft that the DOI is from, and the record is \
				published. Until then the DOI in the books leads nowhere.""");
		from(zenodo, BOOK_README, "Step 8 of Publishing on Leanpub", null);

		Activity sites = step(phase, "Web sites", "publication", "A:maintainer R:assistant,maintainer", """
				The books go to docs/books of runtime.sdk.nasdanika.org and sdk.nasdanika.org, each HTML \
				with the analytics tag, which the build does not add. The index page, llms.txt and \
				sitemap.xml name each file with its version, so they change too, and a new book gets a \
				row.""");
		from(sites, "site: commits 3d02a6b and 413e34b", "Runtime release 2026.11.0, and then the analytics tags in 19 files", "2026-11-07");
		from(sites, "runtime-site: commit f5295cc", "The same books, with the tags", "2026-11-08");
		ask(sites, "Do both sites have a copy of every book? And do the books of 2026.11.0 stay, so that links to them work?");

		Activity leanpub = step(phase, "Leanpub", "publication", "A:maintainer R:maintainer", """
				Uploads by hand, because the interface for programs does not take files of such a title: \
				the PDF and the EPUB of each title as a new version. The mail to the readers is a step of \
				its own there. The bundle has every title.""");
		from(leanpub, BOOK_README, "Publishing on Leanpub", null);
		ask(leanpub, "Which Zephyr Books are there? The README names Groovy DSL and Draw.io, and the build makes an EPUB of three more: cli, harness and playwright.");

		Activity lulu = step(phase, "Lulu", "publication", "A:maintainer R:maintainer", """
				The interior and the cover of the print edition, if there is one, and a proof copy when \
				paper, ink or binding changes.""");
		from(lulu, "Commit 0cbc47c", "Book on Lulu, two days after the tag", "2026-11-08");
		ask(lulu, "Does the page on Lulu keep its address when the book is replaced? The index page links to it.");

		Activity announcement = step(phase, "Announcement", "publication", "A:maintainer R:maintainer C:assistant I:readers", """
				What is new and where to get it, for those who do not know it yet.""");
		ask(announcement, "Where, and what? None of the repositories has a trace of it: a post, a story with each release, or both?");

		Activity[] places = { github, zenodo, sites, leanpub };
		for (Activity place: places) {
			pass(phase, "Released version", place, "Released version");
			pass(phase, "Release build/Books", place, "Books");
		}
		pass(phase, "Texts/Release notes", github, "Release notes");
		pass(phase, "Texts/Release notes", leanpub, "Release notes");
		pass(phase, "Released version", lulu, "Released version");
		pass(phase, "Release build/Print edition", lulu, "Print edition");
		pass(github, "Page", announcement, "Links/GitHub release");
		pass(sites, "Pages", announcement, "Links/Web sites");
		pass(leanpub, "Pages", announcement, "Links/Leanpub");
		then(lulu, announcement);
		then(zenodo, announcement);
		pass(announcement, "Announcement", phase, "Published books");
		return phase;
	}

	private Flow next() {
		Flow phase = phase("Next version", "A:maintainer R:maintainer,assistant", """
				What makes the release a thing of the past. It does not wait for the books to be \
				everywhere.""");

		Activity open = step(phase, "Next development version", "task", "A:maintainer R:assistant,maintainer", """
				The first commit after the tag. Until it is there, everybody who builds the main branch \
				makes artifacts that say they are the release and are not. After 2026.11.0 it took 34 days \
				and six commits.""");
		run(open, "mvn versions:set -DnewVersion=NEXT-SNAPSHOT -DgenerateBackupPoms=false");
		from(open, "Commit 1a19f70", "Version bump to 2027.2.0-SNAPSHOT", "2026-12-10");

		Activity roadmap = step(phase, "Roadmap", "task", "A:maintainer R:assistant", """
				Its property nasdanika.runtime.version goes to the release, so that its workflow takes the \
				runtime from Maven Central and does not build the main branch first. The status of what \
				graduated changes from the development version to the release.""");
		from(roadmap, "roadmap: pom.xml and .github/workflows/roadmap.yml", "Now on 2027.2.0-SNAPSHOT", null);

		Activity others = step(phase, "Field notes and stories", "task", "A:maintainer R:assistant", """
				They take the runtime and the look of the books from a release.""");
		from(others, "field-notes: pom.xml, stories: pom.xml", "Both on 2026.10.0", null);
		ask(others, "Do they follow each release? They are on 2026.10.0, and there is no tag of such a release.");

		Activity lessons = step(phase, "What was learned", "task", "A:maintainer R:maintainer,assistant", """
				The flow is corrected while it is still known what was different this time.""");

		pass(phase, "Released version", open, "Released version");
		pass(phase, "Released version", roadmap, "Released version");
		pass(phase, "Released version", others, "Released version");
		then(open, lessons);
		then(roadmap, lessons);
		then(others, lessons);
		pass(open, "Development version", phase, "Next development version");
		return phase;
	}

	// --- What is known about a step ------------------------------------------------------------

	private Activity step(Flow parent, String name, String kind, String raci, String documentation) {
		Activity step = step(parent, name, kind, raci);
		step.setDocumentation(documentation);
		return step;
	}

	/** Says that a port is not always needed: there is no print edition of each release. */
	private static void optional(EList<Port> ports, String path) {
		port(ports, path).setLowerBound(0);
	}

	private static void run(Activity step, String command) {
		step.getAttributes().put(COMMAND, command);
	}

	private static void ask(Activity step, String question) {
		step.getAttributes().put(QUESTION, question);
	}

	/** Where a step comes from: a file or a commit, what it says, and the day the step was done, if it is a trace of that. */
	private static void from(Activity step, String location, String comment, String doneOn) {
		Marker marker = BaseFactory.eINSTANCE.createMarker();
		marker.setLocation(location);
		marker.setComment(comment);
		if (doneOn != null) {
			marker.setDate(Date.from(LocalDate.parse(doneOn).atStartOfDay(ZoneOffset.UTC).toInstant()));
		}
		step.getMarkers().add(marker);
	}

}
