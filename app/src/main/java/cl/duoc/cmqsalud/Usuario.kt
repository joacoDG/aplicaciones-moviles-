package cl.duoc.cmqsalud

import androidx.room.*

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey val rut: String,
    val nombre: String,
    val apellido: String,
    val contrasena: String,
    val rol: String
)

@Dao
@JvmSuppressWildcards
interface UsuarioDao {
    @Insert
    suspend fun insertarUsuario(usuario: Usuario): Long

    @Query("SELECT * FROM usuarios WHERE rut = :rut AND contrasena = :contrasena")
    suspend fun login(rut: String, contrasena: String): Usuario?

    @Query("SELECT COUNT(*) FROM usuarios")
    suspend fun contarUsuarios(): Int
}