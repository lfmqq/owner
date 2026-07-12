export const sourceChartOption = {
  color: ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de'],
  tooltip: { trigger: 'item' },
  legend: { left: 8, top: 10, orient: 'vertical', itemWidth: 18, itemHeight: 10 },
  series: [
    {
      type: 'pie',
      radius: ['0%', '58%'],
      center: ['55%', '56%'],
      label: { color: '#3f4655' },
      data: [
        { value: 335, name: '直接访问' },
        { value: 180, name: '邮件营销' },
        { value: 128, name: '联盟广告' },
        { value: 90, name: '视频广告' },
        { value: 450, name: '搜索引擎' }
      ]
    }
  ]
}

export const activeChartOption = {
  color: ['#5470c6'],
  tooltip: { trigger: 'axis' },
  grid: { left: 48, right: 24, top: 24, bottom: 36 },
  xAxis: {
    type: 'category',
    data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日'],
    axisTick: { show: false }
  },
  yAxis: {
    type: 'value',
    splitLine: { lineStyle: { color: '#e6ebf2' } }
  },
  series: [
    {
      type: 'bar',
      barWidth: 42,
      data: [13000, 34000, 26200, 12100, 24500, 1300, 1600]
    }
  ]
}

export const salesChartOption = {
  color: ['#5470c6', '#91cc75'],
  tooltip: { trigger: 'axis' },
  legend: { top: 6, data: ['预计', '实际'] },
  grid: { left: 50, right: 24, top: 52, bottom: 42 },
  xAxis: {
    type: 'category',
    boundaryGap: false,
    data: ['一月', '二月', '三月', '四月', '五月', '六月', '七月', '八月', '九月', '十月', '十一月', '十二月']
  },
  yAxis: {
    type: 'value',
    splitLine: { lineStyle: { color: '#e6ebf2' } }
  },
  series: [
    {
      name: '预计',
      type: 'line',
      smooth: true,
      symbolSize: 7,
      data: [100, 118, 160, 132, 104, 154, 164, 112, 162, 184, 116, 122]
    },
    {
      name: '实际',
      type: 'line',
      smooth: true,
      symbolSize: 7,
      data: [118, 80, 90, 152, 160, 140, 144, 250, 132, 55, 98, 122]
    }
  ]
}
