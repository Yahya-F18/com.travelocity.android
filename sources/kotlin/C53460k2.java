package kotlin;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0015"}, m122960d2 = {"Ln0/k2;", "T", "", "Landroidx/compose/runtime/a;", "composer", "b", "(Landroidx/compose/runtime/a;)Landroidx/compose/runtime/a;", "", "e", "(Landroidx/compose/runtime/a;)Ljava/lang/String;", "", "d", "(Landroidx/compose/runtime/a;)I", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/runtime/a;", "getComposer$annotations", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: n0.k2 */
/* loaded from: classes.dex */
public final class C53460k2<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3048a composer;

    public /* synthetic */ C53460k2(InterfaceC3048a interfaceC3048a) {
        this.composer = interfaceC3048a;
    }

    /* renamed from: a */
    public static final /* synthetic */ C53460k2 m167471a(InterfaceC3048a interfaceC3048a) {
        return new C53460k2(interfaceC3048a);
    }

    /* renamed from: c */
    public static boolean m167473c(InterfaceC3048a interfaceC3048a, Object obj) {
        return (obj instanceof C53460k2) && Intrinsics.m123810e(interfaceC3048a, ((C53460k2) obj).getComposer());
    }

    /* renamed from: d */
    public static int m167474d(InterfaceC3048a interfaceC3048a) {
        return interfaceC3048a.hashCode();
    }

    /* renamed from: e */
    public static String m167475e(InterfaceC3048a interfaceC3048a) {
        return "SkippableUpdater(composer=" + interfaceC3048a + ')';
    }

    public boolean equals(Object obj) {
        return m167473c(this.composer, obj);
    }

    /* renamed from: f, reason: from getter */
    public final /* synthetic */ InterfaceC3048a getComposer() {
        return this.composer;
    }

    public int hashCode() {
        return m167474d(this.composer);
    }

    public String toString() {
        return m167475e(this.composer);
    }

    @NotNull
    /* renamed from: b */
    public static <T> InterfaceC3048a m167472b(@NotNull InterfaceC3048a interfaceC3048a) {
        return interfaceC3048a;
    }
}
