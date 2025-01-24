// 校验用户名和密码长度的函数
const checkUserName = username => username.length >= 8
const checkPassword = password => password.length >= 6

// 导出
module.exports = {
  checkUser: checkUserName,
  checkPwd: checkPassword
}