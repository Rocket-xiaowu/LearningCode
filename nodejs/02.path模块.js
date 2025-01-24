// 因为mac系统路径是斜线分割，windows是反斜线分割
// 可以使用path模块解决
const fs = require('fs');
const path = require('path');

// 绝对路径__dirname(当前文件的所在文件夹)
console.log(path.join(__dirname, './座右铭.txt'));
fs.readFile(path.join(__dirname, './座右铭.txt'), (err, data) => {
  if (err) console.log(err);
  else console.log(data.toString());
});