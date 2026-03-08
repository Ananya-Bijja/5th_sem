const http = require('http')
const fs = require('fs')
const path = require('path')

// ...existing code...
// read template using absolute path so relative cwd doesn't break
const home = fs.readFileSync(path.join(__dirname, 'index.html'), 'utf8')

function render(template, vars = {}) {
    return template
      .replace(/{{%TITLE%}}/g, vars.title || '')
      .replace(/{{%CONTENT%}}/g, vars.content || '')
}
// ...existing code...

const server = http.createServer((req, res) => {
    const url = req.url.toLowerCase()

    if (url === '/' || url === '/home') {
        res.writeHead(200, { 'Content-Type': 'text/html' })
        res.end(render(home, { title: 'Home', content: 'You are in Home page' }))
    } 
    else if (url === '/about') {
        res.writeHead(200, { 'Content-Type': 'text/html' })
        res.end(render(home, { title: 'About', content: 'You are in About page' }))
    } 
    else if (url === '/contact') {
        res.writeHead(200, { 'Content-Type': 'text/html' })
        res.end(render(home, { title: 'Contact', content: 'You are in Contact page' }))
    } 
    else {
        res.writeHead(404, { 'Content-Type': 'text/html' })
        res.end(render(home, { title: '404', content: 'Error 404: Page not found!' }))
    }
})
// ...existing code...
server.listen(3000, '10.11.12.210', () => {
    console.log('Server is started')
})