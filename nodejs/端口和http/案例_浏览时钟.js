const http = require('http')
const fs = require('fs')
const path = require('path')
const server = http.createServer()
server.on('request', (req, res) => {
  if (req.url === '/index.html') {
    fs.readFile(path.join(__dirname, '../案例_压缩html/index_zip.html'), (err, data) => {
      if (err) console.log(err)
      else {
        res.setHeader('Content-Type', 'text/html;charset=utf-8')
        res.end(data.toString())
      }
    })
  }
  else {
    res.setHeader('Content-Type', 'text/html;charset=utf-8')
    res.end('该路径不存在')
  }
})
server.listen(8888, () => {
  console.log("Web服务启动成功")
})