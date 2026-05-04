package com.modernmmopm.util;

import net.runelite.client.util.Text;

public final class NameSanitizer
{
	private NameSanitizer()
	{
	}

	public static String cleanedKey(String rawName)
	{
		if (rawName == null)
		{
			return "";
		}

		return Text.standardize(Text.removeTags(rawName)).trim();
	}

	public static String displayName(String rawName)
	{
		if (rawName == null)
		{
			return "";
		}

		return Text.removeTags(rawName).trim();
	}
}
