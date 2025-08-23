package p174da;

import android.graphics.Path;
import ca.C7781b;
import ca.C7782c;
import ca.C7783d;
import ca.C7785f;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81835h;
import p732x9.InterfaceC81830c;

/* compiled from: GradientFill.java */
/* renamed from: da.e */
/* loaded from: classes12.dex */
public class C21393e implements InterfaceC21391c {

    /* renamed from: a */
    public final EnumC21395g f73748a;

    /* renamed from: b */
    public final Path.FillType f73749b;

    /* renamed from: c */
    public final C7782c f73750c;

    /* renamed from: d */
    public final C7783d f73751d;

    /* renamed from: e */
    public final C7785f f73752e;

    /* renamed from: f */
    public final C7785f f73753f;

    /* renamed from: g */
    public final String f73754g;

    /* renamed from: h */
    public final C7781b f73755h;

    /* renamed from: i */
    public final C7781b f73756i;

    /* renamed from: j */
    public final boolean f73757j;

    public C21393e(String str, EnumC21395g enumC21395g, Path.FillType fillType, C7782c c7782c, C7783d c7783d, C7785f c7785f, C7785f c7785f2, C7781b c7781b, C7781b c7781b2, boolean z14) {
        this.f73748a = enumC21395g;
        this.f73749b = fillType;
        this.f73750c = c7782c;
        this.f73751d = c7783d;
        this.f73752e = c7785f;
        this.f73753f = c7785f2;
        this.f73754g = str;
        this.f73755h = c7781b;
        this.f73756i = c7781b2;
        this.f73757j = z14;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81835h(lottieDrawable, c8619h, abstractC24350b, this);
    }

    /* renamed from: b */
    public C7785f m62787b() {
        return this.f73753f;
    }

    /* renamed from: c */
    public Path.FillType m62788c() {
        return this.f73749b;
    }

    /* renamed from: d */
    public C7782c m62789d() {
        return this.f73750c;
    }

    /* renamed from: e */
    public EnumC21395g m62790e() {
        return this.f73748a;
    }

    /* renamed from: f */
    public String m62791f() {
        return this.f73754g;
    }

    /* renamed from: g */
    public C7783d m62792g() {
        return this.f73751d;
    }

    /* renamed from: h */
    public C7785f m62793h() {
        return this.f73752e;
    }

    /* renamed from: i */
    public boolean m62794i() {
        return this.f73757j;
    }
}
