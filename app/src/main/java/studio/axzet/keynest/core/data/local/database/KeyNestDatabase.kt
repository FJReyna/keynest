package studio.axzet.keynest.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import studio.axzet.keynest.features.passwords.data.local.dao.PasswordDao
import studio.axzet.keynest.features.passwords.data.local.entities.PasswordEntity

@Database(entities = [PasswordEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class KeyNestDatabase : RoomDatabase() {
    abstract fun passwordDao(): PasswordDao

    companion object {
        const val DATABASE_NAME = "keynest_database"
    }
}