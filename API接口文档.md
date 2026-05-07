# 智慧餐饮管理系统 - API接口文档

## 📋 **接口说明**

### **基础信息**
- **Base URL**: `http://localhost:8080`
- **数据格式**: JSON
- **字符编码**: UTF-8
- **统一返回格式**:
```json
{
  "code": 200,      // 状态码：200成功，500失败
  "msg": "success", // 提示信息
  "data": {}        // 返回数据
}
```

---

## 🔐 **1. 用户登录接口**

### **1.1 用户登录**
- **接口路径**: `/user/login`
- **请求方式**: `POST`
- **Content-Type**: `application/json`

**请求参数（Body）:**
```json
{
  "username": "admin",
  "password": "123456"
}
```

**返回示例（成功）:**
```json
{
  "code": 200,
  "msg": "success",
  "data": {
    "id": 1,
    "username": "admin",
    "realName": "系统管理员",
    "role": "admin",
    "status": 1
  }
}
```

**返回示例（失败）:**
```json
{
  "code": 500,
  "msg": "用户名或密码错误",
  "data": null
}
```

**前端调用示例:**
```javascript
layui.$.ajax({
    url: '/user/login',
    type: 'POST',
    contentType: 'application/json',
    data: JSON.stringify({
        username: 'admin',
        password: '123456'
    }),
    success: function(result) {
        if (result.code === 200) {
            sessionStorage.setItem('currentUser', JSON.stringify(result.data));
            window.location.href = '/index';
        } else {
            layer.msg(result.msg);
        }
    }
});
```

---

## 🍽️ **2. 菜品管理接口**

### **2.1 查询菜品列表**
- **接口路径**: `/food/list`
- **请求方式**: `GET`

**返回示例:**
```json
{
  "code": 200,
  "msg": "success",
  "data": [
    {
      "id": 1,
      "name": "宫保鸡丁",
      "categoryId": 1,
      "price": 38.00,
      "imageUrl": "/uploads/1234567890.jpg",
      "status": 1,
      "description": "经典川菜"
    },
    {
      "id": 2,
      "name": "麻婆豆腐",
      "categoryId": 1,
      "price": 22.00,
      "imageUrl": "/uploads/1234567891.jpg",
      "status": 1,
      "description": "四川名菜"
    }
  ]
}
```

**前端调用示例:**
```javascript
layui.$.get('/food/list', function(result) {
    if (result.code === 200) {
        console.log('菜品列表:', result.data);
        // 渲染表格
    }
});
```

---

### **2.2 新增菜品**
- **接口路径**: `/food/add`
- **请求方式**: `POST`
- **Content-Type**: `application/json`

**请求参数（Body）:**
```json
{
  "name": "红烧肉",
  "categoryId": 2,
  "price": 45.00,
  "imageUrl": "/uploads/1234567892.jpg",
  "status": 1,
  "description": "肥而不腻"
}
```

**返回示例:**
```json
{
  "code": 200,
  "msg": "添加成功",
  "data": null
}
```

**前端调用示例:**
```javascript
layui.$.ajax({
    url: '/food/add',
    type: 'POST',
    contentType: 'application/json',
    data: JSON.stringify({
        name: '红烧肉',
        categoryId: 2,
        price: 45.00,
        imageUrl: '/uploads/1234567892.jpg',
        status: 1,
        description: '肥而不腻'
    }),
    success: function(result) {
        if (result.code === 200) {
            layer.msg('添加成功');
            // 刷新表格
        }
    }
});
```

---

### **2.3 更新菜品**
- **接口路径**: `/food/update`
- **请求方式**: `PUT`
- **Content-Type**: `application/json`

**请求参数（Body）:**
```json
{
  "id": 1,
  "name": "宫保鸡丁（改良版）",
  "categoryId": 1,
  "price": 42.00,
  "imageUrl": "/uploads/1234567890.jpg",
  "status": 1,
  "description": "经典川菜，口味改良"
}
```

---

### **2.4 删除菜品**
- **接口路径**: `/food/delete/{id}`
- **请求方式**: `DELETE`

**示例**: `DELETE /food/delete/1`

---

### **2.5 根据ID查询菜品**
- **接口路径**: `/food/{id}`
- **请求方式**: `GET`

**示例**: `GET /food/1`

---

### **2.6 根据分类查询菜品**
- **接口路径**: `/food/category/{categoryId}`
- **请求方式**: `GET`

**示例**: `GET /food/category/1`

---

## 🪑 **3. 餐桌管理接口**

### **3.1 查询餐桌列表**
- **接口路径**: `/table/list`
- **请求方式**: `GET`

**返回示例:**
```json
{
  "code": 200,
  "msg": "success",
  "data": [
    {
      "id": 1,
      "tableNumber": "A01",
      "capacity": 4,
      "status": "free"
    },
    {
      "id": 2,
      "tableNumber": "A02",
      "capacity": 6,
      "status": "occupied"
    },
    {
      "id": 3,
      "tableNumber": "B01",
      "capacity": 8,
      "status": "maintenance"
    }
  ]
}
```

**状态说明:**
- `free`: 空闲
- `occupied`: 占用
- `maintenance`: 维护中

**前端调用示例:**
```javascript
layui.$.get('/table/list', function(result) {
    if (result.code === 200) {
        console.log('餐桌列表:', result.data);
    }
});
```

---

### **3.2 新增餐桌**
- **接口路径**: `/table/add`
- **请求方式**: `POST`
- **Content-Type**: `application/json`

**请求参数（Body）:**
```json
{
  "tableNumber": "C01",
  "capacity": 4,
  "status": "free"
}
```

---

### **3.3 更新餐桌**
- **接口路径**: `/table/update`
- **请求方式**: `PUT`
- **Content-Type**: `application/json`

**请求参数（Body）:**
```json
{
  "id": 1,
  "tableNumber": "A01",
  "capacity": 6,
  "status": "free"
}
```

---

### **3.4 删除餐桌**
- **接口路径**: `/table/delete/{id}`
- **请求方式**: `DELETE`

**示例**: `DELETE /table/delete/1`

---

## 📝 **4. 订单管理接口**

### **4.1 创建订单** ⭐核心接口
- **接口路径**: `/order/create`
- **请求方式**: `POST`
- **Content-Type**: `application/json`

**请求参数（Body）:**
```json
{
  "tableId": 1,
  "totalAmount": 128.00,
  "orderStatus": "unpaid",
  "payMethod": null,
  "details": [
    {
      "foodId": 1,
      "quantity": 2,
      "unitPrice": 38.00
    },
    {
      "foodId": 2,
      "quantity": 1,
      "unitPrice": 22.00
    },
    {
      "foodId": 3,
      "quantity": 1,
      "unitPrice": 45.00
    }
  ]
}
```

**说明:**
- `tableId`: 餐桌ID
- `totalAmount`: 订单总金额（自动计算）
- `orderStatus`: 订单状态（unpaid/paid/completed）
- `details`: 订单明细数组
  - `foodId`: 菜品ID
  - `quantity`: 数量
  - `unitPrice`: 单价

**返回示例:**
```json
{
  "code": 200,
  "msg": "创建订单成功",
  "data": null
}
```

**业务逻辑:**
1. 生成订单编号（ORD + 时间戳）
2. 保存订单主表
3. 批量保存订单明细
4. 更新餐桌状态为"occupied"
5. 使用事务保证数据一致性

**前端调用示例:**
```javascript
// 假设已选择餐桌和菜品
var orderData = {
    tableId: selectedTableId,
    totalAmount: totalAmount,
    orderStatus: 'unpaid',
    details: selectedFoods.map(function(food) {
        return {
            foodId: food.id,
            quantity: food.quantity,
            unitPrice: food.price
        };
    })
};

layui.$.ajax({
    url: '/order/create',
    type: 'POST',
    contentType: 'application/json',
    data: JSON.stringify(orderData),
    success: function(result) {
        if (result.code === 200) {
            layer.msg('订单创建成功');
            // 刷新订单列表
        }
    }
});
```

---

### **4.2 查询订单列表**
- **接口路径**: `/order/list`
- **请求方式**: `GET`

**返回示例:**
```json
{
  "code": 200,
  "msg": "success",
  "data": [
    {
      "id": 1,
      "orderNo": "ORD1714982400000",
      "tableId": 1,
      "totalAmount": 128.00,
      "orderStatus": "paid",
      "payMethod": "wechat",
      "payTime": "2026-05-06 18:30:00",
      "createTime": "2026-05-06 18:20:00"
    },
    {
      "id": 2,
      "orderNo": "ORD1714982500000",
      "tableId": 2,
      "totalAmount": 88.00,
      "orderStatus": "unpaid",
      "payMethod": null,
      "payTime": null,
      "createTime": "2026-05-06 18:35:00"
    }
  ]
}
```

**订单状态说明:**
- `unpaid`: 待支付
- `paid`: 已支付
- `completed`: 已完成

**支付方式说明:**
- `wechat`: 微信支付
- `alipay`: 支付宝
- `cash`: 现金

**前端调用示例:**
```javascript
layui.$.get('/order/list', function(result) {
    if (result.code === 200) {
        console.log('订单列表:', result.data);
        // 渲染订单表格
    }
});
```

---

### **4.3 根据ID查询订单**
- **接口路径**: `/order/{id}`
- **请求方式**: `GET`

**示例**: `GET /order/1`

---

### **4.4 根据订单号查询**
- **接口路径**: `/order/no/{orderNo}`
- **请求方式**: `GET`

**示例**: `GET /order/no/ORD1714982400000`

---

### **4.5 更新订单状态**
- **接口路径**: `/order/status/{id}/{orderStatus}`
- **请求方式**: `PUT`

**示例**: 
- 支付订单: `PUT /order/status/1/1`
- 完成订单: `PUT /order/status/1/2`

**状态值说明:**
- `0`: 待支付
- `1`: 已支付
- `2`: 已完成

---

### **4.6 更新订单（加菜）** ⭐核心接口
- **接口路径**: `/order/update`
- **请求方式**: `PUT`
- **Content-Type**: `application/json`

**请求参数（Body）:**
```json
{
  "id": 1,
  "totalAmount": 168.00
}
```

**说明:**
- 用于加菜后更新订单总金额
- MyBatis动态SQL只更新非null字段

**返回示例:**
```json
{
  "code": 200,
  "msg": "更新成功",
  "data": null
}
```

**前端调用示例（加菜功能）:**
```javascript
// 加菜后重新计算总金额
var newTotalAmount = currentTotal + addedFoodPrice;

layui.$.ajax({
    url: '/order/update',
    type: 'PUT',
    contentType: 'application/json',
    data: JSON.stringify({
        id: orderId,
        totalAmount: newTotalAmount
    }),
    success: function(result) {
        if (result.code === 200) {
            layer.msg('加菜成功');
            // 刷新订单详情
        }
    }
});
```

---

### **4.7 删除订单**
- **接口路径**: `/order/delete/{id}`
- **请求方式**: `DELETE`

**示例**: `DELETE /order/delete/1`

---

## 💰 **5. 支付记录接口**

### **5.1 查询支付记录列表**
- **接口路径**: `/payRecord/list`
- **请求方式**: `GET`

**返回示例:**
```json
{
  "code": 200,
  "msg": "success",
  "data": [
    {
      "id": 1,
      "orderId": 1,
      "amount": 128.00,
      "payMethod": "wechat",
      "transactionNo": "WX20260506183000001",
      "payTime": "2026-05-06 18:30:00",
      "status": "success"
    },
    {
      "id": 2,
      "orderId": 2,
      "amount": 88.00,
      "payMethod": "alipay",
      "transactionNo": "ALIPAY20260506183500001",
      "payTime": "2026-05-06 18:35:00",
      "status": "success"
    }
  ]
}
```

**前端调用示例:**
```javascript
layui.$.get('/payRecord/list', function(result) {
    if (result.code === 200) {
        console.log('支付记录:', result.data);
        // 渲染收银结算页面
    }
});
```

---

### **5.2 根据订单ID查询支付记录**
- **接口路径**: `/payRecord/order/{orderId}`
- **请求方式**: `GET`

**示例**: `GET /payRecord/order/1`

---

### **5.3 添加支付记录**
- **接口路径**: `/payRecord/add`
- **请求方式**: `POST`
- **Content-Type**: `application/json`

**请求参数（Body）:**
```json
{
  "orderId": 1,
  "amount": 128.00,
  "payMethod": "wechat",
  "transactionNo": "WX20260506183000001",
  "status": "success"
}
```

**说明:**
- 通常在订单支付时由后端自动创建
- 前端一般不需要手动调用

---

### **5.4 更新支付记录**
- **接口路径**: `/payRecord/update`
- **请求方式**: `PUT`
- **Content-Type**: `application/json`

---

### **5.5 删除支付记录**
- **接口路径**: `/payRecord/delete/{id}`
- **请求方式**: `DELETE`

---

## 📤 **6. 文件上传接口**

### **6.1 上传图片**
- **接口路径**: `/upload/image`
- **请求方式**: `POST`
- **Content-Type**: `multipart/form-data`

**请求参数（Form Data）:**
- `file`: 图片文件（jpg/png/gif，最大10MB）

**返回示例（成功）:**
```json
{
  "code": 200,
  "msg": "上传成功",
  "data": "/uploads/1714982400000_abc123.jpg"
}
```

**返回示例（失败）:**
```json
{
  "code": 500,
  "msg": "文件大小超出限制（最大10MB）",
  "data": null
}
```

**前端调用示例（Layui Upload）:**
```javascript
layui.use('upload', function(){
    var upload = layui.upload;
    
    upload.render({
        elem: '#uploadBtn',
        url: '/upload/image',
        accept: 'images',
        exts: 'jpg|png|gif',
        size: 10240, // 10MB
        before: function(obj){
            layer.load();
        },
        done: function(res){
            layer.closeAll('loading');
            if(res.code === 200){
                $('#imageUrl').val(res.data);
                $('#preview').attr('src', res.data);
                layer.msg('上传成功');
            } else {
                layer.msg(res.msg);
            }
        },
        error: function(){
            layer.closeAll('loading');
            layer.msg('上传失败');
        }
    });
});
```

---

## 📊 **7. 其他辅助接口**

### **7.1 查询用户列表**
- **接口路径**: `/user/list`
- **请求方式**: `GET`

### **7.2 添加用户**
- **接口路径**: `/user/add`
- **请求方式**: `POST`
- **Content-Type**: `application/json`

**请求参数:**
```json
{
  "username": "zhangsan",
  "password": "123456",
  "realName": "张三",
  "role": "employee",
  "status": 1
}
```

### **7.3 更新用户**
- **接口路径**: `/user/update`
- **请求方式**: `PUT`

### **7.4 删除用户**
- **接口路径**: `/user/delete/{id}`
- **请求方式**: `DELETE`

---

## 🔧 **接口测试工具推荐**

### **1. Postman**
- 下载: https://www.postman.com/
- 使用方法:
  1. 创建Collection
  2. 添加Request
  3. 设置Method、URL、Headers、Body
  4. 点击Send发送请求

### **2. Apifox**
- 在线API调试工具
- 支持自动生成文档

### **3. 浏览器开发者工具**
- F12打开控制台
- Network标签查看请求
- Console执行JavaScript测试

---

## 📝 **接口调用注意事项**

### **1. 跨域问题**
- 本项目前后端在同一域名下，无跨域问题
- 如需跨域，需在Controller添加`@CrossOrigin`注解

### **2. Session管理**
- 登录后用户信息存储在Session中
- 前端通过`sessionStorage`保存用户信息
- 退出登录时清除Session和sessionStorage

### **3. 错误处理**
- 所有接口返回统一格式
- 前端根据`code`判断成功/失败
- `code=200`表示成功
- `code=500`表示失败，`msg`包含错误信息

### **4. 数据验证**
- 前端进行基础验证（必填项、格式等）
- 后端进行业务验证（唯一性、关联性等）
- 双重验证保证数据安全

### **5. RESTful规范**
- GET: 查询数据
- POST: 新增数据
- PUT: 更新数据
- DELETE: 删除数据

---

## 🎯 **典型业务流程示例**

### **流程1：完整点餐流程**

```javascript
// 1. 登录
POST /user/login
Body: { username: "admin", password: "123456" }

// 2. 查询餐桌列表
GET /table/list

// 3. 查询菜品列表
GET /food/list

// 4. 创建订单
POST /order/create
Body: {
    tableId: 1,
    totalAmount: 128.00,
    orderStatus: "unpaid",
    details: [
        { foodId: 1, quantity: 2, unitPrice: 38.00 },
        { foodId: 2, quantity: 1, unitPrice: 22.00 }
    ]
}

// 5. 支付订单（更新状态）
PUT /order/status/1/1

// 6. 创建支付记录
POST /payRecord/add
Body: {
    orderId: 1,
    amount: 128.00,
    payMethod: "wechat",
    transactionNo: "WX...",
    status: "success"
}

// 7. 完成订单
PUT /order/status/1/2
// 此时餐桌状态自动变为"free"
```

### **流程2：加菜流程**

```javascript
// 1. 查询订单详情
GET /order/1

// 2. 添加新菜品到订单明细
POST /orderDetail/add
Body: {
    orderId: 1,
    foodId: 3,
    quantity: 1,
    unitPrice: 45.00
}

// 3. 更新订单总金额
PUT /order/update
Body: {
    id: 1,
    totalAmount: 173.00  // 原128 + 新45
}
```

---

## 📚 **附录：HTTP状态码说明**

| 状态码 | 说明 |
|--------|------|
| 200 | 请求成功 |
| 400 | 请求参数错误 |
| 401 | 未授权（未登录） |
| 403 | 禁止访问（权限不足） |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

---

**文档版本**: v1.0  
**最后更新**: 2026-05-06  
**维护者**: 系统开发团队
