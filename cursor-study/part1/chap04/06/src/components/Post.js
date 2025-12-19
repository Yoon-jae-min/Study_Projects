import React, { useState } from 'react';

const Post = ({ post }) => {
  const [isLiked, setIsLiked] = useState(false);
  const [likes, setLikes] = useState(post.likes);

  const handleLike = () => {
    if (isLiked) {
      setLikes(likes - 1);
    } else {
      setLikes(likes + 1);
    }
    setIsLiked(!isLiked);
  };

  return (
    <div className="post">
      {/* 포스트 헤더 */}
      <div className="post-header">
        <img 
          src={post.profileImage} 
          alt={post.username}
          className="profile-image"
        />
        <span className="username">{post.username}</span>
        <svg 
          className="more-icon" 
          fill="none" 
          stroke="currentColor" 
          viewBox="0 0 24 24"
        >
          <path 
            strokeLinecap="round" 
            strokeLinejoin="round" 
            strokeWidth={1.5} 
            d="M12 5v.01M12 12v.01M12 19v.01M12 6a1 1 0 110-2 1 1 0 010 2zm0 7a1 1 0 110-2 1 1 0 010 2zm0 7a1 1 0 110-2 1 1 0 010 2z" 
          />
        </svg>
      </div>

      {/* 포스트 이미지 */}
      <img 
        src={post.image} 
        alt={post.caption}
        className="post-image"
      />

      {/* 액션 버튼들 */}
      <div className="post-actions">
        <svg 
          className={`action-icon ${isLiked ? 'liked' : ''}`}
          onClick={handleLike}
          fill={isLiked ? "#ed4956" : "none"}
          stroke={isLiked ? "#ed4956" : "currentColor"}
          viewBox="0 0 24 24"
        >
          <path 
            strokeLinecap="round" 
            strokeLinejoin="round" 
            strokeWidth={1.5} 
            d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z" 
          />
        </svg>
        <svg 
          className="action-icon" 
          fill="none" 
          stroke="currentColor" 
          viewBox="0 0 24 24"
        >
          <path 
            strokeLinecap="round" 
            strokeLinejoin="round" 
            strokeWidth={1.5} 
            d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z" 
          />
        </svg>
        <svg 
          className="action-icon" 
          fill="none" 
          stroke="currentColor" 
          viewBox="0 0 24 24"
        >
          <path 
            strokeLinecap="round" 
            strokeLinejoin="round" 
            strokeWidth={1.5} 
            d="M12 19l9 2-9-18-9 18 9-2zm0 0v-8" 
          />
        </svg>
        <svg 
          className="action-icon" 
          fill="none" 
          stroke="currentColor" 
          viewBox="0 0 24 24"
          style={{ marginLeft: 'auto' }}
        >
          <path 
            strokeLinecap="round" 
            strokeLinejoin="round" 
            strokeWidth={1.5} 
            d="M5 5a2 2 0 012-2h10a2 2 0 012 2v16l-7-3.5L5 21V5z" 
          />
        </svg>
      </div>

      {/* 포스트 내용 */}
      <div className="post-content">
        <div className="likes">
          좋아요 {likes.toLocaleString()}개
        </div>
        <div className="caption">
          <span className="username">{post.username}</span>
          {post.caption}
        </div>
        {post.comments > 0 && (
          <div className="comments">
            댓글 {post.comments}개 모두 보기
          </div>
        )}
        <div className="timestamp">
          {post.timestamp}
        </div>
      </div>
    </div>
  );
};

export default Post;
