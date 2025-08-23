package androidx.core.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* compiled from: SharedElementCallback.java */
/* renamed from: androidx.core.app.x */
/* loaded from: classes.dex */
public abstract class AbstractC3754x {

    /* renamed from: a */
    public Matrix f21196a;

    /* compiled from: SharedElementCallback.java */
    /* renamed from: androidx.core.app.x$a */
    public interface a {
        void onSharedElementsReady();
    }

    /* renamed from: a */
    public static Bitmap m16476a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return null;
        }
        float fMin = Math.min(1.0f, 1048576.0f / (intrinsicWidth * intrinsicHeight));
        if ((drawable instanceof BitmapDrawable) && fMin == 1.0f) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int i14 = (int) (intrinsicWidth * fMin);
        int i15 = (int) (intrinsicHeight * fMin);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect bounds = drawable.getBounds();
        int i16 = bounds.left;
        int i17 = bounds.top;
        int i18 = bounds.right;
        int i19 = bounds.bottom;
        drawable.setBounds(0, 0, i14, i15);
        drawable.draw(canvas);
        drawable.setBounds(i16, i17, i18, i19);
        return bitmapCreateBitmap;
    }

    /* renamed from: b */
    public Parcelable m16477b(View view, Matrix matrix, RectF rectF) {
        Bitmap bitmapM16476a;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            Drawable drawable = imageView.getDrawable();
            Drawable background = imageView.getBackground();
            if (drawable != null && background == null && (bitmapM16476a = m16476a(drawable)) != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("sharedElement:snapshot:bitmap", bitmapM16476a);
                bundle.putString("sharedElement:snapshot:imageScaleType", imageView.getScaleType().toString());
                if (imageView.getScaleType() == ImageView.ScaleType.MATRIX) {
                    float[] fArr = new float[9];
                    imageView.getImageMatrix().getValues(fArr);
                    bundle.putFloatArray("sharedElement:snapshot:imageMatrix", fArr);
                }
                return bundle;
            }
        }
        int iRound = Math.round(rectF.width());
        int iRound2 = Math.round(rectF.height());
        if (iRound <= 0 || iRound2 <= 0) {
            return null;
        }
        float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound2));
        int i14 = (int) (iRound * fMin);
        int i15 = (int) (iRound2 * fMin);
        if (this.f21196a == null) {
            this.f21196a = new Matrix();
        }
        this.f21196a.set(matrix);
        this.f21196a.postTranslate(-rectF.left, -rectF.top);
        this.f21196a.postScale(fMin, fMin);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.concat(this.f21196a);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* renamed from: c */
    public View m16478c(Context context, Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            if (!(parcelable instanceof Bitmap)) {
                return null;
            }
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap((Bitmap) parcelable);
            return imageView;
        }
        Bundle bundle = (Bundle) parcelable;
        Bitmap bitmap = (Bitmap) bundle.getParcelable("sharedElement:snapshot:bitmap");
        if (bitmap == null) {
            return null;
        }
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageBitmap(bitmap);
        imageView2.setScaleType(ImageView.ScaleType.valueOf(bundle.getString("sharedElement:snapshot:imageScaleType")));
        if (imageView2.getScaleType() == ImageView.ScaleType.MATRIX) {
            float[] floatArray = bundle.getFloatArray("sharedElement:snapshot:imageMatrix");
            Matrix matrix = new Matrix();
            matrix.setValues(floatArray);
            imageView2.setImageMatrix(matrix);
        }
        return imageView2;
    }

    /* renamed from: h */
    public void m16483h(List<String> list, List<View> list2, a aVar) {
        aVar.onSharedElementsReady();
    }

    /* renamed from: e */
    public void m16480e(List<View> list) {
    }

    /* renamed from: d */
    public void m16479d(List<String> list, Map<String, View> map) {
    }

    /* renamed from: f */
    public void m16481f(List<String> list, List<View> list2, List<View> list3) {
    }

    /* renamed from: g */
    public void m16482g(List<String> list, List<View> list2, List<View> list3) {
    }
}
