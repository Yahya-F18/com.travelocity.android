package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloatAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J/\u0010\b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\tJ'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\b\b\u0000\u0010\u0010*\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0003"}, m122960d2 = {"Lv/o0;", "Lv/i;", "", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "e", "(JFFF)F", "b", "d", "(FFF)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFF)J", "Lv/q;", "V", "Lv/z1;", "converter", "Lv/h2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/z1;)Lv/h2;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.o0 */
/* loaded from: classes.dex */
public interface InterfaceC76935o0 extends InterfaceC76910i<Float> {
    /* renamed from: b */
    float mo241060b(long playTimeNanos, float initialValue, float targetValue, float initialVelocity);

    /* renamed from: c */
    long mo241061c(float initialValue, float targetValue, float initialVelocity);

    /* renamed from: d */
    default float mo241062d(float initialValue, float targetValue, float initialVelocity) {
        return mo241060b(mo241061c(initialValue, targetValue, initialVelocity), initialValue, targetValue, initialVelocity);
    }

    /* renamed from: e */
    float mo241063e(long playTimeNanos, float initialValue, float targetValue, float initialVelocity);

    @Override // kotlin.InterfaceC76910i
    @NotNull
    /* renamed from: a */
    default <V extends AbstractC76942q> C76909h2<V> mo240896a(@NotNull InterfaceC76972z1<Float, V> converter) {
        return new C76909h2<>(this);
    }
}
