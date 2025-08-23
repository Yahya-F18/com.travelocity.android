package p174da;

import android.graphics.Path;
import ca.C7780a;
import ca.C7783d;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81834g;
import p732x9.InterfaceC81830c;

/* compiled from: ShapeFill.java */
/* renamed from: da.o */
/* loaded from: classes12.dex */
public class C21403o implements InterfaceC21391c {

    /* renamed from: a */
    public final boolean f73822a;

    /* renamed from: b */
    public final Path.FillType f73823b;

    /* renamed from: c */
    public final String f73824c;

    /* renamed from: d */
    public final C7780a f73825d;

    /* renamed from: e */
    public final C7783d f73826e;

    /* renamed from: f */
    public final boolean f73827f;

    public C21403o(String str, boolean z14, Path.FillType fillType, C7780a c7780a, C7783d c7783d, boolean z15) {
        this.f73824c = str;
        this.f73822a = z14;
        this.f73823b = fillType;
        this.f73825d = c7780a;
        this.f73826e = c7783d;
        this.f73827f = z15;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81834g(lottieDrawable, abstractC24350b, this);
    }

    /* renamed from: b */
    public C7780a m62850b() {
        return this.f73825d;
    }

    /* renamed from: c */
    public Path.FillType m62851c() {
        return this.f73823b;
    }

    /* renamed from: d */
    public String m62852d() {
        return this.f73824c;
    }

    /* renamed from: e */
    public C7783d m62853e() {
        return this.f73826e;
    }

    /* renamed from: f */
    public boolean m62854f() {
        return this.f73827f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f73822a + '}';
    }
}
