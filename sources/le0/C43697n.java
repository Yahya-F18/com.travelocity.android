package le0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import ce0.InterfaceC8019k;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27041d;
import java.security.MessageDigest;

/* compiled from: DrawableTransformation.java */
/* renamed from: le0.n */
/* loaded from: classes17.dex */
public class C43697n implements InterfaceC8019k<Drawable> {

    /* renamed from: b */
    public final InterfaceC8019k<Bitmap> f174951b;

    /* renamed from: c */
    public final boolean f174952c;

    public C43697n(InterfaceC8019k<Bitmap> interfaceC8019k, boolean z14) {
        this.f174951b = interfaceC8019k;
        this.f174952c = z14;
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        this.f174951b.mo33010a(messageDigest);
    }

    @Override // ce0.InterfaceC8019k
    @NonNull
    /* renamed from: b */
    public InterfaceC24630u<Drawable> mo33027b(@NonNull Context context, @NonNull InterfaceC24630u<Drawable> interfaceC24630u, int i14, int i15) {
        InterfaceC27041d interfaceC27041dM35166f = ComponentCallbacks2C8780b.m35156c(context).m35166f();
        Drawable drawable = interfaceC24630u.get();
        InterfaceC24630u<Bitmap> interfaceC24630uM137184a = C43696m.m137184a(interfaceC27041dM35166f, drawable, i14, i15);
        if (interfaceC24630uM137184a != null) {
            InterfaceC24630u<Bitmap> interfaceC24630uMo33027b = this.f174951b.mo33027b(context, interfaceC24630uM137184a, i14, i15);
            if (!interfaceC24630uMo33027b.equals(interfaceC24630uM137184a)) {
                return m137187d(context, interfaceC24630uMo33027b);
            }
            interfaceC24630uMo33027b.mo72830a();
            return interfaceC24630u;
        }
        if (!this.f174952c) {
            return interfaceC24630u;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    /* renamed from: d */
    public final InterfaceC24630u<Drawable> m137187d(Context context, InterfaceC24630u<Bitmap> interfaceC24630u) {
        return C43703t.m137204d(context.getResources(), interfaceC24630u);
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof C43697n) {
            return this.f174951b.equals(((C43697n) obj).f174951b);
        }
        return false;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        return this.f174951b.hashCode();
    }

    /* renamed from: c */
    public InterfaceC8019k<BitmapDrawable> m137186c() {
        return this;
    }
}
