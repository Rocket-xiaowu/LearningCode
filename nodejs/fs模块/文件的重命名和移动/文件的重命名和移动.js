const fs = require('fs');

// 调用rename方法
fs.rename('../文件的写入/座右铭.txt', './文件的写入/论语.txt', err => {
  if (err) {
    console.log('操作失败');
    return;
  }
  console.log('操作成功');
});

// 文件的移动,两个路径不一样
fs.rename('../文件的写入/论语.txt', './论语.txt', err => {
  if (err) {
    console.log('操作失败');
    return;
  }
  console.log('操作成功');
});