package mx.ipn.upiicsa.dentiagenda.ui.theme

import android.os.Build
import androidx.annotation.RequiresApi
import java.security.MessageDigest
import java.util.Base64.getEncoder


interface AuthService {
    fun login(user: String, password: String): Boolean
}

interface UserDao {
    fun existsUser(user: String): Boolean
    fun getPasswordHash(user: String): String?
}

class AuthServiceImpl(private val dao: UserDao) : AuthService {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun login(user: String, password: String): Boolean {
        if (!dao.existsUser(user)) return false

        val inputHash = sha512Base64(password)
        val storedHash = dao.getPasswordHash(user)

        return inputHash == storedHash
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun sha512Base64(input: String): String {
        val md = MessageDigest.getInstance("SHA-512")
        val digest = md.digest(input.toByteArray(Charsets.UTF_8))
        return getEncoder().encodeToString(digest)
    }
}

class MockUserDao : UserDao {

    @RequiresApi(Build.VERSION_CODES.O)
    private val users = mapOf(
        "admin" to sha512Base64("admin123"),
        "root" to sha512Base64("r0ot."),
        "administrator" to sha512Base64("prueba123")
    )

    @RequiresApi(Build.VERSION_CODES.O)
    override fun existsUser(user: String): Boolean {
        return users.containsKey(user)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun getPasswordHash(user: String): String? {
        return users[user]
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun sha512Base64(input: String): String {
        val md = MessageDigest.getInstance("SHA-512")
        val digest = md.digest(input.toByteArray(Charsets.UTF_8))
        return getEncoder().encodeToString(digest)
    }
}


fun main() {
    val dao = MockUserDao()
    val authService: AuthService = AuthServiceImpl(dao)

    println(authService.login("admin", "admin123"))
    println(authService.login("root", "1234"))
}
