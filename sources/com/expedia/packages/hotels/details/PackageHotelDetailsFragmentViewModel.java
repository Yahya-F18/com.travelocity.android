package com.expedia.packages.hotels.details;

import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.hotels.deeplink.HotelExtras;
import java.util.List;
import js2.AbstractC37958f;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import sy.Offer;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: PackageHotelDetailsFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J?\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001eR\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001e\u0010+\u001a\u0004\u0018\u00010\u001c8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackageHotelDetailsFragmentViewModel;", "", "", "dealMarker", "multiItemPriceToken", "", "Lsy/ca$u;", "propertyNaturalKeys", "packageOfferID", "", "goToNextScreen", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Lmd0/sl3;", "getSponsoredContentContext", "()Lmd0/sl3;", "Lke/l;", "clientSideAnalytics", "trackInterstitialAdImpression", "(Lke/l;)V", "Ljs2/f;", "sponsoredContentAction", "handleSponsoredContentAction", "(Ljs2/f;)V", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Lvt3/b;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getSessionInfoSubject", "()Lvt3/b;", "sessionInfoSubject", "", "getFloatingLoaderSubject", "floatingLoaderSubject", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getHotelSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "getMultiItemSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "setMultiItemSessionInfo", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "multiItemSessionInfo", "isInterstitialAdEnabled", "()Z", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageHotelDetailsFragmentViewModel {

    /* compiled from: PackageHotelDetailsFragmentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void goToNextScreen$default(PackageHotelDetailsFragmentViewModel packageHotelDetailsFragmentViewModel, String str, String str2, List list, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToNextScreen");
            }
            if ((i14 & 8) != 0) {
                str3 = null;
            }
            packageHotelDetailsFragmentViewModel.goToNextScreen(str, str2, list, str3);
        }
    }

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    C78332b<Boolean> getFloatingLoaderSubject();

    @NotNull
    HotelSearchParams getHotelSearchParams();

    MultiItemSessionInfo getMultiItemSessionInfo();

    @NotNull
    C78332b<MultiItemSessionInfo> getSessionInfoSubject();

    @NotNull
    SponsoredContentContextInput getSponsoredContentContext();

    void goToNextScreen(String dealMarker, String multiItemPriceToken, List<Offer.PropertyNaturalKey> propertyNaturalKeys, String packageOfferID);

    void handleSponsoredContentAction(@NotNull AbstractC37958f sponsoredContentAction);

    boolean isInterstitialAdEnabled();

    void setMultiItemSessionInfo(MultiItemSessionInfo multiItemSessionInfo);

    void trackInterstitialAdImpression(@NotNull ClientSideAnalytics clientSideAnalytics);
}
