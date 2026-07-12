<template>
  <section class="scene" aria-hidden="true">
    <div class="poster">
      <div class="sun"></div>
      <div class="sparkle s1"></div>
      <div class="sparkle s2"></div>
      <div class="sparkle s3"></div>
      <div class="mascot">
        <div class="hair back"></div>
        <div class="face">
          <span class="eye left"></span>
          <span class="eye right"></span>
          <span class="blush left"></span>
          <span class="blush right"></span>
          <span class="mouth"></span>
        </div>
        <div class="hair bang-one"></div>
        <div class="hair bang-two"></div>
        <div class="collar"></div>
      </div>
      <div class="ribbon">Owner</div>
    </div>
  </section>
</template>

<style scoped>
.scene {
  display: grid;
  place-items: center;
  min-height: 100vh;
  padding: 40px;
}

.poster {
  position: relative;
  width: min(420px, 88vw);
  aspect-ratio: 4 / 5;
  overflow: hidden;
  border: 3px solid #1c2140;
  border-radius: 8px;
  background:
    linear-gradient(90deg, rgb(255 255 255 / 16%) 1px, transparent 1px),
    linear-gradient(rgb(255 255 255 / 16%) 1px, transparent 1px),
    linear-gradient(160deg, #66d9ef 0%, #f9d66d 48%, #ff8db3 100%);
  background-size: 28px 28px, 28px 28px, auto;
  box-shadow: 18px 18px 0 #1c2140;
}

.sun {
  position: absolute;
  top: 42px;
  right: 42px;
  width: 84px;
  aspect-ratio: 1;
  border: 3px solid #1c2140;
  border-radius: 50%;
  background: #fff2a8;
}

.sparkle {
  position: absolute;
  width: 30px;
  aspect-ratio: 1;
  transform: rotate(45deg);
  border: 3px solid #1c2140;
  background: #ffffff;
}

.s1 {
  top: 92px;
  left: 58px;
}

.s2 {
  right: 72px;
  bottom: 132px;
  width: 22px;
}

.s3 {
  left: 82px;
  bottom: 96px;
  width: 18px;
}

.mascot {
  position: absolute;
  left: 50%;
  bottom: 54px;
  width: 240px;
  height: 310px;
  transform: translateX(-50%);
}

.face {
  position: absolute;
  left: 50%;
  top: 78px;
  z-index: 2;
  width: 160px;
  height: 176px;
  transform: translateX(-50%);
  border: 3px solid #1c2140;
  border-radius: 46% 46% 42% 42%;
  background: #ffd9cc;
}

.hair.back {
  position: absolute;
  left: 50%;
  top: 42px;
  z-index: 1;
  width: 206px;
  height: 240px;
  transform: translateX(-50%);
  border: 3px solid #1c2140;
  border-radius: 48% 48% 28% 28%;
  background: #37355f;
}

.hair.bang-one,
.hair.bang-two {
  position: absolute;
  top: 66px;
  z-index: 3;
  width: 92px;
  height: 86px;
  border: 3px solid #1c2140;
  border-radius: 0 0 80px 80px;
  background: #37355f;
}

.hair.bang-one {
  left: 42px;
  transform: rotate(16deg);
}

.hair.bang-two {
  right: 40px;
  transform: rotate(-18deg);
}

.eye {
  position: absolute;
  top: 82px;
  width: 22px;
  height: 34px;
  border-radius: 50%;
  background: #1c2140;
}

.eye::after {
  content: "";
  position: absolute;
  top: 6px;
  left: 6px;
  width: 7px;
  height: 9px;
  border-radius: 50%;
  background: #ffffff;
}

.eye.left {
  left: 42px;
}

.eye.right {
  right: 42px;
}

.blush {
  position: absolute;
  top: 126px;
  width: 24px;
  height: 9px;
  border-radius: 99px;
  background: #ff92ac;
}

.blush.left {
  left: 24px;
}

.blush.right {
  right: 24px;
}

.mouth {
  position: absolute;
  left: 50%;
  bottom: 34px;
  width: 28px;
  height: 16px;
  transform: translateX(-50%);
  border-bottom: 3px solid #1c2140;
  border-radius: 0 0 24px 24px;
}

.collar {
  position: absolute;
  left: 50%;
  bottom: 4px;
  z-index: 0;
  width: 190px;
  height: 92px;
  transform: translateX(-50%);
  border: 3px solid #1c2140;
  border-radius: 80px 80px 10px 10px;
  background: #fffdf8;
}

.ribbon {
  position: absolute;
  left: 28px;
  bottom: 28px;
  min-width: 116px;
  padding: 10px 16px;
  border: 3px solid #1c2140;
  border-radius: 8px;
  background: #ffec66;
  color: #1c2140;
  font-size: 22px;
  font-weight: 900;
  box-shadow: 8px 8px 0 #1c2140;
}

@media (max-width: 900px) {
  .scene {
    min-height: auto;
    padding: 26px 18px 0;
  }

  .poster {
    width: min(320px, 86vw);
    aspect-ratio: 16 / 11;
  }

  .mascot {
    transform: translateX(-50%) scale(0.62);
    transform-origin: bottom center;
    bottom: 14px;
  }
}
</style>
