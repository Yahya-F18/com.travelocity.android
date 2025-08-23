package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pt2.C60976f;
import pt2.TripsUINavigationAction;
import t50.TripsUIToast;
import wt2.C80871f;
import wt2.InterfaceC80868c;

/* compiled from: TripsToastSignalPayload.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lt50/r4;", "toast", "Ltv2/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt50/r4;)Ltv2/s0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.t0 */
/* loaded from: classes2.dex */
public final class C74265t0 {
    @NotNull
    /* renamed from: a */
    public static final TripsToastSignalPayload m234031a(@NotNull TripsUIToast toast) {
        UiLinkAction uiLinkAction;
        UiLinkAction uiLinkAction2;
        Intrinsics.checkNotNullParameter(toast, "toast");
        String text = toast.getText();
        String actionText = toast.getActionText();
        TripsUIToast.Action action = toast.getAction();
        InterfaceC80868c interfaceC80868cM255877h = null;
        TripsUINavigationAction tripsUINavigationActionM190426a = (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null) ? null : C60976f.m190426a(uiLinkAction2);
        TripsUIToast.Action action2 = toast.getAction();
        if (action2 != null && (uiLinkAction = action2.getUiLinkAction()) != null) {
            interfaceC80868cM255877h = C80871f.m255877h(uiLinkAction);
        }
        return new TripsToastSignalPayload(text, actionText, tripsUINavigationActionM190426a, interfaceC80868cM255877h, null, toast.getAnalytics().getClientSideImpressionEventAnalytics(), false, toast.getClickstreamAnalytics(), 80, null);
    }
}
