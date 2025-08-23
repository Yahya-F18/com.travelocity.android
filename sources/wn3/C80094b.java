package wn3;

/* compiled from: MiddleOutStrategy.java */
/* renamed from: wn3.b */
/* loaded from: classes10.dex */
public class C80094b implements InterfaceC80096d {

    /* renamed from: a */
    public final int f330902a;

    public C80094b(int i14) {
        this.f330902a = i14;
    }

    @Override // wn3.InterfaceC80096d
    /* renamed from: a */
    public StackTraceElement[] mo252975a(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i14 = this.f330902a;
        if (length <= i14) {
            return stackTraceElementArr;
        }
        int i15 = i14 / 2;
        int i16 = i14 - i15;
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i14];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, i16);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - i15, stackTraceElementArr2, i16, i15);
        return stackTraceElementArr2;
    }
}
