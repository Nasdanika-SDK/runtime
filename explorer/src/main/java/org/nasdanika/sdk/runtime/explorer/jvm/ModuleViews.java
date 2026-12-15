package org.nasdanika.sdk.runtime.explorer.jvm;

import java.lang.module.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * The views of a {@link ModuleNode}: a module as its name with what it exports, requires and
 * provides, and a folder as a table of what is in it. They name no format. They ask for kinds, so
 * the view the explorer shows in a terminal is also a page of Markdown, and later of AsciiDoc.
 *
 * @param <C> The type of the context the views render into
 */
public final class ModuleViews<C> {

	private final Text<C> text;
	private final Section<C> section;
	private final ItemList<C> list;
	private final Optional<Table<C>> table;

	public ModuleViews(Kinds<C> kinds) {
		text = kinds.require(Text.class);
		section = kinds.require(Section.class);
		list = kinds.require(ItemList.class);
		table = kinds.find(Table.class);
	}

	/**
	 * The view of a place: what the module is, if it is one, and what is under it, if anything is.
	 */
	// tag::view[]
	public Widget<?, C> view(ModuleNode node) {
		List<Widget<?, C>> body = new ArrayList<>();
		if (node.isModule()) {
			body.addAll(directives(node.descriptor())); // <1>
		}
		if (node.isFolder()) {
			Widget<?, C> contents = contents(node);
			body.add(node.isModule() // <2>
					? section.section(text.text("Under it"), List.of(contents))
					: contents);
		}
		String title = node.name().isEmpty() ? "Modules" : node.name();
		return section.section(text.text(title), body); // <3>
	}
	// end::view[]

	// tag::module[]
	private List<Widget<?, C>> directives(ModuleDescriptor module) {
		List<String> exports = module.exports().stream()
				.map(export -> export.isQualified()
						? export.source() + " to " + join(export.targets())
						: export.source())
				.sorted()
				.toList();
		List<String> requires = module.requires().stream()
				.sorted() // <1>
				.map(require -> require.modifiers().stream()
						.map(modifier -> modifier.name().toLowerCase() + " ")
						.sorted()
						.collect(Collectors.joining()) + require.name())
				.toList();
		List<String> provides = module.provides().stream()
				.map(provide -> provide.service() + " with " + join(provide.providers()))
				.sorted()
				.toList();
		return List.of(
				listed("Exports", exports),
				listed("Requires", requires),
				listed("Provides", provides));
	}

	private Widget<?, C> listed(String title, List<String> items) {
		Widget<?, C> body = items.isEmpty()
				? text.text("None")
				: list.list(false, items.stream().map(text::text).toList());
		return section.section(text.text(title), List.of(body));
	}
	// end::module[]

	// tag::folder[]
	private Widget<?, C> contents(ModuleNode folder) {
		List<Table.Column<ModuleNode, C>> columns = List.of(
				column("Name", ModuleViews::name, 4),
				column("Modules", ModuleViews::modules, 2), // <1>
				column("Requires", child -> String.valueOf(child.requiresCount()), 2),
				column("Provides", child -> String.valueOf(child.providesCount()), 2));
		return table
				.<Widget<?, C>>map(kind -> kind.table(columns, Table.Rows.of(folder.children())))
				.orElseGet(() -> list.list(false, folder.children().stream() // <2>
						.map(child -> text.text(name(child) + ": " + child.requiresCount()
								+ " requires, " + child.providesCount() + " provides"))
						.toList()));
	}

	private Table.Column<ModuleNode, C> column(
			String header,
			Function<ModuleNode, String> cell,
			int weight) {
		return new Table.Column<>(text.text(header), child -> text.text(cell.apply(child)), weight);
	}

	/** A folder is shown as the commander shows a directory, with a slash before its name. */
	private static String name(ModuleNode node) {
		return node.isFolder() ? "/" + node.label() : node.label();
	}

	/**
	 * The number of modules is for folders. A module that is not a folder leaves the cell empty.
	 */
	private static String modules(ModuleNode node) {
		return node.isFolder() ? String.valueOf(node.moduleCount()) : "";
	}
	// end::folder[]

	private static String join(java.util.Collection<String> names) {
		return names.stream().sorted().collect(Collectors.joining(", "));
	}

}
