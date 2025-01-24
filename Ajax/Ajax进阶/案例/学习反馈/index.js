/**
 * 目标1：完成省市区下拉列表切换
 *  1.1 设置省份下拉菜单数据
 *  1.2 切换省份，设置城市下拉菜单数据，清空地区下拉菜单
 *  1.3 切换城市，设置地区下拉菜单数据
 */

// 1.设置省份下拉菜单数据
axios({
  url: 'http://hmajax.itheima.net/api/province'
}).then(result => {
  document.querySelector('.province').innerHTML = '<option value="">省份</option>' + result.data.list.map(pname => {
    return `<option value="${pname}">${pname}</option>`
  }).join('')

})

// 切换省份，渲染城市
document.querySelector('.province').addEventListener('change', async e => {
  const result = await axios({ url: 'http://hmajax.itheima.net/api/city', params: { pname: e.target.value } })
  document.querySelector('.city').innerHTML = '<option value="">城市</option>' + result.data.list.map(cname => `<option value="${cname}">${cname}</option>`).join('')
  // 清空地区数据
  document.querySelector('.area').innerHTML = '<option value="">地区</option>'
})

// 切换城市，渲染地区
document.querySelector('.city').addEventListener('change', async e => {
  const result = await axios({ url: 'http://hmajax.itheima.net/api/area', params: { pname: document.querySelector('.province').value, cname: e.target.value } })
  document.querySelector('.area').innerHTML = '<option value="">地区</option>' + result.data.list.map(aname => `<option value="${aname}">${aname}</option>`).join('')
})

// 提交数据
document.querySelector('.submit').addEventListener('click', async () => {
  const form = document.querySelector('.info-form')
  const data = serialize(form, { hash: true, empty: true })
  try {
    const result = await axios({
      url: 'http://hmajax.itheima.net/api/feedback',
      method: 'post',
      data
    })
    alert(result.data.message)
  } catch (error) {
    alert(error.response.data.message)
  }
})