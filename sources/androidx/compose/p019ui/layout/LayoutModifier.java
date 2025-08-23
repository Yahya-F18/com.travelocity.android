package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayoutModifier.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J&\u0010\n\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\r*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\r*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J#\u0010\u0013\u001a\u00020\r*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J#\u0010\u0014\u001a\u00020\r*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0010ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/Modifier$Element;", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public interface LayoutModifier extends Modifier.Element {
    default int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C3333o0.f18884a.m14140a(this, interfaceC3340s, interfaceC3338r, i14);
    }

    default int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C3333o0.f18884a.m14141b(this, interfaceC3340s, interfaceC3338r, i14);
    }

    @NotNull
    /* renamed from: measure-3p2s80s */
    InterfaceC3324l0 mo279705measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14);

    default int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C3333o0.f18884a.m14142c(this, interfaceC3340s, interfaceC3338r, i14);
    }

    default int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C3333o0.f18884a.m14143d(this, interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    /* bridge */ /* synthetic */ default Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }
}
