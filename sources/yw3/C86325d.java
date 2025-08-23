package yw3;

import java.util.List;

/* compiled from: TimeInfo.java */
/* renamed from: yw3.d */
/* loaded from: classes11.dex */
public class C86325d {

    /* renamed from: a */
    public final InterfaceC86324c f356233a;

    /* renamed from: b */
    public List<String> f356234b;

    /* renamed from: c */
    public Long f356235c;

    /* renamed from: d */
    public Long f356236d;

    /* renamed from: e */
    public final long f356237e;

    /* renamed from: f */
    public boolean f356238f;

    public C86325d(InterfaceC86324c interfaceC86324c, long j14, boolean z14) {
        this(interfaceC86324c, j14, null, z14);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m270949a() {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yw3.C86325d.m270949a():void");
    }

    /* renamed from: b */
    public InterfaceC86324c m270950b() {
        return this.f356233a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C86325d c86325d = (C86325d) obj;
            if (this.f356237e == c86325d.f356237e && this.f356233a.equals(c86325d.f356233a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f356237e) * 31) + this.f356233a.hashCode();
    }

    public C86325d(InterfaceC86324c interfaceC86324c, long j14, List<String> list, boolean z14) {
        if (interfaceC86324c == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.f356237e = j14;
        this.f356233a = interfaceC86324c;
        this.f356234b = list;
        if (z14) {
            m270949a();
        }
    }
}
