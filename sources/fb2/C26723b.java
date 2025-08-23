package fb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kb2.C39076i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsFormAction;
import za2.ClientSideAnalytics;

/* compiled from: TripsValidatedInputAnalytic.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/va$e;", "Lfb2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/va$e;)Lfb2/c;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fb2.b */
/* loaded from: classes19.dex */
public final class C26723b {
    /* renamed from: a */
    public static final TripsValidatedInputChangeAnalytics m79239a(@NotNull TripsFormAction.ValidatedInputAnalytic validatedInputAnalytic) {
        Intrinsics.checkNotNullParameter(validatedInputAnalytic, "<this>");
        if (validatedInputAnalytic.getOnTripsValidatedInputChangeAnalytics() == null) {
            return null;
        }
        ClientSideAnalytics clientSideAnalyticsM116693a = C39076i1.m116693a(validatedInputAnalytic.getAnalytics().getClientSideAnalytics());
        String egdsElementId = validatedInputAnalytic.getEgdsElementId();
        TripsFormAction.OnTripsValidatedInputChangeAnalytics onTripsValidatedInputChangeAnalytics = validatedInputAnalytic.getOnTripsValidatedInputChangeAnalytics();
        Intrinsics.m123812g(onTripsValidatedInputChangeAnalytics);
        return new TripsValidatedInputChangeAnalytics(egdsElementId, clientSideAnalyticsM116693a, onTripsValidatedInputChangeAnalytics.getReferenceValue());
    }
}
