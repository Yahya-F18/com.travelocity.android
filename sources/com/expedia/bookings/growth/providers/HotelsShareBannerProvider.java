package com.expedia.bookings.growth.providers;

import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.C15181R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oq2.ShareBannerData;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelsShareBannerProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/growth/providers/HotelsShareBannerProvider;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "shareBannerViewModel", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "getShareBannerViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "Loq2/a;", "shareBannerData", "Loq2/a;", "getShareBannerData", "()Loq2/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelsShareBannerProvider implements ShareBannerProvider {
    public static final int $stable = 8;

    @NotNull
    private final ShareBannerData shareBannerData;

    @NotNull
    private final ShareBannerViewModel shareBannerViewModel;

    public HotelsShareBannerProvider(@NotNull ShareBannerViewModel shareBannerViewModel, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(shareBannerViewModel, "shareBannerViewModel");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.shareBannerViewModel = shareBannerViewModel;
        this.shareBannerData = new ShareBannerData("icon__close", stringSource.fetch(C15181R.string.hotel_pdp_banner_after_screenshot_title), stringSource.fetch(C15181R.string.hotel_pdp_banner_after_screenshot_description), stringSource.fetch(C15181R.string.hotel_pdp_banner_after_screenshot_button_ok));
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider
    @NotNull
    public ShareBannerData getShareBannerData() {
        return this.shareBannerData;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider
    @NotNull
    public ShareBannerViewModel getShareBannerViewModel() {
        return this.shareBannerViewModel;
    }
}
