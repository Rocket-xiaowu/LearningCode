import { stat } from 'fs';
stat('../视频.mp4', (err, data) => {
  if (err) {
    console.log('操作失败')
    return;
  }
  console.log(data);
  // 查看是否为文件
  console.log(data.isFile());
  // 查看是否为文件夹
  console.log(data.isDirectory);
})