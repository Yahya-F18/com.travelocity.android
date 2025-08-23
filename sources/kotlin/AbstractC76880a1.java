package kotlin;

import androidx.collection.C1750e0;
import androidx.collection.C1771p;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76968y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\t\u001a\u00028\u0001*\u00028\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0004¢\u0006\u0004\b\t\u0010\nR,\u0010\u0013\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b8G@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R,\u0010\u0015\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b8G@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\u0082\u0001\u0001\u001b¨\u0006\u001c"}, m122960d2 = {"Lv/a1;", "T", "Lv/y0;", "E", "", "<init>", "()V", "Lv/d0;", "easing", "e", "(Lv/y0;Lv/d0;)Lv/y0;", "", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "()I", "d", "(I)V", "durationMillis", "setDelayMillis", "delayMillis", "Landroidx/collection/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/collection/e0;", "()Landroidx/collection/e0;", "keyframes", "Lv/z0$b;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.a1 */
/* loaded from: classes.dex */
public abstract class AbstractC76880a1<T, E extends AbstractC76968y0<T>> {

    /* renamed from: a, reason: from kotlin metadata */
    public int durationMillis;

    /* renamed from: b, reason: from kotlin metadata */
    public int delayMillis;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C1750e0<E> keyframes;

    public /* synthetic */ AbstractC76880a1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a, reason: from getter */
    public final int getDelayMillis() {
        return this.delayMillis;
    }

    /* renamed from: b, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    @NotNull
    /* renamed from: c */
    public final C1750e0<E> m240836c() {
        return this.keyframes;
    }

    /* renamed from: d */
    public final void m240837d(int i14) {
        this.durationMillis = i14;
    }

    @NotNull
    /* renamed from: e */
    public final E m240838e(@NotNull E e14, @NotNull InterfaceC76891d0 interfaceC76891d0) {
        e14.m241279c(interfaceC76891d0);
        return e14;
    }

    public AbstractC76880a1() {
        this.durationMillis = 300;
        this.keyframes = C1771p.m6206b();
    }
}
