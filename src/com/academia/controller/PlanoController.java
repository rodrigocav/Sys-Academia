package com.academia.controller;

import com.academia.model.Plano;
import com.academia.dao.PlanoDAO; 
import java.util.List;

public class PlanoController {
    
    // Removida a lista estática pois agora usaremos o Banco de Dados

    public void salvar(String descricao, String valorStr, String duracaoStr) {
        try {
            // 1. Conversão de tipos
            double valor = Double.parseDouble(valorStr.replace(",", "."));
            int duracao = Integer.parseInt(duracaoStr);

            // 2. Criar o objeto Plano
            Plano p = new Plano();
            p.setDescricao(descricao);
            p.setValor(valor);
            p.setDuracaoMeses(duracao);

            // 3. ENVIAR PARA O DAO (Isso é o que faltava)
            PlanoDAO dao = new PlanoDAO();
            dao.salvar(p); 
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor ou Duração inválidos!");
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar plano: " + e.getMessage());
        }
    }

    // Corrigido para buscar do banco em vez da lista estática
    public List<Plano> listarTodos() {
        PlanoDAO dao = new PlanoDAO();
        return dao.listarTodos();
    }

    public void excluir(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID inválido para exclusão.");
        }
        PlanoDAO dao = new PlanoDAO();
        dao.excluir(id);
    }
}
