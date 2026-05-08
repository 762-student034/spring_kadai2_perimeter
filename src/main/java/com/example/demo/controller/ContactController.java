package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactController {

	private final ValidationService validationService;

	public ContactController(ValidationService validationService) {
		this.validationService = validationService;
	}

	@GetMapping("/contact")
	public String showContactForm(Model model) {
		//    	System.out.println("=== GET /contact CALLED ===");
		model.addAttribute("form", new ContactForm());
		return "contactForm";
	}

	@PostMapping("/contact")
	public String postContact(ContactForm form, Model model) {
		//    	System.out.println("=== POST /contact CALLED ===");

		List<String> errors = validationService.validate(form);

		if (!errors.isEmpty()) {
			//        	System.out.println("=== notEMPTY /contact CALLED ===");
			model.addAttribute("errorList", errors);
			model.addAttribute("form", form);
			return "contactForm";
		}

		List<String> materialLinks = new ArrayList<>();

		if (form.getLangList() != null) {
			for (String lang : form.getLangList()) {
				materialLinks.add("/training/" + lang);
			}
		}

		model.addAttribute("materialLinks", materialLinks);

		//        System.out.println("name = " + form.name);
		//        System.out.println("email = " + form.email);
		//        System.out.println("langList = " + Arrays.toString(form.langList));

		model.addAttribute("genre", form.getGenre());
		model.addAttribute("langList", form.getLangList());
		model.addAttribute("detail", form.getDetail());
		model.addAttribute("dueDate", form.getDueDate());
		model.addAttribute("name", form.getName());
		model.addAttribute("email", form.getEmail());

		return "contactResult";
	}

	@GetMapping("/training/{lang}")
	public String information(@PathVariable String lang, Model model) {
		model.addAttribute("lang", lang);
		return "information";
	}
}
