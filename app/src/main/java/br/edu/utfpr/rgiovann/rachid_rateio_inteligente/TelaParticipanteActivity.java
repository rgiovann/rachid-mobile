package br.edu.utfpr.rgiovann.rachid_rateio_inteligente;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.modelo.Participante;
import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.modelo.Sexo;
import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.persistencia.ParticipantesDatabase;
import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.utils.UtilsAlert;

public class TelaParticipanteActivity extends AppCompatActivity {

    private RadioGroup radioGroupSexo;

    private RadioButton radioButtonFeminino, radioButtonMasculino;
    private EditText editTextParticipante;
    private EditText editTextEmail;
    private CheckBox checkBoxEstaIsento;
    private Spinner spinnerIdade;

    public static final String KEY_ID ="ID";
    public static final String KEY_MODO = "MODO";

//    public static String KEY_NOME ="KEY_NOME";
//    public static String KEY_EMAIL ="KEY_EMAIL";
//    public static final String KEY_ISENTO ="KEY_ISENTO";
//    public static final String KEY_SEXO ="KEY_SEXO";
//    public static final String KEY_FAIXA_IDADE ="KEY_FAIXA_IDADE";

    public static final String KEY_SUGERIR_FAIXA_IDADE = "SUGERIR_FAIXA_IDADE";
    public static final String KEY_ULTIMA_FAIXA_IDADE= "ULTIMA_FAIXA_IDADE";
    public static final int  MODO_NOVO = 0;
    public static final int MODO_EDITAR = 1;

    private int modo;

    private boolean sugerirFaixaIdade=false;
    private int ultimaFaixaIdade =0;

    private Participante participanteOriginal = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_participante);

        editTextParticipante = findViewById(R.id.editTextNome);
        editTextEmail = findViewById(R.id.editTextTextEmailAddress);
        radioGroupSexo = findViewById(R.id.radioGroupButtonSexo);
        checkBoxEstaIsento =findViewById(R.id.checkBoxIsento);
        spinnerIdade = findViewById(R.id.spinnerIdade);
        radioButtonFeminino = findViewById(R.id.radioButtonFeminino);
        radioButtonMasculino = findViewById(R.id.radioButtonMasculino);

        lerPreferencias();

        Intent intentAbertura = getIntent();

        Bundle bundle = intentAbertura.getExtras();

        if( bundle != null){
            modo = bundle.getInt(KEY_MODO);
            if(modo == MODO_NOVO){
                setTitle(getString(R.string.novo_participante));
                if(sugerirFaixaIdade){
                    spinnerIdade.setSelection(ultimaFaixaIdade);
                }
            }
            else{
                setTitle(getString(R.string.editar_participante));

                long id = bundle.getLong(KEY_ID);
                ParticipantesDatabase database = ParticipantesDatabase.getInstance(this);

                participanteOriginal = database.getParticipanteDao().queryForId(id);

//                String nome = bundle.getString(TelaParticipanteActivity.KEY_NOME);
//                String email = bundle.getString(TelaParticipanteActivity.KEY_EMAIL);
//                boolean estaIsento = bundle.getBoolean(TelaParticipanteActivity.KEY_ISENTO);
//                int faixaIdade = bundle.getInt(TelaParticipanteActivity.KEY_FAIXA_IDADE);
//                String sexoTexto = bundle.getString(TelaParticipanteActivity.KEY_SEXO);

                editTextParticipante.setText(participanteOriginal.getParticipante());
                editTextEmail.setText(participanteOriginal.getEmail());
                checkBoxEstaIsento.setChecked(participanteOriginal.getEstaIsento());
                spinnerIdade.setSelection(participanteOriginal.getFaixaIdade());

                Sexo sexo = participanteOriginal.getSexo();

                if(sexo == Sexo.Masculino){
                    radioButtonMasculino.setChecked(true);
                } else{
                    radioButtonFeminino.setChecked(true);
                }

                editTextParticipante.requestFocus();
                editTextParticipante.setSelection(editTextParticipante.getText().length());

            }

        }

    }

    public void limparDados() {
        editTextParticipante.setText("");
        editTextEmail.setText("");
        radioGroupSexo.clearCheck();
        checkBoxEstaIsento.setChecked(false);
        spinnerIdade.setSelection(0);

        UtilsAlert.mostrarAviso(this,R.string.as_entradas_foram_apagadas);

    }

    public void salvarParticipante() {
        // 1. Validação do nome
        String nome = editTextParticipante.getText().toString();
        if (nome.trim().isEmpty()) {

            UtilsAlert.mostrarAviso(this,R.string.digite_o_nome);

            editTextParticipante.requestFocus();

            return;
        }
        nome = nome.trim();

        String email = editTextEmail.getText().toString();
        if (email.trim().isEmpty()) {
            UtilsAlert.mostrarAviso(this,R.string.digite_o_e_mail);
            editTextEmail.requestFocus();
            return;
        }
        email = email.trim();

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            UtilsAlert.mostrarAviso(this,R.string.e_mail_invalido);
            editTextEmail.requestFocus();
            editTextEmail.setSelection(0, email.length());
            return;
        }

        int idSelecionado = radioGroupSexo.getCheckedRadioButtonId();
        if (idSelecionado == -1) {
            UtilsAlert.mostrarAviso(this,R.string.selecione_uma_opcao_de_sexo);
            radioGroupSexo.requestFocus();
            return;
        }

        Sexo sexo;
        if(idSelecionado == R.id.radioButtonMasculino){
            sexo = Sexo.Masculino;
        } else{
            sexo = Sexo.Feminino;
        }

        int faixaIdade = spinnerIdade.getSelectedItemPosition();

        if (faixaIdade == AdapterView.INVALID_POSITION){
            UtilsAlert.mostrarAviso(this,R.string.o_spinner_faixa_de_idade_nao_possui_valores);
            return;
        }

        boolean estaIsento = checkBoxEstaIsento.isChecked();

        Participante participante = new Participante(nome,email,estaIsento,faixaIdade,sexo);

        if (participante.equals(participanteOriginal)) {
            setResult(TelaParticipanteActivity.RESULT_CANCELED);
            finish();
            return;

        }

        Intent intentResposta = new Intent();

        ParticipantesDatabase database = ParticipantesDatabase.getInstance(this);

        if(modo == MODO_NOVO){
            long novoId = database.getParticipanteDao().insert(participante);

            if(novoId <= 0){
                UtilsAlert.mostrarAviso(this, R.string.erro_ao_tentar_inserir);
                return;
            }
            participante.setId(novoId);

        } else {
            participante.setId(participanteOriginal.getId());

            int quantidadeAlterada = database.getParticipanteDao().update(participante);

            if(quantidadeAlterada !=1 ){
                UtilsAlert.mostrarAviso(this,  R.string.erro_ao_tentar_atualizar);
                return;
            }

        }

        salvarUltimaFaixaIdade(faixaIdade);

        intentResposta.putExtra(KEY_ID,participante.getId());

        setResult(TelaParticipanteActivity.RESULT_OK,intentResposta);

        finish();

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.participante_opcoes,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            setResult(RESULT_CANCELED);
            finish();
            return true;
        }
        int idMenuItem = item.getItemId();
        if (idMenuItem == R.id.menuItemSalvar){
            salvarParticipante();
            return true;
        } else if (idMenuItem == R.id.menuItemLimpar){
            limparDados();
            return true;
        } else if (idMenuItem == R.id.menuItemSugerirFaixaIdade) {
            boolean valor = !item.isChecked();
            salvarSugerirFaixaIdade(valor);
            item.setChecked(valor);
            if(sugerirFaixaIdade){
                spinnerIdade.setSelection(ultimaFaixaIdade);
            }

            return true;
        }
        else{
            return super.onOptionsItemSelected(item);

        }
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu){
        MenuItem item = menu.findItem(R.id.menuItemSugerirFaixaIdade);
        item.setChecked(sugerirFaixaIdade);
        return true;
    }

    private void lerPreferencias(){
        SharedPreferences shared = getSharedPreferences(TelaListaParticipantesActivity.ARQUIVO_PREFERENCIAS,
                Context.MODE_PRIVATE
        );
        sugerirFaixaIdade = shared.getBoolean(KEY_SUGERIR_FAIXA_IDADE,sugerirFaixaIdade);
        ultimaFaixaIdade = shared.getInt(KEY_ULTIMA_FAIXA_IDADE,ultimaFaixaIdade);
    }

    private void salvarSugerirFaixaIdade(boolean novoValor){
        SharedPreferences  shared = getSharedPreferences(TelaListaParticipantesActivity.ARQUIVO_PREFERENCIAS,
                Context.MODE_PRIVATE);

        SharedPreferences.Editor editor = shared.edit();

        editor.putBoolean(KEY_SUGERIR_FAIXA_IDADE,novoValor);

        editor.apply();

        sugerirFaixaIdade = novoValor;

    }

    private void salvarUltimaFaixaIdade(int novoValor){
        SharedPreferences  shared = getSharedPreferences(TelaListaParticipantesActivity.ARQUIVO_PREFERENCIAS,
                Context.MODE_PRIVATE);

        SharedPreferences.Editor editor = shared.edit();

        editor.putInt(KEY_ULTIMA_FAIXA_IDADE,novoValor);

        editor.apply();

        ultimaFaixaIdade = novoValor;

    }


}