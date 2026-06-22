import request from '@/utils/request'

// 查询全部学院
export const queryAllApi = () => request.get('/colleges')

// 添加学院
export const addCollegeApi = (data) => request.post('/colleges', data)

// 根据ID查询
export const queryInfoApi = (id) => request.get(`/colleges/${id}`)

// 修改学院
export const updateCollegeApi = (data) => request.put('/colleges', data)

// 删除学院
export const deleteCollegeApi = (id) => request.delete(`/colleges?id=${id}`)

//添加请求函数
export const pageCollegeApi = (page, pageSize, name) => request.get('/colleges/page', { params: { page, pageSize, name } })