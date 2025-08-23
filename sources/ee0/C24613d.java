package ee0;

import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* renamed from: ee0.d */
/* loaded from: classes17.dex */
public final class C24613d implements InterfaceC8013e {

    /* renamed from: b */
    public final InterfaceC8013e f87754b;

    /* renamed from: c */
    public final InterfaceC8013e f87755c;

    public C24613d(InterfaceC8013e interfaceC8013e, InterfaceC8013e interfaceC8013e2) {
        this.f87754b = interfaceC8013e;
        this.f87755c = interfaceC8013e2;
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        this.f87754b.mo33010a(messageDigest);
        this.f87755c.mo33010a(messageDigest);
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof C24613d) {
            C24613d c24613d = (C24613d) obj;
            if (this.f87754b.equals(c24613d.f87754b) && this.f87755c.equals(c24613d.f87755c)) {
                return true;
            }
        }
        return false;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        return (this.f87754b.hashCode() * 31) + this.f87755c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f87754b + ", signature=" + this.f87755c + '}';
    }
}
