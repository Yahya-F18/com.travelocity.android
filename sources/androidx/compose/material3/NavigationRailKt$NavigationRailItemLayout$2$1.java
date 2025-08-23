package androidx.compose.material3;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import java.util.NoSuchElementException;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;

/* compiled from: NavigationRail.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class NavigationRailKt$NavigationRailItemLayout$2$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ Function0<Float> f16074a;

    /* renamed from: b */
    public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f16075b;

    /* renamed from: c */
    public final /* synthetic */ boolean f16076c;

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        InterfaceC3318j0 interfaceC3318j0;
        AbstractC3298c1 abstractC3298c1Mo14089Y0;
        InterfaceC3327m0 interfaceC3327m02 = interfaceC3327m0;
        float fFloatValue = this.f16074a.invoke().floatValue();
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i14 = 0;
        while (i14 < size) {
            InterfaceC3318j0 interfaceC3318j02 = list.get(i14);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), IconElement.JSON_PROPERTY_ICON)) {
                AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j02.mo14089Y0(jM134719d);
                float f14 = 2;
                int i15 = abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + interfaceC3327m02.mo6757S0(C42759h.m134762p(C2938f0.f16823f * f14));
                int iM114355d = C38171b.m114355d(i15 * fFloatValue);
                int i16 = abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + interfaceC3327m02.mo6757S0(C42759h.m134762p((this.f16075b == null ? C2938f0.f16825h : C2938f0.f16824g) * f14));
                int size2 = list.size();
                int i17 = 0;
                while (i17 < size2) {
                    InterfaceC3318j0 interfaceC3318j03 = list.get(i17);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j03), "indicatorRipple")) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j03.mo14089Y0(C42753b.INSTANCE.m134736c(i15, i16));
                        int size3 = list.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size3) {
                                interfaceC3318j0 = null;
                                break;
                            }
                            interfaceC3318j0 = list.get(i18);
                            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), "indicator")) {
                                break;
                            }
                            i18++;
                        }
                        InterfaceC3318j0 interfaceC3318j04 = interfaceC3318j0;
                        AbstractC3298c1 abstractC3298c1Mo14089Y04 = interfaceC3318j04 != null ? interfaceC3318j04.mo14089Y0(C42753b.INSTANCE.m134736c(iM114355d, i16)) : null;
                        if (this.f16075b != null) {
                            int size4 = list.size();
                            for (int i19 = 0; i19 < size4; i19++) {
                                InterfaceC3318j0 interfaceC3318j05 = list.get(i19);
                                if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j05), PillElement.JSON_PROPERTY_LABEL)) {
                                    abstractC3298c1Mo14089Y0 = interfaceC3318j05.mo14089Y0(jM134719d);
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        abstractC3298c1Mo14089Y0 = null;
                        if (this.f16075b == null) {
                            return C2938f0.m11720h(interfaceC3327m02, abstractC3298c1Mo14089Y02, abstractC3298c1Mo14089Y03, abstractC3298c1Mo14089Y04, j14);
                        }
                        Intrinsics.m123812g(abstractC3298c1Mo14089Y0);
                        return C2938f0.m11721i(interfaceC3327m0, abstractC3298c1Mo14089Y0, abstractC3298c1Mo14089Y02, abstractC3298c1Mo14089Y03, abstractC3298c1Mo14089Y04, j14, this.f16076c, fFloatValue);
                    }
                    i17++;
                    interfaceC3327m02 = interfaceC3327m0;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i14++;
            interfaceC3327m02 = interfaceC3327m0;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
