package io.amplicode.springbot.bot.commands;

import io.amplicode.springbot.bot.events.MessageEvent;
import io.amplicode.springbot.bot.model.UserState;
import io.amplicode.springbot.bot.service.UserSessionService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class AskExpertCommand implements Command {
	private final UserSessionService userSessionService;
	private final ApplicationEventPublisher eventPublisher;

	public AskExpertCommand(
			UserSessionService userSessionService,
			ApplicationEventPublisher eventPublisher
	) {
		this.userSessionService = userSessionService;
		this.eventPublisher = eventPublisher;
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
		//TODO: передать вопрос LLM и вернуть результат пользователю
		String question = update.getMessage().getText();
		String selectedExpertId = userSessionService.getSelectedExpertId(chatId);
		// Сбрасываем состояние пользователя
		userSessionService.setUserState(chatId, UserState.IDLE);
		SendMessage message = SendMessage.builder()
				.chatId(chatId.toString())
				.text("Что-то вроде ответа от AI") //TODO: заменить ответ
				.build();
		eventPublisher.publishEvent(new MessageEvent(this, message));
	}

	@Override
	public String getCommand() {
		return CommandName.ASK_EXPERT.getName();
	}
}
