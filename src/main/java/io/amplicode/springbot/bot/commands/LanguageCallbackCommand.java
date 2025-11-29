package io.amplicode.springbot.bot.commands;

import io.amplicode.springbot.bot.events.MessageEvent;
import io.amplicode.springbot.bot.service.KeyboardService;
import io.amplicode.springbot.bot.service.LocalizationService;
import io.amplicode.springbot.bot.service.MessageTrackerService;
import io.amplicode.springbot.bot.service.UserSessionService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
public class LanguageCallbackCommand implements Command {
	private final ApplicationEventPublisher eventPublisher;
	private final LocalizationService localizationService;
	private final UserSessionService userSessionService;
	private final KeyboardService keyboardService;
	private final MessageTrackerService messageTrackerService;

	public LanguageCallbackCommand(ApplicationEventPublisher eventPublisher,
								   LocalizationService localizationService,
								   UserSessionService userSessionService,
								   KeyboardService keyboardService,
								   MessageTrackerService messageTrackerService
	) {
		this.eventPublisher = eventPublisher;
		this.localizationService = localizationService;
		this.userSessionService = userSessionService;
		this.keyboardService = keyboardService;
		this.messageTrackerService = messageTrackerService;
	}

	@Override
	public boolean canHandle(Update update) {
		if (!update.hasCallbackQuery()) {
			return false;
		}
		String callbackData = update.getCallbackQuery().getData();
		return callbackData.equals(LanguageCommand.LANG_RU) 
				|| callbackData.equals(LanguageCommand.LANG_EN);
	}

	@Override
	public void handle(Update update) {
		Long chatId = update.getCallbackQuery().getMessage().getChatId();
		String callbackData = update.getCallbackQuery().getData();
		messageTrackerService.deleteLastMessage(chatId);
		if (callbackData.equals(LanguageCommand.LANG_RU)) {
			userSessionService.setLocale(chatId, Locale.of("ru"));
			String switched = localizationService.getLocalizedMessage(
					chatId,
					"language.changed"
			);
			SendMessage message = SendMessage.builder()
					.chatId(chatId.toString())
					.replyMarkup(keyboardService.mainMenu(chatId))
					.text(switched)
					.build();
			eventPublisher.publishEvent(new MessageEvent(this, message));
		}
		else if (callbackData.equals(LanguageCommand.LANG_EN)) {
			userSessionService.setLocale(chatId, Locale.of("en"));
			String switched = localizationService.getLocalizedMessage(
					chatId,
					"language.changed"
			);
			SendMessage message = SendMessage.builder()
					.chatId(chatId.toString())
					.replyMarkup(keyboardService.mainMenu(chatId))
					.text(switched)
					.build();
			eventPublisher.publishEvent(new MessageEvent(this, message));
		}
	}

	@Override
	public String getCommand() {
		return CommandName.LANGUAGE.getName();
	}
}
