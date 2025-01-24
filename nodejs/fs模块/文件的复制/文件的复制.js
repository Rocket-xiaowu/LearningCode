const fs = require('fs');
const process = require('process');
// 方式一：readFile
// 读取文件内容
let data = fs.readFileSync('../../视频.mp4');
// 写入文件
fs.writeFileSync('./视频-2.mp4', data);
console.log(process.memoryUsage());


// 流式操作
// 创建读取流对象
// const rs = fs.createReadStream('../../视频.mp4');
// 创建写入流对象
// const ws = fs.createWriteStream('./视频-3.mp4');

// 1.绑定data事件
// rs.on('data', chunk => {
//   ws.write(chunk);
// });
// rs.on('end', () => {
//   console.log('读取,复制完成');
// })

// 2.pipe()，不常用
// rs.pipe(ws);


// 流式占用的内存要少与同步