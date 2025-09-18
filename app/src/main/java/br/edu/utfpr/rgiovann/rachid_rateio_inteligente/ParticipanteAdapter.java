package br.edu.utfpr.rgiovann.rachid_rateio_inteligente;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.modelo.Participante;

public class ParticipanteAdapter extends BaseAdapter {

    private Context context;
    private List<Participante> listaParticipantes;

    private String[] faixaIdade;

    private static class ParticipanteHolder{
        public TextView textViewValorParticipante;
        public TextView textViewValorEmail;
        public TextView textViewValorIsento;
        public TextView textViewValorFaixaIdade;
        public TextView textViewValorSexo;
    }

    public ParticipanteAdapter(Context context, List<Participante> listaParticipantes) {
        this.context = context;
        this.listaParticipantes = listaParticipantes;
        faixaIdade = context.getResources().getStringArray(R.array.idades);

    }

    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    @Override
    public int getCount() {
        return listaParticipantes.size();
    }

    @Override
    public Object getItem(int i) {
        return listaParticipantes.get(i);
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ParticipanteHolder holder;
        if(convertView == null){

            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.linha_lista_participantes,parent,false);
            holder = new ParticipanteHolder();

            holder.textViewValorParticipante = convertView.findViewById(R.id.textViewValorParticipante);
            holder.textViewValorEmail= convertView.findViewById(R.id.textViewValorEmail);
            holder.textViewValorSexo = convertView.findViewById(R.id.textViewValorSexo);
            holder.textViewValorFaixaIdade = convertView.findViewById(R.id.textViewValorFaixaEtaria);
            holder.textViewValorIsento = convertView.findViewById(R.id.textViewValorIsento);
            convertView.setTag(holder);


        } else
        {
            holder = (ParticipanteHolder) convertView.getTag();
        }

        Participante participante = listaParticipantes.get(position);

        holder.textViewValorParticipante.setText(participante.getParticipante());
        holder.textViewValorEmail.setText(participante.getEmail());
        if(participante.getEstaIsento()){
            holder.textViewValorIsento.setText(R.string.isento);
        } else {
            holder.textViewValorIsento.setText(R.string.nao_isento);
        }

        holder.textViewValorFaixaIdade.setText(faixaIdade[participante.getFaixaIdade()]);

        switch (participante.getSexo()){
            case Masculino:
                holder.textViewValorSexo.setText(R.string.masculino);
                break;
            case Feminino:
                holder.textViewValorSexo.setText(R.string.feminino);
                break;
        }

        return convertView;
    }
}
