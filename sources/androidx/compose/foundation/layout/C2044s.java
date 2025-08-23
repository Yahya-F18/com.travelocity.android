package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Column.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/foundation/layout/s;", "Landroidx/compose/foundation/layout/q;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "", TextElement.JSON_PROPERTY_WEIGHT, "", "fill", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FZ)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/c$b;", "alignment", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$b;)Landroidx/compose/ui/Modifier;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.s */
/* loaded from: classes.dex */
public final class C2044s implements InterfaceC2039q {

    /* renamed from: a */
    @NotNull
    public static final C2044s f10280a = new C2044s();

    @Override // androidx.compose.foundation.layout.InterfaceC2039q
    @NotNull
    /* renamed from: a */
    public Modifier mo7547a(@NotNull Modifier modifier, float f14, boolean z14) {
        if (f14 > MapConstants.DEFAULT_COORDINATE) {
            return modifier.then(new LayoutWeightElement(C41123b.m123973k(f14, Float.MAX_VALUE), z14));
        }
        throw new IllegalArgumentException(("invalid weight " + f14 + "; must be greater than zero").toString());
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2039q
    @NotNull
    /* renamed from: c */
    public Modifier mo7548c(@NotNull Modifier modifier, @NotNull InterfaceC3070c.b bVar) {
        return modifier.then(new HorizontalAlignElement(bVar));
    }
}
