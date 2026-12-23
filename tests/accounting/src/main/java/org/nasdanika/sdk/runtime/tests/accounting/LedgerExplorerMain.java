package org.nasdanika.sdk.runtime.tests.accounting;

import java.nio.file.Path;

import org.nasdanika.sdk.runtime.explorer.Explorer;
import org.nasdanika.sdk.runtime.explorer.ExplorerMain;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.terminal.TerminalContext;

import dev.tamboui.backend.jline3.JLineBackend;
import dev.tamboui.tui.TuiConfig;

/**
 * Nasdanika Explorer over a ledger, in the terminal:
 *
 * <pre>
 * java -jar accounting-VERSION.jar             the demo ledger, generated in memory
 * java -jar accounting-VERSION.jar DIRECTORY   a ledger saved in DIRECTORY, loaded as it is read
 * </pre>
 */
public final class LedgerExplorerMain {

	private LedgerExplorerMain() {
	}

	public static void main(String[] args) throws Exception {
		Ledger ledger = args.length == 0 ? DemoLedger.generate() : LedgerFiles.load(Path.of(args[0]));
		ExplorerMain.run(explorer(ledger), TuiConfig.builder().backend(new JLineBackend()).build());
	}

	/** An explorer of a ledger, with the views of the terminal, as of the demo's today. */
	public static Explorer<Object> explorer(Ledger ledger) {
		LedgerViews<TerminalContext> views = new LedgerViews<>(Kinds.of(TerminalContext.class), DemoLedger.AS_OF);
		return new Explorer<>(ledger.getName(), new LedgerVolume(ledger), views::view);
	}

}
