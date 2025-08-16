package com.example.mytask.dao

import androidx.room.*
import com.example.mytask.entities.Attachment

@Dao
interface AttachmentDao {
    @Insert
    suspend fun insertAttachment(attachment: Attachment): Long

    @Query("SELECT * FROM attachments")
    suspend fun getAllAttachments(): List<Attachment>
}
