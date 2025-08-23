package p174da;

import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import java.util.Arrays;
import java.util.List;
import p205ea.AbstractC24350b;
import p732x9.C81831d;
import p732x9.InterfaceC81830c;

/* compiled from: ShapeGroup.java */
/* renamed from: da.p */
/* loaded from: classes12.dex */
public class C21404p implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73828a;

    /* renamed from: b */
    public final List<InterfaceC21391c> f73829b;

    /* renamed from: c */
    public final boolean f73830c;

    public C21404p(String str, List<InterfaceC21391c> list, boolean z14) {
        this.f73828a = str;
        this.f73829b = list;
        this.f73830c = z14;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81831d(lottieDrawable, abstractC24350b, this, c8619h);
    }

    /* renamed from: b */
    public List<InterfaceC21391c> m62855b() {
        return this.f73829b;
    }

    /* renamed from: c */
    public String m62856c() {
        return this.f73828a;
    }

    /* renamed from: d */
    public boolean m62857d() {
        return this.f73830c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f73828a + "' Shapes: " + Arrays.toString(this.f73829b.toArray()) + '}';
    }
}
