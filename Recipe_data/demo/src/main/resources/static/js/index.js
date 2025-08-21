const API = '/api/recipes';
function loadAll() {
    fetch(`${API}/all`).then(r => r.json()).then(display);
}
function searchRecipes() {
    const params = new URLSearchParams();
    ['cuisine','title','prepTime','cookTime','rating','serves'].forEach(id => {
        const val = document.getElementById(id).value;
        if(val) params.append(id, val);
    });
    fetch(`${API}/search?${params}`).then(r => r.json()).then(display);
}
function display(recipes) {
    const table = document.getElementById('recipeTable');
    const tableBody = document.getElementById('recipeTableBody');
    const noResults = document.getElementById('noResults');
    if (recipes.length === 0) {
        table.style.display = 'none';
        noResults.style.display = 'block';
        tableBody.innerHTML = '';
    } else {
        table.style.display = 'table';
        noResults.style.display = 'none';
        tableBody.innerHTML = recipes.map(r => `
            <tr>
                <td>${r.title}</td>
                <td>${r.cuisine}</td>
                <td>${r.rating}/5</td>
                <td>${r.prepTime + r.cookTime} min</td>
                <td>${r.serves}</td>
            </tr>
        `).join('');
    }
}
function clearSearch() {
    ['cuisine','title','prepTime','cookTime','rating'].forEach(id => {
        document.getElementById(id).value = '';
    });
    loadAll();
}
document.addEventListener('DOMContentLoaded', loadAll);
