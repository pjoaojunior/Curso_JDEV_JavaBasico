package br.com.jdev.javabasico.app;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import br.com.jdev.javabasico.classes.Aluno;
import br.com.jdev.javabasico.classes.Disciplina;

public class PrimeiraClasseJava {

	public static void main(String[] args) {

		JOptionPane.showInternalMessageDialog(null, "Olá Mundo!!");
		Aluno aluno1 = new Aluno();
		
		
		//List <Disciplina>discip = new ArrayList();
		
		
		
		for(int i = 1; i<=1; i++) {
		 	aluno1.setNome(JOptionPane.showInputDialog(null,"Digite o nome do aluno."));
			//aluno1.setDtNascimento((JOptionPane.showInputDialog(null,"Digite sua data de nascimento.")));
			//aluno1.setRegistroGeral((JOptionPane.showInputDialog(null,"Digite ser RG.")));
			aluno1.setNumeroCpf((JOptionPane.showInputDialog(null,"Digite o numero do seu CPF.")));
			//aluno1.setGenero(JOptionPane.showInputDialog(null,"Digite seu Genero."));
			//aluno1.setNomeMae((JOptionPane.showInputDialog(null,"Digite o nome de sua Mãe.")));
			//aluno1.setNomePai (JOptionPane.showInputDialog(null,"Digite o nome do seu Pai."));
			//aluno1.setSerieMatriculado(JOptionPane.showInputDialog(null,"Digite a série do ALuno."));
			//aluno1.setDtMatricula(JOptionPane.showInputDialog(null, "Digite a data da matricula."));
			
			for (int j = 0; j<=3; j++) {
			Disciplina disciplina1 = new Disciplina();
			disciplina1.setDisciplina(JOptionPane.showInputDialog(null,"Digite a " +(j+1)+"ª Disciplina."));
			disciplina1.setNota(Double.parseDouble(JOptionPane.showInputDialog("Digite a "+(j+1)+"ª nota")));
			aluno1.getDisciplinas().add(j,disciplina1);
			}
		}
		
		/*Removendo Disciplina do Aluno*/
		/*Vamos utilizar uma caixa do JOptionPane para decidir se vai retirar ou não*/
		int escolha = JOptionPane.showConfirmDialog(null, "Deseja remover Disciplina? ");
		
		if (escolha == 0) {
			String disciplinaRemove = JOptionPane.showInputDialog("Qual Disciplina você deseaja removar: 1, 2, 3, 4?");
			aluno1.getDisciplinas().remove(Integer.valueOf(disciplinaRemove).intValue()-1);
			
		}
		
		aluno1.calcMedia();
		aluno1.aprovado();
		aluno1.aprovado2();
		JOptionPane.showMessageDialog(null, aluno1);
	}

}
