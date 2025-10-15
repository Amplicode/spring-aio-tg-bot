package io.amplicode.springbot.bot.service;

import io.amplicode.springbot.bot.model.UserSession;
import io.amplicode.springbot.bot.model.repo.UserSessionRepository;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;

@Service
public class UserSessionService {
	private final UserSessionRepository userSessionRepository;

	public UserSessionService(UserSessionRepository userSessionRepository) {
		this.userSessionRepository = userSessionRepository;
	}

	private UserSession getOrCreateUserSession(Long chatId) {
		Optional<UserSession> userSession = userSessionRepository.findByChatId(chatId);
		return userSession.orElseGet(() -> {
			UserSession newSession = new UserSession();
			newSession.setChatId(chatId);
			newSession.setLocale("ru");
			return userSessionRepository.save(newSession);
		});
	}
	
	public Locale getLocale(Long chatId) {
		return Locale.forLanguageTag(getOrCreateUserSession(chatId).getLocale());
	}
	
	public void setLocale(Long chatId, String locale) {
		UserSession userSession = getOrCreateUserSession(chatId);
		userSession.setLocale(locale);
		userSessionRepository.save(userSession);
	}
}
