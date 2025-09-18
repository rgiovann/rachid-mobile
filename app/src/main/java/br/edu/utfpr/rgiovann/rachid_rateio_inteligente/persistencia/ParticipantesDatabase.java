package br.edu.utfpr.rgiovann.rachid_rateio_inteligente.persistencia;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.modelo.Participante;

@Database(entities = {Participante.class},version = 1, exportSchema = false)
public abstract class ParticipantesDatabase extends RoomDatabase {

    public abstract ParticipanteDao getParticipanteDao();

    private static ParticipantesDatabase INSTANCE;

    public static ParticipantesDatabase getInstance(final Context context){
        if(INSTANCE == null){
            synchronized (ParticipantesDatabase.class){
                if(INSTANCE == null){
                    INSTANCE = Room.databaseBuilder(context,
                                                    ParticipantesDatabase.class,
                                                    "participantes.db")
                                                    .allowMainThreadQueries().build();
                }

            }
        }
        return INSTANCE;

    }
}
