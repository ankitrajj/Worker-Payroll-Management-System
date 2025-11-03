package in.ankit.services;

import java.util.List;

import in.ankit.models.Worker;

public interface WorkerService {

	public List<Worker> getAllWorkers();

    public Worker getWorkerById(Long workerId);

    public Worker addWorker(Worker worker);

    public Worker updateWorker(Long workerId, Worker worker);

    public void deleteWorker(Long workerId);
}
