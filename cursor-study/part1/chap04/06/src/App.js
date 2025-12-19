import React from 'react';
import Header from './components/Header';
import Post from './components/Post';
import { posts, stories } from './data/posts';
import './index.css';

function App() {
  return (
    <div className="app">
      <Header />
      
      {/* 스토리 섹션 */}
      <div className="stories">
        {stories.map(story => (
          <div key={story.id} className="story">
            {story.id === 1 ? (
              <div className="story-add">
                <img 
                  src={story.image} 
                  alt={story.username}
                  className="story-image"
                  style={{ width: '60px', height: '60px', border: 'none', padding: '0' }}
                />
              </div>
            ) : (
              <img 
                src={story.image} 
                alt={story.username}
                className={`story-image ${Math.random() > 0.5 ? 'unviewed' : 'viewed'}`}
              />
            )}
            <span className="story-username">
              {story.id === 1 ? "내 스토리" : story.username}
            </span>
          </div>
        ))}
      </div>

      {/* 포스트 피드 */}
      {posts.map(post => (
        <Post key={post.id} post={post} />
      ))}
    </div>
  );
}

export default App;
