package br.com.fiap.powers.task;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuperpoderService {

    private final SuperpoderRepository superpoderRepository;

    public SuperpoderService(SuperpoderRepository superpoderRepository) {
        this.superpoderRepository = superpoderRepository;
    }

    public List<Superpoder> getAllPoderes(){
        return superpoderRepository.findAll();
    }
}
