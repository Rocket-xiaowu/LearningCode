// 引入axios
import axios from 'axios'

// axios 公共配置
// 基地址
axios.defaults.baseURL = 'http://geek.itheima.net'

// 请求拦截器
axios.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  token && (config.headers.Authorization = `Bearer ${token}`)
  return config
}, error => {
  return Promise.reject(error)
})

// 响应拦截器
axios.interceptors.response.use(
  response => {
    // 直接返回服务器返回的结果，而不是axios封装后的对象
    return response.data
  }
  , error => {
    // if (error?.response?.status === 401) {
    //   alert('身份验证失败，请重新登录')
    //   localStorage.clear()
    //   location.href = '../login/index.html'
    // }
    return Promise.reject(error)
  }
)

// 导出
export default axios