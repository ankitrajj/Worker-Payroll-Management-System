package in.ankit.services;

import java.util.List;

import in.ankit.models.Payroll;

public interface PayrollService {
	
	    List<Payroll> getAllPayrolls();

	    Payroll getPayrollByWorkerIdAndPayPeriod(Long workerId, String payPeriod);

	    List<Payroll> getPayrollByWorkerId(Long workerId);

	    Payroll addPayroll(Long workerId, Payroll payroll);

	    Payroll updatePayroll(Long payrollId, Payroll payrollDetails);

}
