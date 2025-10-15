package io.amplicode.springbot.bot.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("user_session")
public class UserSession {

	@Id
	@Column("id")
	private Long id;

	@Column("chat_id")
	private Long chatId;

	@Column("locale")
	private String locale;

	@Column("firts_name")
	private String firtsName;

	@Column("user_state")
	private UserState userState;

	@Column("selected_exper_id")
	private String selectedExperId;

	@Column("is_promo_activated")
	private Boolean isPromoActivated;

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

	public String getSelectedExperId() {
		return selectedExperId;
	}

	public void setSelectedExperId(String selectedExperId) {
		this.selectedExperId = selectedExperId;
	}

	public String getFirtsName() {
		return firtsName;
	}

	public void setFirtsName(String firtsName) {
		this.firtsName = firtsName;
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