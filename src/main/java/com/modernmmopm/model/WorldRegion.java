package com.modernmmopm.model;

import java.util.Set;

/**
 * High-level OSRS world region grouping used for friends-list rendering.
 * The {@link #fromWorld(int, int)} resolver maps a world ID + RuneLite location ID
 * onto one of these regions so the panel can show a flag and short code per friend.
 */
public enum WorldRegion
{
	US_EAST("East"),
	US_WEST("West"),
	US("US"),
	GB("GB"),
	AU("AU"),
	DE("DE"),
	BR("BR");

	// World IDs sourced from the OSRS wiki world list. Worlds not in either set
	// fall back to a generic US flag/code via {@link #US}.
	private static final Set<Integer> US_EAST_WORLDS = Set.of(
		301, 305, 314, 321, 322, 329, 330, 337, 345, 346, 353, 354, 361, 362, 369, 370,
		377, 385, 386, 393, 394, 402, 403, 404, 415, 416, 417, 467, 468, 469, 470, 471,
		472, 473, 474, 475, 476, 477, 478, 479, 480, 481, 482, 483, 484, 485, 486, 487,
		488, 489, 490, 491, 492, 493, 494, 495, 496, 539, 573, 574, 575, 576, 578, 579,
		580, 581, 596, 597, 598, 609, 610, 611, 612, 613, 614, 615, 616, 617, 618);

	private static final Set<Integer> US_WEST_WORLDS = Set.of(
		306, 307, 313, 315, 319, 320, 323, 324, 331, 332, 338, 339, 340, 347, 348, 355,
		356, 357, 374, 378, 409, 410, 411, 418, 419, 420, 421, 422, 423, 428, 429, 430,
		431, 432, 433, 434, 435, 436, 437, 438, 439, 440, 441, 442, 443, 444, 445, 446,
		538, 540, 541, 542, 543, 544, 545, 546, 547, 599, 600, 601, 602, 603, 604, 606,
		607, 608);

	private static final Set<Integer> BRAZIL_WORLDS = Set.of(
		692, 693, 694, 695, 696, 697);

	private final String code;

	WorldRegion(String code)
	{
		this.code = code;
	}

	public String getCode()
	{
		return code;
	}

	/**
	 * Resolve a region from a world ID + RuneLite WorldResult location code.
	 * Location 0 is treated as US and refined to East/West using known world ID lists.
	 *
	 * @param worldId the OSRS world id (e.g. 301)
	 * @param locationId the RuneLite {@code World#getLocation()} code
	 * @return the matched region, or {@code null} if the location is unknown
	 */
	public static WorldRegion fromWorld(int worldId, int locationId)
	{
		if (BRAZIL_WORLDS.contains(worldId))
		{
			return BR;
		}

		switch (locationId)
		{
			case 0:
				if (worldId > 0)
				{
					if (US_EAST_WORLDS.contains(worldId))
					{
						return US_EAST;
					}
					if (US_WEST_WORLDS.contains(worldId))
					{
						return US_WEST;
					}
				}
				return US;
			case 1:
				return GB;
			case 3:
				return AU;
			case 7:
				return DE;
			default:
				return null;
		}
	}
}
