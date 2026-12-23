// 本文件是该工具包的唯一出口
// 作用是将众多工具引入到这个出口，以便于其他文件只需引入该文件即可
const { getArraySum } = require('./lib/arr.js')
const { checkUser, checkPwd } = require('./lib/str.js')

// 统一导出
module.exports = {
  getArraySum,
  checkPwd,
  checkUser
}