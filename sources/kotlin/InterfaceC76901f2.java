package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorizedAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, m122960d2 = {"Lv/f2;", "Lv/q;", "V", "Lv/g2;", "initialValue", "targetValue", "initialVelocity", "", "b", "(Lv/q;Lv/q;Lv/q;)J", "", "g", "()I", "durationMillis", PhoneLaunchActivity.TAG, "delayMillis", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.f2 */
/* loaded from: classes.dex */
public interface InterfaceC76901f2<V extends AbstractC76942q> extends InterfaceC76905g2<V> {
    @Override // kotlin.InterfaceC76889c2
    /* renamed from: b */
    default long mo240905b(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (mo240940f() + mo240941g()) * 1000000;
    }

    /* renamed from: f */
    int mo240940f();

    /* renamed from: g */
    int mo240941g();
}
