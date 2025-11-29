package io.amplicode.springbot.bot.commands;

import io.amplicode.springbot.bot.events.MessageEvent;
import io.amplicode.springbot.bot.service.KeyboardService;
import io.amplicode.springbot.bot.service.LocalizationService;
import io.amplicode.springbot.bot.service.UserSessionService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class StartCommand implements Command {
	private final ApplicationEventPublisher eventPublisher;
	private final LocalizationService localizationService;
	private final KeyboardService keyboardService;
	private final UserSessionService userSessionService;

	public StartCommand(ApplicationEventPublisher eventPublisher,
						LocalizationService localizationService,
						KeyboardService keyboardService,
						UserSessionService userSessionService
	) {
		this.eventPublisher = eventPublisher;
		this.localizationService = localizationService;
		this.keyboardService = keyboardService;
		this.userSessionService = userSessionService;
	}

	@Override
	public boolean canHandle(Update update) {
		if (!update.hasMessage() || !update.getMessage().hasText()) {
			return false;
		}
		Long chatId = update.getMessage().getChatId();
		String localizedMessage = localizationService.getLocalizedMessage(
				chatId,
				"menu.start"
		);
		return update.getMessage().getText().equals(localizedMessage);
	}

	@Override
	public void handle(Update update) {
		// We check if the update has a message and the message has text
		if (update.hasMessage() && update.getMessage().hasText()) {
			long chatId = update.getMessage().getChatId();
			String localizedMessage = localizationService.getLocalizedMessage(
					chatId,
					"menu.welcome"
			);
			
			userSessionService.getOrCreateSession(update);
			SendMessage message = SendMessage // Create a message object
					.builder()
					.chatId(chatId)
					.text(localizedMessage)
					.replyMarkup(keyboardService.mainMenu(chatId))
					.build();
			eventPublisher.publishEvent(new MessageEvent(this, message));
		}
	}

	@Override
	public String getCommand() {
		return CommandName.START.getName();
	}
}
