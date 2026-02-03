package ExercícioFixação;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AlunoEntity {
		
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private String email;
	private int DataNascimento;
		
	public AlunoEntity() {
			
	}
		
	public AlunoEntity(String nome, String email, int DataNascimento) {
		this.nome = nome;
		this.email = email;
		this.DataNascimento = DataNascimento;
			
		}
		
		public Long getId() {
			return id;
		}
		
		public String getNome() {
			return nome;
		}
		
		public String getEmail() {
			return email;
		}
		
		public int getDataNascimento() {
			return DataNascimento;
		}
	}
