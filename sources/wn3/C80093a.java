package wn3;

/* compiled from: MiddleOutFallbackStrategy.java */
/* renamed from: wn3.a */
/* loaded from: classes10.dex */
public class C80093a implements InterfaceC80096d {

    /* renamed from: a */
    public final int f330899a;

    /* renamed from: b */
    public final InterfaceC80096d[] f330900b;

    /* renamed from: c */
    public final C80094b f330901c;

    public C80093a(int i14, InterfaceC80096d... interfaceC80096dArr) {
        this.f330899a = i14;
        this.f330900b = interfaceC80096dArr;
        this.f330901c = new C80094b(i14);
    }

    @Override // wn3.InterfaceC80096d
    /* renamed from: a */
    public StackTraceElement[] mo252975a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f330899a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrMo252975a = stackTraceElementArr;
        for (InterfaceC80096d interfaceC80096d : this.f330900b) {
            if (stackTraceElementArrMo252975a.length <= this.f330899a) {
                break;
            }
            stackTraceElementArrMo252975a = interfaceC80096d.mo252975a(stackTraceElementArr);
        }
        return stackTraceElementArrMo252975a.length > this.f330899a ? this.f330901c.mo252975a(stackTraceElementArrMo252975a) : stackTraceElementArrMo252975a;
    }
}
