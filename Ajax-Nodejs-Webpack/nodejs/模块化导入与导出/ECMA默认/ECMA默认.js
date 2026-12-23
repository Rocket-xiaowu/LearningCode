//导出使用export default{}
// 导入使用import变量名 from '模块或路径'

// 由于nodejs默认是CommonJS标准，所以要切换为ECMAScript标准
// 新建package.json文件，配置对象
import obj from './until.js'
console.log(obj)
const result = obj.arraySum([5, 4, 3, 2, 1])
console.log(result)