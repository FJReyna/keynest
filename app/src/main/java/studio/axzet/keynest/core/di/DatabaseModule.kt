package studio.axzet.keynest.core.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.SQLiteConnection
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import studio.axzet.keynest.core.data.local.database.KeyNestDatabase
import studio.axzet.keynest.features.passwords.data.local.dao.PasswordDao
import studio.axzet.keynest.features.passwords.data.local.entities.PasswordEntity
import java.time.LocalDateTime
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideKeyNestDatabase(
        @ApplicationContext context: Context
    ): KeyNestDatabase {
        return Room.databaseBuilder(
            context,
            KeyNestDatabase::class.java,
            KeyNestDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    fun providePasswordDao(db: KeyNestDatabase): PasswordDao {
        return db.passwordDao()
    }

}