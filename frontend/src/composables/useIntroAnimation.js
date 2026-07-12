import { animate, createTimeline, stagger } from 'animejs'
import { nextTick } from 'vue'

// 创建首页入场和离场动画控制器，返回播放入场与离场动画的方法。
export function useIntroAnimation() {
  // 播放首页入场动画，等待 DOM 渲染后按背景、标题、进度和按钮顺序呈现。
  async function playIntro() {
    await nextTick()

    // 背景装饰持续旋转，保持首屏视频背景上的轻量动态层次。
    animate('.intro-orbit', {
      rotate: '1turn',
      duration: 9000,
      loop: true,
      ease: 'linear'
    })

    animate('.intro-chip', {
      y: [-5, 5],
      rotate: [-2, 2],
      duration: 1800,
      alternate: true,
      loop: true,
      delay: stagger(180),
      ease: 'inOutSine'
    })

    animate('.intro-star', {
      scale: [0.7, 1.18],
      opacity: [0.35, 1],
      duration: 1300,
      alternate: true,
      loop: true,
      delay: stagger(120),
      ease: 'inOutSine'
    })

    // 串联首屏核心元素入场，头像已移除所以不再注册头像动画。
    createTimeline({
      defaults: {
        ease: 'outExpo'
      }
    })
      .add('.intro-bg-panel', {
        opacity: [0, 1],
        scale: [0.9, 1],
        duration: 680
      })
      .add('.intro-title span', {
        opacity: [0, 1],
        y: [34, 0],
        rotate: [-8, 0],
        duration: 620,
        delay: stagger(42)
      }, '-=240')
      .add('.intro-copy', {
        opacity: [0, 1],
        y: [18, 0],
        duration: 520
      }, '-=260')
      .add('.intro-progress-bar', {
        scaleX: [0, 1],
        duration: 960,
        ease: 'inOutQuad'
      }, '-=220')
      .add('.intro-actions', {
        opacity: [0, 1],
        y: [16, 0],
        duration: 520
      }, '-=300')
  }

  // 播放首页离场动画，动画结束后执行外部传入的回调。
  function leaveIntro(onComplete) {
    animate('.intro-screen', {
      opacity: [1, 0],
      scale: [1, 1.02],
      duration: 420,
      ease: 'inOutQuad',
      onComplete
    })
  }

  return {
    playIntro,
    leaveIntro
  }
}
