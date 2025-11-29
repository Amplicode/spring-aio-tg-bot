package io.amplicode.springbot.bot.service;

import io.amplicode.springbot.bot.model.UserSession;
import io.amplicode.springbot.bot.model.UserState;
import io.amplicode.springbot.bot.model.repo.UserSessionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.User;

import java.time.Instant;
import java.util.Locale;
import java.util.Optional;

@Service
public class UserSessionService {
	private static final Logger log = LoggerFactory.getLogger(UserSessionService.class);

	private final UserSessionRepository userSessionRepository;

	public UserSessionService(UserSessionRepository userSessionRepository) {
		this.userSessionRepository = userSessionRepository;
	}

	public UserSession getOrCreateSession(Update update) {
		User user;
		if (update.getMessage() == null) {
			user = update.getCallbackQuery().getFrom();
		} else {
			user = update.getMessage().getFrom();
		}
		Optional<UserSession> existingSession = userSessionRepository.findByChatId(user.getId());
		return existingSession.orElseGet(() -> createUserSession(user));
	}

	private UserSession createUserSession(User user) {
		UserSession newSession = new UserSession();
		newSession.setUserState(UserState.IDLE);
		newSession.setIsPromoActivated(false);
		newSession.setChatId(user.getId());
		newSession.setFirstName(user.getFirstName());
		newSession.setLastName(user.getLastName());
		newSession.setUsername(user.getUserName());
		newSession.setLastActivity(Instant.now());
		newSession.setPremium(user.getIsPremium());
		return userSessionRepository.save(newSession);
	}

	public void setUserState(Update update, UserState state) {
		UserSession session = getOrCreateSession(update);
		session.setUserState(state);
		session.setLastActivity(Instant.now());
		userSessionRepository.save(session);
	}

	public void setSelectedExpertId(Update update, String expertId) {
		UserSession session = getOrCreateSession(update);
		session.setSelectedExpertId(expertId);
		session.setLastActivity(Instant.now());
		session.setPremium(update.getCallbackQuery().getFrom().getIsPremium());
		userSessionRepository.save(session);
	}

	public UserState getUserState(Long chatId) {
		Optional<UserSession> session = userSessionRepository.findByChatId(chatId);
		return session.map(UserSession::getUserState).orElse(UserState.IDLE);
	}

	public String getSelectedExpertId(Long chatId) {
		Optional<UserSession> session = userSessionRepository.findByChatId(chatId);
		return session.map(UserSession::getSelectedExpertId).orElse(null);
	}

	public boolean isPromocodeActivated(Long chatId) {
		Optional<UserSession> session = userSessionRepository.findByChatId(chatId);
		return session.map(UserSession::getIsPromoActivated).orElse(false);
	}

	public void setPromoActivated(Update update, boolean activated) {
		UserSession session = getOrCreateSession(update);
		session.setIsPromoActivated(activated);
		session.setLastActivity(Instant.now());
		session.setPremium(update.getMessage().getFrom().getIsPremium());
		userSessionRepository.save(session);
	}

	public Locale getLocale(Long chatId) {
		return userSessionRepository.findByChatId(chatId)
				.map(UserSession::getLocale)
				.filter(locale -> !locale.isBlank())
				.map(Locale::forLanguageTag)
				.orElse(Locale.of("ru"));
	}

	public void setLocale(Long chatId, Locale locale) {
		userSessionRepository.findByChatId(chatId).ifPresentOrElse(
				session -> {
					session.setLocale(locale.toLanguageTag());
					userSessionRepository.save(session);
					log.debug("Set locale {} for chatId {}", locale, chatId);
				},
				() -> log.warn("No session found for chatId {}", chatId)
		);
	}
}
