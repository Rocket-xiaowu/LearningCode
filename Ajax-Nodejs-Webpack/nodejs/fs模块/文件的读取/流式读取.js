// 引入fs模块
const fs = require('fs');
// 创建读取流对象
const rs = fs.createReadStream('../../视频.mp4')
// 绑定data事件
rs.on('data', chunk => {
  // 每次读取调用一次,chunk,块
  // 每次读取64kb的内容
  console.log(chunk)
});
// 绑定end事件，可选
rs.on('end', () => {
  console.log('读取完成');
})