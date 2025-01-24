/**
 * 目标1：渲染图书列表
 *  1.1 获取数据
 *  1.2 渲染数据
 */

// 封装获取并渲染图书列表的函数
const creator = 'Rocket'
function getBookList() {
  // 获取数据
  axios({
    url: 'http://hmajax.itheima.net/api/books',
    params: {
      creator
    }
  }).then(result => {
    const booklist = result.data.data
    // console.log(booklist);
    const htmlStr = booklist.map((item, index) => {
      return `<tr>
          <td>${index + 1}</td>
          <td>${item.bookname}</td>
          <td>${item.author}</td>
          <td>${item.publisher}</td>
          <td data-id=${item.id}>
            <span class="del">删除</span>
            <span class="edit">编辑</span>
          </td>
        </tr>`
    }).join('')
    // console.log(htmlStr);
    document.querySelector('.list').innerHTML = htmlStr
  })
}
getBookList()


// 添加功能
const addModalDom = document.querySelector('.add-modal')
const addModal = new bootstrap.Modal(addModalDom)

document.querySelector('.add-btn').addEventListener('click', () => {
  const bookobj = serialize(document.querySelector('.add-form'), { hash: true, empty: true })
  axios({
    url: 'http://hmajax.itheima.net/api/books',
    method: 'post',
    data: {
      ...bookobj,
      creator
    }
  }).then(result => {
    console.log(result)
    // 渲染
    getBookList()
    // 重置表单
    document.querySelector('.add-form').reset()
    // 隐藏表单
    addModal.hide()
  })
})

// 删除功能
// 事件委托绑定点击事件
document.querySelector('.list').addEventListener('click', e => {
  if (e.target.classList.contains('del')) {
    const theid = e.target.parentNode.dataset.id
    axios({
      url: `http://hmajax.itheima.net/api/books/${theid}`,
      method: 'delete'
    }).then(() => {
      getBookList()
    })
  }
})


// 编辑图书
const editDom = document.querySelector('.edit-modal')
const editModal = new bootstrap.Modal(editDom)

document.querySelector('.list').addEventListener('click', e => {
  if (e.target.classList.contains('edit')) {
    const theid = e.target.parentNode.dataset.id
    axios({
      url: `http://hmajax.itheima.net/api/books/${theid}`
    }).then(result => {
      // document.querySelector('.edit-form .bookname').value = result.data.data.bookname
      // document.querySelector('.edit-form .author').value = result.data.data.author
      // document.querySelector('.edit-form .publisher').value = result.data.data.publisher

      // 方法二：
      const keys = Object.keys(result.data.data)
      keys.forEach(key => {
        document.querySelector(`.edit-form .${key}`).value = result.data.data[key]
      })
    })
    editModal.show()
  }
})
document.querySelector('.edit-btn').addEventListener('click', () => {
  const editForm = document.querySelector('.edit-form')
  const { id, bookname, author, publisher } = serialize(editForm, { hash: true, empty: true })
  axios({
    url: `http://hmajax.itheima.net/api/books/${id}`,
    method: 'put',
    data: {
      bookname,
      author,
      publisher,
      creator
    }
  }).then(() => {
    getBookList()
    editModal.hide()
  })
})