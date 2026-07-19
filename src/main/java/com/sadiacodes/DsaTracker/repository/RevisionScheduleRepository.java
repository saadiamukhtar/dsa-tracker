package com.sadiacodes.DsaTracker.repository;



import com.sadiacodes.DsaTracker.entity.RevisionSchedule;
import com.sadiacodes.DsaTracker.entity.RevisionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface RevisionScheduleRepository extends JpaRepository<RevisionSchedule, Long> {

    List<RevisionSchedule> findByScheduledDateLessThanEqualAndStatus(
            LocalDate date, RevisionStatus status);
}