package p174da;

import android.graphics.PointF;
import ca.C7781b;
import ca.InterfaceC7792m;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81841n;
import p732x9.InterfaceC81830c;

/* compiled from: PolystarShape.java */
/* renamed from: da.j */
/* loaded from: classes12.dex */
public class C21398j implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73792a;

    /* renamed from: b */
    public final a f73793b;

    /* renamed from: c */
    public final C7781b f73794c;

    /* renamed from: d */
    public final InterfaceC7792m<PointF, PointF> f73795d;

    /* renamed from: e */
    public final C7781b f73796e;

    /* renamed from: f */
    public final C7781b f73797f;

    /* renamed from: g */
    public final C7781b f73798g;

    /* renamed from: h */
    public final C7781b f73799h;

    /* renamed from: i */
    public final C7781b f73800i;

    /* renamed from: j */
    public final boolean f73801j;

    /* renamed from: k */
    public final boolean f73802k;

    /* compiled from: PolystarShape.java */
    /* renamed from: da.j$a */
    public enum a {
        STAR(1),
        POLYGON(2);


        /* renamed from: d */
        public final int f73806d;

        a(int i14) {
            this.f73806d = i14;
        }

        /* renamed from: b */
        public static a m62831b(int i14) {
            for (a aVar : values()) {
                if (aVar.f73806d == i14) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public C21398j(String str, a aVar, C7781b c7781b, InterfaceC7792m<PointF, PointF> interfaceC7792m, C7781b c7781b2, C7781b c7781b3, C7781b c7781b4, C7781b c7781b5, C7781b c7781b6, boolean z14, boolean z15) {
        this.f73792a = str;
        this.f73793b = aVar;
        this.f73794c = c7781b;
        this.f73795d = interfaceC7792m;
        this.f73796e = c7781b2;
        this.f73797f = c7781b3;
        this.f73798g = c7781b4;
        this.f73799h = c7781b5;
        this.f73800i = c7781b6;
        this.f73801j = z14;
        this.f73802k = z15;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81841n(lottieDrawable, abstractC24350b, this);
    }

    /* renamed from: b */
    public C7781b m62819b() {
        return this.f73797f;
    }

    /* renamed from: c */
    public C7781b m62820c() {
        return this.f73799h;
    }

    /* renamed from: d */
    public String m62821d() {
        return this.f73792a;
    }

    /* renamed from: e */
    public C7781b m62822e() {
        return this.f73798g;
    }

    /* renamed from: f */
    public C7781b m62823f() {
        return this.f73800i;
    }

    /* renamed from: g */
    public C7781b m62824g() {
        return this.f73794c;
    }

    /* renamed from: h */
    public InterfaceC7792m<PointF, PointF> m62825h() {
        return this.f73795d;
    }

    /* renamed from: i */
    public C7781b m62826i() {
        return this.f73796e;
    }

    /* renamed from: j */
    public a m62827j() {
        return this.f73793b;
    }

    /* renamed from: k */
    public boolean m62828k() {
        return this.f73801j;
    }

    /* renamed from: l */
    public boolean m62829l() {
        return this.f73802k;
    }
}
