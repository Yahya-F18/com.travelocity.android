package kj1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C36721b2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesAccountDashboardSuccessResponse;
import rz2.C66903q;
import tz2.AbstractC74583o;

/* compiled from: AccountUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lkc/n1$f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkc/n1$f;Landroidx/compose/runtime/a;I)Z", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kj1.a */
/* loaded from: classes18.dex */
public final class C40555a {
    /* renamed from: a */
    public static final boolean m121812a(@NotNull AffiliatesAccountDashboardSuccessResponse.Option option, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        interfaceC3048a.mo12271u(-715491951);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-715491951, i14, -1, "com.eg.shareduicomponents.affiliate.account.isValidOption (AccountUtil.kt:8)");
        }
        boolean z14 = !((option.getAffiliatesMessagingCard().getAction().getAffiliatesOpenCreatorCollectionsAction() != null) || (option.getAffiliatesMessagingCard().getAction().getAffiliatesOpenCreatorShopAction() != null)) || C36721b2.m109738d((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }
}
