package in.ankit.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import in.ankit.models.Payroll;

public interface PayrollRepo extends JpaRepository<Payroll, Long> {


    List<Payroll> findByWorkerId(Long workerId);

    Payroll findByWorkerIdAndPayPeriod(Long workerId, String payPeriod);

    @Query("select case when count(p) > 0 then true else false end from Payroll p where p.payPeriod = :payPeriod")
    Boolean existsByPayPeriod(@Param("payPeriod") String payPeriod);

    //Boolean existsByPayPeriod(String payPeriod);

}
