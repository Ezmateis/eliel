package com.bn.funcionario.Repositories;

import com.bn.funcionario.Model.FuncionarioModel;
import com.bn.funcionario.models.FuncionarioModel;
import com.bn.funcionario.repositories.FuncionarioRepositoies;
import com.bn.funcionario.services.FuncionarioRepositories;
import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioServices {

    @Autowired
    private FuncionarioRepositories funcionarioRepositories;

    public List<FuncionarioModel> findAll(){
        return funcionarioRepositories.findAll();
    }

    public FuncionarioModel buscarPorId(Long id){
        return funcionarioRepositories.findById(id).get();
    }

    public FuncionarioModel criarPessoa(FuncionarioModel funcionarioModel) {
        return funcionarioRepositories.save( funcionarioModel);
    }
}
