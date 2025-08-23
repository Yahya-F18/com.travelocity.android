package ly1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import p183dn.DestinationRecommendationAnalytics;

/* compiled from: WishlistToggleUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke/l;", "Ldn/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/l;)Ldn/k2;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly1.j1 */
/* loaded from: classes18.dex */
public final class C45638j1 {
    /* renamed from: a */
    public static final DestinationRecommendationAnalytics m143805a(ClientSideAnalytics clientSideAnalytics) {
        if (clientSideAnalytics != null) {
            return new DestinationRecommendationAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), clientSideAnalytics.getEventType(), C41063f.m123527n());
        }
        return null;
    }
}
