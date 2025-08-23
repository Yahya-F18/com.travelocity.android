package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00028\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\"\u0004\b\u000e\u0010\u000f\u0082\u0001\u0001\u0010¨\u0006\u0011"}, m122960d2 = {"Lv/y0;", "T", "", "value", "Lv/d0;", "easing", "<init>", "(Ljava/lang/Object;Lv/d0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Lv/d0;", "()Lv/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv/d0;)V", "Lv/z0$a;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.y0 */
/* loaded from: classes.dex */
public abstract class AbstractC76968y0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final T value;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC76891d0 easing;

    public /* synthetic */ AbstractC76968y0(Object obj, InterfaceC76891d0 interfaceC76891d0, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, interfaceC76891d0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC76891d0 getEasing() {
        return this.easing;
    }

    /* renamed from: b */
    public final T m241278b() {
        return this.value;
    }

    /* renamed from: c */
    public final void m241279c(@NotNull InterfaceC76891d0 interfaceC76891d0) {
        this.easing = interfaceC76891d0;
    }

    public AbstractC76968y0(T t14, InterfaceC76891d0 interfaceC76891d0) {
        this.value = t14;
        this.easing = interfaceC76891d0;
    }
}
