package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorizedAnimationSpec.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J/\u0010\u0019\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J'\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u001a\u0010\"\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010&\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010%¨\u0006'"}, m122960d2 = {"Lv/j2;", "Lv/q;", "V", "Lv/c2;", "Lv/f2;", DialogElement.JSON_PROPERTY_ANIMATION, "Lv/h1;", "repeatMode", "Lv/r1;", "initialStartOffset", "<init>", "(Lv/f2;Lv/h1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "playTimeNanos", "h", "(J)J", "start", "startVelocity", "end", "i", "(JLv/q;Lv/q;Lv/q;)Lv/q;", "initialValue", "targetValue", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "b", "(Lv/q;Lv/q;Lv/q;)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/f2;", "Lv/h1;", "J", "getDurationNanos$animation_core_release", "()J", "durationNanos", "initialOffsetNanos", "", "()Z", "isInfinite", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.j2 */
/* loaded from: classes.dex */
public final class C76917j2<V extends AbstractC76942q> implements InterfaceC76889c2<V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76901f2<V> animation;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC76908h1 repeatMode;

    /* renamed from: c, reason: from kotlin metadata */
    public final long durationNanos;

    /* renamed from: d, reason: from kotlin metadata */
    public final long initialOffsetNanos;

    public /* synthetic */ C76917j2(InterfaceC76901f2 interfaceC76901f2, EnumC76908h1 enumC76908h1, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC76901f2, enumC76908h1, j14);
    }

    /* renamed from: h */
    private final long m240983h(long playTimeNanos) {
        long j14 = this.initialOffsetNanos;
        if (playTimeNanos + j14 <= 0) {
            return 0L;
        }
        long j15 = playTimeNanos + j14;
        long j16 = this.durationNanos;
        long j17 = j15 / j16;
        return (this.repeatMode == EnumC76908h1.Restart || j17 % ((long) 2) == 0) ? j15 - (j17 * j16) : ((j17 + 1) * j16) - j15;
    }

    /* renamed from: i */
    private final V m240984i(long playTimeNanos, V start, V startVelocity, V end) {
        long j14 = this.initialOffsetNanos;
        long j15 = playTimeNanos + j14;
        long j16 = this.durationNanos;
        return j15 > j16 ? this.animation.mo240907d(j16 - j14, start, end, startVelocity) : startVelocity;
    }

    @Override // kotlin.InterfaceC76889c2
    /* renamed from: a */
    public boolean mo240904a() {
        return true;
    }

    @Override // kotlin.InterfaceC76889c2
    /* renamed from: b */
    public long mo240905b(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return Long.MAX_VALUE;
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: c */
    public V mo240906c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return this.animation.mo240906c(m240983h(playTimeNanos), initialValue, targetValue, m240984i(playTimeNanos, initialValue, initialVelocity, targetValue));
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: d */
    public V mo240907d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return this.animation.mo240907d(m240983h(playTimeNanos), initialValue, targetValue, m240984i(playTimeNanos, initialValue, initialVelocity, targetValue));
    }

    public C76917j2(InterfaceC76901f2<V> interfaceC76901f2, EnumC76908h1 enumC76908h1, long j14) {
        this.animation = interfaceC76901f2;
        this.repeatMode = enumC76908h1;
        this.durationNanos = (interfaceC76901f2.getDelayMillis() + interfaceC76901f2.mo240941g()) * 1000000;
        this.initialOffsetNanos = j14 * 1000000;
    }
}
