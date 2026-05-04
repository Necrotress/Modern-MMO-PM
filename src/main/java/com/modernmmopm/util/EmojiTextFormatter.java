package com.modernmmopm.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class EmojiTextFormatter
{
	private static final Map<String, String> EMOJI_REPLACEMENTS = new LinkedHashMap<>();
	private static final List<String> SHORTCODES = new ArrayList<>();

	static
	{
		EMOJI_REPLACEMENTS.put(">:D<", unicode(0x1F917));
		EMOJI_REPLACEMENTS.put(">_<", unicode(0x1F623));
		EMOJI_REPLACEMENTS.put("(^_^)/", unicode(0x1F44B));
		EMOJI_REPLACEMENTS.put("V(;,;)V", unicode(0x1F980));
		EMOJI_REPLACEMENTS.put("X_X", unicode(0x1F631));
		EMOJI_REPLACEMENTS.put("O.O", unicode(0x1F440));
		EMOJI_REPLACEMENTS.put("~@~", unicode(0x1F4A9));
		EMOJI_REPLACEMENTS.put("(@.@)", unicode(0x1F47D));
		EMOJI_REPLACEMENTS.put("(*.*)", unicode(0x1F60D));
		EMOJI_REPLACEMENTS.put("8=D", unicode(0x1F346));
		EMOJI_REPLACEMENTS.put("\\:D/", unicode(0x1F483));
		EMOJI_REPLACEMENTS.put("--(o)", unicode(0x1F373));
		EMOJI_REPLACEMENTS.put("==>", unicode(0x1F330));
		EMOJI_REPLACEMENTS.put("</3", unicode(0x1F494));
		EMOJI_REPLACEMENTS.put("<3", unicode(0x2764));
		EMOJI_REPLACEMENTS.put(":'(", unicode(0x1F622));
		EMOJI_REPLACEMENTS.put(":_(", unicode(0x1F62D));
		EMOJI_REPLACEMENTS.put(":-?", unicode(0x1F914));
		EMOJI_REPLACEMENTS.put(":-|", unicode(0x1F612));
		EMOJI_REPLACEMENTS.put(":-#", unicode(0x1F910));
		EMOJI_REPLACEMENTS.put(":-O", unicode(0x1F62F));
		EMOJI_REPLACEMENTS.put(":-@", unicode(0x1F631));
		EMOJI_REPLACEMENTS.put("X-P", unicode(0x1F61D));
		EMOJI_REPLACEMENTS.put("=P~", unicode(0x1F60B));
		EMOJI_REPLACEMENTS.put("8-)", unicode(0x1F60E));
		EMOJI_REPLACEMENTS.put("O:)", unicode(0x1F607));
		EMOJI_REPLACEMENTS.put(">:)", unicode(0x1F608));
		EMOJI_REPLACEMENTS.put(">:(", unicode(0x1F621));
		EMOJI_REPLACEMENTS.put("M-)", unicode(0x1F926));
		EMOJI_REPLACEMENTS.put("V_V", unicode(0x1F614));
		EMOJI_REPLACEMENTS.put(":O)", unicode(0x1F921));
		EMOJI_REPLACEMENTS.put("3:O", unicode(0x1F42E));
		EMOJI_REPLACEMENTS.put("(Ok)", unicode(0x1F44C));
		EMOJI_REPLACEMENTS.put("(Y)", unicode(0x1F44D));
		EMOJI_REPLACEMENTS.put("(N)", unicode(0x1F44E));
		EMOJI_REPLACEMENTS.put("(=)", unicode(0x1F91D));
		EMOJI_REPLACEMENTS.put("@@@", unicode(0x1F389));
		EMOJI_REPLACEMENTS.put(";;", unicode(0x1F4A6));
		EMOJI_REPLACEMENTS.put("3:)", unicode(0x1F920));
		EMOJI_REPLACEMENTS.put("^_^", unicode(0x1F60A));
		EMOJI_REPLACEMENTS.put(":D", unicode(0x1F601));
		EMOJI_REPLACEMENTS.put(":d", unicode(0x1F601));
		EMOJI_REPLACEMENTS.put("=D", unicode(0x1F600));
		EMOJI_REPLACEMENTS.put(";)", unicode(0x1F609));
		EMOJI_REPLACEMENTS.put(":P", unicode(0x1F61B));
		EMOJI_REPLACEMENTS.put(":p", unicode(0x1F61B));
		EMOJI_REPLACEMENTS.put(":/", unicode(0x1F615));
		EMOJI_REPLACEMENTS.put("=|", unicode(0x1F610));
		EMOJI_REPLACEMENTS.put(":|", unicode(0x1F611));
		EMOJI_REPLACEMENTS.put(":(", unicode(0x1F641));
		EMOJI_REPLACEMENTS.put("=(", unicode(0x2639));
		EMOJI_REPLACEMENTS.put(":$", unicode(0x1F633));
		EMOJI_REPLACEMENTS.put(":)", unicode(0x1F642));
		EMOJI_REPLACEMENTS.put(":>", unicode(0x1F624));
		EMOJI_REPLACEMENTS.put(":O", unicode(0x1F62E));
		EMOJI_REPLACEMENTS.put(":o", unicode(0x1F62E));
		EMOJI_REPLACEMENTS.put(":3", unicode(0x1F63A));
		EMOJI_REPLACEMENTS.put("=:3", unicode(0x1F430));
		EMOJI_REPLACEMENTS.put("=3", unicode(0x1F436));
		SHORTCODES.addAll(EMOJI_REPLACEMENTS.keySet());
		SHORTCODES.sort(Comparator.comparingInt(String::length).reversed());
	}

	private EmojiTextFormatter()
	{
	}

	public static String replaceShortcodes(String text)
	{
		if (text == null || text.isEmpty())
		{
			return text == null ? "" : text;
		}

		StringBuilder out = new StringBuilder(text.length());
		StringBuilder plain = new StringBuilder(text.length());
		for (int index = 0; index < text.length(); index++)
		{
			final int tagEnd = markupEnd(text, index);
			if (tagEnd >= 0)
			{
				out.append(replacePlainSegment(plain.toString()));
				plain.setLength(0);
				out.append(text, index, tagEnd + 1);
				index = tagEnd;
				continue;
			}

			plain.append(text.charAt(index));
		}

		out.append(replacePlainSegment(plain.toString()));
		return out.toString();
	}

	private static String replacePlainSegment(String segment)
	{
		final String decoded = segment
			.replace("<lt>", "<")
			.replace("<LT>", "<")
			.replace("<gt>", ">")
			.replace("<GT>", ">");
		if (decoded.isEmpty())
		{
			return decoded;
		}

		final StringBuilder out = new StringBuilder(decoded.length());
		for (int index = 0; index < decoded.length(); )
		{
			String matchedShortcode = null;
			for (String shortcode : SHORTCODES)
			{
				if (decoded.regionMatches(index, shortcode, 0, shortcode.length())
					&& hasBoundaryBefore(decoded, index)
					&& hasBoundaryAfter(decoded, index + shortcode.length()))
				{
					matchedShortcode = shortcode;
					break;
				}
			}

			if (matchedShortcode != null)
			{
				out.append(EMOJI_REPLACEMENTS.get(matchedShortcode));
				index += matchedShortcode.length();
				continue;
			}

			out.append(decoded.charAt(index));
			index++;
		}
		return out.toString();
	}

	private static String unicode(int codePoint)
	{
		return new String(Character.toChars(codePoint));
	}

	private static boolean hasBoundaryBefore(String text, int index)
	{
		return index <= 0 || isBoundaryChar(text.charAt(index - 1));
	}

	private static boolean hasBoundaryAfter(String text, int index)
	{
		return index >= text.length() || isBoundaryChar(text.charAt(index));
	}

	private static boolean isBoundaryChar(char ch)
	{
		return Character.isWhitespace(ch)
			|| ch == '"'
			|| ch == '\''
			|| ch == ','
			|| ch == '.'
			|| ch == '!'
			|| ch == '?'
			|| ch == ';';
	}

	private static int markupEnd(String text, int index)
	{
		if (text.charAt(index) != '<')
		{
			return -1;
		}

		if (text.regionMatches(true, index, "<col=", 0, 5))
		{
			return text.indexOf('>', index);
		}

		if (text.regionMatches(true, index, "</col>", 0, 6))
		{
			return index + 5;
		}

		if (text.regionMatches(true, index, "<br>", 0, 4))
		{
			return index + 3;
		}

		if (text.regionMatches(true, index, "<br/>", 0, 5))
		{
			return index + 4;
		}

		if (text.regionMatches(true, index, "<br />", 0, 6))
		{
			return index + 5;
		}

		return -1;
	}
}
