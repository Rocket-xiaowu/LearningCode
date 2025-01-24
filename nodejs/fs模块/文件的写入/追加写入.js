// 追加写入
const fs = require('fs');
// 参数和写入是一样的
fs.appendFile('./座右铭.txt', ',非一日之寒', err => {
  if (err) {
    console.log('追加写入失败');
    return;
  }
  console.log('追加写入成功');
});

// 同步写入
fs.appendFileSync('./座右铭.txt', '\r\n            ——座右铭', err => {
  if (err) {
    console.log('追加写入失败');
    return;
  }
  console.log('追加写入成功');
})

// writeFile也可以通过配置对象实现追加写入
fs.writeFile('./座右铭.txt', '\r\nCSDN@卿言卿语', { flag: 'a' }, err => {
  if (err) {
    console.log('追加写入失败');
    return;
  }
  console.log('追加写入成功');
})