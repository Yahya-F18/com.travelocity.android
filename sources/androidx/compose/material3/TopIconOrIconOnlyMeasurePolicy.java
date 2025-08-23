package androidx.compose.material3;

import androidx.compose.material3.internal.C2968s;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.NoSuchElementException;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;

/* compiled from: NavigationItem.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001J,\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\r*\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\"\u001a\u00020\u001e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010%\u001a\u00020\u001e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u001d\u0010(\u001a\u00020\u001e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001d\u0010*\u001a\u00020\u001e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b)\u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, m122960d2 = {"Landroidx/compose/material3/TopIconOrIconOnlyMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_WIDTH, PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getHasLabel", "()Z", "hasLabel", "Lkotlin/Function0;", "", "b", "Lkotlin/jvm/functions/Function0;", "getAnimationProgress", "()Lkotlin/jvm/functions/Function0;", "animationProgress", "Ll2/h;", "F", "getIndicatorHorizontalPadding-D9Ej5fM", "()F", "indicatorHorizontalPadding", "d", "getIndicatorVerticalPadding-D9Ej5fM", "indicatorVerticalPadding", "e", "getIndicatorToLabelVerticalPadding-D9Ej5fM", "indicatorToLabelVerticalPadding", "getTopIconItemVerticalPadding-D9Ej5fM", "topIconItemVerticalPadding", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class TopIconOrIconOnlyMeasurePolicy implements InterfaceC3321k0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean hasLabel;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Float> animationProgress;

    /* renamed from: c, reason: from kotlin metadata */
    public final float indicatorHorizontalPadding;

    /* renamed from: d, reason: from kotlin metadata */
    public final float indicatorVerticalPadding;

    /* renamed from: e, reason: from kotlin metadata */
    public final float indicatorToLabelVerticalPadding;

    /* renamed from: f, reason: from kotlin metadata */
    public final float topIconItemVerticalPadding;

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        InterfaceC3327m0 interfaceC3327m02 = interfaceC3327m0;
        float fFloatValue = this.animationProgress.invoke().floatValue();
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i14 = 0;
        int i15 = 0;
        while (i15 < size) {
            InterfaceC3318j0 interfaceC3318j0 = list.get(i15);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), IconElement.JSON_PROPERTY_ICON)) {
                float f14 = 2;
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42754c.m134753o(jM134719d, -interfaceC3327m02.mo6757S0(C42759h.m134762p(this.indicatorHorizontalPadding * f14)), -interfaceC3327m02.mo6757S0(C42759h.m134762p(this.indicatorVerticalPadding * f14))));
                int i16 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + interfaceC3327m02.mo6757S0(C42759h.m134762p(this.indicatorHorizontalPadding * f14));
                int i17 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + interfaceC3327m02.mo6757S0(C42759h.m134762p(this.indicatorVerticalPadding * f14));
                int iM114355d = C38171b.m114355d(i16 * fFloatValue);
                int size2 = list.size();
                int i18 = 0;
                while (i18 < size2) {
                    InterfaceC3318j0 interfaceC3318j02 = list.get(i18);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), "indicatorRipple")) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j02.mo14089Y0(C42754c.m134745g(jM134719d, C42753b.INSTANCE.m134736c(i16, i17)));
                        int size3 = list.size();
                        int i19 = 0;
                        while (i19 < size3) {
                            InterfaceC3318j0 interfaceC3318j03 = list.get(i19);
                            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j03), "indicator")) {
                                AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j03.mo14089Y0(C42754c.m134745g(jM134719d, C42753b.INSTANCE.m134736c(iM114355d, i17)));
                                if (!this.hasLabel) {
                                    return C2935e0.m11686d(interfaceC3327m02, abstractC3298c1Mo14089Y0, abstractC3298c1Mo14089Y02, abstractC3298c1Mo14089Y03, j14);
                                }
                                int size4 = list.size();
                                while (i14 < size4) {
                                    InterfaceC3318j0 interfaceC3318j04 = list.get(i14);
                                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j04), PillElement.JSON_PROPERTY_LABEL)) {
                                        return C2935e0.m11688f(interfaceC3327m02, interfaceC3318j04.mo14089Y0(C42754c.m134754p(jM134719d, 0, -(abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + interfaceC3327m02.mo6757S0(this.indicatorToLabelVerticalPadding)), 1, null)), abstractC3298c1Mo14089Y0, abstractC3298c1Mo14089Y02, abstractC3298c1Mo14089Y03, j14, this.indicatorToLabelVerticalPadding, this.indicatorVerticalPadding, this.topIconItemVerticalPadding);
                                    }
                                    i14++;
                                    abstractC3298c1Mo14089Y03 = abstractC3298c1Mo14089Y03;
                                    abstractC3298c1Mo14089Y0 = abstractC3298c1Mo14089Y0;
                                    interfaceC3327m02 = interfaceC3327m0;
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            i19++;
                            abstractC3298c1Mo14089Y0 = abstractC3298c1Mo14089Y0;
                            interfaceC3327m02 = interfaceC3327m0;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    i18++;
                    interfaceC3327m02 = interfaceC3327m0;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i15++;
            interfaceC3327m02 = interfaceC3327m0;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        InterfaceC3338r interfaceC3338r;
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC3338r interfaceC3338r2 = list.get(i15);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r2), IconElement.JSON_PROPERTY_ICON)) {
                int iMo14136o0 = interfaceC3338r2.mo14136o0(i14);
                int size2 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size2) {
                        interfaceC3338r = null;
                        break;
                    }
                    interfaceC3338r = list.get(i16);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r), PillElement.JSON_PROPERTY_LABEL)) {
                        break;
                    }
                    i16++;
                }
                InterfaceC3338r interfaceC3338r3 = interfaceC3338r;
                int iMo14136o02 = interfaceC3338r3 != null ? interfaceC3338r3.mo14136o0(i14) : 0;
                float f14 = 2;
                return iMo14136o0 + iMo14136o02 + interfaceC3340s.mo6757S0(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(this.topIconItemVerticalPadding * f14) + C42759h.m134762p(this.indicatorVerticalPadding * f14)) + this.indicatorToLabelVerticalPadding));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
