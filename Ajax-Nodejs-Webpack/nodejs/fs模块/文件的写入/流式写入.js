/* 
流式写入的优点是不会断开与文件之间的链接，加快效率
适合大文件写入和频繁的写入
*/

// 1.导入fs
const fs = require('fs');

// 2.创建写入流对象
// 只有一个参数，即文件名（路径）
const ws = fs.createWriteStream('./静夜思.txt');

// 写入
ws.write('床前明月光\r\n');
ws.write('疑是地上霜\r\n');
ws.write('举头望明月\r\n');
ws.write('低头思故乡\r\n');

// 4.关闭通道（可选，不写的话，要等程序结束，才会关闭）
ws.close();