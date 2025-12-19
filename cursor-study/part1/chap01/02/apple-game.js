let apples = [];
let selectedApples = [];
let isSelecting = false;
let selectionStart = null;
let selectionArea = null;
let removedCount = 0;
let totalApples = 200; // 20x10 = 200개

const appleGrid = document.getElementById('appleGrid');
const gameArea = document.getElementById('gameArea');
const statusMessage = document.getElementById('statusMessage');
const removedCountElement = document.getElementById('removedCount');
const remainingCountElement = document.getElementById('remainingCount');

// 게임 초기화
function initGame() {
    apples = [];
    selectedApples = [];
    removedCount = 0;
    totalApples = 200; // 20x10 = 200개
    
    appleGrid.innerHTML = '';
    updateStatus('게임을 시작하세요! 사과를 드래그하여 선택하세요.', 'info');
    
    // 20x10 그리드에 사과 생성
    for (let i = 0; i < totalApples; i++) {
        const apple = createApple();
        apples.push(apple);
        appleGrid.appendChild(apple);
    }
    
    updateScore();
}

// 사과 생성
function createApple() {
    const apple = document.createElement('div');
    apple.className = 'apple';
    apple.textContent = Math.floor(Math.random() * 9) + 1; // 1-9 랜덤 숫자
    apple.dataset.value = apple.textContent;
    apple.dataset.index = apples.length;
    
    return apple;
}

// 마우스 이벤트 리스너
gameArea.addEventListener('mousedown', startSelection);
gameArea.addEventListener('mousemove', updateSelection);
gameArea.addEventListener('mouseup', endSelection);
gameArea.addEventListener('mouseleave', endSelection);

// 터치 이벤트 리스너 (모바일 지원)
gameArea.addEventListener('touchstart', handleTouchStart);
gameArea.addEventListener('touchmove', handleTouchMove);
gameArea.addEventListener('touchend', handleTouchEnd);

function startSelection(e) {
    if (e.target.classList.contains('apple') && e.target.style.opacity !== '0') {
        isSelecting = true;
        selectionStart = { x: e.clientX, y: e.clientY };
        
        // 선택 영역 초기화
        selectionArea = document.getElementById('selectionArea');
        selectionArea.style.display = 'block';
        selectionArea.style.left = e.clientX - gameArea.getBoundingClientRect().left + 'px';
        selectionArea.style.top = e.clientY - gameArea.getBoundingClientRect().top + 'px';
        selectionArea.style.width = '0px';
        selectionArea.style.height = '0px';
        
        // 첫 번째 사과 선택
        selectApple(e.target);
    }
}

function updateSelection(e) {
    if (!isSelecting || !selectionStart) return;
    
    const rect = gameArea.getBoundingClientRect();
    const currentX = e.clientX - rect.left;
    const currentY = e.clientY - rect.top;
    const startX = selectionStart.x - rect.left;
    const startY = selectionStart.y - rect.top;
    
    // 선택 영역 업데이트
    selectionArea.style.left = Math.min(startX, currentX) + 'px';
    selectionArea.style.top = Math.min(startY, currentY) + 'px';
    selectionArea.style.width = Math.abs(currentX - startX) + 'px';
    selectionArea.style.height = Math.abs(currentY - startY) + 'px';
    
    // 선택 영역 내의 사과들 찾기
    const appleElements = document.querySelectorAll('.apple');
    appleElements.forEach(apple => {
        const appleRect = apple.getBoundingClientRect();
        const gameRect = gameArea.getBoundingClientRect();
        
        const appleX = appleRect.left - gameRect.left;
        const appleY = appleRect.top - gameRect.top;
        const appleRight = appleX + appleRect.width;
        const appleBottom = appleY + appleRect.height;
        
        const selectionLeft = parseFloat(selectionArea.style.left);
        const selectionTop = parseFloat(selectionArea.style.top);
        const selectionRight = selectionLeft + parseFloat(selectionArea.style.width);
        const selectionBottom = selectionTop + parseFloat(selectionArea.style.height);
        
        // 사과가 선택 영역과 겹치는지 확인 (투명한 사과는 제외)
        if (appleX < selectionRight && appleRight > selectionLeft &&
            appleY < selectionBottom && appleBottom > selectionTop &&
            apple.style.opacity !== '0') {
            if (!apple.classList.contains('selected')) {
                selectApple(apple);
            }
        }
    });
}

function endSelection(e) {
    if (!isSelecting) return;
    
    isSelecting = false;
    selectionArea.style.display = 'none';
    
    // 선택된 사과들의 합계 계산
    const sum = selectedApples.reduce((total, apple) => total + parseInt(apple.dataset.value), 0);
    
    if (sum === 10) {
        // 합계가 10이면 사과들 제거
        removeSelectedApples();
        updateStatus(`성공! 합계가 10이 되어 ${selectedApples.length}개의 사과가 사라졌습니다!`, 'success');
    } else if (sum > 0) {
        // 합계가 10이 아니면 선택 취소
        clearSelection();
        updateStatus(`합계가 ${sum}입니다. 합계가 10이 되어야 사과가 사라집니다.`, 'error');
    }
}

function selectApple(apple) {
    if (!apple.classList.contains('selected')) {
        apple.classList.add('selected');
        selectedApples.push(apple);
    }
}

function clearSelection() {
    selectedApples.forEach(apple => {
        apple.classList.remove('selected');
    });
    selectedApples = [];
    selectionArea.style.display = 'none';
}

function removeSelectedApples() {
    selectedApples.forEach(apple => {
        apple.classList.add('disappearing');
        setTimeout(() => {
            // 사과를 완전히 제거하지 않고 투명하게 만들어 빈 자리 유지
            apple.style.opacity = '0';
            apple.style.pointerEvents = 'none';
            apple.textContent = '';
            removedCount++;
        }, 500);
    });
    
    // apples 배열에서도 제거
    apples = apples.filter(apple => !selectedApples.includes(apple));
    selectedApples = [];
    
    setTimeout(() => {
        updateScore();
        checkGameComplete();
    }, 600);
}


function updateScore() {
    removedCountElement.textContent = removedCount;
    remainingCountElement.textContent = apples.length;
}

function checkGameComplete() {
    if (apples.length <= 0) {
        setTimeout(() => {
            updateStatus('🎉 축하합니다! 모든 사과를 제거했습니다!', 'success');
        }, 1000);
    }
}

function updateStatus(message, type) {
    statusMessage.textContent = message;
    statusMessage.className = `status-message ${type}`;
}

function startNewGame() {
    initGame();
}

// 터치 이벤트 핸들러
function handleTouchStart(e) {
    e.preventDefault();
    const touch = e.touches[0];
    const element = document.elementFromPoint(touch.clientX, touch.clientY);
    if (element && element.classList.contains('apple') && element.style.opacity !== '0') {
        const mouseEvent = new MouseEvent('mousedown', {
            clientX: touch.clientX,
            clientY: touch.clientY
        });
        element.dispatchEvent(mouseEvent);
    }
}

function handleTouchMove(e) {
    e.preventDefault();
    const touch = e.touches[0];
    const mouseEvent = new MouseEvent('mousemove', {
        clientX: touch.clientX,
        clientY: touch.clientY
    });
    gameArea.dispatchEvent(mouseEvent);
}

function handleTouchEnd(e) {
    e.preventDefault();
    const mouseEvent = new MouseEvent('mouseup', {
        clientX: e.changedTouches[0].clientX,
        clientY: e.changedTouches[0].clientY
    });
    gameArea.dispatchEvent(mouseEvent);
}

// 게임 시작
initGame();
