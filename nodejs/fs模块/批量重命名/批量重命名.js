const fs = require('fs');
fs.readdir('../文件的写入', (err, data) => {
  if (err) {
    console.log('读取失败');
    return;
  }
  console.log(data);
})