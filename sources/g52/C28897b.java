package g52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.h31;
import org.jetbrains.annotations.NotNull;
import p415lq.ChangeFlightDialog;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;

/* compiled from: ChangeFlightDialogData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Llq/f;", "Lg52/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llq/f;)Lg52/a;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g52.b */
/* loaded from: classes19.dex */
public final class C28897b {
    @NotNull
    /* renamed from: a */
    public static final ChangeFlightDialogData m86052a(@NotNull ChangeFlightDialog changeFlightDialog) {
        Intrinsics.checkNotNullParameter(changeFlightDialog, "<this>");
        String title = changeFlightDialog.getTitle();
        String message = changeFlightDialog.getMessage();
        h31 animation = changeFlightDialog.getAnimation();
        ChangeFlightDialog.DisplayedAnalytics displayedAnalytics = changeFlightDialog.getDisplayedAnalytics();
        FlightsAnalytics flightsAnalytics = displayedAnalytics != null ? displayedAnalytics.getFlightsAnalytics() : null;
        ChangeFlightDialog.Action action = (ChangeFlightDialog.Action) CollectionsKt.firstOrNull(changeFlightDialog.m140633a());
        FlightsAction flightsAction = action != null ? action.getFlightsAction() : null;
        ChangeFlightDialog.Action action2 = (ChangeFlightDialog.Action) CollectionsKt.m123365x0(changeFlightDialog.m140633a(), 1);
        return new ChangeFlightDialogData(title, message, animation, flightsAnalytics, flightsAction, action2 != null ? action2.getFlightsAction() : null);
    }
}
