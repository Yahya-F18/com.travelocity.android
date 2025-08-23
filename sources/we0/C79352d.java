package we0;

import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import java.security.MessageDigest;
import xe0.C82587k;

/* compiled from: ObjectKey.java */
/* renamed from: we0.d */
/* loaded from: classes17.dex */
public final class C79352d implements InterfaceC8013e {

    /* renamed from: b */
    public final Object f327132b;

    public C79352d(@NonNull Object obj) {
        this.f327132b = C82587k.m260876d(obj);
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f327132b.toString().getBytes(InterfaceC8013e.f41267a));
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof C79352d) {
            return this.f327132b.equals(((C79352d) obj).f327132b);
        }
        return false;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        return this.f327132b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f327132b + '}';
    }
}
