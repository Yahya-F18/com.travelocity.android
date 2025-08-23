package le0;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ce0.InterfaceC8019k;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27041d;
import xe0.C82588l;

/* compiled from: BitmapTransformation.java */
/* renamed from: le0.f */
/* loaded from: classes17.dex */
public abstract class AbstractC43689f implements InterfaceC8019k<Bitmap> {
    @Override // ce0.InterfaceC8019k
    @NonNull
    /* renamed from: b */
    public final InterfaceC24630u<Bitmap> mo33027b(@NonNull Context context, @NonNull InterfaceC24630u<Bitmap> interfaceC24630u, int i14, int i15) {
        if (!C82588l.m260896s(i14, i15)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i14 + " or height: " + i15 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        InterfaceC27041d interfaceC27041dM35166f = ComponentCallbacks2C8780b.m35156c(context).m35166f();
        Bitmap bitmap = interfaceC24630u.get();
        if (i14 == Integer.MIN_VALUE) {
            i14 = bitmap.getWidth();
        }
        if (i15 == Integer.MIN_VALUE) {
            i15 = bitmap.getHeight();
        }
        Bitmap bitmapMo137149c = mo137149c(interfaceC27041dM35166f, bitmap, i14, i15);
        return bitmap.equals(bitmapMo137149c) ? interfaceC24630u : C43688e.m137147d(bitmapMo137149c, interfaceC27041dM35166f);
    }

    /* renamed from: c */
    public abstract Bitmap mo137149c(@NonNull InterfaceC27041d interfaceC27041d, @NonNull Bitmap bitmap, int i14, int i15);
}
