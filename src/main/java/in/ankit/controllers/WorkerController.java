package in.ankit.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ankit.models.Worker;
import in.ankit.services.WorkerService;
import jakarta.validation.Valid;

@RestController
public class WorkerController {

    @Autowired
    WorkerService workerService;

    @PostMapping("/worker")
    public ResponseEntity<Worker> newWorker(@RequestBody @Valid Worker newWorker){
        Worker worker = workerService.addWorker(newWorker);
        return new ResponseEntity<>(worker, HttpStatus.CREATED);
    }

    @GetMapping("worker/{id}")
    public ResponseEntity<Worker> getWorkerById(@PathVariable Long id){
        Worker worker = workerService.getWorkerById(id);
        return new ResponseEntity<>(worker, HttpStatus.OK);
    }

    @GetMapping("/worker")
    public ResponseEntity<List<Worker>> getAllWorkers(){
        return new ResponseEntity<>(workerService.getAllWorkers(), HttpStatus.OK);
    }

    @DeleteMapping("worker/{id}")
    public ResponseEntity<HttpStatus> removeWorker(@PathVariable Long id){
        workerService.deleteWorker(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("worker/{id}")
    public ResponseEntity<Worker> updateWorkerById(@PathVariable Long id, @RequestBody Worker workerDetails){
        Worker worker = workerService.updateWorker(id, workerDetails);
        return new ResponseEntity<>(worker, HttpStatus.OK);
    }
}
