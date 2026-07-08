package com.andressa.trabalho4;

import com.andressa.trabalho4.dao.PessoaDAO;
import com.andressa.trabalho4.model.Pessoa;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;
import java.util.List;

public class HelloController {

    // 1. Campos de texto da tela (Devem bater com o fx:id do seu arquivo FXML)
    @FXML private TextField txtNome;
    @FXML private TextField txtCpf;
    @FXML private TextField txtEmail;
    @FXML private TextField txtTelefone;

    // 2. Componentes da Tabela (TableView)
    @FXML private TableView<Pessoa> tabelaPessoas;
    @FXML private TableColumn<Pessoa, Integer> colId;
    @FXML private TableColumn<Pessoa, String> colNome;
    @FXML private TableColumn<Pessoa, String> colCpf;
    @FXML private TableColumn<Pessoa, String> colEmail;
    @FXML private TableColumn<Pessoa, String> colTelefone;

    private final PessoaDAO pessoaDAO = new PessoaDAO();

    @FXML
    public void initialize() {
        // Vincula as colunas da TableView com as variáveis da classe Pessoa
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));

        atualizarTabela();
    }

    // 3.Botão Salvar grava via DML através do DAO
    @FXML
    protected void onBotaoSalvarClick() {
        String nome = txtNome.getText().trim();
        String cpf = txtCpf.getText().trim();
        String email = txtEmail.getText().trim();
        String telefone = txtTelefone.getText().trim();

        // 1. Validação básica: Nenhum campo em branco
        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty() || telefone.isEmpty()) {
            mostrarAlerta("Campos Obrigatórios", "Todos os campos devem ser preenchidos!", Alert.AlertType.WARNING);
            return;
        }

        // 2. Validação do E-mail
        if (!email.contains("@") || !email.contains(".")) {
            mostrarAlerta("E-mail Inválido", "O e-mail digitado deve conter '@' e um domínio válido (ex: .com).", Alert.AlertType.ERROR);
            return;
        }

        // 3. Validação do CPF
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");
        if (cpfLimpo.length() != 11) {
            mostrarAlerta("CPF Inválido", "O CPF deve conter exatamente 11 números.", Alert.AlertType.ERROR);
            return;
        }

        // 4. Validação do Telefone
        String telLimpo = telefone.replaceAll("[^0-9]", "");
        if (telLimpo.length() < 10 || telLimpo.length() > 11) {
            mostrarAlerta("Telefone Inválido", "O número de telefone/celular deve conter o DDD e de 8 a 9 dígitos.", Alert.AlertType.ERROR);
            return;
        }

        // Se passar nas validações, salva normalmente
        Pessoa novaPessoa = new Pessoa(nome, cpf, email, telefone);
        pessoaDAO.salvar(novaPessoa);

        onBotaoCancelarClick();
        atualizarTabela();

        // Alerta de sucesso opcional para fechar com chave de ouro!
        mostrarAlerta("Sucesso!", "Pessoa cadastrada com sucesso!", Alert.AlertType.INFORMATION);
    }

    private void mostrarAlerta(String titulo, String mensagem, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
    // 4.Botão Listar atualiza os registros na tela
    @FXML
    protected void onBotaoListarClick() {
        atualizarTabela();
    }

    // 5.Botão Cancelar limpa os campos
    @FXML
    protected void onBotaoCancelarClick() {
        txtNome.clear();
        txtCpf.clear();
        txtEmail.clear();
        txtTelefone.clear();
    }

    private void atualizarTabela() {
        List<Pessoa> listaDoBanco = pessoaDAO.listar();
        ObservableList<Pessoa> listaObservavel = FXCollections.observableArrayList(listaDoBanco);
        tabelaPessoas.setItems(listaObservavel);
    }

    @FXML
    protected void onBotaoExcluirClick() {
        // 1. Captura a pessoa que foi selecionada na tabela pelo usuário
        Pessoa pessoaSelecionada = tabelaPessoas.getSelectionModel().getSelectedItem();

        // 2. Se não houver nenhuma linha selecionada, avisa na tela e para
        if (pessoaSelecionada == null) {
            mostrarAlerta("Nenhuma Seleção", "Por favor, selecione uma pessoa na tabela para excluir.", Alert.AlertType.WARNING);
            return;
        }

        // 3. Executa o comando DELETE puros (DML) no banco via DAO
        pessoaDAO.excluir(pessoaSelecionada);

        // 4. Limpa a tela e recarrega a tabela visual
        atualizarTabela();
        mostrarAlerta("Sucesso", "Registro excluído com sucesso!", Alert.AlertType.INFORMATION);
    }
}