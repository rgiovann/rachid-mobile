package br.edu.utfpr.rgiovann.rachid_rateio_inteligente.persistencia;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import br.edu.utfpr.rgiovann.rachid_rateio_inteligente.modelo.Participante;

@Dao
public interface ParticipanteDao {
    @Insert
    long insert(Participante participante);

    @Delete
    int delete(Participante participante);
    @Update
    int update(Participante participante);

    @Query("SELECT * FROM participante ORDER BY participante ASC")
    List<Participante> queryAllAscending();

    @Query("SELECT * FROM participante ORDER BY participante DESC")
    List<Participante> queryAllDownward();

    @Query("SELECT * FROM participante WHERE id=:id")
    Participante queryForId(long id);

}
