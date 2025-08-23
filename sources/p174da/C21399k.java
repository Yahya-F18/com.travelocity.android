package p174da;

import android.graphics.PointF;
import ca.C7781b;
import ca.InterfaceC7792m;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81842o;
import p732x9.InterfaceC81830c;

/* compiled from: RectangleShape.java */
/* renamed from: da.k */
/* loaded from: classes12.dex */
public class C21399k implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73807a;

    /* renamed from: b */
    public final InterfaceC7792m<PointF, PointF> f73808b;

    /* renamed from: c */
    public final InterfaceC7792m<PointF, PointF> f73809c;

    /* renamed from: d */
    public final C7781b f73810d;

    /* renamed from: e */
    public final boolean f73811e;

    public C21399k(String str, InterfaceC7792m<PointF, PointF> interfaceC7792m, InterfaceC7792m<PointF, PointF> interfaceC7792m2, C7781b c7781b, boolean z14) {
        this.f73807a = str;
        this.f73808b = interfaceC7792m;
        this.f73809c = interfaceC7792m2;
        this.f73810d = c7781b;
        this.f73811e = z14;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81842o(lottieDrawable, abstractC24350b, this);
    }

    /* renamed from: b */
    public C7781b m62832b() {
        return this.f73810d;
    }

    /* renamed from: c */
    public String m62833c() {
        return this.f73807a;
    }

    /* renamed from: d */
    public InterfaceC7792m<PointF, PointF> m62834d() {
        return this.f73808b;
    }

    /* renamed from: e */
    public InterfaceC7792m<PointF, PointF> m62835e() {
        return this.f73809c;
    }

    /* renamed from: f */
    public boolean m62836f() {
        return this.f73811e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f73808b + ", size=" + this.f73809c + '}';
    }
}
