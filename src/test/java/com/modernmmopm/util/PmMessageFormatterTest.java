package com.modernmmopm.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.util.List;
import org.junit.Test;

public class PmMessageFormatterTest
{
	@Test
	public void parsesImageTagAsChatIconRun()
	{
		final List<PmMessageFormatter.StyledRun> runs = PmMessageFormatter.parseRuns("<img=415>x3", Color.WHITE);

		assertEquals(2, runs.size());
		assertTrue(runs.get(0).isChatIcon());
		assertEquals(415, runs.get(0).getChatIconId());
		assertEquals("<img=415>", runs.get(0).getText());
		assertEquals("x3", runs.get(1).getText());
	}

	@Test
	public void preservesColorAroundImageTag()
	{
		final Color red = new Color(0xFF0000);
		final List<PmMessageFormatter.StyledRun> runs = PmMessageFormatter.parseRuns(
			"a <col=ff0000><img=415>x3</col>", Color.WHITE);

		assertEquals(3, runs.size());
		assertEquals(Color.WHITE, runs.get(0).getColor());
		assertEquals(red, runs.get(1).getColor());
		assertEquals(red, runs.get(2).getColor());
		assertTrue(runs.get(1).isChatIcon());
		assertFalse(runs.get(2).isChatIcon());
	}

	@Test
	public void parsesRuneLiteNamedColorTags()
	{
		final Color normal = new Color(0xDDEEFF);
		final List<PmMessageFormatter.StyledRun> runs = PmMessageFormatter.parseRuns(
			"<colHIGHLIGHT>Layout: <colNORMAL>Thieving, Guardians", normal);

		assertEquals(2, runs.size());
		assertEquals("Layout: ", runs.get(0).getText());
		assertEquals(new Color(0xFFFF00), runs.get(0).getColor());
		assertEquals("Thieving, Guardians", runs.get(1).getText());
		assertEquals(normal, runs.get(1).getColor());
	}

	@Test
	public void escapedImageTagStaysLiteralText()
	{
		final List<PmMessageFormatter.StyledRun> runs = PmMessageFormatter.parseRuns("<lt>img=415<gt>", Color.WHITE);

		assertEquals(1, runs.size());
		assertFalse(runs.get(0).isChatIcon());
		assertEquals("<img=415>", runs.get(0).getText());
	}

	@Test
	public void unknownTagStaysLiteralText()
	{
		final List<PmMessageFormatter.StyledRun> runs = PmMessageFormatter.parseRuns("<foo=1>", Color.WHITE);

		assertEquals(1, runs.size());
		assertFalse(runs.get(0).isChatIcon());
		assertEquals("<foo=1>", runs.get(0).getText());
	}
}
