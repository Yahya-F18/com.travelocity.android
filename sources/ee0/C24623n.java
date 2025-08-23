package ee0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8013e;
import ce0.InterfaceC8019k;
import java.security.MessageDigest;
import java.util.Map;
import xe0.C82587k;

/* compiled from: EngineKey.java */
/* renamed from: ee0.n */
/* loaded from: classes17.dex */
public class C24623n implements InterfaceC8013e {

    /* renamed from: b */
    public final Object f87900b;

    /* renamed from: c */
    public final int f87901c;

    /* renamed from: d */
    public final int f87902d;

    /* renamed from: e */
    public final Class<?> f87903e;

    /* renamed from: f */
    public final Class<?> f87904f;

    /* renamed from: g */
    public final InterfaceC8013e f87905g;

    /* renamed from: h */
    public final Map<Class<?>, InterfaceC8019k<?>> f87906h;

    /* renamed from: i */
    public final C8015g f87907i;

    /* renamed from: j */
    public int f87908j;

    public C24623n(Object obj, InterfaceC8013e interfaceC8013e, int i14, int i15, Map<Class<?>, InterfaceC8019k<?>> map, Class<?> cls, Class<?> cls2, C8015g c8015g) {
        this.f87900b = C82587k.m260876d(obj);
        this.f87905g = (InterfaceC8013e) C82587k.m260877e(interfaceC8013e, "Signature must not be null");
        this.f87901c = i14;
        this.f87902d = i15;
        this.f87906h = (Map) C82587k.m260876d(map);
        this.f87903e = (Class) C82587k.m260877e(cls, "Resource class must not be null");
        this.f87904f = (Class) C82587k.m260877e(cls2, "Transcode class must not be null");
        this.f87907i = (C8015g) C82587k.m260876d(c8015g);
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof C24623n) {
            C24623n c24623n = (C24623n) obj;
            if (this.f87900b.equals(c24623n.f87900b) && this.f87905g.equals(c24623n.f87905g) && this.f87902d == c24623n.f87902d && this.f87901c == c24623n.f87901c && this.f87906h.equals(c24623n.f87906h) && this.f87903e.equals(c24623n.f87903e) && this.f87904f.equals(c24623n.f87904f) && this.f87907i.equals(c24623n.f87907i)) {
                return true;
            }
        }
        return false;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        if (this.f87908j == 0) {
            int iHashCode = this.f87900b.hashCode();
            this.f87908j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f87905g.hashCode()) * 31) + this.f87901c) * 31) + this.f87902d;
            this.f87908j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f87906h.hashCode();
            this.f87908j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f87903e.hashCode();
            this.f87908j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f87904f.hashCode();
            this.f87908j = iHashCode5;
            this.f87908j = (iHashCode5 * 31) + this.f87907i.hashCode();
        }
        return this.f87908j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f87900b + ", width=" + this.f87901c + ", height=" + this.f87902d + ", resourceClass=" + this.f87903e + ", transcodeClass=" + this.f87904f + ", signature=" + this.f87905g + ", hashCode=" + this.f87908j + ", transformations=" + this.f87906h + ", options=" + this.f87907i + '}';
    }
}
