package fs3;

import hs3.InterfaceC32968a;
import java.io.Closeable;

/* compiled from: Tracer.java */
/* renamed from: fs3.d */
/* loaded from: classes11.dex */
public interface InterfaceC27989d extends Closeable {

    /* compiled from: Tracer.java */
    /* renamed from: fs3.d$a */
    public interface a {
        /* renamed from: a */
        a mo83375a(InterfaceC27988c interfaceC27988c);

        /* renamed from: b */
        a mo83376b(InterfaceC27987b interfaceC27987b);

        /* renamed from: c */
        a mo83377c(long j14);

        InterfaceC27987b start();
    }

    /* renamed from: N */
    <C> InterfaceC27988c mo83373N(InterfaceC32968a<C> interfaceC32968a, C c14);

    /* renamed from: O0 */
    <C> void mo83374O0(InterfaceC27988c interfaceC27988c, InterfaceC32968a<C> interfaceC32968a, C c14);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    /* renamed from: k */
    a mo28643k(String str);
}
