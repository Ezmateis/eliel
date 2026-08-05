package com.bn.funcionario.Repositories;


import com.bn.funcionario.Model.FuncionarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepositories  extends JpaRepository<FuncionarioModel, Long> {
}
 a