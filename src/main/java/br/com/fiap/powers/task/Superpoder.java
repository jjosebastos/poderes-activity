package br.com.fiap.powers.task;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Superpoder {
    @Id
    private Long id;
    private String nome;
    private String descricao;
    private int nivelInutilidade;
}
