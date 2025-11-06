package com.example.day_after_day.ui.Music;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import com.example.day_after_day.ui.ViewModel.TimeViewModel;

public class custom_view  extends View {
        private Paint bigCirclePaint;
        private Paint smallCirclePaint;

      private Paint twoCirclePaint;
        //轨道路径
        private Path orbitPath;
        private Path orbitPathtwo;
        //用于绘制圆弧的矩形区域
        private RectF progressRect;

       private RectF progressRecttwo;

        // 圆的属性
        private float bigCircleRadius = 180f;
        private float smallCircleRadius = 30f;
       private float twoCilcleRadius = 40f;
        private float orbitRadius = 240f; // 小圆轨道半径
       private float twoRadius = 320f; //中圆轨道半径

        // 动画相关
        private float currentAngle = 0f;
    private float twocurrentAngle = 0f;
    // 进度和动画相关变量
    private float progress = 0f;    // 当前进度值（0-360度）
    private float progressw = 0f;    // 当前进度值（0-360度）
        private ValueAnimator rotationAnimator;
        private ValueAnimator rotationAnimatortwo;
        private ValueAnimator rotationAnimatorp;
        private ValueAnimator rotationAnimatortwop;
        private TimeViewModel timeViewModel;
        private long rotationDuration = 60000; // 旋转一周的时间（毫秒）
         private long tworotationDuration = 3600000; // 旋转一周的时间（毫秒）一小时
         //进度条
         private float curprogress = 0.0f;
        // 中心点坐标
        private float centerX, centerY;
        private FragmentActivity lifecycleOwner;

        public custom_view(Context context) {
            super(context);
            init();
        }

        public custom_view(Context context, @Nullable AttributeSet attrs) {
            super(context, attrs);
            init();
        }

        public custom_view(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
            super(context, attrs, defStyleAttr);
            init();
        }
        public void setviewModel(TimeViewModel viewModel){
            this.timeViewModel = viewModel;
        }
        public void setLifecycleOwner(FragmentActivity lifecycleOwner){
            this.lifecycleOwner = lifecycleOwner;
        }

        private void init() {
            progressRect = new RectF();
            progressRecttwo = new RectF();
            // 初始化大圆画笔
            bigCirclePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            bigCirclePaint.setColor(Color.parseColor("#80DEEA")); // 蓝色
            bigCirclePaint.setStyle(Paint.Style.FILL);

            // 初始化小圆画笔
            smallCirclePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            smallCirclePaint.setColor(Color.parseColor("#FF5722")); // 红色
            smallCirclePaint.setStyle(Paint.Style.FILL);

            // 初始化中圆画笔
             twoCirclePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            twoCirclePaint.setColor(Color.parseColor("#03A9F4")); // 橙色
            twoCirclePaint.setStyle(Paint.Style.FILL);

            // 初始化轨道路径
            orbitPath = new Path();
            // 初始化轨道路径
            orbitPathtwo = new Path();
            setupAnimation();
            //设置中间圆的起点
          //  setupTWocircle();
        }

        @Override
        protected void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            // 计算中心点
            centerX = w / 2f;
            centerY = h / 2f;

            // 设置进度圆弧的绘制区域：一个正方形，圆环在这个正方形内绘制
            float left = centerX - orbitRadius;   // 矩形左边 = 中心X - 半径
            float top = centerY - orbitRadius;    // 矩形上边 = 中心Y - 半径
            float right = centerX + orbitRadius;  // 矩形右边 = 中心X + 半径
            float bottom = centerY + orbitRadius; // 矩形下边 = 中心Y + 半径
            progressRect.set(left, top, right, bottom); // 设置矩形区域

            float leftw = centerX - twoRadius;   // 矩形左边 = 中心X - 半径
            float topw = centerY - twoRadius;    // 矩形上边 = 中心Y - 半径
            float rightw = centerX + twoRadius;  // 矩形右边 = 中心X + 半径
            float bottomw = centerY + twoRadius; // 矩形下边 = 中心Y + 半径
            progressRecttwo.set(leftw, topw, rightw, bottomw); // 设置矩形区域
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            // 绘制轨道
            drawOrbit(canvas);

            //重新绘制轨道(圆环)
            repeatdrawOrbit(canvas);

            // 4. 绘制百分比文字：显示完成百分比
         //   String percentText = String.format("%.0f%%", progress / 360f * 100f);
            curprogress = progress/360f*100f;
            timeViewModel.setProgress(curprogress);
            // 将画布旋转90度，使0度位置从右侧变为顶部
            canvas.rotate(-90, centerX, centerY);

            // 绘制大圆
            canvas.drawCircle(centerX, centerY, bigCircleRadius, bigCirclePaint);

            // 计算小圆当前位置
            float smallCircleX = centerX + orbitRadius * (float) Math.cos(currentAngle);
            float smallCircleY = centerY + orbitRadius * (float) Math.sin(currentAngle);

            //计算中圆的位置
            float twoCircleX = centerX + twoRadius * (float) Math.cos(twocurrentAngle);
            float twoCircleY = centerY + twoRadius* (float) Math.sin(twocurrentAngle);
            Paint orbitPaint = new Paint(Paint.ANTI_ALIAS_FLAG);// 启用抗锯齿，使边缘平滑
            orbitPaint.setColor(Color.parseColor("#FFF9C4"));
            orbitPaint.setStyle(Paint.Style.STROKE);  // 设置画笔样式为描边（空心）
            orbitPaint.setStrokeCap(Paint.Cap.ROUND);      // 设置线条端点为圆角，使圆环两端圆润
            //设置轨道宽度
            orbitPaint.setStrokeWidth(10f);
            orbitPath.reset();
            orbitPath.addCircle(twoCircleX, twoCircleY, 60f, Path.Direction.CW);
            canvas.drawPath(orbitPath, orbitPaint);
            // 绘制小圆
            canvas.drawCircle(smallCircleX, smallCircleY, smallCircleRadius, smallCirclePaint);
            //绘制中圆
            canvas.drawCircle(twoCircleX,twoCircleY,twoCilcleRadius,twoCirclePaint);

        }

        /**
         * 绘制轨道（可选，用于调试）
         */
        private void drawOrbit(Canvas canvas) {
            Paint orbitPaint = new Paint(Paint.ANTI_ALIAS_FLAG);// 启用抗锯齿，使边缘平滑
            orbitPaint.setColor(Color.GRAY);
            orbitPaint.setStyle(Paint.Style.STROKE);  // 设置画笔样式为描边（空心）
            orbitPaint.setStrokeCap(Paint.Cap.ROUND);      // 设置线条端点为圆角，使圆环两端圆润
            //设置轨道宽度
            orbitPaint.setStrokeWidth(1f);
            orbitPath.reset();
            orbitPath.addCircle(centerX, centerY, orbitRadius, Path.Direction.CW);
            orbitPathtwo.reset();
            orbitPathtwo.addCircle(centerX, centerY, twoRadius, Path.Direction.CW);
            canvas.drawPath(orbitPath, orbitPaint);
            canvas.drawPath(orbitPathtwo,orbitPaint);;
        }
    private void repeatdrawOrbit(Canvas canvas) {
        Paint orbitPaintre = new Paint(Paint.ANTI_ALIAS_FLAG);
        orbitPaintre.setColor(Color.parseColor("#FFF59D"));
        orbitPaintre.setStyle(Paint.Style.STROKE);
        orbitPaintre.setStrokeCap(Paint.Cap.ROUND);      // 设置线条端点为圆角，使圆环两端圆润
        //设置轨道宽度
        orbitPaintre.setStrokeWidth(20f);
        Paint orbitPaintrew = new Paint(Paint.ANTI_ALIAS_FLAG);
        orbitPaintrew.setColor(Color.parseColor("#80CBC4"));
        orbitPaintrew.setStyle(Paint.Style.STROKE);
        orbitPaintrew.setStrokeCap(Paint.Cap.ROUND);      // 设置线条端点为圆角，使圆环两端圆润
        //设置轨道宽度
        orbitPaintrew.setStrokeWidth(30f);
        Paint orbitPaintrer = new Paint(Paint.ANTI_ALIAS_FLAG);
        orbitPaintrer.setColor(Color.parseColor("#FFAB91"));
        orbitPaintrer.setStyle(Paint.Style.STROKE);
        orbitPaintrer.setStrokeCap(Paint.Cap.ROUND);      // 设置线条端点为圆角，使圆环两端圆润
        //设置轨道宽度
        orbitPaintrer.setStrokeWidth(40f);
        canvas.drawArc(progressRect, -90, progress, false, orbitPaintre);
        canvas.drawArc(progressRecttwo, -90, progressw, false, orbitPaintrew);
    }

        /**
         * 设置动画
         */
        private void setupAnimation() {
            // 创建三个旋转动画，分别从0到2π（即0-360度），用于控制三个圆的旋转
            rotationAnimator = ValueAnimator.ofFloat(0f, (float) (2 * Math.PI));
            rotationAnimatortwo = ValueAnimator.ofFloat(0f,(float) (2*Math.PI));


            rotationAnimatortwo.setDuration(tworotationDuration);  // 设置动画持续时间
            rotationAnimatortwo.setRepeatCount(ValueAnimator.INFINITE);// 设置无限循环
            rotationAnimatortwo.setInterpolator(new LinearInterpolator()); // 设置线性插值器，使动画匀速进行


            rotationAnimator.setDuration(rotationDuration);
            rotationAnimator.setRepeatCount(ValueAnimator.INFINITE);
            rotationAnimator.setInterpolator(new LinearInterpolator());
            // 为第一个动画添加更新监听器
            rotationAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    if(curprogress<100.0f){
                        // 获取当前动画的进度值（角度）
                        currentAngle = (float) animation.getAnimatedValue();
                        invalidate(); // 重绘视图
                    }
                }
            });
            rotationAnimatortwo.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    twocurrentAngle = (float) animation.getAnimatedValue();
                    invalidate(); // 重绘视图
                }
            });

            // 创建值动画，从0度到360度
            rotationAnimatorp = ValueAnimator.ofFloat(0f, 360f);
            rotationAnimatorp.setDuration(rotationDuration); // 设置动画时长为10秒
            rotationAnimatorp.setInterpolator(new LinearInterpolator()); // 设置插值器为线性，使动画匀速进行

            // 添加动画更新监听器，当动画值变化时调用
            rotationAnimatorp.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    // 获取当前动画的进度值（角度）
                    progress = (float) animation.getAnimatedValue();
                    invalidate(); // 请求重绘视图，触发onDraw方法执行
                }
            });

            // 创建值动画，从0度到360度
            rotationAnimatortwop = ValueAnimator.ofFloat(0f, 360f);
            rotationAnimatortwop.setDuration(tworotationDuration); // 设置动画时长为10秒
            rotationAnimatortwop.setInterpolator(new LinearInterpolator()); // 设置插值器为线性，使动画匀速进行

            // 添加动画更新监听器，当动画值变化时调用
            rotationAnimatortwop.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    // 获取当前动画的进度值（角度）
                    progressw = (float) animation.getAnimatedValue();
                    invalidate(); // 请求重绘视图，触发onDraw方法执行
                }
            });
        }

        /**
         * 开始旋转动画
         */
        public void startRotation() {
            if (rotationAnimatortwo !=null&&rotationAnimatortwop!=null&&!rotationAnimatortwo.isRunning()&&!rotationAnimatortwop.isRunning()){
                //设置中间圆的起点
                Log.d("Main4","数据启动了");
                setupTWocircle();
            }
            timeViewModel.getDrawok().observe(lifecycleOwner, new Observer<Boolean>() {
                @Override
                public void onChanged(Boolean aBoolean) {
                    if(aBoolean){
                        setupTWocircle();
                    }else{
                        rotationAnimator.cancel();
                        rotationAnimatortwo.cancel();
                        rotationAnimatorp.cancel();
                        rotationAnimatortwop.cancel();
                    }
                }
            });
            timeViewModel.getDrawcurrent().observe(lifecycleOwner, new Observer<Integer>() {
                @Override
                public void onChanged(Integer integer) {
                    //停止绘画
                    rotationAnimator.cancel();
                    rotationAnimatorp.cancel();
                    //计算对应角度
                    int duration = timeViewModel.getTime().getValue();
                    float progressok = (float)integer/duration;
                   float target = progressok*360f;
                    float targetRadian = (float) Math.toRadians(target);
                  //  Log.d("Main4","ui更新时间为"+target);
                   progress = target;  //更新圆环
                   currentAngle =targetRadian;//更新球的位置
                    // 请求重绘视图，触发onDraw方法执行
                    invalidate();
                }
            });
        }
        /**
         * 停止旋转动画
         */
        public void stopRotation() {
            if (rotationAnimator != null && rotationAnimator.isRunning()) {
                rotationAnimator.cancel();
                rotationAnimatortwo.cancel();
                rotationAnimatorp.cancel();
                rotationAnimatortwop.cancel();
            }
        }
        public void setupTWocircle(){
            Log.d("Main4","开始绘画了");
            float current = timeViewModel.getTotal().getValue();
            float progresst = current/tworotationDuration;
            float target = progresst*360f;
            float targetRadian = (float) Math.toRadians(target);
            progressw =target;
            twocurrentAngle = targetRadian;
            // 请求重绘视图，触发onDraw方法执行
            invalidate();
            //开始绘画
            rotationAnimatortwo.start();
            rotationAnimatortwop.start();
        }

        /**
         * 设置旋转速度
         * @param duration 旋转一周的时间（毫秒）
         */
        public void setRotationSpeed(long duration) {
            this.rotationDuration = duration;
            if (rotationAnimator != null) {
                boolean wasRunning = rotationAnimator.isRunning();
                rotationAnimator.cancel();
                setupAnimation();
                if (wasRunning) {
                    startRotation();
                }
            }
        }

        /**
         * 设置大圆半径
         */
        public void setBigCircleRadius(float radius) {
            this.bigCircleRadius = radius;
            invalidate();
        }
        /**
         * 设置小圆半径
         */
        public void setSmallCircleRadius(float radius) {
            this.smallCircleRadius = radius;
            invalidate();
        }

        /**
         * 设置轨道半径
         */
        public void setOrbitRadius(float radius) {
            this.orbitRadius = radius;
            invalidate();
        }

        /**
         * 设置大圆颜色
         */
        public void setBigCircleColor(int color) {
            bigCirclePaint.setColor(color);
            invalidate();
        }

        /**
         * 设置小圆颜色
         */
        public void setSmallCircleColor(int color) {
            smallCirclePaint.setColor(color);
            invalidate();
        }

        @Override
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            startRotation();
        }

        @Override
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            stopRotation();
        }

}
