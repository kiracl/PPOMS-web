<template>
  <div class="app-wrapper">
    <div class="sidebar-container">
      <el-menu
        active-text-color="#409eff"
        background-color="#304156"
        text-color="#bfcbd9"
        :default-active="$route.path"
        router
      >
        <el-menu-item index="/dashboard">
          <el-icon><Odometer /></el-icon>
          <span>Dashboard</span>
        </el-menu-item>
         <el-sub-menu index="/system">
          <template #title>
            <el-icon><Setting /></el-icon>
            <span>System</span>
          </template>
          <el-menu-item index="/system/user">User</el-menu-item>
          <el-menu-item index="/system/role">Role</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </div>
    <div class="main-container">
        <div class="navbar">
            <div class="right-menu">
                <el-dropdown>
                    <span class="el-dropdown-link">
                    Admin <el-icon class="el-icon--right"><arrow-down /></el-icon>
                    </span>
                    <template #dropdown>
                    <el-dropdown-menu>
                        <el-dropdown-item @click="handleLogout">Logout</el-dropdown-item>
                    </el-dropdown-menu>
                    </template>
                </el-dropdown>
            </div>
        </div>
        <div class="app-main">
            <router-view />
        </div>
        <AiAssistant />
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'
import AiAssistant from '@/components/AiAssistant/index.vue'

const router = useRouter()
const userStore = useUserStore()

const handleLogout = () => {
    userStore.logout()
    router.push('/login')
}
</script>

<style scoped lang="scss">
.app-wrapper {
  display: flex;
  height: 100%;
  width: 100%;
  
  .sidebar-container {
    width: 210px;
    height: 100%;
    background-color: #304156;
    overflow-y: auto;
    
    .el-menu {
        border-right: none;
    }
  }

  .main-container {
    flex: 1;
    display: flex;
    flex-direction: column;
    overflow: hidden;
    
    .navbar {
        height: 50px;
        border-bottom: 1px solid #dcdfe6;
        background: #fff;
        display: flex;
        align-items: center;
        justify-content: flex-end;
        padding-right: 20px;
        
        .el-dropdown-link {
            cursor: pointer;
            display: flex;
            align-items: center;
        }
    }
    
    .app-main {
        flex: 1;
        padding: 20px;
        overflow-y: auto;
    }
  }
}
</style>
