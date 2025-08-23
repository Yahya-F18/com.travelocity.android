package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.C3336q;
import androidx.compose.p019ui.layout.InterfaceC3330n0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Row.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0004*\u00020\u0004H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/layout/p1;", "Landroidx/compose/foundation/layout/o1;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "", TextElement.JSON_PROPERTY_WEIGHT, "", "fill", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FZ)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/c$c;", "alignment", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$c;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/q;", "alignmentLine", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/q;)Landroidx/compose/ui/Modifier;", "d", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/n0;", "", "alignmentLineBlock", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.p1 */
/* loaded from: classes.dex */
public final class C2038p1 implements InterfaceC2035o1 {

    /* renamed from: a */
    @NotNull
    public static final C2038p1 f10238a = new C2038p1();

    @Override // androidx.compose.foundation.layout.InterfaceC2035o1
    @NotNull
    /* renamed from: a */
    public Modifier mo7511a(@NotNull Modifier modifier, float f14, boolean z14) {
        if (f14 > MapConstants.DEFAULT_COORDINATE) {
            return modifier.then(new LayoutWeightElement(C41123b.m123973k(f14, Float.MAX_VALUE), z14));
        }
        throw new IllegalArgumentException(("invalid weight " + f14 + "; must be greater than zero").toString());
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2035o1
    @NotNull
    /* renamed from: b */
    public Modifier mo7512b(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC3330n0, Integer> function1) {
        return modifier.then(new WithAlignmentLineBlockElement(function1));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2035o1
    @NotNull
    /* renamed from: c */
    public Modifier mo7513c(@NotNull Modifier modifier, @NotNull InterfaceC3070c.c cVar) {
        return modifier.then(new VerticalAlignElement(cVar));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2035o1
    @NotNull
    /* renamed from: d */
    public Modifier mo7514d(@NotNull Modifier modifier) {
        return m7545f(modifier, C3293b.m13969a());
    }

    @NotNull
    /* renamed from: f */
    public Modifier m7545f(@NotNull Modifier modifier, @NotNull C3336q c3336q) {
        return modifier.then(new WithAlignmentLineElement(c3336q));
    }
}
