package ee0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8013e;
import ce0.InterfaceC8019k;
import fe0.InterfaceC27039b;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import xe0.C82584h;
import xe0.C82588l;

/* compiled from: ResourceCacheKey.java */
/* renamed from: ee0.w */
/* loaded from: classes17.dex */
public final class C24632w implements InterfaceC8013e {

    /* renamed from: j */
    public static final C82584h<Class<?>, byte[]> f87937j = new C82584h<>(50);

    /* renamed from: b */
    public final InterfaceC27039b f87938b;

    /* renamed from: c */
    public final InterfaceC8013e f87939c;

    /* renamed from: d */
    public final InterfaceC8013e f87940d;

    /* renamed from: e */
    public final int f87941e;

    /* renamed from: f */
    public final int f87942f;

    /* renamed from: g */
    public final Class<?> f87943g;

    /* renamed from: h */
    public final C8015g f87944h;

    /* renamed from: i */
    public final InterfaceC8019k<?> f87945i;

    public C24632w(InterfaceC27039b interfaceC27039b, InterfaceC8013e interfaceC8013e, InterfaceC8013e interfaceC8013e2, int i14, int i15, InterfaceC8019k<?> interfaceC8019k, Class<?> cls, C8015g c8015g) {
        this.f87938b = interfaceC27039b;
        this.f87939c = interfaceC8013e;
        this.f87940d = interfaceC8013e2;
        this.f87941e = i14;
        this.f87942f = i15;
        this.f87945i = interfaceC8019k;
        this.f87943g = cls;
        this.f87944h = c8015g;
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f87938b.mo80237d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f87941e).putInt(this.f87942f).array();
        this.f87940d.mo33010a(messageDigest);
        this.f87939c.mo33010a(messageDigest);
        messageDigest.update(bArr);
        InterfaceC8019k<?> interfaceC8019k = this.f87945i;
        if (interfaceC8019k != null) {
            interfaceC8019k.mo33010a(messageDigest);
        }
        this.f87944h.mo33010a(messageDigest);
        messageDigest.update(m72848c());
        this.f87938b.put(bArr);
    }

    /* renamed from: c */
    public final byte[] m72848c() {
        C82584h<Class<?>, byte[]> c82584h = f87937j;
        byte[] bArrM260865g = c82584h.m260865g(this.f87943g);
        if (bArrM260865g != null) {
            return bArrM260865g;
        }
        byte[] bytes = this.f87943g.getName().getBytes(InterfaceC8013e.f41267a);
        c82584h.m260867k(this.f87943g, bytes);
        return bytes;
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof C24632w) {
            C24632w c24632w = (C24632w) obj;
            if (this.f87942f == c24632w.f87942f && this.f87941e == c24632w.f87941e && C82588l.m260880c(this.f87945i, c24632w.f87945i) && this.f87943g.equals(c24632w.f87943g) && this.f87939c.equals(c24632w.f87939c) && this.f87940d.equals(c24632w.f87940d) && this.f87944h.equals(c24632w.f87944h)) {
                return true;
            }
        }
        return false;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        int iHashCode = (((((this.f87939c.hashCode() * 31) + this.f87940d.hashCode()) * 31) + this.f87941e) * 31) + this.f87942f;
        InterfaceC8019k<?> interfaceC8019k = this.f87945i;
        if (interfaceC8019k != null) {
            iHashCode = (iHashCode * 31) + interfaceC8019k.hashCode();
        }
        return (((iHashCode * 31) + this.f87943g.hashCode()) * 31) + this.f87944h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f87939c + ", signature=" + this.f87940d + ", width=" + this.f87941e + ", height=" + this.f87942f + ", decodedResourceClass=" + this.f87943g + ", transformation='" + this.f87945i + "', options=" + this.f87944h + '}';
    }
}
