// 1.引入fs模块
const fs = require('fs');
// 异步读取,参数：文件路径，配置对象（可选），回调函数
/* fs.readFile('../文件的写入/静夜思.txt', (err, data) => {
  // err是错误信息，data是数据
  if (err) {
    console.log('读取失败');
    return;
  }
  console.log(data.toString());
}); */

// 同步读取
let data = fs.readFileSync('../文件的写入/静夜思.txt');
console.log(data.toString());