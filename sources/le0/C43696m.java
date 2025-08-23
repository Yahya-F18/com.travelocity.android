package le0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import ee0.InterfaceC24630u;
import fe0.C27042e;
import fe0.InterfaceC27041d;
import java.util.concurrent.locks.Lock;

/* compiled from: DrawableToBitmapConverter.java */
/* renamed from: le0.m */
/* loaded from: classes17.dex */
public final class C43696m {

    /* renamed from: a */
    public static final InterfaceC27041d f174950a = new a();

    /* renamed from: a */
    public static InterfaceC24630u<Bitmap> m137184a(InterfaceC27041d interfaceC27041d, Drawable drawable, int i14, int i15) {
        Bitmap bitmapM137185b;
        Drawable current = drawable.getCurrent();
        boolean z14 = false;
        if (current instanceof BitmapDrawable) {
            bitmapM137185b = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmapM137185b = null;
        } else {
            bitmapM137185b = m137185b(interfaceC27041d, current, i14, i15);
            z14 = true;
        }
        if (!z14) {
            interfaceC27041d = f174950a;
        }
        return C43688e.m137147d(bitmapM137185b, interfaceC27041d);
    }

    /* renamed from: b */
    public static Bitmap m137185b(InterfaceC27041d interfaceC27041d, Drawable drawable, int i14, int i15) {
        if (i14 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        }
        if (i15 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i14 = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i15 = drawable.getIntrinsicHeight();
        }
        Lock lockM137221f = C43708y.m137221f();
        lockM137221f.lock();
        Bitmap bitmapMo80244d = interfaceC27041d.mo80244d(i14, i15, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapMo80244d);
            drawable.setBounds(0, 0, i14, i15);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapMo80244d;
        } finally {
            lockM137221f.unlock();
        }
    }

    /* compiled from: DrawableToBitmapConverter.java */
    /* renamed from: le0.m$a */
    public class a extends C27042e {
        @Override // fe0.C27042e, fe0.InterfaceC27041d
        /* renamed from: c */
        public void mo80243c(Bitmap bitmap) {
        }
    }
}
