package uk3;

/* compiled from: Retries.java */
/* renamed from: uk3.b */
/* loaded from: classes10.dex */
public final class C75883b {
    /* renamed from: a */
    public static <TInput, TResult, TException extends Throwable> TResult m237874a(int i14, TInput tinput, InterfaceC75882a<TInput, TResult, TException> interfaceC75882a, InterfaceC75884c<TInput, TResult> interfaceC75884c) throws Throwable {
        TResult tresultApply;
        if (i14 < 1) {
            return interfaceC75882a.apply(tinput);
        }
        do {
            tresultApply = interfaceC75882a.apply(tinput);
            tinput = interfaceC75884c.mo172489a(tinput, tresultApply);
            if (tinput == null) {
                break;
            }
            i14--;
        } while (i14 >= 1);
        return tresultApply;
    }
}
