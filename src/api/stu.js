import request from "@/utils/request";

//查询学员列表数据
export const queryPageApi = (name, gender, begin, end, page, pageSize) =>
    request.get(`/students?name=${name}&gender=${gender}&begin=${begin}&end=${end}&page=${page}&pageSize=${pageSize}`)

//新增
export const addApi = (student) => request.post('/studens', student);

//根据ID查询
export const queryInfoApi = (id) => request.get(`/students/${id}`);

//修改
export const updateApi = (student) => request.put('/students', student);

//删除
export const deleteApi = (ids) => request.delete(`/students?ids=${ids}`);