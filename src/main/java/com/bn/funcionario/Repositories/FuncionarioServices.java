package com.bn.funcionario.Repositories;

import com.bn.funcionario.Model.FuncionarioModel;
import com.bn.funcionario.Model.FuncionarioModel;
import com.bn.funcionario.services.FuncionarioRepositories;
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

    public void deletar(Long id){
        funcionarioRepositories.deleteById(id);
    }

    public FuncionarioModel atualizar(Long id, FuncionarioModel funcionarioModel){
        FuncionarioModel func = funcionarioRepositories.findById(id).get();
        func.setName(funcionarioModel.getName());
        func.setCpf(funcionarioModel.getCpf());

        return funcionarioRepositories.save(func);
    }

}
