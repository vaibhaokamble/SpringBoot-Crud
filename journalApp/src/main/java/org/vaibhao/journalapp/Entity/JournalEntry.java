package org.vaibhao.journalapp.Entity;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;


@Entity
public class JournalEntry {
	
	@Id
	private String id;
	private String title;
	private String content;

	public String getTitle() {
		return title;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

}
