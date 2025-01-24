const baseURL = 'http://hmajax.itheima.net'
const getArraySum = arr => arr.reduce((sum, item) => sum += item, 0)

// CommonJS标准导出
module.exports = {
  url: baseURL,
  arraySum: getArraySum
}

