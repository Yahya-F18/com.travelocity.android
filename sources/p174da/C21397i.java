package p174da;

import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import p205ea.AbstractC24350b;
import p315ia.C33940d;
import p732x9.C81839l;
import p732x9.InterfaceC81830c;

/* compiled from: MergePaths.java */
/* renamed from: da.i */
/* loaded from: classes12.dex */
public class C21397i implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73783a;

    /* renamed from: b */
    public final a f73784b;

    /* renamed from: c */
    public final boolean f73785c;

    /* compiled from: MergePaths.java */
    /* renamed from: da.i$a */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        /* renamed from: b */
        public static a m62818b(int i14) {
            return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public C21397i(String str, a aVar, boolean z14) {
        this.f73783a = str;
        this.f73784b = aVar;
        this.f73785c = z14;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        if (lottieDrawable.m34757A()) {
            return new C81839l(this);
        }
        C33940d.m100966c("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* renamed from: b */
    public a m62814b() {
        return this.f73784b;
    }

    /* renamed from: c */
    public String m62815c() {
        return this.f73783a;
    }

    /* renamed from: d */
    public boolean m62816d() {
        return this.f73785c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f73784b + '}';
    }
}
