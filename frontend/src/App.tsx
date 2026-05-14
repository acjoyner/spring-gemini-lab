import { useState, useEffect, useRef } from 'react'
import axios from 'axios'

interface ChatMessage {
  id?: number
  prompt: string
  response: string
  timestamp: string
}

const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8082'

function App() {
  const [messages, setMessages] = useState<ChatMessage[]>([])
  const [input, setInput] = useState('')
  const [loading, setLoading] = useState(false)
  const messagesEndRef = useRef<HTMLDivElement>(null)

  const scrollToBottom = () => {
    messagesEndRef.current?.scrollIntoView({ behavior: "smooth" })
  }

  useEffect(() => {
    fetchHistory()
  }, [])

  useEffect(() => {
    scrollToBottom()
  }, [messages])

  const fetchHistory = async () => {
    try {
      const response = await axios.get(`${API_BASE_URL}/ai/history`)
      setMessages(response.data)
    } catch (error) {
      console.error('Failed to fetch history:', error)
    }
  }

  const handleSend = async (e: React.FormEvent) => {
    e.preventDefault()
    if (!input.trim()) return

    const userMessage = input
    setInput('')
    setLoading(true)

    try {
      const response = await axios.get(`${API_BASE_URL}/ai/generate`, {
        params: { message: userMessage }
      })
      
      const newChat: ChatMessage = {
        prompt: userMessage,
        response: response.data.generation || response.data.error,
        timestamp: new Date().toISOString()
      }
      
      setMessages(prev => [...prev, newChat])
    } catch (error) {
      console.error('Failed to generate response:', error)
      setMessages(prev => [...prev, {
        prompt: userMessage,
        response: 'Error: Failed to connect to backend.',
        timestamp: new Date().toISOString()
      }])
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="flex flex-col h-screen bg-gray-100 font-sans">
      {/* Header */}
      <header className="bg-blue-600 text-white p-4 shadow-md">
        <h1 className="text-xl font-bold text-center">AI Chat Lab</h1>
      </header>

      {/* Chat Area */}
      <main className="flex-1 overflow-y-auto p-4 space-y-4">
        {messages.length === 0 && !loading && (
          <div className="text-center text-gray-500 mt-10">
            No messages yet. Start a conversation!
          </div>
        )}
        
        {messages.map((msg, index) => (
          <div key={index} className="space-y-2">
            {/* User Message */}
            <div className="flex justify-end">
              <div className="bg-blue-500 text-white p-3 rounded-lg max-w-xs md:max-w-md lg:max-w-lg shadow">
                <p className="text-sm font-semibold opacity-75 mb-1">You</p>
                <p>{msg.prompt}</p>
              </div>
            </div>
            
            {/* AI Message */}
            <div className="flex justify-start">
              <div className="bg-white text-gray-800 p-3 rounded-lg max-w-xs md:max-w-md lg:max-w-lg shadow border border-gray-200">
                <p className="text-sm font-semibold text-blue-600 mb-1">Gemini AI</p>
                <p className="whitespace-pre-wrap">{msg.response}</p>
              </div>
            </div>
          </div>
        ))}
        
        {loading && (
          <div className="flex justify-start animate-pulse">
            <div className="bg-gray-200 p-3 rounded-lg w-32 h-10 shadow"></div>
          </div>
        )}
        
        <div ref={messagesEndRef} />
      </main>

      {/* Input Area */}
      <footer className="bg-white p-4 border-t border-gray-200 shadow-inner">
        <form onSubmit={handleSend} className="flex space-x-2 max-w-4xl mx-auto">
          <input
            type="text"
            value={input}
            onChange={(e) => setInput(e.target.value)}
            disabled={loading}
            placeholder="Type your message..."
            className="flex-1 p-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:bg-gray-100"
          />
          <button
            type="submit"
            disabled={loading || !input.trim()}
            className="bg-blue-600 text-white px-6 py-2 rounded-md hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 disabled:bg-blue-300 transition-colors"
          >
            {loading ? '...' : 'Send'}
          </button>
        </form>
      </footer>
    </div>
  )
}

export default App
