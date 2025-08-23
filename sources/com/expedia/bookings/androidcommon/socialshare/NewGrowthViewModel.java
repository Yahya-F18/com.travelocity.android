package com.expedia.bookings.androidcommon.socialshare;

import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import kotlin.Metadata;
import oq2.SocialShareButtonBannerData;
import org.jetbrains.annotations.NotNull;
import sq2.SocialShareActionArgument;

/* compiled from: NewGrowthViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthButtonViewModel;", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "data", "", "shareData", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;)V", "getShareData", "()Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "Lsq2/d;", "getSocialShareActionArgument", "()Lsq2/d;", "", "optionalPageId", "Loq2/u;", "getSocialShareButtonForScreenshotBannerData", "(Ljava/lang/String;)Loq2/u;", "clearShare", "()V", "onClear", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface NewGrowthViewModel extends GrowthButtonViewModel {
    void clearShare();

    ShareData getShareData();

    SocialShareActionArgument getSocialShareActionArgument();

    SocialShareButtonBannerData getSocialShareButtonForScreenshotBannerData(@NotNull String optionalPageId);

    void onClear();

    void shareData(@NotNull ShareData data);
}
