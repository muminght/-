import request from "@/utils/request";

//查询教师列表数据
export const queryPageApi = (name, gender, begin, end, page, pageSize) =>
    request.get(`/teachers?name=${name}&gender=${gender}&begin=${begin}&end=${end}&page=${page}&pageSize=${pageSize}`)
//查询全部教师（不分页，用于下拉选择）
export const queryAllApi = () => request.get('/teachers/all')

//新增
export const addApi = (teacher) => request.post('/teachers', teacher);

//根据ID查询
export const queryInfoApi = (id) => request.get(`/teachers/${id}`);

//修改
export const updateApi = (teacher) => request.put('/teachers', teacher);

//删除
export const deleteApi = (ids) => request.delete(`/teachers?ids=${ids}`);