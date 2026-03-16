package org.vaibhao.journalapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.vaibhao.journalapp.Entity.JournalEntry;
import org.vaibhao.journalapp.service.JournalEntryService;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

	private final JournalEntryService journalEntryService;

	public JournalEntryControllerV2(JournalEntryService journalEntryService) {
		this.journalEntryService = journalEntryService;
	}

	@GetMapping
	public List<JournalEntry> getAll() {
		return journalEntryService.getAll();
	}

	@PostMapping
	public boolean createEntry(@RequestBody JournalEntry myEntry) {
		journalEntryService.saveEntry(myEntry);
		return true;
	}

	@GetMapping("/id/{myid}")
	public JournalEntry getJournalEntryById(@PathVariable Long myid) {
		return journalEntryService.getById(myid);
	}

	@DeleteMapping("/id/{myid}")
	public void deleteJournalEntryById(@PathVariable Long myid) {
		journalEntryService.deleteById(myid);
	}

	@PutMapping("/id/{myid}")
	public JournalEntry updateJournalEntryById(@PathVariable Long myid, @RequestBody JournalEntry myEntry) {
		return journalEntryService.update(myid, myEntry);
	}
}