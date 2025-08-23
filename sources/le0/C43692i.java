package le0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import fe0.InterfaceC27041d;
import java.security.MessageDigest;

/* compiled from: CenterCrop.java */
/* renamed from: le0.i */
/* loaded from: classes17.dex */
public class C43692i extends AbstractC43689f {

    /* renamed from: b */
    public static final byte[] f174922b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(InterfaceC8013e.f41267a);

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f174922b);
    }

    @Override // le0.AbstractC43689f
    /* renamed from: c */
    public Bitmap mo137149c(@NonNull InterfaceC27041d interfaceC27041d, @NonNull Bitmap bitmap, int i14, int i15) {
        return C43708y.m137217b(interfaceC27041d, bitmap, i14, i15);
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        return obj instanceof C43692i;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        return -599754482;
    }
}
