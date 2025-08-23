package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.expedia.bookings.utils.Constants;
import p167d3.InterfaceC21211c;

/* compiled from: AppCompatProgressBarHelper.java */
/* renamed from: androidx.appcompat.widget.j */
/* loaded from: classes.dex */
public class C1696j {

    /* renamed from: c */
    public static final int[] f8305c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a */
    public final ProgressBar f8306a;

    /* renamed from: b */
    public Bitmap f8307b;

    /* compiled from: AppCompatProgressBarHelper.java */
    /* renamed from: androidx.appcompat.widget.j$a */
    public static class a {
        /* renamed from: a */
        public static void m5699a(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i14) {
            layerDrawable2.setLayerGravity(i14, layerDrawable.getLayerGravity(i14));
            layerDrawable2.setLayerWidth(i14, layerDrawable.getLayerWidth(i14));
            layerDrawable2.setLayerHeight(i14, layerDrawable.getLayerHeight(i14));
            layerDrawable2.setLayerInsetLeft(i14, layerDrawable.getLayerInsetLeft(i14));
            layerDrawable2.setLayerInsetRight(i14, layerDrawable.getLayerInsetRight(i14));
            layerDrawable2.setLayerInsetTop(i14, layerDrawable.getLayerInsetTop(i14));
            layerDrawable2.setLayerInsetBottom(i14, layerDrawable.getLayerInsetBottom(i14));
            layerDrawable2.setLayerInsetStart(i14, layerDrawable.getLayerInsetStart(i14));
            layerDrawable2.setLayerInsetEnd(i14, layerDrawable.getLayerInsetEnd(i14));
        }
    }

    public C1696j(ProgressBar progressBar) {
        this.f8306a = progressBar;
    }

    /* renamed from: a */
    public final Shape m5694a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* renamed from: b */
    public Bitmap m5695b() {
        return this.f8307b;
    }

    /* renamed from: c */
    public void mo5696c(AttributeSet attributeSet, int i14) {
        C1689f0 c1689f0M5657v = C1689f0.m5657v(this.f8306a.getContext(), attributeSet, f8305c, i14, 0);
        Drawable drawableM5665h = c1689f0M5657v.m5665h(0);
        if (drawableM5665h != null) {
            this.f8306a.setIndeterminateDrawable(m5698e(drawableM5665h));
        }
        Drawable drawableM5665h2 = c1689f0M5657v.m5665h(1);
        if (drawableM5665h2 != null) {
            this.f8306a.setProgressDrawable(m5697d(drawableM5665h2, false));
        }
        c1689f0M5657v.m5678x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public Drawable m5697d(Drawable drawable, boolean z14) {
        if (drawable instanceof InterfaceC21211c) {
            InterfaceC21211c interfaceC21211c = (InterfaceC21211c) drawable;
            Drawable drawableM62350b = interfaceC21211c.m62350b();
            if (drawableM62350b != null) {
                interfaceC21211c.m62349a(m5697d(drawableM62350b, z14));
                return drawable;
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i14 = 0; i14 < numberOfLayers; i14++) {
                    int id4 = layerDrawable.getId(i14);
                    drawableArr[i14] = m5697d(layerDrawable.getDrawable(i14), id4 == 16908301 || id4 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i15 = 0; i15 < numberOfLayers; i15++) {
                    layerDrawable2.setId(i15, layerDrawable.getId(i15));
                    a.m5699a(layerDrawable, layerDrawable2, i15);
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f8307b == null) {
                    this.f8307b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(m5694a());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z14 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    /* renamed from: e */
    public final Drawable m5698e(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i14 = 0; i14 < numberOfFrames; i14++) {
            Drawable drawableM5697d = m5697d(animationDrawable.getFrame(i14), true);
            drawableM5697d.setLevel(Constants.LX_LAST_PAGE_INDEX);
            animationDrawable2.addFrame(drawableM5697d, animationDrawable.getDuration(i14));
        }
        animationDrawable2.setLevel(Constants.LX_LAST_PAGE_INDEX);
        return animationDrawable2;
    }
}
