// 直接导入包，默认找index.js，没有是会找package.json中main指定的文件
const obj = require('./utils')
console.log(obj.getArraySum([5, 4, 3, 2, 1]))