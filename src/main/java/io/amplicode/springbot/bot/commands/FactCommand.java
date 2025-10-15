package io.amplicode.springbot.bot.commands;

import io.amplicode.springbot.bot.events.MessageEvent;
import io.amplicode.springbot.bot.service.LocalizationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Service
public class FactCommand implements Command {
	private final LocalizationService localizationService;
	private final ApplicationEventPublisher eventPublisher;

	public FactCommand(LocalizationService localization,
					   ApplicationEventPublisher eventPublisher
	) {
		this.localizationService = localization;
		this.eventPublisher = eventPublisher;
	}

	@Override
	public boolean canHandle(Update update) {
		if (!update.hasMessage() || !update.getMessage().hasText()) {
			return false;
		}
		String messageText = update.getMessage().getText();
		Long chatId = update.getMessage().getChatId();
		return messageText.equals(localizationService.getLocalizedMessage(chatId, "menu.fact"));
	}

	@Override
	public void handle(Update update) {
		Long chatId = update.getMessage().getChatId();
		String fact = "Факт от LLM"; //TODO: заменить на факт от LLM
		SendMessage message = SendMessage.builder()
				.chatId(chatId.toString())
				.text(fact)
				.build();
		eventPublisher.publishEvent(new MessageEvent(this, message));
	}

	@Override
	public String getCommand() {
		return CommandName.FACT.getName();
	}
}
