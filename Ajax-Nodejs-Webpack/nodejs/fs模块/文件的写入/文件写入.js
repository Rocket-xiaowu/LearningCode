/* 
需求：
新建一个文件，并写入内容
*/

// 1.导入fs模块
const fs = require('fs');

//写入文件
// 可以有四个参数，文件名，文件内容，可选配置对象,回调函数
// 该写入方式是异步写入，同步写入用writeFileSync(),同步写入没有回调函数
fs.writeFile('./座右铭.txt', '冰冻三尺', err => {
  // 写入成功时err=null，写入失败，err是一个错误对象
  if (err) {
    console.log('写入失败')
    return;
  }
  console.log('写入成功')
});