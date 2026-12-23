const fs = require('fs');

// 创建文件夹
// fs.mkdir('./html', err => {
//   if (err) {
//     console.log('创建失败');
//     return;
//   }
//   console.log('创建成功');
// })

// 递归创建
// fs.mkdir('./a/b/c', { recursive: true }, err => {
//   if (err) {
//     console.log('创建失败');
//     return;
//   }
//   console.log('创建成功');
// })


// 文件夹的读取
fs.readdir('../文件的写入', (err, data) => {
  if (err) {
    console.log('读取失败');
    return;
  }
  console.log(data);
})


// 删除文件夹，使用rm删除效果一样
// fs.rmdir('./html', err => {
//   if (err) {
//     console.log('删除失败');
//     return;
//   }
//   console.log('删除成功');
// })

// 递归删除
// fs.rmdir('./a', { recursive: true }, err => {
//   if (err) {
//     console.log('删除失败');
//     return;
//   }
//   console.log('删除成功');
// })