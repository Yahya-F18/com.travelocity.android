package kotlin;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotDoubleState.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, m122960d2 = {"Ln0/d1;", "", "Ln0/i1;", "", "value", "getValue", "()Ljava/lang/Double;", "h", "(D)V", "r", "()D", "p", "doubleValue", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.d1 */
/* loaded from: classes.dex */
public interface InterfaceC53424d1 extends InterfaceC53426d3, InterfaceC53449i1<Double> {
    /* renamed from: h */
    default void m167395h(double d14) {
        mo12765p(d14);
    }

    /* renamed from: p */
    void mo12765p(double d14);

    /* renamed from: r */
    double mo12766r();

    @Override // kotlin.InterfaceC53449i1
    /* bridge */ /* synthetic */ default void setValue(Double d14) {
        m167395h(d14.doubleValue());
    }

    @Override // kotlin.InterfaceC53426d3
    @NotNull
    default Double getValue() {
        return Double.valueOf(mo12766r());
    }
}
