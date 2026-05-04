package com.modernmmopm;

import java.awt.Color;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Keybind;
import net.runelite.client.config.Range;

@ConfigGroup(ModernMmoPmConfig.GROUP)
public interface ModernMmoPmConfig extends Config
{
	String GROUP = "modernmmopm";

	enum TabLocation
	{
		LEFT("Left"),
		RIGHT("Right"),
		TOP("Top"),
		BOTTOM("Bottom");

		private final String displayName;

		TabLocation(String displayName)
		{
			this.displayName = displayName;
		}

		@Override
		public String toString()
		{
			return displayName;
		}
	}

	enum MinimizeButtonLocation
	{
		TOP_LEFT("Top Left"),
		TOP_RIGHT("Top Right"),
		BOTTOM_LEFT("Bottom Left"),
		BOTTOM_RIGHT("Bottom Right");

		private final String displayName;

		MinimizeButtonLocation(String displayName)
		{
			this.displayName = displayName;
		}

		@Override
		public String toString()
		{
			return displayName;
		}
	}

	@ConfigSection(
		name = "General",
		description = "Core behavior and visibility settings",
		position = 0
	)
	String generalSection = "generalSection";

	@ConfigSection(
		name = "Appearance",
		description = "Visual appearance and tab layout",
		position = 1
	)
	String appearanceSection = "appearanceSection";

	@ConfigSection(
		name = "Notifications",
		description = "Unread notification behavior",
		position = 2
	)
	String notificationsSection = "notificationsSection";

	@ConfigSection(
		name = "Colors",
		description = "Chatbox and message bubble color settings",
		position = 3
	)
	String colorsSection = "colorsSection";

	@ConfigItem(
		keyName = "overlayToggleHotkey",
		name = "Toggle PM panel hotkey",
		description = "Hotkey to expand or collapse the Modern MMO PM panel",
		position = 0,
		section = generalSection
	)
	default Keybind overlayToggleHotkey()
	{
		return Keybind.NOT_SET;
	}

	@ConfigItem(
		keyName = "expandPanelOnOutgoingPm",
		name = "Expand panel when sending a PM",
		description = "When enabled, sending a private message expands the PM panel. When disabled, the panel stays collapsed if you had it minimized",
		position = 1,
		section = generalSection
	)
	default boolean expandPanelOnOutgoingPm()
	{
		return true;
	}

	@ConfigItem(
		keyName = "mouseWheelChatScroll",
		name = "Mouse wheel panel scroll",
		description = "Allow the mouse wheel to scroll the active PM chatbox and friends list panel when hovering over them",
		position = 2,
		section = generalSection
	)
	default boolean mouseWheelChatScroll()
	{
		return false;
	}

	@Range(min = 9, max = 18)
	@ConfigItem(
		keyName = "fontSize",
		name = "Font size",
		description = "Font size used for tabs and messages",
		position = 0,
		section = appearanceSection
	)
	default int fontSize()
	{
		return 11;
	}

	@ConfigItem(
		keyName = "fontFamily",
		name = "Font family",
		description = "AWT font family name used for overlay text",
		position = 1,
		section = appearanceSection
	)
	default String fontFamily()
	{
		return "SansSerif";
	}

	@ConfigItem(
		keyName = "messageTextColor",
		name = "Message text color",
		description = "Color used for the private message body text",
		position = 6,
		section = colorsSection
	)
	default Color messageTextColor()
	{
		return new Color(235, 238, 247);
	}

	@ConfigItem(
		keyName = "textOutline",
		name = "Text outline",
		description = "Draw a black outline around overlay text",
		position = 3,
		section = appearanceSection
	)
	default boolean textOutline()
	{
		return true;
	}

	@ConfigItem(
		keyName = "enableEmojis",
		name = "Enable emojis",
		description = "Replace supported text emoticons with emoji in the PM overlay",
		position = 4,
		section = appearanceSection
	)
	default boolean enableEmojis()
	{
		return true;
	}

	@ConfigItem(
		keyName = "streamerMode",
		name = "Streamer mode",
		description = "Hide world/region details in the friends list and tabs (worlds shown as ???, no flags, no same-world highlighting)",
		position = 7,
		section = appearanceSection
	)
	default boolean streamerMode()
	{
		return false;
	}

	@ConfigItem(
		keyName = "senderBubbleColor",
		name = "Sender bubble color",
		description = "Bubble color for messages you send",
		position = 0,
		section = colorsSection
	)
	default Color senderBubbleColor()
	{
		return new Color(20, 23, 31);
	}

	@Range(min = 0, max = 255)
	@ConfigItem(
		keyName = "senderBubbleOpacity",
		name = "Sender bubble opacity",
		description = "Opacity for messages you send",
		position = 1,
		section = colorsSection
	)
	default int senderBubbleOpacity()
	{
		return 150;
	}

	@ConfigItem(
		keyName = "receiverBubbleColor",
		name = "Receiver bubble color",
		description = "Bubble color for messages you receive",
		position = 2,
		section = colorsSection
	)
	default Color receiverBubbleColor()
	{
		return new Color(0x65, 0x79, 0xA0);
	}

	@Range(min = 0, max = 255)
	@ConfigItem(
		keyName = "receiverBubbleOpacity",
		name = "Receiver bubble opacity",
		description = "Opacity for messages you receive",
		position = 3,
		section = colorsSection
	)
	default int receiverBubbleOpacity()
	{
		return 100;
	}

	@ConfigItem(
		keyName = "tabLocation",
		name = "Tab location",
		description = "Where conversation names are shown around the chatbox",
		position = 5,
		section = appearanceSection
	)
	default TabLocation tabLocation()
	{
		return TabLocation.LEFT;
	}

	@ConfigItem(
		keyName = "minimizeButtonLocation",
		name = "Minimize button location",
		description = "Where the minimize button is shown on the chatbox",
		position = 6,
		section = appearanceSection
	)
	default MinimizeButtonLocation minimizeButtonLocation()
	{
		return MinimizeButtonLocation.BOTTOM_LEFT;
	}

	@ConfigItem(
		keyName = "chatboxColor",
		name = "Chatbox color",
		description = "Base color used for the chatbox background",
		position = 4,
		section = colorsSection
	)
	default Color chatboxColor()
	{
		return new Color(16, 18, 24);
	}

	@Range(min = 0, max = 255)
	@ConfigItem(
		keyName = "chatboxOpacity",
		name = "Chatbox opacity",
		description = "Opacity applied to the chatbox background",
		position = 5,
		section = colorsSection
	)
	default int chatboxOpacity()
	{
		return 40;
	}

	@ConfigItem(
		keyName = "showUnreadBadge",
		name = "Show unread badge",
		description = "Show unread counts on inactive conversation tabs",
		position = 0,
		section = notificationsSection
	)
	default boolean showUnreadBadge()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showTimestamps",
		name = "Show timestamps",
		description = "Show timestamps on messages in the PM overlay",
		position = 1,
		section = notificationsSection
	)
	default boolean showTimestamps()
	{
		return true;
	}
}
