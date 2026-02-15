<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>部门管理</span>
          <el-button type="primary" @click="handleAdd()">新增部门</el-button>
        </div>
      </template>

      <el-table
        v-loading="loading"
        :data="deptList"
        row-key="id"
        default-expand-all
        :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
      >
        <el-table-column prop="deptName" label="部门名称" min-width="200" />
        <el-table-column prop="orderNum" label="排序" width="100" />
        <el-table-column prop="leader" label="负责人" width="150" />
        <el-table-column prop="phone" label="联系电话" width="150" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
              {{ scope.row.status === 1 ? '正常' : '停用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="250" align="center">
          <template #default="scope">
            <el-button link type="primary" @click="handleUpdate(scope.row)">修改</el-button>
            <el-button link type="primary" @click="handleAdd(scope.row)">新增下级</el-button>
            <el-button link type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 添加或修改部门对话框 -->
    <el-dialog :title="title" v-model="open" width="600px" append-to-body>
      <el-form ref="deptRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="上级部门" prop="parentId">
          <el-tree-select
            v-model="form.parentId"
            :data="deptOptions"
            :props="{ value: 'id', label: 'deptName', children: 'children' }"
            value-key="id"
            placeholder="选择上级部门"
            check-strictly
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="部门名称" prop="deptName">
          <el-input v-model="form.deptName" placeholder="请输入部门名称" />
        </el-form-item>
        <el-form-item label="显示排序" prop="orderNum">
          <el-input-number v-model="form.orderNum" controls-position="right" :min="0" />
        </el-form-item>
        <el-form-item label="负责人" prop="leader">
          <el-input v-model="form.leader" placeholder="请输入负责人" maxlength="20" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入联系电话" maxlength="11" />
        </el-form-item>
        <el-form-item label="部门状态">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">正常</el-radio>
            <el-radio :label="0">停用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, nextTick } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { getDeptList, addDept, updateDept, deleteDept } from '@/api/system/dept';
import { handleTree } from '@/utils/tree';

const loading = ref(true);
const deptList = ref<any[]>([]);
const deptOptions = ref<any[]>([]);
const open = ref(false);
const title = ref("");
const deptRef = ref();

const form = reactive<any>({
  id: undefined,
  parentId: 0,
  deptName: undefined,
  orderNum: 0,
  leader: undefined,
  phone: undefined,
  status: 1
});

const rules = {
  parentId: [{ required: true, message: "上级部门不能为空", trigger: "blur" }],
  deptName: [{ required: true, message: "部门名称不能为空", trigger: "blur" }],
  orderNum: [{ required: true, message: "显示排序不能为空", trigger: "blur" }]
};

function getList() {
  loading.value = true;
  getDeptList().then(response => {
    deptList.value = handleTree(response.data);
    loading.value = false;
  });
}

function reset() {
  form.id = undefined;
  form.parentId = 0;
  form.deptName = undefined;
  form.orderNum = 0;
  form.leader = undefined;
  form.phone = undefined;
  form.status = 1;
}

function cancel() {
  open.value = false;
  reset();
}

function handleAdd(row?: any) {
  reset();
  if (row != undefined) {
    form.parentId = row.id;
  }
  open.value = true;
  title.value = "添加部门";
  getDeptList().then(response => {
    deptOptions.value = handleTree(response.data);
  });
}

function handleUpdate(row: any) {
  reset();
  form.id = row.id;
  form.parentId = row.parentId;
  form.deptName = row.deptName;
  form.orderNum = row.orderNum;
  form.leader = row.leader;
  form.phone = row.phone;
  form.status = row.status;
  
  open.value = true;
  title.value = "修改部门";
  getDeptList().then(response => {
    deptOptions.value = handleTree(response.data);
  });
}

function submitForm() {
  deptRef.value.validate((valid: boolean) => {
    if (valid) {
      if (form.id != undefined) {
        updateDept(form).then(() => {
          ElMessage.success("修改成功");
          open.value = false;
          getList();
        });
      } else {
        addDept(form).then(() => {
          ElMessage.success("新增成功");
          open.value = false;
          getList();
        });
      }
    }
  });
}

function handleDelete(row: any) {
  ElMessageBox.confirm('是否确认删除名称为"' + row.deptName + '"的数据项?', "警告", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning"
  }).then(function() {
    return deleteDept(row.id);
  }).then(() => {
    getList();
    ElMessage.success("删除成功");
  });
}

onMounted(() => {
  getList();
});
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
