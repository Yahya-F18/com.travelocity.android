package oj1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesPropertyContextInput;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import pj1.C60326d;
import pj1.C60327e;
import rz2.C66892f0;
import tz2.InterfaceC74590v;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lmd0/s7;", "affiliatesContext", "Lmd0/ze;", "propertyContextInput", "", Element.JSON_PROPERTY_KEY, "Ltz2/v;", "tracker", "Lpj1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/s7;Lmd0/ze;Ljava/lang/String;Ltz2/v;Landroidx/compose/runtime/a;II)Lpj1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oj1.a */
/* loaded from: classes18.dex */
public final class C57807a {
    @NotNull
    /* renamed from: a */
    public static final C60326d m180865a(@NotNull AffiliatesClientContextInput affiliatesContext, @NotNull AffiliatesPropertyContextInput propertyContextInput, String str, @NotNull InterfaceC74590v tracker, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(affiliatesContext, "affiliatesContext");
        Intrinsics.checkNotNullParameter(propertyContextInput, "propertyContextInput");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        interfaceC3048a.mo12271u(-1410194763);
        String str2 = (i15 & 4) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1410194763, i14, -1, "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.utils.getAffiliateAddRemoveFlowViewModel (Utils.kt:17)");
        }
        C60327e c60327e = new C60327e(null, C66892f0.m209675E(interfaceC3048a, 0), affiliatesContext, propertyContextInput, tracker, 1, null);
        int i16 = (i14 >> 3) & 112;
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C60326d.class), interfaceC4101i1M258235a, str2, c60327e, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, (i16 << 3) & 896, 0);
        interfaceC3048a.mo12221Z();
        C60326d c60326d = (C60326d) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c60326d;
    }
}
