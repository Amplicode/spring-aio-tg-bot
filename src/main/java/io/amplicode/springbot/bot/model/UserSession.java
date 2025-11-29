package io.amplicode.springbot.bot.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Table("user_sessions")
public class UserSession {

	@Id
	@Column("id")
	private Long id;

	@Column("chat_id")
	private Long chatId;

	@Column("locale")
	private String locale;

	@Column("first_name")
	private String firstName;

	@Column("last_name")
	private String lastName;

	@Column("username")
	private String username;

	@Column("last_activity")
	private Instant lastActivity;

	@Column("premium")
	private Boolean premium;

	@Column("state")
	private UserState userState;

	@Column("selected_expert_id")
	private String selectedExpertId;

	@Column("promo_activated")
	private Boolean isPromoActivated;

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Instant getLastActivity() {
		return lastActivity;
	}

	public void setLastActivity(Instant lastActivity) {
		this.lastActivity = lastActivity;
	}

	public Boolean getPremium() {
		return premium;
	}

	public void setPremium(Boolean premium) {
		this.premium = premium;
	}

	public Boolean getIsPromoActivated() {
		return isPromoActivated;
	}

	public void setIsPromoActivated(Boolean isPromoActivated) {
		this.isPromoActivated = isPromoActivated;
	}

	public UserState getUserState() {
		return userState;
	}

	public void setUserState(UserState userState) {
		this.userState = userState;
	}

	public String getSelectedExpertId() {
		return selectedExpertId;
	}

	public void setSelectedExpertId(String selectedExpertId) {
		this.selectedExpertId = selectedExpertId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLocale() {
		return locale;
	}

	public void setLocale(String locale) {
		this.locale = locale;
	}

	public Long getChatId() {
		return chatId;
	}

	public void setChatId(Long chatId) {
		this.chatId = chatId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
}