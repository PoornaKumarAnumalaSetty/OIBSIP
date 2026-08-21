package com.digitallibrary.repository;

import com.digitallibrary.entity.*;
import org.springframework.data.jpa.repository.*;
import java.util.*;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUserIdOrderByReservationDateDesc(Long id);

    List<Reservation> findAllByOrderByReservationDateAsc();

    Optional<Reservation> findByUserIdAndBookIdAndStatus(Long u, Long b, Reservation.Status s);

    List<Reservation> findByBookIdAndStatusOrderByReservationDateAsc(Long b, Reservation.Status s);
}
