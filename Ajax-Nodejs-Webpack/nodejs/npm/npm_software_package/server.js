// 需求：使用dayjs软件包来格式化日期时间
const dayjs = require('dayjs')
const nowdatestr = dayjs().format('YYYY-MM-DD')
console.log(nowdatestr)