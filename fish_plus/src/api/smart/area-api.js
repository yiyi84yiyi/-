import { getRequest } from '/src/lib/axios';

/**
 * 养殖区接口
 * 后端已经实现：GET /api/pool/areaList
 */
export const areaApi = {
    getList() {
        return getRequest('/api/pool/areaList');
    },
};