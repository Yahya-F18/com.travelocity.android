package gw3;

import cw3.C20890k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: Dispatcher.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lgw3/c;", "Lgw3/f;", "<init>", "()V", "", "parallelism", "", "name", "Lxv3/k0;", "z0", "(ILjava/lang/String;)Lxv3/k0;", "", "close", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw3.c */
/* loaded from: classes11.dex */
public final class C30982c extends C30985f {

    /* renamed from: k */
    @NotNull
    public static final C30982c f115936k = new C30982c();

    public C30982c() {
        super(C30989j.f115948c, C30989j.f115949d, C30989j.f115950e, C30989j.f115946a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        return "Dispatchers.Default";
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: z0 */
    public AbstractC84087k0 mo61090z0(int parallelism, String name) {
        C20890k.m61100a(parallelism);
        return parallelism >= C30989j.f115948c ? C20890k.m61101b(this, name) : super.mo61090z0(parallelism, name);
    }
}
