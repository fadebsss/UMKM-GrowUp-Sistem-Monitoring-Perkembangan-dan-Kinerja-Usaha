package com.growup.repo;
import com.growup.model.Entry; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface EntryRepo extends JpaRepository<Entry,Long>{List<Entry> findByBusinessIdInOrderByEntryDateDesc(List<Long> ids);}