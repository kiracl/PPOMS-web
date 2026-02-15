<template>
  <div v-if="!item.hidden">
    <!-- Leaf node -->
    <template v-if="!item.children || item.children.length === 0">
      <el-menu-item :index="resolvePath(item.path)">
        <el-icon v-if="item.icon"><component :is="formatIcon(item.icon)" /></el-icon>
        <template #title>
          <span>{{ item.menuName }}</span>
        </template>
      </el-menu-item>
    </template>

    <!-- Submenu -->
    <el-sub-menu v-else :index="resolvePath(item.path)">
      <template #title>
        <el-icon v-if="item.icon"><component :is="formatIcon(item.icon)" /></el-icon>
        <span>{{ item.menuName }}</span>
      </template>
      <SidebarItem
        v-for="child in item.children"
        :key="child.id"
        :item="child"
        :base-path="resolvePath(item.path)"
      />
    </el-sub-menu>
  </div>
</template>

<script setup lang="ts">
// defineProps and defineOptions are compiler macros and should not be imported
// Import self for recursion
import SidebarItem from './SidebarItem.vue'

defineOptions({
  name: 'SidebarItem'
})

const props = defineProps({
  item: {
    type: Object,
    required: true
  },
  basePath: {
    type: String,
    default: ''
  }
})

// Debug log
// console.log('SidebarItem mounted', props.item.menuName, props.basePath)

const formatIcon = (name: string) => {
  if (!name) return ''
  // Convert kebab-case to PascalCase
  return name.split('-').map(part => part.charAt(0).toUpperCase() + part.slice(1)).join('')
}

const resolvePath = (routePath: string) => {
  if (!routePath) return ''
  if (routePath.startsWith('http')) {
    return routePath
  }
  if (routePath.startsWith('/')) {
    return routePath
  }
  
  // Clean base path
  let base = props.basePath
  if (base.endsWith('/')) {
    base = base.slice(0, -1)
  }
  
  // Clean route path
  let path = routePath
  if (path.startsWith('/')) {
    path = path.slice(1)
  }
  
  return `${base}/${path}`
}
</script>
