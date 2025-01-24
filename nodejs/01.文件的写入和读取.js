// 1.导入fs模块
const fs = require('fs');
fs.writeFile('./座右铭.txt', '冰冻三尺，非一日之寒', err => {
  // 写入成功时err=null，写入失败，err是一个错误对象
  if (err) {
    console.log('写入失败');
    return;
  }
  console.log('写入成功');
});

fs.readFile('./座右铭.txt', (err, data) => {
  if (err) console.log(err);
  else console.log(data.toString());
});