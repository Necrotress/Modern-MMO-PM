package com.modernmmopm.model;

/**
 * One row in the friends roster. {@code world == 0} means offline (OSRS client convention).
 */
public final class FriendListEntry
{
	private final int rowIndex;
	private final String displayName;
	private final int world;
	private final boolean sameWorldAsLocal;
	private final WorldRegion worldRegion;
	private final boolean bestFriend;

	public FriendListEntry(int rowIndex, String displayName, int world, boolean sameWorldAsLocal, WorldRegion worldRegion, boolean bestFriend)
	{
		this.rowIndex = rowIndex;
		this.displayName = displayName;
		this.world = world;
		this.sameWorldAsLocal = sameWorldAsLocal;
		this.worldRegion = worldRegion;
		this.bestFriend = bestFriend;
	}

	public int getRowIndex()
	{
		return rowIndex;
	}

	public String getDisplayName()
	{
		return displayName;
	}

	public int getWorld()
	{
		return world;
	}

	public boolean isSameWorldAsLocal()
	{
		return sameWorldAsLocal;
	}

	public WorldRegion getWorldRegion()
	{
		return worldRegion;
	}

	public boolean isBestFriend()
	{
		return bestFriend;
	}

	public boolean isOffline()
	{
		return world == 0;
	}
}
