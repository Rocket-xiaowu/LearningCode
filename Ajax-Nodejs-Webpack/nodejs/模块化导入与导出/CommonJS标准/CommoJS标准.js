// 导出是module.exports={}
// 导入是require('模块名或路径')
// 内置模块使用模块名（fs，http，path等）
// 自定义的模块使用路径

// 导入
const obj = require('./until')
console.log(obj)

// 使用
const result = obj.arraySum([5, 4, 3, 2, 1])
console.log(result)