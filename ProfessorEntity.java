package ExercícioFixação;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProfessorEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nome;
	private int cargaHorária;
	private String descrição;
	
	public ProfessorEntity() {
		
	}
	
	public void CursoEntity(String nome, int cargaHorária, String descrição) {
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
	
	public int getcargaHorária() {
		return cargaHorária;
	}
	
	public String getDescrição() {
		return descrição;
	}

}

