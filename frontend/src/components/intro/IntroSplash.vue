<script setup>
import { onMounted } from 'vue'
import { useIntroAnimation } from '../../composables/useIntroAnimation'

const introTitle = 'OWNER SYSTEM'.split('')
const backgroundVideoUrl = 'https://d8j0ntlcm91z4.cloudfront.net/user_38xzZboKViGWJOttwIXH07lWA1P/hf_20260319_055001_8e16d972-3b2b-441c-86ad-2901a54682f9.mp4'
const emit = defineEmits(['enter'])
const { playIntro, leaveIntro } = useIntroAnimation()

// 进入登录页前播放离场动画，并在动画完成后通知父组件切换视图。
function enterLogin() {
  leaveIntro(() => emit('enter'))
}

onMounted(playIntro)
</script>

<template>
  <main class="intro-screen">
    <video
      class="intro-video-bg"
      :src="backgroundVideoUrl"
      autoplay
      muted
      loop
      playsinline
      preload="auto"
      aria-hidden="true"
    ></video>
    <div class="intro-video-shade" aria-hidden="true"></div>

    <section class="intro-bg-panel" aria-hidden="true">
      <div class="intro-orbit">
        <span class="intro-star star-one"></span>
        <span class="intro-star star-two"></span>
        <span class="intro-star star-three"></span>
      </div>
      <span class="intro-chip chip-one">01</span>
      <span class="intro-chip chip-two">ID</span>
      <span class="intro-chip chip-three">LOGIN</span>
    </section>

    <section class="intro-stage">
      <p class="intro-kicker">Anime Gateway</p>
      <h1 class="intro-title" aria-label="OWNER SYSTEM">
        <span v-for="(letter, index) in introTitle" :key="`${letter}-${index}`">
          {{ letter === ' ' ? '\u00a0' : letter }}
        </span>
      </h1>
      <p class="intro-copy">Ready to sign in, captain?</p>

      <div class="intro-progress" aria-hidden="true">
        <span class="intro-progress-bar"></span>
      </div>

      <div class="intro-actions">
        <button class="intro-enter" type="button" @click="enterLogin">进入系统</button>
      </div>
    </section>
  </main>
</template>

<style scoped>
.intro-screen {
  position: relative;
  min-height: 100vh;
  display: grid;
  place-items: center;
  overflow: hidden;
  padding: 32px 18px;
  background: #070b16;
  color: #fffdf8;
}

.intro-video-bg {
  position: absolute;
  inset: 0;
  z-index: 0;
  width: 100%;
  height: 100%;
  object-fit: cover;
  pointer-events: none;
}

.intro-video-shade {
  position: absolute;
  inset: 0;
  z-index: 1;
  background:
    radial-gradient(circle at 50% 42%, rgb(255 255 255 / 8%), transparent 34%),
    linear-gradient(180deg, rgb(5 8 17 / 42%), rgb(5 8 17 / 76%));
  pointer-events: none;
}

.intro-bg-panel {
  position: absolute;
  inset: 34px;
  z-index: 1;
  overflow: hidden;
  border: 2px solid rgb(255 253 248 / 62%);
  border-radius: 8px;
  opacity: 0;
  background:
    radial-gradient(circle at 50% 42%, rgb(255 255 255 / 8%), transparent 38%),
    linear-gradient(140deg, rgb(111 227 239 / 18%) 0%, rgb(255 235 115 / 10%) 48%, rgb(255 134 182 / 18%) 100%);
  box-shadow: 0 24px 80px rgb(0 0 0 / 26%);
  backdrop-filter: blur(1px);
}

.intro-bg-panel::before,
.intro-bg-panel::after {
  content: "";
  position: absolute;
  border: 2px solid rgb(255 253 248 / 70%);
  border-radius: 8px;
  background: rgb(255 253 248 / 12%);
}

.intro-bg-panel::before {
  width: 220px;
  height: 72px;
  top: 42px;
  left: 46px;
  transform: rotate(-8deg);
}

.intro-bg-panel::after {
  width: 260px;
  height: 86px;
  right: 54px;
  bottom: 54px;
  transform: rotate(7deg);
}

.intro-orbit {
  position: absolute;
  left: 50%;
  top: 50%;
  width: min(520px, 68vw);
  aspect-ratio: 1;
  transform: translate(-50%, -50%);
  border: 2px dashed rgb(255 253 248 / 35%);
  border-radius: 50%;
}

.intro-star {
  position: absolute;
  width: 28px;
  aspect-ratio: 1;
  border: 2px solid rgb(255 253 248 / 82%);
  background: rgb(255 253 248 / 18%);
  transform: rotate(45deg);
}

.star-one {
  left: 16%;
  top: 6%;
}

.star-two {
  right: 4%;
  top: 50%;
  width: 22px;
}

.star-three {
  left: 46%;
  bottom: -4%;
  width: 18px;
}

.intro-chip {
  position: absolute;
  z-index: 1;
  min-width: 72px;
  padding: 10px 14px;
  border: 2px solid rgb(255 253 248 / 74%);
  border-radius: 8px;
  background: rgb(8 14 28 / 58%);
  color: #fffdf8;
  font-size: 16px;
  font-weight: 900;
  text-align: center;
  box-shadow: 0 14px 30px rgb(0 0 0 / 22%);
  backdrop-filter: blur(6px);
}

.chip-one {
  left: 12%;
  bottom: 22%;
  background: rgb(255 236 102 / 25%);
}

.chip-two {
  right: 16%;
  top: 18%;
  background: rgb(200 247 220 / 22%);
}

.chip-three {
  right: 12%;
  bottom: 26%;
  background: rgb(255 186 214 / 22%);
}

.intro-stage {
  position: relative;
  z-index: 2;
  width: min(900px, 100%);
  display: grid;
  justify-items: center;
  text-align: center;
}

.intro-kicker {
  margin: 0 0 12px;
  color: #ffbad6;
  font-size: 14px;
  font-weight: 900;
  letter-spacing: 0;
  text-transform: uppercase;
  text-shadow: 0 2px 18px rgb(0 0 0 / 48%);
}

.intro-title {
  max-width: 100%;
  margin: 0;
  color: #fffdf8;
  font-size: clamp(38px, 8vw, 86px);
  line-height: 0.92;
  letter-spacing: 0;
  white-space: nowrap;
  text-shadow: 0 8px 32px rgb(0 0 0 / 52%);
}

.intro-title span {
  display: inline-block;
  opacity: 0;
}

.intro-copy {
  margin: 20px 0 0;
  opacity: 0;
  color: #eef4ff;
  font-size: clamp(18px, 3vw, 28px);
  font-weight: 900;
  text-shadow: 0 5px 24px rgb(0 0 0 / 48%);
}

.intro-progress {
  width: min(460px, 82vw);
  height: 16px;
  margin-top: 30px;
  overflow: hidden;
  border: 2px solid rgb(255 253 248 / 74%);
  border-radius: 999px;
  background: rgb(255 253 248 / 18%);
}

.intro-progress-bar {
  display: block;
  width: 100%;
  height: 100%;
  transform: scaleX(0);
  transform-origin: left center;
  background: linear-gradient(90deg, #ff75a0, #ffec66, #76e5ff);
}

.intro-actions {
  opacity: 0;
}

.intro-enter {
  min-width: 148px;
  min-height: 48px;
  margin-top: 28px;
  padding: 0 22px;
  border: 2px solid #1c2140;
  border-radius: 8px;
  background: #ff75a0;
  color: #1c2140;
  font-weight: 900;
  box-shadow: 6px 6px 0 #1c2140;
}

@media (max-width: 900px) {
  .intro-bg-panel {
    inset: 18px;
    box-shadow: 9px 9px 0 #1c2140;
  }

  .intro-bg-panel::before,
  .intro-bg-panel::after {
    display: none;
  }

  .intro-chip {
    min-width: 58px;
    font-size: 13px;
  }

  .chip-one {
    left: 8%;
    bottom: 18%;
  }

  .chip-two {
    right: 8%;
    top: 14%;
  }

  .chip-three {
    right: 8%;
    bottom: 18%;
  }
}

@media (max-width: 700px) {
  .intro-screen {
    padding: 22px 14px;
  }

  .intro-title {
    font-size: clamp(30px, 12vw, 54px);
  }

  .intro-copy {
    font-size: 17px;
  }

  .intro-chip {
    display: none;
  }
}
</style>
