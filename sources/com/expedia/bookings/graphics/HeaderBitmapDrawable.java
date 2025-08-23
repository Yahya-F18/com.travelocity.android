package com.expedia.bookings.graphics;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.expedia.bookings.androidcommon.bitmaps.BitmapUtils;
import com.expedia.bookings.androidcommon.bitmaps.PicassoTarget;
import com.squareup.picasso.C20383s;

/* loaded from: classes4.dex */
public class HeaderBitmapDrawable extends Drawable {
    private int mBitmapHeight;
    private Paint mBitmapPaint;
    private BitmapShader mBitmapShader;
    private int mBitmapWidth;
    private int[] mColors;
    private CornerMode mCornerMode;
    private int mCornerRadius;
    private float mDx;
    private float mDy;
    private Paint mGradientPaint;
    private Drawable mOverlayDrawable;
    private Drawable mPlaceholderDrawable;
    private float[] mPositions;
    private final RectF mRect;
    private ScaleType mScaleType;
    private Source mSource;
    private PicassoTarget picassoTarget;
    private PicassoTargetListener picassoTargetListener;

    public enum CornerMode {
        ALL,
        TOP,
        NONE
    }

    public interface PicassoTargetListener {
        void onBitmapFailed();

        void onBitmapLoaded();

        void onPrepareLoad();
    }

    public enum ScaleType {
        CENTER_CROP,
        TOP_CROP
    }

    public enum Source {
        BITMAP,
        PLACEHOLDER
    }

    public HeaderBitmapDrawable() {
        this.mCornerMode = CornerMode.NONE;
        this.mSource = null;
        this.mColors = null;
        this.mPositions = null;
        this.mRect = new RectF();
        this.picassoTarget = new PicassoTarget() { // from class: com.expedia.bookings.graphics.HeaderBitmapDrawable.1
            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapFailed(Drawable drawable) {
                super.onBitmapFailed(drawable);
                HeaderBitmapDrawable.this.invalidateSelf();
                if (HeaderBitmapDrawable.this.picassoTargetListener != null) {
                    HeaderBitmapDrawable.this.picassoTargetListener.onBitmapFailed();
                }
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapLoaded(Bitmap bitmap, C20383s.e eVar) {
                super.onBitmapLoaded(bitmap, eVar);
                HeaderBitmapDrawable.this.setBitmap(bitmap);
                if (HeaderBitmapDrawable.this.picassoTargetListener != null) {
                    HeaderBitmapDrawable.this.picassoTargetListener.onBitmapLoaded();
                }
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onPrepareLoad(Drawable drawable) {
                super.onPrepareLoad(drawable);
                HeaderBitmapDrawable.this.setPlaceholderDrawable(drawable);
                if (HeaderBitmapDrawable.this.picassoTargetListener != null) {
                    HeaderBitmapDrawable.this.picassoTargetListener.onPrepareLoad();
                }
            }
        };
        this.mScaleType = ScaleType.CENTER_CROP;
        Paint paint = new Paint();
        this.mBitmapPaint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mGradientPaint = paint2;
        paint2.setAntiAlias(true);
    }

    private void clearState() {
        this.mPlaceholderDrawable = null;
        this.mBitmapShader = null;
        this.mBitmapPaint.setShader(null);
        this.mSource = null;
    }

    private void configureBitmap(Bitmap bitmap) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.mBitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.mBitmapWidth = bitmap.getWidth();
        this.mBitmapHeight = bitmap.getHeight();
        this.mBitmapPaint.setShader(this.mBitmapShader);
        this.mSource = Source.BITMAP;
    }

    private void configureGradient(Rect rect) {
        int iHeight = rect.height();
        if (this.mColors == null || iHeight <= 0) {
            this.mGradientPaint.setShader(null);
        } else {
            this.mGradientPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, iHeight, this.mColors, this.mPositions, Shader.TileMode.CLAMP));
        }
    }

    private void configureMatrix(Rect rect) {
        HeaderBitmapDrawable headerBitmapDrawable;
        Matrix matrixCreateCenterCropMatrix;
        if (this.mBitmapShader != null) {
            if (this.mScaleType == ScaleType.TOP_CROP) {
                matrixCreateCenterCropMatrix = BitmapUtils.createTopCropMatrix(this.mBitmapWidth, this.mBitmapHeight, rect.width(), rect.height());
                headerBitmapDrawable = this;
            } else {
                headerBitmapDrawable = this;
                matrixCreateCenterCropMatrix = headerBitmapDrawable.createCenterCropMatrix(this.mDx, this.mDy, this.mBitmapWidth, this.mBitmapHeight, rect);
            }
            headerBitmapDrawable.mBitmapShader.setLocalMatrix(matrixCreateCenterCropMatrix);
        }
    }

    private void configureOverlayDrawableBounds(Rect rect) {
        Drawable drawable = this.mOverlayDrawable;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    private Matrix createCenterCropMatrix(float f14, float f15, int i14, int i15, Rect rect) {
        float f16;
        Matrix matrix = new Matrix();
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (i14 * iHeight > iWidth * i15) {
            f16 = iHeight / i15;
            if (f14 == 0.0f) {
                f14 = (iWidth - (i14 * f16)) * 0.5f;
            }
        } else {
            float f17 = iWidth / i14;
            if (f15 == 0.0f) {
                f15 = (iHeight - (i15 * f17)) * 0.5f;
            }
            f16 = f17;
        }
        matrix.setScale(f16, f16);
        matrix.postTranslate((int) (f14 + 0.5f), (int) (f15 + 0.5f));
        return matrix;
    }

    private void paintWithPossiblyRoundedCorners(Canvas canvas, Paint paint) {
        if (this.mCornerMode == CornerMode.NONE) {
            canvas.drawRect(this.mRect, paint);
            return;
        }
        RectF rectF = this.mRect;
        int i14 = this.mCornerRadius;
        canvas.drawRoundRect(rectF, i14, i14, paint);
        if (this.mCornerMode == CornerMode.TOP) {
            float fWidth = this.mRect.width();
            float fHeight = this.mRect.height();
            int i15 = this.mCornerRadius;
            canvas.drawRect(0.0f, fHeight - i15, i15, fHeight, paint);
            int i16 = this.mCornerRadius;
            canvas.drawRect(fWidth - i16, fHeight - i16, fWidth, fHeight, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.mSource == null) {
            Drawable drawable = this.mPlaceholderDrawable;
            if (drawable == null) {
                drawable = null;
            }
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth <= 0) {
                    intrinsicWidth = (int) this.mRect.width();
                }
                if (intrinsicHeight <= 0) {
                    intrinsicHeight = (int) this.mRect.height();
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                drawable.draw(canvas2);
                setBitmap(bitmapCreateBitmap, false);
                this.mSource = Source.PLACEHOLDER;
            }
        }
        if (this.mSource != null) {
            paintWithPossiblyRoundedCorners(canvas, this.mBitmapPaint);
        }
        if (this.mGradientPaint.getShader() != null) {
            paintWithPossiblyRoundedCorners(canvas, this.mGradientPaint);
        }
        Drawable drawable2 = this.mOverlayDrawable;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.mCornerMode == CornerMode.NONE ? -1 : -3;
    }

    public PicassoTarget getPicassoTarget() {
        return this.picassoTarget;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mRect.set(rect);
        configureOverlayDrawableBounds(rect);
        configureGradient(rect);
        configureMatrix(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.mBitmapPaint.setAlpha(i14);
        Drawable drawable = this.mOverlayDrawable;
        if (drawable != null) {
            drawable.setAlpha(i14);
        }
    }

    public void setBitmap(Bitmap bitmap) {
        setBitmap(bitmap, true);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mBitmapPaint.setColorFilter(colorFilter);
        Drawable drawable = this.mOverlayDrawable;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    public void setCornerMode(CornerMode cornerMode) {
        this.mCornerMode = cornerMode;
        invalidateSelf();
    }

    public void setCornerRadius(int i14) {
        this.mCornerRadius = i14;
        invalidateSelf();
    }

    public void setGradient(int[] iArr, float[] fArr) {
        this.mColors = iArr;
        this.mPositions = fArr;
        configureGradient(getBounds());
        invalidateSelf();
    }

    public void setMatrixTranslation(float f14, float f15) {
        this.mDx = f14;
        this.mDy = f15;
        configureMatrix(getBounds());
        invalidateSelf();
    }

    public void setOverlayDrawable(Drawable drawable) {
        this.mOverlayDrawable = drawable;
        configureOverlayDrawableBounds(getBounds());
        invalidateSelf();
    }

    public void setPicassoTargetListener(PicassoTargetListener picassoTargetListener) {
        this.picassoTargetListener = picassoTargetListener;
    }

    public void setPlaceholderDrawable(Drawable drawable) {
        clearState();
        this.mPlaceholderDrawable = drawable;
        invalidateSelf();
    }

    public void setScaleType(ScaleType scaleType) {
        this.mScaleType = scaleType;
    }

    private void setBitmap(Bitmap bitmap, boolean z14) {
        configureBitmap(bitmap);
        configureMatrix(getBounds());
        if (z14) {
            invalidateSelf();
        }
    }

    public HeaderBitmapDrawable(Bitmap bitmap) {
        this();
        setBitmap(bitmap);
    }
}
