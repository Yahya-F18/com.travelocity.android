package p174da;

import ca.C7787h;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81845r;
import p732x9.InterfaceC81830c;

/* compiled from: ShapePath.java */
/* renamed from: da.q */
/* loaded from: classes12.dex */
public class C21405q implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73831a;

    /* renamed from: b */
    public final int f73832b;

    /* renamed from: c */
    public final C7787h f73833c;

    /* renamed from: d */
    public final boolean f73834d;

    public C21405q(String str, int i14, C7787h c7787h, boolean z14) {
        this.f73831a = str;
        this.f73832b = i14;
        this.f73833c = c7787h;
        this.f73834d = z14;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81845r(lottieDrawable, abstractC24350b, this);
    }

    /* renamed from: b */
    public String m62858b() {
        return this.f73831a;
    }

    /* renamed from: c */
    public C7787h m62859c() {
        return this.f73833c;
    }

    /* renamed from: d */
    public boolean m62860d() {
        return this.f73834d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f73831a + ", index=" + this.f73832b + '}';
    }
}
