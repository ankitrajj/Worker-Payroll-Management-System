package in.ankit.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ankit.exceptions.ResourceNotFoundException;
import in.ankit.models.Payroll;
import in.ankit.repositories.PayrollRepo;
import in.ankit.repositories.WorkerRepo;

@Service
public class PayrollServiceImpl implements PayrollService {

	@Autowired
	private PayrollRepo payrollRepo;

	@Autowired
	private WorkerRepo workerRepo;

	@Override
	public List<Payroll> getAllPayrolls() {
		return payrollRepo.findAll();
	}

	@Override
	public Payroll getPayrollByWorkerIdAndPayPeriod(Long workerId, String payPeriod) {	
		return payrollRepo.findByWorkerIdAndPayPeriod(workerId, payPeriod);
	}

	@Override
	public List<Payroll> getPayrollByWorkerId(Long workerId) {
		 if(!workerRepo.existsById(workerId)){
	            throw new ResourceNotFoundException("Employee id number " + workerId + " not found");
	        }
	        return payrollRepo.findByWorkerId(workerId);
	}

	@Override
	public Payroll addPayroll(Long workerId, Payroll payroll) {		
		        Payroll p = workerRepo.findById(workerId).map(worker -> {
	            Double grossPay = worker.getSalary() * 80;
	            Double netPay = grossPay * .8;
	            payroll.setWorker(worker);
	            payroll.setGrossPay(grossPay);
	            payroll.setNetPay(netPay);
	            return payrollRepo.save(payroll);
	        }).orElseThrow(() -> new ResourceNotFoundException("Employee id number " + workerId + " not found"));
	        return p;
	}

	@Override
	public Payroll updatePayroll(Long payrollId, Payroll payrollDetails) {
		    Payroll payroll = payrollRepo.findById(payrollId).orElseThrow(() -> new ResourceNotFoundException("Payroll id " +payrollId+ " not found"));

	        payroll.setGrossPay(!Double.isNaN(payrollDetails.getGrossPay()) ? payrollDetails.getGrossPay() : payroll.getGrossPay());
	        payroll.setNetPay(!Double.isNaN(payrollDetails.getNetPay()) ? payrollDetails.getNetPay() : payroll.getNetPay());

	        return payrollRepo.save(payroll);
	}

}
