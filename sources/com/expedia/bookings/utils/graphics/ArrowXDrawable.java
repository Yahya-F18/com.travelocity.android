package com.expedia.bookings.utils.graphics;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;

/* loaded from: classes5.dex */
public class ArrowXDrawable extends Drawable {
    private static final float DIMEN_PX = 100.0f;
    public static final Property<ArrowXDrawable, Float> PARAMETER = new Property<ArrowXDrawable, Float>(Float.class, "parameter") { // from class: com.expedia.bookings.utils.graphics.ArrowXDrawable.1
        @Override // android.util.Property
        public Float get(ArrowXDrawable arrowXDrawable) {
            return Float.valueOf(arrowXDrawable.getParameter());
        }

        @Override // android.util.Property
        public void set(ArrowXDrawable arrowXDrawable, Float f14) {
            arrowXDrawable.setParameter(f14.floatValue());
        }
    };
    private static final float STROKE_WIDTH_PX = 8.2f;
    private BridgingLine bottomLine;
    private Rect canvasBounds;
    private final float[] coordsA;
    private final float[] coordsB;
    private boolean flip;
    private final Paint linePaint;
    private BridgingLine middleLine;
    private float parameter;
    private float sizePx;
    private BridgingLine topLine;
    private final boolean useFixedSize;

    public class BridgingLine {
        private final MeasuredPath pathA;
        private final MeasuredPath pathB;

        /* JADX INFO: Access modifiers changed from: private */
        public void draw(Canvas canvas) {
            this.pathA.getPointOnLine(ArrowXDrawable.this.parameter, ArrowXDrawable.this.coordsA);
            this.pathB.getPointOnLine(ArrowXDrawable.this.parameter, ArrowXDrawable.this.coordsB);
            canvas.drawLine(ArrowXDrawable.this.coordsA[0], ArrowXDrawable.this.coordsA[1], ArrowXDrawable.this.coordsB[0], ArrowXDrawable.this.coordsB[1], ArrowXDrawable.this.linePaint);
        }

        private BridgingLine(MeasuredPath measuredPath, MeasuredPath measuredPath2) {
            this.pathA = measuredPath;
            this.pathB = measuredPath2;
        }
    }

    public static class MeasuredPath {
        private final float length;
        private final PathMeasure measure;

        /* JADX INFO: Access modifiers changed from: private */
        public void getPointOnLine(float f14, float[] fArr) {
            this.measure.getPosTan(this.length * f14, fArr, null);
        }

        private MeasuredPath(Path path) {
            PathMeasure pathMeasure = new PathMeasure(path, false);
            this.measure = pathMeasure;
            this.length = pathMeasure.getLength();
        }
    }

    public ArrowXDrawable() {
        this(0.0f, false);
    }

    private void render() {
        float f14 = this.sizePx;
        if (f14 == 0.0f) {
            return;
        }
        float f15 = f14 / DIMEN_PX;
        this.linePaint.setStrokeWidth(STROKE_WIDTH_PX * f15);
        Path path = new Path();
        path.moveTo(53.25f, 80.0f);
        path.lineTo(50.0f, 87.0f);
        scalePath(path, f15);
        Path path2 = new Path();
        path2.moveTo(20.25f, 47.0f);
        path2.lineTo(50.0f, 50.0f);
        scalePath(path2, f15);
        this.topLine = new BridgingLine(new MeasuredPath(path), new MeasuredPath(path2));
        Path path3 = new Path();
        path3.moveTo(22.0f, 50.0f);
        path3.lineTo(13.0f, 50.0f);
        scalePath(path3, f15);
        Path path4 = new Path();
        path4.moveTo(83.3f, 50.0f);
        path4.lineTo(87.0f, 50.0f);
        scalePath(path4, f15);
        this.middleLine = new BridgingLine(new MeasuredPath(path3), new MeasuredPath(path4));
        Path path5 = new Path();
        path5.moveTo(53.25f, 20.0f);
        path5.lineTo(50.0f, 13.0f);
        scalePath(path5, f15);
        Path path6 = new Path();
        path6.moveTo(20.25f, 53.0f);
        path6.lineTo(50.0f, 50.0f);
        scalePath(path6, f15);
        this.bottomLine = new BridgingLine(new MeasuredPath(path5), new MeasuredPath(path6));
    }

    private static void scalePath(Path path, float f14) {
        Matrix matrix = new Matrix();
        matrix.setScale(f14, f14, 0.0f, 0.0f);
        path.transform(matrix);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.getClipBounds(this.canvasBounds);
        canvas.rotate(this.parameter * 135.0f * (this.flip ? -1.0f : 1.0f), this.canvasBounds.centerX(), this.canvasBounds.centerY());
        canvas.translate(this.canvasBounds.centerX() - (this.sizePx / 2.0f), this.canvasBounds.centerY() - (this.sizePx / 2.0f));
        this.topLine.draw(canvas);
        this.middleLine.draw(canvas);
        this.bottomLine.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getParameter() {
        return this.parameter;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.useFixedSize) {
            return;
        }
        this.sizePx = Math.min(rect.width(), rect.height());
        render();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.linePaint.setAlpha(i14);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.linePaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setFlip(boolean z14) {
        this.flip = z14;
        invalidateSelf();
    }

    public void setParameter(float f14) {
        if (f14 > 1.0f || f14 < 0.0f) {
            throw new IllegalArgumentException("Value must be between 1 and zero inclusive!");
        }
        this.parameter = f14;
        invalidateSelf();
    }

    public void setStrokeColor(int i14) {
        this.linePaint.setColor(i14);
        invalidateSelf();
    }

    public ArrowXDrawable(float f14) {
        this(f14, true);
    }

    private ArrowXDrawable(float f14, boolean z14) {
        this.sizePx = DIMEN_PX;
        this.coordsA = new float[]{0.0f, 0.0f};
        this.coordsB = new float[]{0.0f, 0.0f};
        this.canvasBounds = new Rect();
        Paint paint = new Paint(1);
        this.linePaint = paint;
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setColor(DefaultPolylineConfiguration.color);
        paint.setStyle(Paint.Style.STROKE);
        this.useFixedSize = z14;
        this.sizePx = f14;
        render();
    }
}
