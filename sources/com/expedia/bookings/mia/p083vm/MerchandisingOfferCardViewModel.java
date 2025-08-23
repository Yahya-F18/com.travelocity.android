package com.expedia.bookings.mia.p083vm;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.mia.CampaignDetails;
import com.expedia.bookings.mia.MerchandisingScreenTracking;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingOfferCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/mia/vm/MerchandisingOfferCardViewModel;", "", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "tracking", "Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "oneBasedPositionAmongMerchandisingCards", "", "campaignDetails", "Lcom/expedia/bookings/mia/CampaignDetails;", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/mia/MerchandisingScreenTracking;ILcom/expedia/bookings/mia/CampaignDetails;)V", "url", "", "getUrl", "()Ljava/lang/String;", CarConstants.KEY_LINE_OF_BUSINESS, "getLineOfBusiness", "onClick", "", "view", "Landroid/view/View;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class MerchandisingOfferCardViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CampaignDetails campaignDetails;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;
    private final int oneBasedPositionAmongMerchandisingCards;

    @NotNull
    private final MerchandisingScreenTracking tracking;

    @NotNull
    private final UriProvider uriProvider;

    public MerchandisingOfferCardViewModel(@NotNull DeepLinkIntentFactory deepLinkIntentFactory, @NotNull UriProvider uriProvider, @NotNull MerchandisingScreenTracking tracking, int i14, @NotNull CampaignDetails campaignDetails) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(campaignDetails, "campaignDetails");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
        this.uriProvider = uriProvider;
        this.tracking = tracking;
        this.oneBasedPositionAmongMerchandisingCards = i14;
        this.campaignDetails = campaignDetails;
    }

    public abstract String getLineOfBusiness();

    public abstract String getUrl();

    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String url = getUrl();
        if (url != null) {
            DeepLinkIntentFactory deepLinkIntentFactory = this.deepLinkIntentFactory;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.getContext().startActivity(DeepLinkIntentFactory.DefaultImpls.create$default(deepLinkIntentFactory, context, this.uriProvider.parse(url), false, false, false, false, 56, null));
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
            this.tracking.trackListingClick(this.oneBasedPositionAmongMerchandisingCards, httpUrl != null ? httpUrl.queryParameter("rfrr") : null, getLineOfBusiness(), this.campaignDetails.getRecommendedType(), this.campaignDetails.getMcicid());
        }
    }
}
