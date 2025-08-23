package cd2;

import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;

/* compiled from: LodgingPropertyListingCardLinkData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Loy/c1$j;", "Lcd2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loy/c1$j;)Lcd2/d;", "Lcd2/e3;", "b", "(Lcd2/d;)Lcd2/e3;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.p */
/* loaded from: classes19.dex */
public final class C7943p {
    @NotNull
    /* renamed from: a */
    public static final CardLinkData m32658a(@NotNull LodgingCard.CardLink cardLink) {
        Intrinsics.checkNotNullParameter(cardLink, "<this>");
        return new CardLinkData(new Resource(cardLink.getResource().getValue()), cardLink.getTarget().name(), cardLink.getAccessibility(), cardLink.getAnalytics().m183057b(), cardLink.getAnalytics().getUisPrimeClientSideAnalytics());
    }

    /* renamed from: b */
    public static final SponsoredAnalytics m32659b(@NotNull CardLinkData cardLinkData) {
        Intrinsics.checkNotNullParameter(cardLinkData, "<this>");
        Uri uri = Uri.parse(cardLinkData.getResource().getValue());
        String queryParameter = uri.getQueryParameter("trackingData");
        if (queryParameter != null) {
            return new SponsoredAnalytics(uri.getQueryParameter("beaconIssued"), uri.getQueryParameter("candidateHmGuid"), uri.getQueryParameter("position"), uri.getQueryParameter("rank"), uri.getQueryParameter("slots"), uri.getQueryParameter("testVersionOverride"), queryParameter);
        }
        return null;
    }
}
