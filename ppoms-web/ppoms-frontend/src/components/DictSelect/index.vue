<template>
  <el-select v-model="internalValue" :placeholder="placeholder" :clearable="clearable" :style="{ width: width }">
    <el-option
      v-for="item in options"
      :key="item.dictValue"
      :label="item.dictLabel"
      :value="item.dictValue"
    />
  </el-select>
</template>

<script setup lang="ts">
import { ref, watch, onMounted, computed } from 'vue'
import { getDictDataByType } from '@/api/system/dict'

const props = defineProps({
  modelValue: {
    type: [String, Number],
    default: ''
  },
  dictType: {
    type: String,
    required: true
  },
  placeholder: {
    type: String,
    default: '请选择'
  },
  clearable: {
    type: Boolean,
    default: true
  },
  width: {
    type: String,
    default: '100%'
  }
})

const emit = defineEmits(['update:modelValue', 'change'])

const options = ref<any[]>([])

const internalValue = computed({
  get: () => props.modelValue,
  set: (val) => {
    emit('update:modelValue', val)
    emit('change', val)
  }
})

onMounted(async () => {
  if (props.dictType) {
    const res = await getDictDataByType(props.dictType)
    options.value = res.data
  }
})
</script>
