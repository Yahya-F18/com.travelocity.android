package na3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import lu3.C45420c;
import ma3.EnumC46542e;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: CarouselFreeScrollVisibleItemStyle.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Lna3/d;", "", "", "visibleItemCountInCompactWindow", "visibleItemCountInMediumWindow", "visibleItemCountInExpandedWindow", "<init>", "(III)V", "visibleItemCountInAllWindows", "(I)V", "Ll2/h;", "carouselWindowWidth", "b", "(FLandroidx/compose/runtime/a;I)I", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "leadingInnerPadding", "peekWidth", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFFFLandroidx/compose/runtime/a;I)F", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: na3.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CarouselFreeScrollVisibleItemStyle {

    /* renamed from: d */
    public static final int f216068d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int visibleItemCountInCompactWindow;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int visibleItemCountInMediumWindow;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int visibleItemCountInExpandedWindow;

    public CarouselFreeScrollVisibleItemStyle(int i14, int i15, int i16) {
        this.visibleItemCountInCompactWindow = i14;
        this.visibleItemCountInMediumWindow = i15;
        this.visibleItemCountInExpandedWindow = i16;
    }

    /* renamed from: a */
    public final float m168909a(float f14, float f15, float f16, float f17, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-282093411);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-282093411, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.freescroll.CarouselFreeScrollVisibleItemStyle.computeItemWidth (CarouselFreeScrollVisibleItemStyle.kt:47)");
        }
        int iM168910b = m168910b(f14, interfaceC3048a, ((i14 >> 9) & 112) | (i14 & 14));
        if (iM168910b <= 1) {
            f15 = C42759h.m134762p(0);
        }
        float f18 = iM168910b;
        float fM134762p = C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(f14 - f17) - f16) - C42759h.m134762p(f15 * f18)) / f18);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: b */
    public final int m168910b(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(866306334);
        if (C3049b.m12463J()) {
            C3049b.m12472S(866306334, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.freescroll.CarouselFreeScrollVisibleItemStyle.getVisibleItemCount (CarouselFreeScrollVisibleItemStyle.kt:33)");
        }
        C42759h c42759hM134760k = C42759h.m134760k(C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b));
        EnumC46542e enumC46542e = EnumC46542e.f187004e;
        int i15 = C45420c.m143231d(c42759hM134760k, C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(f14)) ? this.visibleItemCountInCompactWindow : C45420c.m143231d(C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()), C42759h.m134760k(EnumC46542e.f187005f.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(f14)) ? this.visibleItemCountInMediumWindow : this.visibleItemCountInExpandedWindow;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return i15;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarouselFreeScrollVisibleItemStyle)) {
            return false;
        }
        CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle = (CarouselFreeScrollVisibleItemStyle) other;
        return this.visibleItemCountInCompactWindow == carouselFreeScrollVisibleItemStyle.visibleItemCountInCompactWindow && this.visibleItemCountInMediumWindow == carouselFreeScrollVisibleItemStyle.visibleItemCountInMediumWindow && this.visibleItemCountInExpandedWindow == carouselFreeScrollVisibleItemStyle.visibleItemCountInExpandedWindow;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.visibleItemCountInCompactWindow) * 31) + Integer.hashCode(this.visibleItemCountInMediumWindow)) * 31) + Integer.hashCode(this.visibleItemCountInExpandedWindow);
    }

    @NotNull
    public String toString() {
        return "CarouselFreeScrollVisibleItemStyle(visibleItemCountInCompactWindow=" + this.visibleItemCountInCompactWindow + ", visibleItemCountInMediumWindow=" + this.visibleItemCountInMediumWindow + ", visibleItemCountInExpandedWindow=" + this.visibleItemCountInExpandedWindow + ")";
    }

    public CarouselFreeScrollVisibleItemStyle(int i14) {
        this(i14, i14, i14);
    }
}
