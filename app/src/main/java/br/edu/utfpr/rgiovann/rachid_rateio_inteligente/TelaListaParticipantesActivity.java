package br.edu.utfpr.rgiovann.rachid_rateio_inteligente;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Collections;
import java.util.List;

import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.modelo.Participante;
import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.persistencia.ParticipantesDatabase;
import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.utils.UtilsAlert;

public class TelaListaParticipantesActivity extends AppCompatActivity {

    private ListView listViewParticipantes;
    private List<Participante> listParticipantes;

    private ParticipanteAdapter participanteAdapter;

    private int posicaoSelecionada = -1;

    public static final String ARQUIVO_PREFERENCIAS = "br.edu.utfpr.rgiovann.rachid_rateio_inteligente.PREFERENCIAS";

    public static final String KEY_ORDENACAO_ASCENDENTE = "ORDENACAO_ASCENDENTE";

    public static final boolean PADRAO_INICIAL_ORDENACAO_ASCENDENTE  = true;
    private boolean ordenacaoAscendente = PADRAO_INICIAL_ORDENACAO_ASCENDENTE;

    private MenuItem menuItemOrdenacao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
         setContentView(R.layout.activity_participantes);

         setTitle(getString(R.string.controle_de_participantes));

         listViewParticipantes = findViewById(R.id.listViewParticipantes);

         listViewParticipantes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
             @Override
             public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                 Participante participante = (Participante) listViewParticipantes.getItemAtPosition(i);
//                 Toast.makeText(getApplicationContext(), getString(R.string.participante_de_nome)
//                         + participante.getParticipante()
//                         + getString(R.string.foi_clicada), Toast.LENGTH_SHORT).show();
             }
         });

         lerPreferencias();
         
         popularListaParticipantes();

         registerForContextMenu(listViewParticipantes);
    }

    private void popularListaParticipantes() {

        ParticipantesDatabase participantesDatabase = ParticipantesDatabase.getInstance(this);
        if(ordenacaoAscendente){
            listParticipantes = participantesDatabase.getParticipanteDao().queryAllAscending();
        } else {
            listParticipantes = participantesDatabase.getParticipanteDao().queryAllDownward();
        }

        participanteAdapter = new ParticipanteAdapter(this,listParticipantes);
        listViewParticipantes.setAdapter(participanteAdapter);
    }

    private void excluirParticipantes(int posicao){

        final Participante participante = listParticipantes.get(posicao);
        String mensagem = getString(R.string.deseja_apagar_participante,participante.getParticipante());

        DialogInterface.OnClickListener listenerSim = new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                ParticipantesDatabase database = ParticipantesDatabase.getInstance(TelaListaParticipantesActivity.this);
                int quantidadeAlterada = database.getParticipanteDao().delete(participante);

                if(quantidadeAlterada!=1){
                    UtilsAlert.mostrarAviso(TelaListaParticipantesActivity.this,R.string.erro_ao_deletar);
                    return;
                }

                listParticipantes.remove(posicao);
                participanteAdapter.notifyDataSetChanged();
            }
        };

        UtilsAlert.confirmarAcao(this,mensagem,listenerSim,null);
    }

    private void editarParticipantes(int posicao){
        posicaoSelecionada = posicao;

        Participante participante = listParticipantes.get(posicaoSelecionada);

        Intent intentAbertura = new Intent(this,TelaParticipanteActivity.class);
        intentAbertura.putExtra(TelaParticipanteActivity.KEY_MODO,TelaParticipanteActivity.MODO_EDITAR);

        intentAbertura.putExtra(TelaParticipanteActivity.KEY_ID,participante.getId());

        launcherEditarParticipante.launch(intentAbertura);

    }

    private void ordenarLista(){
        if(ordenacaoAscendente){
            Collections.sort(listParticipantes,Participante.ordenacaoCrescente);
        } else {
            Collections.sort(listParticipantes,Participante.ordenacaoDecrescente);
        }
        participanteAdapter.notifyDataSetChanged();
    }

    private void lerPreferencias(){

        SharedPreferences shared = getSharedPreferences(ARQUIVO_PREFERENCIAS, Context.MODE_PRIVATE);

        ordenacaoAscendente = shared.getBoolean(KEY_ORDENACAO_ASCENDENTE,ordenacaoAscendente);

    }

    private void atualizarIconeOrdenacao() {
        if(ordenacaoAscendente){
            menuItemOrdenacao.setIcon(R.drawable.ic_action_ascending_order);
        }
        else{
            menuItemOrdenacao.setIcon(R.drawable.ic_action_descending_order);
        }
    }

    private void salvarPreferenciaOrdenacao(boolean novoValor){

        SharedPreferences shared = getSharedPreferences(ARQUIVO_PREFERENCIAS, Context.MODE_PRIVATE);

        SharedPreferences.Editor editor = shared.edit();

        editor.putBoolean(KEY_ORDENACAO_ASCENDENTE,novoValor);

        editor.apply();

        ordenacaoAscendente = novoValor;

    }

    private void confirmarRestaurarPadroes(){
        DialogInterface.OnClickListener listenerSim = new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                restaurarPadroes();
                atualizarIconeOrdenacao();
                ordenarLista();
                Toast.makeText(TelaListaParticipantesActivity.this, R.string.as_configuracoes_voltaram_para_o_padrao_de_instalacao,
                        Toast.LENGTH_LONG).show();
            }
        };

        UtilsAlert.confirmarAcao(this,R.string.deseja_voltar_padroes,listenerSim,null);
    }
    private void restaurarPadroes(){

        SharedPreferences shared = getSharedPreferences(ARQUIVO_PREFERENCIAS, Context.MODE_PRIVATE);

        SharedPreferences.Editor editor = shared.edit();

        editor.clear();

        editor.apply();

        ordenacaoAscendente = PADRAO_INICIAL_ORDENACAO_ASCENDENTE;

    }


    ActivityResultLauncher<Intent> launcherNovoParticipante = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if(result.getResultCode() == TelaListaParticipantesActivity.RESULT_OK){
                        Intent intent = result.getData();

                        Bundle bundle = intent.getExtras();

                        if( bundle != null){

                            long id = bundle.getLong(TelaParticipanteActivity.KEY_ID);

                            ParticipantesDatabase database = ParticipantesDatabase.getInstance(TelaListaParticipantesActivity.this);

                            Participante participante = database.getParticipanteDao().queryForId(id);

                            listParticipantes.add(participante);

                            ordenarLista();

                        }
                    }
                }
            });

    public void abrirSobre(){
        Intent intentAbertura = new Intent(this, SobreActivity.class);
        startActivity(intentAbertura);
     }

     public void abrirNovoParticipante() {
        Intent intentAbertura = new Intent(this,TelaParticipanteActivity.class);
        intentAbertura.putExtra(TelaParticipanteActivity.KEY_MODO,TelaParticipanteActivity.MODO_NOVO);
        launcherNovoParticipante.launch(intentAbertura);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.participantes_opcoes,menu);

        menuItemOrdenacao = menu.findItem(R.id.menuItemPorOrdenacao);

        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu){
        atualizarIconeOrdenacao();
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int idMenuItem = item.getItemId();
        if (idMenuItem == R.id.menuItemAdicionar){
            abrirNovoParticipante();
            return true;
        } else if (idMenuItem == R.id.menuItemSobre){
            abrirSobre();
            return true;
        } else if (idMenuItem == R.id.menuItemPorOrdenacao) {
                salvarPreferenciaOrdenacao(!ordenacaoAscendente);
                atualizarIconeOrdenacao();
                ordenarLista();
                return  true;
        } else if( idMenuItem == R.id.menuItemRestaurar){
            confirmarRestaurarPadroes();
            return true;
        }else {
            return super.onOptionsItemSelected(item);

        }
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        getMenuInflater().inflate(R.menu.participantes_item_selecionado,menu);
    }

    ActivityResultLauncher<Intent> launcherEditarParticipante = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if(result.getResultCode() == TelaListaParticipantesActivity.RESULT_OK){

                        Intent intent = result.getData();
                        Bundle bundle = intent.getExtras();

                        if( bundle != null){

                            long id = bundle.getLong(TelaParticipanteActivity.KEY_ID);

                            ParticipantesDatabase database = ParticipantesDatabase.getInstance(TelaListaParticipantesActivity.this);

                            Participante participante = database.getParticipanteDao().queryForId(id);

                            listParticipantes.set(posicaoSelecionada,participante);

                            //Participante participante = listParticipantes.get(posicaoSelecionada);

//                            participante.setParticipante(nome);
//                            participante.setEmail(email);
//                            participante.setEstaIsento(estaIsento);
//                            participante.setFaixaIdade(faixaIdade);
//
//                            Sexo sexo = Sexo.valueOf(sexoTexto);
//                            participante.setSexo(sexo);

                            ordenarLista();
                        }
                    }
                    posicaoSelecionada = -1;
                }
            });


    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        AdapterView.AdapterContextMenuInfo info;
        info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int idMenuItem = item.getItemId();

        if(idMenuItem == R.id.menuItemEditar){
            assert info != null;
            editarParticipantes(info.position);
            return true;
        } else if(idMenuItem == R.id.menuItemExcluir) {
            assert info != null;
            excluirParticipantes(info.position);
            return true;
        } else{
            return super.onContextItemSelected(item);
        }

    }
}