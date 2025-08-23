package com.expedia.bookings.androidcommon.socialshare;

import kotlin.Metadata;
import oq2.ShareBannerData;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareBannerProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "getShareBannerViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "shareBannerViewModel", "Loq2/a;", "getShareBannerData", "()Loq2/a;", "shareBannerData", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ShareBannerProvider {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String HOTEL = "HotelsShareBannerProvider";

    @NotNull
    public static final String ICON_CLOSE = "icon__close";

    /* compiled from: ShareBannerProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider$Companion;", "", "<init>", "()V", "ICON_CLOSE", "", "HOTEL", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String HOTEL = "HotelsShareBannerProvider";

        @NotNull
        public static final String ICON_CLOSE = "icon__close";

        private Companion() {
        }
    }

    @NotNull
    ShareBannerData getShareBannerData();

    @NotNull
    ShareBannerViewModel getShareBannerViewModel();
}
