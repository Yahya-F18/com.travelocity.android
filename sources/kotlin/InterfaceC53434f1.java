package kotlin;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotIntState.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, m122960d2 = {"Ln0/f1;", "Ln0/m0;", "Ln0/i1;", "", "value", "getValue", "()Ljava/lang/Integer;", "setValue", "(I)V", "getIntValue", "()I", "setIntValue", "intValue", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.f1 */
/* loaded from: classes.dex */
public interface InterfaceC53434f1 extends InterfaceC53467m0, InterfaceC53449i1<Integer> {
    @Override // kotlin.InterfaceC53467m0
    int getIntValue();

    void setIntValue(int i14);

    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        setValue(((Number) obj).intValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.InterfaceC53426d3
    @NotNull
    default Integer getValue() {
        return Integer.valueOf(getIntValue());
    }

    default void setValue(int i14) {
        setIntValue(i14);
    }
}
