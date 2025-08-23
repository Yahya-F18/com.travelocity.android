package pt2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import kotlin.Metadata;
import pt2.InterfaceC60972b;
import y40.TripsViewPackageAction;

/* compiled from: TripsUICardAction.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lke/s3;", "uiLinkAction", "Ly40/r0;", "tripsViewPackageAction", "Lpt2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/s3;Ly40/r0;)Lpt2/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pt2.d */
/* loaded from: classes2.dex */
public final class C60974d {
    /* renamed from: a */
    public static final InterfaceC60972b m190422a(UiLinkAction uiLinkAction, TripsViewPackageAction tripsViewPackageAction) {
        if (uiLinkAction != null) {
            return new InterfaceC60972b.Link(uiLinkAction.getAccessibility(), uiLinkAction.getAnalytics().getClientSideAnalytics(), uiLinkAction.getResource(), uiLinkAction.getTarget());
        }
        if (tripsViewPackageAction != null) {
            return new InterfaceC60972b.TripsViewPackage(tripsViewPackageAction.getAccessibility(), tripsViewPackageAction.getAnalytics().getClientSideAnalytics(), tripsViewPackageAction.getPrimer().getTripsSelectPackagePrimer());
        }
        return null;
    }
}
