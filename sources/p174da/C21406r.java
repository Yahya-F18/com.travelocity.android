package p174da;

import android.graphics.Paint;
import ca.C7780a;
import ca.C7781b;
import ca.C7783d;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import java.util.List;
import p205ea.AbstractC24350b;
import p732x9.C81847t;
import p732x9.InterfaceC81830c;

/* compiled from: ShapeStroke.java */
/* renamed from: da.r */
/* loaded from: classes12.dex */
public class C21406r implements InterfaceC21391c {

    /* renamed from: a */
    public final String f73835a;

    /* renamed from: b */
    public final C7781b f73836b;

    /* renamed from: c */
    public final List<C7781b> f73837c;

    /* renamed from: d */
    public final C7780a f73838d;

    /* renamed from: e */
    public final C7783d f73839e;

    /* renamed from: f */
    public final C7781b f73840f;

    /* renamed from: g */
    public final b f73841g;

    /* renamed from: h */
    public final c f73842h;

    /* renamed from: i */
    public final float f73843i;

    /* renamed from: j */
    public final boolean f73844j;

    /* compiled from: ShapeStroke.java */
    /* renamed from: da.r$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f73845a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f73846b;

        static {
            int[] iArr = new int[c.values().length];
            f73846b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73846b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f73846b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f73845a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f73845a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f73845a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: ShapeStroke.java */
    /* renamed from: da.r$b */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        /* renamed from: b */
        public Paint.Cap m62872b() {
            int i14 = a.f73845a[ordinal()];
            return i14 != 1 ? i14 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    /* compiled from: ShapeStroke.java */
    /* renamed from: da.r$c */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        /* renamed from: b */
        public Paint.Join m62874b() {
            int i14 = a.f73846b[ordinal()];
            if (i14 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i14 == 2) {
                return Paint.Join.MITER;
            }
            if (i14 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public C21406r(String str, C7781b c7781b, List<C7781b> list, C7780a c7780a, C7783d c7783d, C7781b c7781b2, b bVar, c cVar, float f14, boolean z14) {
        this.f73835a = str;
        this.f73836b = c7781b;
        this.f73837c = list;
        this.f73838d = c7780a;
        this.f73839e = c7783d;
        this.f73840f = c7781b2;
        this.f73841g = bVar;
        this.f73842h = cVar;
        this.f73843i = f14;
        this.f73844j = z14;
    }

    @Override // p174da.InterfaceC21391c
    /* renamed from: a */
    public InterfaceC81830c mo32155a(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b) {
        return new C81847t(lottieDrawable, abstractC24350b, this);
    }

    /* renamed from: b */
    public b m62861b() {
        return this.f73841g;
    }

    /* renamed from: c */
    public C7780a m62862c() {
        return this.f73838d;
    }

    /* renamed from: d */
    public C7781b m62863d() {
        return this.f73836b;
    }

    /* renamed from: e */
    public c m62864e() {
        return this.f73842h;
    }

    /* renamed from: f */
    public List<C7781b> m62865f() {
        return this.f73837c;
    }

    /* renamed from: g */
    public float m62866g() {
        return this.f73843i;
    }

    /* renamed from: h */
    public String m62867h() {
        return this.f73835a;
    }

    /* renamed from: i */
    public C7783d m62868i() {
        return this.f73839e;
    }

    /* renamed from: j */
    public C7781b m62869j() {
        return this.f73840f;
    }

    /* renamed from: k */
    public boolean m62870k() {
        return this.f73844j;
    }
}
