package org.nasdanika.sdk.runtime.models.markdown.util;

import java.util.Set;

import com.vladsch.flexmark.parser.InlineParser;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.parser.block.AbstractBlockParser;
import com.vladsch.flexmark.parser.block.BlockContinue;
import com.vladsch.flexmark.parser.block.BlockParserFactory;
import com.vladsch.flexmark.parser.block.BlockStart;
import com.vladsch.flexmark.parser.block.CustomBlockParserFactory;
import com.vladsch.flexmark.parser.block.MatchedBlockParser;
import com.vladsch.flexmark.parser.block.ParserState;
import com.vladsch.flexmark.util.ast.Block;
import com.vladsch.flexmark.util.data.DataHolder;
import com.vladsch.flexmark.util.data.MutableDataHolder;
import com.vladsch.flexmark.util.sequence.BasedSequence;

/**
 * Parses lines that start with three or more colons as blocks of their own, {@link Fence}, also when
 * there is no blank line before or after them. Without it such a line is a part of the paragraph or
 * the list item above it.
 *
 * <p>
 * It does not say which line closes which. {@link MarkdownVisitor} does.
 */
public class FencedDivExtension implements Parser.ParserExtension {

	private static final String MARKER = ":::";

	/**
	 * Lines with a larger indent are code.
	 */
	private static final int CODE_INDENT = 4;

	public static FencedDivExtension create() {
		return new FencedDivExtension();
	}

	@Override
	public void parserOptions(MutableDataHolder options) {
		// No options
	}

	@Override
	public void extend(Parser.Builder parserBuilder) {
		parserBuilder.customBlockParserFactory(new FenceParserFactory());
	}

	/**
	 * A line of a fenced div, an opening or a closing one.
	 */
	public static class Fence extends Block {

		private final int colons;

		Fence(BasedSequence chars) {
			super(chars);
			int count = 0;
			while (count < chars.length() && chars.charAt(count) == ':') {
				++count;
			}
			colons = count;
		}

		public int getColons() {
			return colons;
		}

		/**
		 * @return What is after the colons
		 */
		public BasedSequence getText() {
			return getChars().subSequence(colons).trim();
		}

		/**
		 * @return true if the line has colons only, so that it closes a div if there is one to close
		 */
		public boolean isClosing() {
			return getText().isEmpty();
		}

		@Override
		public BasedSequence[] getSegments() {
			return new BasedSequence[] { getChars().subSequence(0, colons), getText() };
		}

	}

	private static class FenceParser extends AbstractBlockParser {

		private final Fence fence;

		FenceParser(BasedSequence chars) {
			fence = new Fence(chars);
		}

		@Override
		public Block getBlock() {
			return fence;
		}

		@Override
		public BlockContinue tryContinue(ParserState state) {
			return BlockContinue.none();
		}

		@Override
		public void closeBlock(ParserState state) {
			// One line, complete from the start
		}

		@Override
		public void parseInlines(InlineParser inlineParser) {
			inlineParser.parse(fence.getText(), fence);
		}

	}

	private static class FenceParserFactory implements CustomBlockParserFactory, BlockParserFactory {

		@Override
		public BlockParserFactory apply(DataHolder options) {
			return this;
		}

		@Override
		public Set<Class<?>> getAfterDependents() {
			return null;
		}

		@Override
		public Set<Class<?>> getBeforeDependents() {
			return null;
		}

		@Override
		public boolean affectsGlobalScope() {
			return false;
		}

		@Override
		public BlockStart tryStart(ParserState state, MatchedBlockParser matchedBlockParser) {
			BasedSequence chars = state.getLineWithEOL().subSequence(state.getNextNonSpaceIndex());
			return state.getIndent() < CODE_INDENT && chars.startsWith(MARKER)
				? BlockStart.of(new FenceParser(chars)).atIndex(state.getLine().length())
				: BlockStart.none();
		}

	}

}
