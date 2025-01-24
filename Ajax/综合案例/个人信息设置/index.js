/**
 * 目标1：信息渲染
 *  1.1 获取用户的数据
 *  1.2 回显数据到标签上
 * */
// 渲染信息
axios({
  url: 'http://hmajax.itheima.net/api/settings',
  params: {
    creator: 'Rocket'
  }
}).then(result => {
  const userobj = result.data.data
  Object.keys(userobj).forEach(key => {
    if (key === 'avatar') {
      document.querySelector('.prew').src = userobj[key]
    } else if (key === 'gender') {
      // 0男，1女
      const gRadioList = document.querySelectorAll('.gender')
      gRadioList[userobj[key]].checked = true
    } else {
      document.querySelector(`.${key}`).value = userobj[key]
    }
  })
})

// 头像修改
document.querySelector('.upload').addEventListener('change', e => {
  console.log(e.target.files[0])
  const fd = new FormData()
  fd.append('avatar', e.target.files[0])
  fd.append('creator', 'Rocket')
  axios({
    url: 'http://hmajax.itheima.net/api/avatar',
    method: 'put',
    data: fd
  }).then(result => {
    const imgurl = result.data.data.avatar
    document.querySelector('.prew').src = imgurl
  })
})

// 信息修改
document.querySelector('.submit').addEventListener('click', () => {
  const formDom = document.querySelector('.user-form')
  const formmodal = serialize(formDom, { hash: true, empty: true })
  formmodal.creator = 'Rocket'
  formmodal.gender = +formmodal.gender
  axios({
    url: 'http://hmajax.itheima.net/api/settings',
    method: 'put',
    data: formmodal
  }).then(result => {
    const toastDom = document.querySelector('.my-toast')
    const toastModal = new bootstrap.Toast(toastDom)
    toastModal.show()
  })
})