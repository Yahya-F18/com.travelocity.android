package p72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import p358jt.HelpCenterTripViewQuery;

/* compiled from: HelpCenterCheckVAButtonEligibility.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Ljt/l$j;", "helpCenterPersonalization", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljt/l$j;)Z", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p72.c */
/* loaded from: classes19.dex */
public final class C59679c {
    /* renamed from: a */
    public static final boolean m186606a(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization) {
        HelpCenterTripViewQuery.HelpCenterTripView helpCenterTripView;
        HelpCenterTripViewQuery.Trip trip;
        List<HelpCenterTripViewQuery.AllTrip> listM113953a = null;
        if ((helpCenterPersonalization != null ? helpCenterPersonalization.getHelpCenterSignInCTAView() : null) != null) {
            return true;
        }
        if (helpCenterPersonalization != null && (helpCenterTripView = helpCenterPersonalization.getHelpCenterTripView()) != null && (trip = helpCenterTripView.getTrip()) != null) {
            listM113953a = trip.m113953a();
        }
        return listM113953a == null;
    }
}
