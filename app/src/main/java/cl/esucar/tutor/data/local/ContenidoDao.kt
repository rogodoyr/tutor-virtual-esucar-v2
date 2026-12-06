package cl.esucar.tutor.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HitoDao {

    @Query("SELECT * FROM hitos ORDER BY id")
    fun observar(): Flow<List<HitoEntity>>

    @Query("SELECT COUNT(*) FROM hitos")
    suspend fun contar(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarTodos(hitos: List<HitoEntity>)

    @Query("DELETE FROM hitos")
    suspend fun limpiar()
}

@Dao
interface FaqDao {

    @Query("SELECT * FROM faq ORDER BY id")
    fun observar(): Flow<List<FaqEntity>>

    @Query("SELECT COUNT(*) FROM faq")
    suspend fun contar(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarTodas(preguntas: List<FaqEntity>)

    @Query("DELETE FROM faq")
    suspend fun limpiar()
}
