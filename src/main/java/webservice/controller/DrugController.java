package webservice.controller;

import webservice.model.Drug;
import webservice.repository.DrugRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drugs")
public class DrugController {

  private final DrugRepository drugRepository;

  public DrugController(DrugRepository drugRepository) {
    this.drugRepository = drugRepository;
  }

  @GetMapping
  public List<Drug> getAllDrugs() {
    return drugRepository.findAll();
  }

  @GetMapping("/{id}")
  public Drug getDrugById(@PathVariable int id) {
    return drugRepository.findById(id);
  }
}
