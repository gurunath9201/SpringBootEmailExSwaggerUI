package com.fullstack.model;

public class EmailModel {
	private String toEmail;
	private String ccMail;
	private String emailSubject;
	private String emailBody;
	private String emailAttachment;
	
	public EmailModel() {
		// TODO Auto-generated constructor stub
	}

	public EmailModel(String toEmail, String ccMail, String emailSubject, String emailBody, String emailAttachment) {
		super();
		this.toEmail = toEmail;
		this.ccMail = ccMail;
		this.emailSubject = emailSubject;
		this.emailBody = emailBody;
		this.emailAttachment = emailAttachment;
	}

	public String getToEmail() {
		return toEmail;
	}

	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}

	public String getCcMail() {
		return ccMail;
	}

	public void setCcMail(String ccMail) {
		this.ccMail = ccMail;
	}

	public String getEmailSubject() {
		return emailSubject;
	}

	public void setEmailSubject(String emailSubject) {
		this.emailSubject = emailSubject;
	}

	public String getEmailBody() {
		return emailBody;
	}

	public void setEmailBody(String emailBody) {
		this.emailBody = emailBody;
	}

	public String getEmailAttachment() {
		return emailAttachment;
	}

	public void setEmailAttachment(String emailAttachment) {
		this.emailAttachment = emailAttachment;
	}
	
	
}
