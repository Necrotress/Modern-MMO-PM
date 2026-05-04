package com.modernmmopm.model;

import net.runelite.api.IconID;

public enum AccountBadge
{
	IRONMAN(IconID.IRONMAN.getIndex(), "Ironman_chat_badge.png"),
	ULTIMATE_IRONMAN(IconID.ULTIMATE_IRONMAN.getIndex(), "Ultimate_ironman_chat_badge.png"),
	HARDCORE_IRONMAN(IconID.HARDCORE_IRONMAN.getIndex(), "Hardcore_Ironman.png"),
	GROUP_IRONMAN(IconID.GROUP_IRONMAN.getIndex(), "Group_ironman_chat_badge.png"),
	HARDCORE_GROUP_IRONMAN(IconID.HARDCORE_GROUP_IRONMAN.getIndex(), "Hardcore_group_ironman_chat_badge.png"),
	UNRANKED_GROUP_IRONMAN(IconID.UNRANKED_GROUP_IRONMAN.getIndex(), "Unranked_group_ironman_chat_badge.png");

	private final int iconId;
	private final String iconFileName;

	AccountBadge(int iconId, String iconFileName)
	{
		this.iconId = iconId;
		this.iconFileName = iconFileName;
	}

	public String getIconFileName()
	{
		return iconFileName;
	}

	public static AccountBadge fromIconId(int iconId)
	{
		for (AccountBadge badge : values())
		{
			if (badge.iconId == iconId)
			{
				return badge;
			}
		}
		return null;
	}
}
