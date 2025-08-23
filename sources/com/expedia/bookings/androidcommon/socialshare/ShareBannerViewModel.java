package com.expedia.bookings.androidcommon.socialshare;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareBannerViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\r\u0010\fJ-\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u000e\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "", "", "value", "", "setShowValue", "(Z)V", "", "pageName", "lob", "bannerPosition", "trackImpressionEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackShareEvent", "trackCloseEvent", "Law3/i;", "getShowBanner", "()Law3/i;", "showBanner", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ShareBannerViewModel {

    /* compiled from: ShareBannerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackCloseEvent$default(ShareBannerViewModel shareBannerViewModel, String str, String str2, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackCloseEvent");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            shareBannerViewModel.trackCloseEvent(str, str2, str3);
        }

        public static /* synthetic */ void trackImpressionEvent$default(ShareBannerViewModel shareBannerViewModel, String str, String str2, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackImpressionEvent");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            if ((i14 & 4) != 0) {
                str3 = null;
            }
            shareBannerViewModel.trackImpressionEvent(str, str2, str3);
        }

        public static /* synthetic */ void trackShareEvent$default(ShareBannerViewModel shareBannerViewModel, String str, String str2, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackShareEvent");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            shareBannerViewModel.trackShareEvent(str, str2, str3);
        }
    }

    @NotNull
    InterfaceC5604i<Boolean> getShowBanner();

    void setShowValue(boolean value);

    void trackCloseEvent(@NotNull String pageName, String lob, String bannerPosition);

    void trackImpressionEvent(@NotNull String pageName, String lob, String bannerPosition);

    void trackShareEvent(@NotNull String pageName, String lob, String bannerPosition);
}
