const fs = require('fs');

// 调用unlink方法
fs.unlink('./文件的写入/座右铭.txt', err => {
  if (err) {
    console.log('操作失败');
    return;
  }
  console.log('操作成功');
});

// 调用rm方法
fs.rm('./文件的写入/静夜思.txt', err => {
  if (err) {
    console.log('操作失败');
    return;
  }
  console.log('操作成功');
})