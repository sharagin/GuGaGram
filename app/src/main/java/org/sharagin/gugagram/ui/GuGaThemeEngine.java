package org.sharagin.gugagram.ui;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.animation.LinearInterpolator;

import org.sharagin.gugagram.GuGaConfig;

/**
 * Визуальный движок GuGaGram: Glassmorphism, градиенты и плавные скругления.
 * Автор: github.com/sharagin
 */
public class GuGaThemeEngine {

    // Фирменная палитра GuGaGram Neon Glass
    public static final int COLOR_PRIMARY_ACCENT = Color.parseColor("#7C4DFF");
    public static final int COLOR_SECONDARY_ACCENT = Color.parseColor("#00E5FF");
    public static final int COLOR_GLASS_DARK = Color.parseColor("#B312141C");
    public static final int COLOR_GLASS_LIGHT = Color.parseColor("#CCFFFFFF");

    /**
     * Применяет эффект размытия (Gaussian Blur) к панелям и шапке чата (Android 12+)
     */
    public static void applyGlassBlur(View targetView, boolean isDarkTheme) {
        if (!GuGaConfig.enableGlassmorphism || targetView == null) return;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            float radius = GuGaConfig.blurRadius;
            RenderEffect blurEffect = RenderEffect.createBlurEffect(
                    radius, radius, Shader.TileMode.CLAMP
            );
            targetView.setRenderEffect(blurEffect);
        }

        GradientDrawable glassBg = new GradientDrawable();
        glassBg.setColor(isDarkTheme ? COLOR_GLASS_DARK : COLOR_GLASS_LIGHT);
        glassBg.setCornerRadius(dpToPx(targetView, 20));
        glassBg.setStroke(dpToPx(targetView, 1), Color.parseColor("#33FFFFFF"));
        targetView.setBackground(glassBg);
    }

    /**
     * Создает плавный анимированный градиент для шапки профиля и кнопок
     */
    public static void attachAnimatedGradient(View view) {
        if (!GuGaConfig.animatedGradientHeader || view == null) return;

        final int[] colors = new int[]{
                Color.parseColor("#651FFF"),
                Color.parseColor("#00B0FF"),
                Color.parseColor("#D500F9")
        };

        GradientDrawable gradient = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{colors[0], colors[1]}
        );
        gradient.setCornerRadius(dpToPx(view, 16));
        view.setBackground(gradient);

        ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(4500);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.REVERSE);
        animator.setInterpolator(new LinearInterpolator());
        animator.addUpdateListener(animation -> {
            float fraction = (float) animation.getAnimatedValue();
            int startColor = blendColors(colors[0], colors[2], fraction);
            int endColor = blendColors(colors[1], colors[0], fraction);
            gradient.setColors(new int[]{startColor, endColor});
        });
        animator.start();
    }

    private static int blendColors(int from, int to, float ratio) {
        final float inverseRatio = 1f - ratio;
        float r = Color.red(to) * ratio + Color.red(from) * inverseRatio;
        float g = Color.green(to) * ratio + Color.green(from) * inverseRatio;
        float b = Color.blue(to) * ratio + Color.blue(from) * inverseRatio;
        return Color.rgb((int) r, (int) g, (int) b);
    }

    private static int dpToPx(View view, int dp) {
        float density = view.getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }
}
