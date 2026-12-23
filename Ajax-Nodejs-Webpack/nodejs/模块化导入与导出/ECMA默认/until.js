const baseURL = 'http://hmajax.itheima.net'
const getArraySum = arr => arr.reduce((sum, item) => sum += item, 0)

// ECMAScript默认语法
export default {
  url: baseURL,
  arraySum: getArraySum
}