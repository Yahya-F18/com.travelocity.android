package gw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rb0.ManageExternalItemsEntryPointCard;
import rb0.ManageExternalItemsEntryPointEmptyStateAction;
import rb0.ManageExternalItemsEntryPointLinkEmailAction;
import rb0.ManageExternalItemsEntryPointManageItemsAction;
import rb0.ManageExternalItemsEntryPointOnboardingAction;
import rb0.ManageExternalItemsForwardEmailAction;

/* compiled from: ExternalItemsCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0017\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\r*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0011*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lrb0/d0$a;", "Lrb0/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrb0/d0$a;)Lrb0/q0;", "linkEmailAction", "Lrb0/v0;", "d", "(Lrb0/d0$a;)Lrb0/v0;", "manageItemsAction", "Lrb0/c1;", "e", "(Lrb0/d0$a;)Lrb0/c1;", "onboardingAction", "Lrb0/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrb0/d0$a;)Lrb0/k0;", "emptyStateAction", "Lrb0/j1;", "b", "(Lrb0/d0$a;)Lrb0/j1;", "forwardEmailAction", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw2.h0 */
/* loaded from: classes2.dex */
public final class C30922h0 {
    /* renamed from: a */
    public static final ManageExternalItemsEntryPointEmptyStateAction m92102a(@NotNull ManageExternalItemsEntryPointCard.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        return action.getManageExternalItemsEntryPointAction().getManageExternalItemsEntryPointEmptyStateAction();
    }

    /* renamed from: b */
    public static final ManageExternalItemsForwardEmailAction m92103b(@NotNull ManageExternalItemsEntryPointCard.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        return action.getManageExternalItemsEntryPointAction().getManageExternalItemsForwardEmailAction();
    }

    /* renamed from: c */
    public static final ManageExternalItemsEntryPointLinkEmailAction m92104c(@NotNull ManageExternalItemsEntryPointCard.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        return action.getManageExternalItemsEntryPointAction().getManageExternalItemsEntryPointLinkEmailAction();
    }

    /* renamed from: d */
    public static final ManageExternalItemsEntryPointManageItemsAction m92105d(@NotNull ManageExternalItemsEntryPointCard.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        return action.getManageExternalItemsEntryPointAction().getManageExternalItemsEntryPointManageItemsAction();
    }

    /* renamed from: e */
    public static final ManageExternalItemsEntryPointOnboardingAction m92106e(@NotNull ManageExternalItemsEntryPointCard.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        return action.getManageExternalItemsEntryPointAction().getManageExternalItemsEntryPointOnboardingAction();
    }
}
