package ru.vostokgram.app

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        val chatList = findViewById<ListView>(R.id.chat_list)
        val input = findViewById<EditText>(R.id.message_input)
        val sendBtn = findViewById<Button>(R.id.send_button)
        
        // Пока заглушка — список чатов пустой
        val chats = arrayOf("📱 Избранное", "👥 Группа VostokGram", "📢 Канал обновлений")
        chatList.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, chats)
        
        sendBtn.setOnClickListener {
            val text = input.text.toString()
            if (text.isNotEmpty()) {
                Toast.makeText(this, "Отправлено: $text", Toast.LENGTH_SHORT).show()
                input.text.clear()
            }
        }
        
        chatList.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Открыт чат: ${chats[position]}", Toast.LENGTH_SHORT).show()
        }
    }
}
