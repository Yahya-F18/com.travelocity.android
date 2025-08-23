package kq3;

import jq3.C37814c;
import jq3.EnumC37812a;
import jq3.EnumC37813b;

/* compiled from: QRCode.java */
/* renamed from: kq3.f */
/* loaded from: classes11.dex */
public final class C41561f {

    /* renamed from: a */
    public EnumC37813b f165158a;

    /* renamed from: b */
    public EnumC37812a f165159b;

    /* renamed from: c */
    public C37814c f165160c;

    /* renamed from: d */
    public int f165161d = -1;

    /* renamed from: e */
    public C41557b f165162e;

    /* renamed from: b */
    public static boolean m131020b(int i14) {
        return i14 >= 0 && i14 < 8;
    }

    /* renamed from: a */
    public C41557b m131021a() {
        return this.f165162e;
    }

    /* renamed from: c */
    public void m131022c(EnumC37812a enumC37812a) {
        this.f165159b = enumC37812a;
    }

    /* renamed from: d */
    public void m131023d(int i14) {
        this.f165161d = i14;
    }

    /* renamed from: e */
    public void m131024e(C41557b c41557b) {
        this.f165162e = c41557b;
    }

    /* renamed from: f */
    public void m131025f(EnumC37813b enumC37813b) {
        this.f165158a = enumC37813b;
    }

    /* renamed from: g */
    public void m131026g(C37814c c37814c) {
        this.f165160c = c37814c;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder(200);
        sb4.append("<<\n");
        sb4.append(" mode: ");
        sb4.append(this.f165158a);
        sb4.append("\n ecLevel: ");
        sb4.append(this.f165159b);
        sb4.append("\n version: ");
        sb4.append(this.f165160c);
        sb4.append("\n maskPattern: ");
        sb4.append(this.f165161d);
        if (this.f165162e == null) {
            sb4.append("\n matrix: null\n");
        } else {
            sb4.append("\n matrix:\n");
            sb4.append(this.f165162e);
        }
        sb4.append(">>\n");
        return sb4.toString();
    }
}
