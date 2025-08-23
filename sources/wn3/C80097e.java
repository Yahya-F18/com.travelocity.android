package wn3;

import java.util.Stack;

/* compiled from: TrimmedThrowableData.java */
/* renamed from: wn3.e */
/* loaded from: classes10.dex */
public class C80097e {

    /* renamed from: a */
    public final String f330904a;

    /* renamed from: b */
    public final String f330905b;

    /* renamed from: c */
    public final StackTraceElement[] f330906c;

    /* renamed from: d */
    public final C80097e f330907d;

    public C80097e(String str, String str2, StackTraceElement[] stackTraceElementArr, C80097e c80097e) {
        this.f330904a = str;
        this.f330905b = str2;
        this.f330906c = stackTraceElementArr;
        this.f330907d = c80097e;
    }

    /* renamed from: a */
    public static C80097e m252978a(Throwable th4, InterfaceC80096d interfaceC80096d) {
        Stack stack = new Stack();
        while (th4 != null) {
            stack.push(th4);
            th4 = th4.getCause();
        }
        C80097e c80097e = null;
        while (!stack.isEmpty()) {
            Throwable th5 = (Throwable) stack.pop();
            c80097e = new C80097e(th5.getLocalizedMessage(), th5.getClass().getName(), interfaceC80096d.mo252975a(th5.getStackTrace()), c80097e);
        }
        return c80097e;
    }
}
