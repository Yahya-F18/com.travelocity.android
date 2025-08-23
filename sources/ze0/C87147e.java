package ze0;

/* compiled from: PreserveAspectRatio.java */
/* renamed from: ze0.e */
/* loaded from: classes17.dex */
public class C87147e {

    /* renamed from: c */
    public static final C87147e f360315c = new C87147e(null, null);

    /* renamed from: d */
    public static final C87147e f360316d = new C87147e(a.none, null);

    /* renamed from: e */
    public static final C87147e f360317e;

    /* renamed from: f */
    public static final C87147e f360318f;

    /* renamed from: g */
    public static final C87147e f360319g;

    /* renamed from: h */
    public static final C87147e f360320h;

    /* renamed from: i */
    public static final C87147e f360321i;

    /* renamed from: j */
    public static final C87147e f360322j;

    /* renamed from: k */
    public static final C87147e f360323k;

    /* renamed from: a */
    public a f360324a;

    /* renamed from: b */
    public b f360325b;

    /* compiled from: PreserveAspectRatio.java */
    /* renamed from: ze0.e$a */
    public enum a {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    /* compiled from: PreserveAspectRatio.java */
    /* renamed from: ze0.e$b */
    public enum b {
        meet,
        slice
    }

    static {
        a aVar = a.xMidYMid;
        b bVar = b.meet;
        f360317e = new C87147e(aVar, bVar);
        a aVar2 = a.xMinYMin;
        f360318f = new C87147e(aVar2, bVar);
        f360319g = new C87147e(a.xMaxYMax, bVar);
        f360320h = new C87147e(a.xMidYMin, bVar);
        f360321i = new C87147e(a.xMidYMax, bVar);
        b bVar2 = b.slice;
        f360322j = new C87147e(aVar, bVar2);
        f360323k = new C87147e(aVar2, bVar2);
    }

    public C87147e(a aVar, b bVar) {
        this.f360324a = aVar;
        this.f360325b = bVar;
    }

    /* renamed from: a */
    public a m273514a() {
        return this.f360324a;
    }

    /* renamed from: b */
    public b m273515b() {
        return this.f360325b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C87147e c87147e = (C87147e) obj;
        return this.f360324a == c87147e.f360324a && this.f360325b == c87147e.f360325b;
    }

    public String toString() {
        return this.f360324a + " " + this.f360325b;
    }
}
