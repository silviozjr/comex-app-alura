package br.com.alura.comex.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.alura.comex.model.Cliente;
import br.com.alura.comex.repository.ClienteRepository;

@Service
public class ClienteService {

  private final ClienteRepository clienteRepository;

  public ClienteService(
      ClienteRepository clienteRepository) {
    this.clienteRepository = clienteRepository;
  }

  public void cadastrar(Cliente cliente) {
    clienteRepository.save(cliente);
  }

  public List<Cliente> listarTodos() {
    return clienteRepository.findAll();
  }

}
