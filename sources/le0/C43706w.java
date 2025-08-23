package le0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27041d;
import ne0.C54985e;

/* compiled from: ResourceBitmapDecoder.java */
/* renamed from: le0.w */
/* loaded from: classes17.dex */
public class C43706w implements InterfaceC8017i<Uri, Bitmap> {

    /* renamed from: a */
    public final C54985e f174984a;

    /* renamed from: b */
    public final InterfaceC27041d f174985b;

    public C43706w(C54985e c54985e, InterfaceC27041d interfaceC27041d) {
        this.f174984a = c54985e;
        this.f174985b = interfaceC27041d;
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        InterfaceC24630u<Drawable> interfaceC24630uMo33024a = this.f174984a.mo33024a(uri, i14, i15, c8015g);
        if (interfaceC24630uMo33024a == null) {
            return null;
        }
        return C43696m.m137184a(this.f174985b, interfaceC24630uMo33024a.get(), i14, i15);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull Uri uri, @NonNull C8015g c8015g) {
        return "android.resource".equals(uri.getScheme());
    }
}
