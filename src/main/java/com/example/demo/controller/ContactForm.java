package com.example.demo.controller;

import java.time.LocalDate;

public class ContactForm {

	private String genre;
	private String[] langList;
	private String detail;
	private LocalDate dueDate;
	private String name;
	private String email;

	public ContactForm() {
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public String[] getLangList() {
		return langList;
	}

	public void setLangList(String[] langList) {
		this.langList = langList;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
