package com.modernmmopm.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.runelite.api.MessageNode;

public class Conversation
{
	private static final int MAX_HISTORY = 250;

	private final String cleanedName;
	private String displayName;

	private int unreadCount;
	private int scrollOffset;
	private long flashUntilMillis;
	private AccountBadge accountBadge;

	private final List<ConversationMessage> messages = new ArrayList<>();

	public Conversation(String cleanedName, String displayName)
	{
		this.cleanedName = cleanedName;
		this.displayName = displayName;
	}

	public String getCleanedName()
	{
		return cleanedName;
	}

	public String getDisplayName()
	{
		return displayName;
	}

	public void setDisplayName(String displayName)
	{
		this.displayName = displayName;
	}

	public int getUnreadCount()
	{
		return unreadCount;
	}

	public void setUnreadCount(int unreadCount)
	{
		this.unreadCount = unreadCount;
	}

	public int getScrollOffset()
	{
		return scrollOffset;
	}

	public void setScrollOffset(int scrollOffset)
	{
		this.scrollOffset = scrollOffset;
	}

	public long getFlashUntilMillis()
	{
		return flashUntilMillis;
	}

	public void setFlashUntilMillis(long flashUntilMillis)
	{
		this.flashUntilMillis = flashUntilMillis;
	}

	public AccountBadge getAccountBadge()
	{
		return accountBadge;
	}

	public void setAccountBadge(AccountBadge accountBadge)
	{
		this.accountBadge = accountBadge;
	}

	public void addMessage(boolean incoming, String text, MessageNode messageNode)
	{
		messages.add(new ConversationMessage(incoming, text, text, Instant.now(), messageNode));
		if (messages.size() > MAX_HISTORY)
		{
			messages.remove(0);
		}
	}

	public List<ConversationMessage> getMessagesView()
	{
		return Collections.unmodifiableList(messages);
	}
}
