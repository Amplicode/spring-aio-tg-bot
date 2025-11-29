package io.amplicode.springbot.bot.commands;

import io.amplicode.springbot.bot.events.MessageEvent;
import io.amplicode.springbot.bot.model.UserState;
import io.amplicode.springbot.bot.service.AiService;
import io.amplicode.springbot.bot.service.UserSessionService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Locale;

@Component
public class AskExpertCommand implements Command {
	private final UserSessionService userSessionService;
	private final ApplicationEventPublisher eventPublisher;
	private final AiService aiService;

	public AskExpertCommand(
			UserSessionService userSessionService,
			ApplicationEventPublisher eventPublisher,
			AiService aiService
	) {
		this.userSessionService = userSessionService;
		this.eventPublisher = eventPublisher;
		this.aiService = aiService;
	}

	@Override
	public boolean canHandle(Update update) {
		if (!update.hasMessage() || !update.getMessage().hasText()) {
			return false;
		}
		Long chatId = update.getMessage().getChatId();
		UserState userState = userSessionService.getUserState(chatId);
		return userState != null &&
				userState.equals(UserState.WAITING_FOR_EXPERT_QUESTION);
	}

	@Override
	public void handle(Update update) {
		Long chatId = update.getMessage().getChatId();
		String question = update.getMessage().getText();
		String selectedExpertId = userSessionService.getSelectedExpertId(chatId);
		Locale locale = userSessionService.getLocale(chatId);
		String answerAsExpert = aiService.answerAsExpert(
				selectedExpertId,
				question,
				locale
		);
		// Сбрасываем состояние пользователя
		userSessionService.setUserState(update, UserState.IDLE);
		SendMessage message = SendMessage.builder()
				.chatId(chatId.toString())
				.text(answerAsExpert)
				.build();
		eventPublisher.publishEvent(new MessageEvent(this, message));
	}

	@Override
	public String getCommand() {
		return CommandName.ASK_EXPERT.getName();
	}
}
