package com.expedia.bookings.deeplink;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;

/* compiled from: SignInDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/SignInDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "<init>", "()V", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "", "getOpenLaunchScreenOnBack", "()Z", "setOpenLaunchScreenOnBack", "(Z)V", "pageLocation", "", "getPageLocation", "()Ljava/lang/String;", "setPageLocation", "(Ljava/lang/String;)V", "redirectUrl", "getRedirectUrl", "setRedirectUrl", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SignInDeepLink implements DeepLink {
    private boolean openLaunchScreenOnBack = true;
    private String pageLocation;
    private String redirectUrl;

    public final boolean getOpenLaunchScreenOnBack() {
        return this.openLaunchScreenOnBack;
    }

    public final String getPageLocation() {
        return this.pageLocation;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final void setOpenLaunchScreenOnBack(boolean z14) {
        this.openLaunchScreenOnBack = z14;
    }

    public final void setPageLocation(String str) {
        this.pageLocation = str;
    }

    public final void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }
}
