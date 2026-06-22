import request from '@/utils/request'

// 查询全部班级
export const queryAllApi = () => request.get('/clazzs/list')


// 分页查询表格数据
//export const pageClazzApi = (params) => request.get('/clazzs', { params })
export const pageClazzApi = (page, pageSize, name, begin, end) => request.get("/clazzs", { params: { page, pageSize, name, begin, end } })

// 添加班级
export const addClazzApi = (data) => request.post('/clazzs', data)

// 根据ID查询
export const queryInfoApi = (id) => request.get(`/clazzs/${id}`)

// 修改班级
export const updateClazzApi = (data) => request.put('/clazzs', data)

// 删除班级
export const deleteClazzApi = (id) => request.delete(`/clazzs?id=${id}`)