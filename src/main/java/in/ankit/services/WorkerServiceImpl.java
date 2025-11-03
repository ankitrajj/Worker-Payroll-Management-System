package in.ankit.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ankit.exceptions.ResourceNotFoundException;
import in.ankit.models.Worker;
import in.ankit.repositories.WorkerRepo;

@Service
public class WorkerServiceImpl implements WorkerService {

	@Autowired
	private WorkerRepo workerRepo;

	@Override
	public List<Worker> getAllWorkers() {
		return workerRepo.findAll();
	}

	@Override
	public Worker getWorkerById(Long workerId) {
		return workerRepo.findById(workerId).orElseThrow(() -> new ResourceNotFoundException("Employee id number " + workerId + " not found"));
    }


	@Override
	public Worker addWorker(Worker worker) {
		return workerRepo.save(worker);
	}

	@Override
	public Worker updateWorker(Long workerId, Worker workerDetails) {
		    Worker worker = workerRepo.findById(workerId).orElseThrow(() -> new ResourceNotFoundException("Employee id number " + workerId + " not found"));

		    worker.setFirstName(workerDetails.getFirstName() != null ? workerDetails.getFirstName() : worker.getFirstName());
		    worker.setLastName(workerDetails.getLastName() != null ? workerDetails.getLastName() : worker.getLastName());
		    worker.setSalary(workerDetails.getSalary());

	        return workerRepo.save(worker);
	}

	@Override
	public void deleteWorker(Long workerId) {
		if(!workerRepo.existsById(workerId)){
            throw new ResourceNotFoundException("Employee id number " + workerId + " not found");
        }
        workerRepo.deleteById(workerId);
	}

}
