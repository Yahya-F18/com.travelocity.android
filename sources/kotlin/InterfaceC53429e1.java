package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotFloatState.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, m122960d2 = {"Ln0/e1;", "Ln0/h0;", "Ln0/i1;", "", "value", "getValue", "()Ljava/lang/Float;", "g", "(F)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "k", "floatValue", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.e1 */
/* loaded from: classes.dex */
public interface InterfaceC53429e1 extends InterfaceC53443h0, InterfaceC53449i1<Float> {
    @Override // kotlin.InterfaceC53443h0
    /* renamed from: a */
    float mo12771a();

    /* renamed from: g */
    default void m167397g(float f14) {
        mo12772k(f14);
    }

    /* renamed from: k */
    void mo12772k(float f14);

    @Override // kotlin.InterfaceC53449i1
    /* bridge */ /* synthetic */ default void setValue(Float f14) {
        m167397g(f14.floatValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.InterfaceC53426d3
    @NotNull
    default Float getValue() {
        return Float.valueOf(mo12771a());
    }
}
