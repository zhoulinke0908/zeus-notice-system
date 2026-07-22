import axios from 'axios'
import { showToast } from 'vant'

const request = axios.create({
  baseURL: '',
  timeout: 10000
})

request.interceptors.response.use(
  (response) => {
    const res = response.data
    if (res.code !== 200) {
      showToast(res.msg || '请求失败')
      return Promise.reject(new Error(res.msg || '请求失败'))
    }
    return res.data
  },
  (error) => {
    showToast('网络异常，请稍后重试')
    return Promise.reject(error)
  }
)

export default request
