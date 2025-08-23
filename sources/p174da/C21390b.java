package p174da;

import android.graphics.PointF;
import ca.C7785f;
import ca.InterfaceC7792m;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81833f;
import p732x9.InterfaceC81830c;

/* compiled from: CircleShape.java */
/* renamed from: da.b */
/* loaded from: classes12.dex */
public class C21390b implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73741a;

    /* renamed from: b */
    public final InterfaceC7792m<PointF, PointF> f73742b;

    /* renamed from: c */
    public final C7785f f73743c;

    /* renamed from: d */
    public final boolean f73744d;

    /* renamed from: e */
    public final boolean f73745e;

    public C21390b(String str, InterfaceC7792m<PointF, PointF> interfaceC7792m, C7785f c7785f, boolean z14, boolean z15) {
        this.f73741a = str;
        this.f73742b = interfaceC7792m;
        this.f73743c = c7785f;
        this.f73744d = z14;
        this.f73745e = z15;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81833f(lottieDrawable, abstractC24350b, this);
    }

    /* renamed from: b */
    public String m62776b() {
        return this.f73741a;
    }

    /* renamed from: c */
    public InterfaceC7792m<PointF, PointF> m62777c() {
        return this.f73742b;
    }

    /* renamed from: d */
    public C7785f m62778d() {
        return this.f73743c;
    }

    /* renamed from: e */
    public boolean m62779e() {
        return this.f73745e;
    }

    /* renamed from: f */
    public boolean m62780f() {
        return this.f73744d;
    }
}
