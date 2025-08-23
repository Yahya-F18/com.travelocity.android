package kotlin;

import aw3.C5607j0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: AbstractSharedFlow.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lbw3/z;", "Law3/s0;", "", "Law3/j0;", "initialValue", "<init>", "(I)V", "delta", "", "Z", "(I)Z", "Y", "()Ljava/lang/Integer;", "value", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.z */
/* loaded from: classes11.dex */
public final class C7182z extends C5607j0<Integer> implements InterfaceC5625s0<Integer> {
    public C7182z(int i14) {
        super(1, Integer.MAX_VALUE, EnumC88742a.f367005e);
        mo25601h(Integer.valueOf(i14));
    }

    @Override // aw3.InterfaceC5625s0
    @NotNull
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(m25632L().intValue());
        }
        return numValueOf;
    }

    /* renamed from: Z */
    public final boolean m30415Z(int delta) {
        boolean zMo25601h;
        synchronized (this) {
            zMo25601h = mo25601h(Integer.valueOf(m25632L().intValue() + delta));
        }
        return zMo25601h;
    }
}
