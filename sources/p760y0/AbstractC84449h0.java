package p760y0;

import kotlin.C53432f;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StateObjectImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m122960d2 = {"Ly0/h0;", "Ly0/g0;", "<init>", "()V", "Ly0/g;", "reader", "", "recordReadIn-h_f27i8$runtime_release", "(I)V", "recordReadIn", "", "isReadIn-h_f27i8$runtime_release", "(I)Z", "isReadIn", "Ln0/f;", "readerKind", "Ln0/f;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC84449h0 implements InterfaceC84447g0 {
    public static final int $stable = 0;

    @NotNull
    private final C53432f readerKind = new C53432f(0);

    /* renamed from: isReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final boolean m280462isReadInh_f27i8$runtime_release(int reader) {
        return (C84446g.m265738a(this.readerKind.get()) & reader) != 0;
    }

    /* renamed from: recordReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final void m280463recordReadInh_f27i8$runtime_release(int reader) {
        int iM265738a;
        do {
            iM265738a = C84446g.m265738a(this.readerKind.get());
            if ((iM265738a & reader) != 0) {
                return;
            }
        } while (!this.readerKind.compareAndSet(iM265738a, C84446g.m265738a(iM265738a | reader)));
    }
}
