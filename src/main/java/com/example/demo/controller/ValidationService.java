package com.example.demo.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ValidationService {

	private static final String EMAIL_REGEX = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";

	public List<String> validate(ContactForm form) {

		List<String> errors = new ArrayList<>();

		// 名前
		if (form.getName() == null || form.getName().isBlank())
			errors.add("名前を入力してください");

		if (form.getName() != null && form.getName().length() > 20)
			errors.add("名前は20字以内で入力してください");

		// メール
		// メール必須
		if (form.getEmail() == null || form.getEmail().isBlank()) {
			errors.add("メールを入力してください");
		}

		// メール形式
		if (form.getEmail() != null && !form.getEmail().isBlank() && !form.getEmail().matches(EMAIL_REGEX)) {
			errors.add("メールアドレスの形式が正しくありません");
		}

		// 日付
		if (form.getDueDate() != null && !form.getDueDate().isAfter(LocalDate.now()))
			errors.add("実施予定日は翌日以降を選択してください");

		// 言語
		if (form.getLangList() == null || form.getLangList().length == 0)
			errors.add("言語は必須です");

		return errors;
	}
}
