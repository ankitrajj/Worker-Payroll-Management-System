package in.ankit.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.models.Worker;

public interface WorkerRepo extends JpaRepository<Worker, Long>{
	
}
