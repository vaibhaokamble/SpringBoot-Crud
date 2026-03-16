package org.vaibhao.journalapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vaibhao.journalapp.Entity.JournalEntry;

public interface JournalEntryRepository extends JpaRepository<JournalEntry, String> {

}
