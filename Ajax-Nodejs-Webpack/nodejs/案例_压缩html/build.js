const fs = require('fs');
const path = require('path');

fs.readFile(path.join(__dirname, './index.html'), (err, data) => {
  if (err) {
    console.log(err);
    return;
  }
  const htmlstr = data.toString()
  const resulthtml = htmlstr.replace(/[\r\n]/g, '')
  fs.writeFile(path.join(__dirname, './index_zip.html'), resulthtml, (err, data) => {
    if (err) {
      console.log(err);
      return;
    }
    console.log('写入成功')
  })
})