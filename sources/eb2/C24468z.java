package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.AbstractC24458p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsDialogButtonAction;
import s30.TripsSaveItemToTripAction;
import za2.C86982b;
import za2.ClientSideAnalytics;
import za2.UisPrimeClientSideAnalytics;

/* compiled from: TripsDialogButtonActionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leb2/z;", "", "<init>", "()V", "Ls30/t8;", "action", "Leb2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/t8;)Leb2/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.z */
/* loaded from: classes19.dex */
public final class C24468z {

    /* renamed from: a */
    @NotNull
    public static final C24468z f87113a = new C24468z();

    /* renamed from: a */
    public AbstractC24458p m72286a(TripsDialogButtonAction action) {
        if (action == null) {
            return null;
        }
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalyticsM272980a = C86982b.m272980a(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics());
        boolean zM123810e = Intrinsics.m123810e(action.get__typename(), "TripsDismissAction");
        TripsSaveItemToTripAction tripsSaveItemToTripAction = action.getTripsSaveItemToTripAction();
        if (zM123810e) {
            return new AbstractC24458p.TripsDismissAction(C86982b.m272982c(uisPrimeClientSideAnalyticsM272980a));
        }
        if (tripsSaveItemToTripAction == null) {
            return null;
        }
        ClientSideAnalytics clientSideAnalyticsM272982c = C86982b.m272982c(uisPrimeClientSideAnalyticsM272980a);
        TripsSaveItemToTripAction.SaveItemInput saveItemInput = tripsSaveItemToTripAction.getSaveItemInput();
        TripsPlan tripsPlanM72230b = saveItemInput != null ? C24453m.m72230b(saveItemInput) : null;
        String tripId = tripsSaveItemToTripAction.getTripId();
        TripsSaveItemToTripAction.Accessibility accessibility = tripsSaveItemToTripAction.getAccessibility();
        return new SaveItemToTripAction(clientSideAnalyticsM272982c, accessibility != null ? accessibility.getLabel() : null, tripsPlanM72230b, tripId);
    }
}
