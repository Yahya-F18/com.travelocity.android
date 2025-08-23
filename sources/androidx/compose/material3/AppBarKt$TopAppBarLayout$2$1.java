package androidx.compose.material3;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: AppBar.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class AppBarKt$TopAppBarLayout$2$1 implements InterfaceC3321k0 {
    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3318j0 interfaceC3318j0 = list.get(i14);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), "navigationIcon")) {
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, 0, 14, null));
                int size2 = list.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    InterfaceC3318j0 interfaceC3318j02 = list.get(i15);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), "actionIcons")) {
                        int iM134727l = C42753b.m134727l(j14) == Integer.MAX_VALUE ? C42753b.m134727l(j14) : C41123b.m123969g((C42753b.m134727l(j14) - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) - interfaceC3318j02.mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, 0, 14, null)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), 0);
                        int size3 = list.size();
                        for (int i16 = 0; i16 < size3; i16++) {
                            InterfaceC3318j0 interfaceC3318j03 = list.get(i16);
                            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j03), "title")) {
                                AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j03.mo14089Y0(C42753b.m134719d(j14, 0, iM134727l, 0, 0, 12, null));
                                if (abstractC3298c1Mo14089Y02.mo14137Z0(C3293b.m13970b()) != Integer.MIN_VALUE) {
                                    abstractC3298c1Mo14089Y02.mo14137Z0(C3293b.m13970b());
                                }
                                throw null;
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
