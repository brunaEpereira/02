package ExercícioFixação;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DisciplinaEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nome;
	private int cargaHorária;
	private String descrição;
	
public DisciplinaEntity() {
		
	}
	
	public void ProfessorEntity(String nome, int cargaHorária, String dsescrição) {
		this.nome = nome;
		this.cargaHorária = cargaHorária;
		this.descrição = descrição;
	}
	
	public Long getId() {
		return id;
	}
	
	public String getNome() {
		return nome;
	}
	
	public int getCargaHorária() {
		return cargaHorária;
	}
	
	public String getDescrição() {
		return descrição;
	}
}


