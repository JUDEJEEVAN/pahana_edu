/**
 * Pahana Edu Clean Glass UI JavaScript
 * Minimal interactions for clean UI framework
 */

// Enhanced form validation
function validateForm(formElement) {
    const inputs = formElement.querySelectorAll('input[required], select[required], textarea[required]');
    let isValid = true;
    
    inputs.forEach(input => {
        const value = input.value.trim();
        const errorElement = input.parentElement.querySelector('.error-message');
        
        // Remove existing error
        if (errorElement) {
            errorElement.remove();
        }
        
        input.style.borderColor = 'rgba(0, 0, 0, 0.06)';
        
        // Validation rules
        if (!value) {
            showFieldError(input, 'This field is required');
            isValid = false;
        } else if (input.type === 'email' && !isValidEmail(value)) {
            showFieldError(input, 'Please enter a valid email address');
            isValid = false;
        } else if (input.type === 'tel' && !isValidPhone(value)) {
            showFieldError(input, 'Please enter a valid phone number');
            isValid = false;
        }
    });
    
    return isValid;
}

function showFieldError(input, message) {
    const errorDiv = document.createElement('div');
    errorDiv.className = 'error-message';
    errorDiv.style.cssText = `
        color: var(--error-color);
        font-size: 12px;
        margin-top: 4px;
        font-weight: 500;
    `;
    errorDiv.textContent = message;
    
    input.style.borderColor = 'var(--error-color)';
    input.parentElement.appendChild(errorDiv);
}

function isValidEmail(email) {
    return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
}

function isValidPhone(phone) {
    return /^[\+]?[0-9\s\-\(\)]{10,}$/.test(phone);
}

// Clean toast notification system
function showToast(message, type = 'info', duration = 4000) {
    const toastContainer = getOrCreateToastContainer();
    
    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    
    // Toast colors based on type
    const colors = {
        success: '#10b981',
        error: '#ef4444',
        warning: '#f59e0b',
        info: '#6366f1'
    };
    
    toast.style.cssText = `
        background: var(--glass-bg);
        backdrop-filter: blur(24px) saturate(180%);
        -webkit-backdrop-filter: blur(24px) saturate(180%);
        border: 1px solid rgba(255, 255, 255, 0.12);
        border-left: 4px solid ${colors[type]};
        border-radius: 12px;
        padding: 12px 16px;
        margin-bottom: 8px;
        color: var(--text-primary);
        font-size: 14px;
        font-weight: 500;
        display: flex;
        align-items: center;
        gap: 8px;
        min-width: 300px;
        max-width: 400px;
        box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
        transform: translateX(100%);
        transition: transform 0.3s ease;
    `;
    
    toast.innerHTML = `
        <span style="font-weight: 600; color: ${colors[type]};">${message}</span>
        <button onclick="this.parentElement.remove()" style="background: none; border: none; color: var(--text-muted); cursor: pointer; font-size: 16px; padding: 4px; margin-left: auto;">×</button>
    `;
    
    toastContainer.appendChild(toast);
    
    // Animate in
    requestAnimationFrame(() => {
        toast.style.transform = 'translateX(0)';
    });
    
    // Auto remove after duration
    setTimeout(() => {
        toast.style.transform = 'translateX(100%)';
        setTimeout(() => {
            if (toast.parentElement) {
                toast.remove();
            }
        }, 300);
    }, duration);
}

function getOrCreateToastContainer() {
    let container = document.getElementById('toast-container');
    if (!container) {
        container = document.createElement('div');
        container.id = 'toast-container';
        container.style.cssText = `
            position: fixed;
            top: 80px;
            right: 20px;
            z-index: 10000;
        `;
        document.body.appendChild(container);
    }
    return container;
}

// Clean confirm dialog
function showConfirmDialog(message, onConfirm, onCancel) {
    const overlay = document.createElement('div');
    overlay.style.cssText = `
        position: fixed;
        top: 0;
        left: 0;
        right: 0;
        bottom: 0;
        background: rgba(0, 0, 0, 0.4);
        backdrop-filter: blur(8px);
        -webkit-backdrop-filter: blur(8px);
        z-index: 10000;
        display: flex;
        align-items: center;
        justify-content: center;
        opacity: 0;
        transition: opacity 0.2s ease;
    `;
    
    const dialog = document.createElement('div');
    dialog.style.cssText = `
        background: var(--glass-bg);
        backdrop-filter: blur(24px) saturate(180%);
        -webkit-backdrop-filter: blur(24px) saturate(180%);
        border: 1px solid rgba(255, 255, 255, 0.12);
        border-radius: 16px;
        padding: 24px;
        max-width: 400px;
        width: 90%;
        text-align: center;
        box-shadow: 0 8px 32px rgba(0, 0, 0, 0.12);
        transform: scale(0.9);
        transition: transform 0.2s ease;
    `;
    
    dialog.innerHTML = `
        <h3 style="margin: 0 0 12px 0; color: var(--text-primary); font-size: 18px; font-weight: 600;">Confirm Action</h3>
        <p style="margin: 0 0 20px 0; color: var(--text-secondary); font-size: 14px;">${message}</p>
        <div style="display: flex; gap: 8px; justify-content: center;">
            <button id="confirmBtn" class="btn primary-button" style="min-width: 80px;">Confirm</button>
            <button id="cancelBtn" class="btn secondary-button" style="min-width: 80px;">Cancel</button>
        </div>
    `;
    
    overlay.appendChild(dialog);
    document.body.appendChild(overlay);
    
    // Animate in
    requestAnimationFrame(() => {
        overlay.style.opacity = '1';
        dialog.style.transform = 'scale(1)';
    });
    
    // Event handlers
    dialog.querySelector('#confirmBtn').addEventListener('click', () => {
        closeDialog();
        if (onConfirm) onConfirm();
    });
    
    dialog.querySelector('#cancelBtn').addEventListener('click', () => {
        closeDialog();
        if (onCancel) onCancel();
    });
    
    overlay.addEventListener('click', (e) => {
        if (e.target === overlay) {
            closeDialog();
            if (onCancel) onCancel();
        }
    });
    
    function closeDialog() {
        overlay.style.opacity = '0';
        dialog.style.transform = 'scale(0.9)';
        setTimeout(() => {
            document.body.removeChild(overlay);
        }, 200);
    }
}

// Enhanced table interactions
function enhanceTable(tableElement) {
    const rows = tableElement.querySelectorAll('tbody tr');
    rows.forEach(row => {
        row.addEventListener('mouseenter', function() {
            this.style.background = 'rgba(99, 102, 241, 0.04)';
        });
        
        row.addEventListener('mouseleave', function() {
            this.style.background = '';
        });
    });
}

// Search functionality enhancement
function enhanceSearchField(searchInput, targetContainer, itemSelector) {
    let searchTimeout;
    
    searchInput.addEventListener('input', function() {
        clearTimeout(searchTimeout);
        const query = this.value.toLowerCase().trim();
        
        searchTimeout = setTimeout(() => {
            const items = targetContainer.querySelectorAll(itemSelector);
            
            items.forEach(item => {
                const text = item.textContent.toLowerCase();
                const matches = text.includes(query) || query === '';
                item.style.display = matches ? '' : 'none';
            });
        }, 200);
    });
}

// Initialize clean interactions when DOM is loaded
document.addEventListener('DOMContentLoaded', function() {
    // Enhance all tables
    document.querySelectorAll('.glass-table').forEach(enhanceTable);
    
    // Form validation on all forms
    document.querySelectorAll('form').forEach(form => {
        form.addEventListener('submit', function(e) {
            if (!validateForm(this)) {
                e.preventDefault();
                showToast('Please fix the errors in the form', 'error');
            }
        });
    });
    
    // Add focus states to buttons
    document.querySelectorAll('.btn').forEach(button => {
        button.addEventListener('focus', function() {
            if (!this.disabled) {
                this.style.outline = '2px solid rgba(99, 102, 241, 0.5)';
                this.style.outlineOffset = '2px';
            }
        });
        
        button.addEventListener('blur', function() {
            this.style.outline = '';
            this.style.outlineOffset = '';
        });
    });
});

// Utility functions
window.GlassUI = {
    showToast,
    showConfirmDialog,
    validateForm,
    enhanceTable,
    enhanceSearchField
};