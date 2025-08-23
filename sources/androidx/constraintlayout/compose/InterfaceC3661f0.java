package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.AbstractC3668j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: ConstraintScopeCommon.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m122960d2 = {"Landroidx/constraintlayout/compose/f0;", "", "Landroidx/constraintlayout/compose/j$b;", "anchor", "Ll2/h;", SpacingElement.JSON_PROPERTY_MARGIN, "goneMargin", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/j$b;FF)V", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.f0 */
/* loaded from: classes.dex */
public interface InterfaceC3661f0 {

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.f0$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m15662a(InterfaceC3661f0 interfaceC3661f0, AbstractC3668j.HorizontalAnchor bVar, float f14, float f15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: linkTo-VpY3zN4");
            }
            if ((i14 & 2) != 0) {
                f14 = C42759h.m134762p(0);
            }
            if ((i14 & 4) != 0) {
                f15 = C42759h.m134762p(0);
            }
            interfaceC3661f0.mo15613a(bVar, f14, f15);
        }
    }

    /* renamed from: a */
    void mo15613a(@NotNull AbstractC3668j.HorizontalAnchor anchor, float margin, float goneMargin);
}
