package lo3;

/* compiled from: SystemClock.java */
/* renamed from: lo3.b */
/* loaded from: classes10.dex */
public class C44486b implements InterfaceC44485a {

    /* renamed from: a */
    public static C44486b f178588a;

    /* renamed from: a */
    public static C44486b m139991a() {
        if (f178588a == null) {
            f178588a = new C44486b();
        }
        return f178588a;
    }

    @Override // lo3.InterfaceC44485a
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
