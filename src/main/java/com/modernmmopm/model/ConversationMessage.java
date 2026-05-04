package com.modernmmopm.model;

import java.time.Instant;
import net.runelite.api.MessageNode;

public class ConversationMessage
{
	private final boolean incoming;
	private final String originalText;
	private String text;
	private final Instant timestamp;
	private final MessageNode messageNode;
	private boolean liveSyncEnabled;

	public ConversationMessage(boolean incoming, String originalText, String text, Instant timestamp, MessageNode messageNode)
	{
		this.incoming = incoming;
		this.originalText = originalText;
		this.text = text;
		this.timestamp = timestamp;
		this.messageNode = messageNode;
		this.liveSyncEnabled = messageNode != null;
	}

	public boolean isIncoming()
	{
		return incoming;
	}

	public String getOriginalText()
	{
		return originalText;
	}

	public String getText()
	{
		return text;
	}

	public void setText(String text)
	{
		this.text = text;
	}

	public Instant getTimestamp()
	{
		return timestamp;
	}

	public MessageNode getMessageNode()
	{
		return messageNode;
	}

	public boolean isLiveSyncEnabled()
	{
		return liveSyncEnabled;
	}

	public void setLiveSyncEnabled(boolean liveSyncEnabled)
	{
		this.liveSyncEnabled = liveSyncEnabled;
	}
}
