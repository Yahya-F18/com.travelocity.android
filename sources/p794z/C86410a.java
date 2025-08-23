package p794z;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.AnimationState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapFlingBehavior.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B#\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, m122960d2 = {"Lz/a;", "T", "Lv/q;", "V", "", "remainingOffset", "Lv/k;", "currentAnimationState", "<init>", "(Ljava/lang/Object;Lv/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "b", "()Lv/k;", "Ljava/lang/Object;", "getRemainingOffset", "Lv/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: z.a */
/* loaded from: classes.dex */
public final class C86410a<T, V extends AbstractC76942q> {

    /* renamed from: a, reason: from kotlin metadata */
    public final T remainingOffset;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AnimationState<T, V> currentAnimationState;

    public C86410a(T t14, @NotNull AnimationState<T, V> animationState) {
        this.remainingOffset = t14;
        this.currentAnimationState = animationState;
    }

    /* renamed from: a */
    public final T m271148a() {
        return this.remainingOffset;
    }

    @NotNull
    /* renamed from: b */
    public final AnimationState<T, V> m271149b() {
        return this.currentAnimationState;
    }

    @NotNull
    /* renamed from: c */
    public final AnimationState<T, V> m271150c() {
        return this.currentAnimationState;
    }
}
