package p174da;

import ca.C7781b;
import ca.C7791l;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81843p;
import p732x9.InterfaceC81830c;

/* compiled from: Repeater.java */
/* renamed from: da.l */
/* loaded from: classes12.dex */
public class C21400l implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73812a;

    /* renamed from: b */
    public final C7781b f73813b;

    /* renamed from: c */
    public final C7781b f73814c;

    /* renamed from: d */
    public final C7791l f73815d;

    /* renamed from: e */
    public final boolean f73816e;

    public C21400l(String str, C7781b c7781b, C7781b c7781b2, C7791l c7791l, boolean z14) {
        this.f73812a = str;
        this.f73813b = c7781b;
        this.f73814c = c7781b2;
        this.f73815d = c7791l;
        this.f73816e = z14;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81843p(lottieDrawable, abstractC24350b, this);
    }

    /* renamed from: b */
    public C7781b m62837b() {
        return this.f73813b;
    }

    /* renamed from: c */
    public String m62838c() {
        return this.f73812a;
    }

    /* renamed from: d */
    public C7781b m62839d() {
        return this.f73814c;
    }

    /* renamed from: e */
    public C7791l m62840e() {
        return this.f73815d;
    }

    /* renamed from: f */
    public boolean m62841f() {
        return this.f73816e;
    }
}
