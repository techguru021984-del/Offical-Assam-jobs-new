package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface JobDao {
  @Query("SELECT * FROM saved_jobs ORDER BY savedAt DESC")
  fun getAllSavedJobs(): Flow<List<JobPostEntity>>

  @Query("SELECT id FROM saved_jobs")
  fun getAllSavedJobIds(): Flow<List<String>>

  @Query("SELECT EXISTS(SELECT 1 FROM saved_jobs WHERE id = :id)")
  suspend fun isJobSaved(id: String): Boolean

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertJob(job: JobPostEntity)

  @Query("DELETE FROM saved_jobs WHERE id = :id")
  suspend fun deleteJobById(id: String)

  @Query("DELETE FROM saved_jobs")
  suspend fun clearAll()
}
