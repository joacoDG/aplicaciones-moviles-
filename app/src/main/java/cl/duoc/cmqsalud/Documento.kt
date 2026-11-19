package cl.duoc.cmqsalud

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "documentos")
data class Documento(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val caso: String,
    val fecha: String,
    val descripcion: String,
    val pdfUri: String,
    val tipo: String,
    val rutPropietario: String,
    val rutaArchivo: String? = null,
    val rutUsuario: String
)

@Dao
@JvmSuppressWildcards
interface DocumentoDao {
    @Insert
    suspend fun insertarDocumento(documento: Documento): Long

    @Query("SELECT * FROM documentos")
    suspend fun obtenerDocumentos(): List<Documento>

    @Delete
    suspend fun eliminarDocumento(documento: Documento): Int
    @Query("SELECT * FROM documentos WHERE rutUsuario = :rut")
    suspend fun obtenerDocumentosPorUsuario(rut: String): List<Documento>

    @Query("SELECT * FROM documentos WHERE id = :id LIMIT 1")
    suspend fun obtenerDocumentoPorId(id: Int): Documento?

    @Update
    suspend fun actualizarDocumento(documento: Documento): Int
}