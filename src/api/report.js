import request from '@/utils/request'
// 教师统计
export const getTeacherStat = () => request({ url: '/teacher/stat', method: 'GET' })
// 学员统计
export const getStuStat = () => request({ url: '/student/stat', method: 'GET' })
// 日志统计
export const getLogStat = () => request({ url: '/log/stat', method: 'GET' })