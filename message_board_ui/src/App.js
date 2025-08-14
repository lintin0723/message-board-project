import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './App.css';

// The backend API endpoint
const API_URL = 'http://localhost:8080/api';

function App() {
    const [posts, setPosts] = useState([]);
    const [content, setContent] = useState('');
    // For simplicity, we'll hardcode the current user's ID.
    // In a real app, this would come from an authentication context.
    const currentUserId = 1;

    // Fetch posts when the component mounts
    useEffect(() => {
        fetchPosts();
    }, []);

    const fetchPosts = async () => {
        try {
            // The backend now returns a list of PostDTOs
            const response = await axios.get(`${API_URL}/posts`);
            setPosts(response.data);
        } catch (error) {
            console.error("Error fetching posts:", error);
        }
    };

    const handleCreatePost = async (e) => {
        e.preventDefault();
        if (!content.trim()) return;

        try {
            const postData = {
                userId: currentUserId,
                content: content
            };
            await axios.post(`${API_URL}/posts`, postData);

            // Clear the input and refresh the posts list
            setContent('');
            fetchPosts();
        } catch (error) {
            console.error("Error creating post:", error);
        }
    };

    return (
        <div className="app-container">
            <header className="app-header">
                <h1>留言板</h1>
            </header>
            <main>
                <div className="post-form-container">
                    <form onSubmit={handleCreatePost}>
                        <textarea
                            value={content}
                            onChange={(e) => setContent(e.target.value)}
                            placeholder="說點什麼吧..."
                            rows="4"
                        />
                        <button type="submit">發佈</button>
                    </form>
                </div>
                <div className="posts-list-container">
                    <h2>所有留言</h2>
                    {posts.length > 0 ? (
                        // The 'post' object is now a PostDTO
                        posts.map(post => (
                            <div key={post.id} className="post-item">
                                <p className="post-content">{post.content}</p>
                                <small className="post-meta">
                                    {/* Display the username from the DTO */}
                                    由 {post.username} 發表於 {new Date(post.createdAt).toLocaleString()}
                                </small>
                            </div>
                        ))
                    ) : (
                        <p>還沒有任何留言。</p>
                    )}
                </div>
            </main>
        </div>
    );
}

export default App;
