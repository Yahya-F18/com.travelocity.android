package p174da;

import ca.InterfaceC7792m;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p732x9.C81844q;
import p732x9.InterfaceC81830c;

/* compiled from: RoundedCorners.java */
/* renamed from: da.m */
/* loaded from: classes12.dex */
public class C21401m implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73817a;

    /* renamed from: b */
    public final InterfaceC7792m<Float, Float> f73818b;

    public C21401m(String str, InterfaceC7792m<Float, Float> interfaceC7792m) {
        this.f73817a = str;
        this.f73818b = interfaceC7792m;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81844q(lottieDrawable, abstractC24350b, this);
    }

    /* renamed from: b */
    public InterfaceC7792m<Float, Float> m62842b() {
        return this.f73818b;
    }

    /* renamed from: c */
    public String m62843c() {
        return this.f73817a;
    }
}
