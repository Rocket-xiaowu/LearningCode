// 1.加载http，创建Web服务对象

const http = require('http')
const server = http.createServer()

// 2.监听request事件，设置响应头和响应体
// req是请求的参数，res是相应的结果内容
server.on('request', (req, res) => {
  // 设置响应头内容类型为普通文本，按utf-8来编码
  res.setHeader('Content-Type', 'text/plain;charset=utf-8')
  res.end('这是你创建的Web服务')
})

// 3.配置端口号并启动Web服务

server.listen(3000, () => {
  console.log('Web服务启动成功')
})

// 程序运行后会启动一个进程，一直监听是否有人来请求，使用Ctrl+C结束进程
// 4.浏览器请求http://localhost:端口号 测试（localhost：固定代表本机的域名）