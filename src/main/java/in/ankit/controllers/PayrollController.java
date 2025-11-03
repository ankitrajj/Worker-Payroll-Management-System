package in.ankit.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ankit.models.Payroll;
import in.ankit.services.PayrollService;

@RestController
public class PayrollController {

    @Autowired
    PayrollService payrollService;

    @PostMapping("/payroll/{workerId}")
    public ResponseEntity<Payroll> newPayroll(@RequestBody Payroll newPayroll, @PathVariable Long workerId) {
        Payroll payroll = payrollService.addPayroll(workerId, newPayroll);
        return new ResponseEntity<>(payroll, HttpStatus.CREATED);
    }

    @GetMapping("payroll/{workerId}")
    public ResponseEntity<List<Payroll>> getPayrollByWorkerId(@PathVariable Long workerId) {
        return new ResponseEntity<>(payrollService.getPayrollByWorkerId(workerId), HttpStatus.OK);
    }

    @GetMapping("payroll")
    public ResponseEntity<List<Payroll>> getAllPayrolls() {
        return new ResponseEntity<>(payrollService.getAllPayrolls(), HttpStatus.OK);
    }

    @GetMapping("payroll/{workerId}/{payPeriod}")
    public ResponseEntity<Payroll> getPayrollByWorkerIdAndPayPeriod(@PathVariable Long workerId, @PathVariable String payPeriod) {
        return new ResponseEntity<>(payrollService.getPayrollByWorkerIdAndPayPeriod(workerId, payPeriod), HttpStatus.OK);
    }
}
