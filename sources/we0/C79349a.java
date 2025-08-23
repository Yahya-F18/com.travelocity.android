package we0;

import android.content.Context;
import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import xe0.C82588l;

/* compiled from: AndroidResourceSignature.java */
/* renamed from: we0.a */
/* loaded from: classes17.dex */
public final class C79349a implements InterfaceC8013e {

    /* renamed from: b */
    public final int f327128b;

    /* renamed from: c */
    public final InterfaceC8013e f327129c;

    public C79349a(int i14, InterfaceC8013e interfaceC8013e) {
        this.f327128b = i14;
        this.f327129c = interfaceC8013e;
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC8013e m250104c(@NonNull Context context) {
        return new C79349a(context.getResources().getConfiguration().uiMode & 48, C79350b.m250107c(context));
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        this.f327129c.mo33010a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f327128b).array());
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof C79349a) {
            C79349a c79349a = (C79349a) obj;
            if (this.f327128b == c79349a.f327128b && this.f327129c.equals(c79349a.f327129c)) {
                return true;
            }
        }
        return false;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        return C82588l.m260891n(this.f327129c, this.f327128b);
    }
}
