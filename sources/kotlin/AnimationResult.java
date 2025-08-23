package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Animatable.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B#\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lv/g;", "T", "Lv/q;", "V", "", "Lv/k;", "endState", "Lv/e;", "endReason", "<init>", "(Lv/k;Lv/e;)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/k;", "b", "()Lv/k;", "Lv/e;", "()Lv/e;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.g, reason: from toString */
/* loaded from: classes.dex */
public final class AnimationResult<T, V extends AbstractC76942q> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AnimationState<T, V> endState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC76894e endReason;

    public AnimationResult(@NotNull AnimationState<T, V> animationState, @NotNull EnumC76894e enumC76894e) {
        this.endState = animationState;
        this.endReason = enumC76894e;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC76894e getEndReason() {
        return this.endReason;
    }

    @NotNull
    /* renamed from: b */
    public final AnimationState<T, V> m240943b() {
        return this.endState;
    }

    @NotNull
    public String toString() {
        return "AnimationResult(endReason=" + this.endReason + ", endState=" + this.endState + ')';
    }
}
