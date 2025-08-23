package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotLongState.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, m122960d2 = {"Ln0/g1;", "Ln0/v0;", "Ln0/i1;", "", "value", "getValue", "()Ljava/lang/Long;", PhoneLaunchActivity.TAG, "(J)V", "b", "()J", "x", "longValue", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.g1 */
/* loaded from: classes.dex */
public interface InterfaceC53439g1 extends InterfaceC53503v0, InterfaceC53449i1<Long> {
    @Override // kotlin.InterfaceC53503v0
    /* renamed from: b */
    long mo12781b();

    /* renamed from: f */
    default void m167432f(long j14) {
        mo12783x(j14);
    }

    @Override // kotlin.InterfaceC53449i1
    /* bridge */ /* synthetic */ default void setValue(Long l14) {
        m167432f(l14.longValue());
    }

    /* renamed from: x */
    void mo12783x(long j14);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.InterfaceC53426d3
    @NotNull
    default Long getValue() {
        return Long.valueOf(mo12781b());
    }
}
