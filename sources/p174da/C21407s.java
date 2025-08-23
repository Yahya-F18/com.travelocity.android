package p174da;

import ca.C7781b;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81848u;
import p732x9.InterfaceC81830c;

/* compiled from: ShapeTrimPath.java */
/* renamed from: da.s */
/* loaded from: classes12.dex */
public class C21407s implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73855a;

    /* renamed from: b */
    public final a f73856b;

    /* renamed from: c */
    public final C7781b f73857c;

    /* renamed from: d */
    public final C7781b f73858d;

    /* renamed from: e */
    public final C7781b f73859e;

    /* renamed from: f */
    public final boolean f73860f;

    /* compiled from: ShapeTrimPath.java */
    /* renamed from: da.s$a */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        /* renamed from: b */
        public static a m62882b(int i14) {
            if (i14 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i14 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i14);
        }
    }

    public C21407s(String str, a aVar, C7781b c7781b, C7781b c7781b2, C7781b c7781b3, boolean z14) {
        this.f73855a = str;
        this.f73856b = aVar;
        this.f73857c = c7781b;
        this.f73858d = c7781b2;
        this.f73859e = c7781b3;
        this.f73860f = z14;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81848u(abstractC24350b, this);
    }

    /* renamed from: b */
    public C7781b m62875b() {
        return this.f73858d;
    }

    /* renamed from: c */
    public String m62876c() {
        return this.f73855a;
    }

    /* renamed from: d */
    public C7781b m62877d() {
        return this.f73859e;
    }

    /* renamed from: e */
    public C7781b m62878e() {
        return this.f73857c;
    }

    /* renamed from: f */
    public a m62879f() {
        return this.f73856b;
    }

    /* renamed from: g */
    public boolean m62880g() {
        return this.f73860f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f73857c + ", end: " + this.f73858d + ", offset: " + this.f73859e + "}";
    }
}
