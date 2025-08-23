package com.expedia.bookings.androidcommon.signin;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInOptions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/signin/SignInOptions;", "", "showAccount", "", "isFromAppLaunch", "initialTab", "Lcom/expedia/bookings/androidcommon/signin/AccountTab;", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "source", "", "redirectUrl", "<init>", "(ZZLcom/expedia/bookings/androidcommon/signin/AccountTab;ZLjava/lang/String;Ljava/lang/String;)V", "getShowAccount", "()Z", "getInitialTab", "()Lcom/expedia/bookings/androidcommon/signin/AccountTab;", "getOpenLaunchScreenOnBack", "getSource", "()Ljava/lang/String;", "getRedirectUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SignInOptions {
    public static final int $stable = 0;

    @NotNull
    private final AccountTab initialTab;
    private final boolean isFromAppLaunch;
    private final boolean openLaunchScreenOnBack;
    private final String redirectUrl;
    private final boolean showAccount;
    private final String source;

    public SignInOptions() {
        this(false, false, null, false, null, null, 63, null);
    }

    public static /* synthetic */ SignInOptions copy$default(SignInOptions signInOptions, boolean z14, boolean z15, AccountTab accountTab, boolean z16, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = signInOptions.showAccount;
        }
        if ((i14 & 2) != 0) {
            z15 = signInOptions.isFromAppLaunch;
        }
        if ((i14 & 4) != 0) {
            accountTab = signInOptions.initialTab;
        }
        if ((i14 & 8) != 0) {
            z16 = signInOptions.openLaunchScreenOnBack;
        }
        if ((i14 & 16) != 0) {
            str = signInOptions.source;
        }
        if ((i14 & 32) != 0) {
            str2 = signInOptions.redirectUrl;
        }
        String str3 = str;
        String str4 = str2;
        return signInOptions.copy(z14, z15, accountTab, z16, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getShowAccount() {
        return this.showAccount;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsFromAppLaunch() {
        return this.isFromAppLaunch;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AccountTab getInitialTab() {
        return this.initialTab;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getOpenLaunchScreenOnBack() {
        return this.openLaunchScreenOnBack;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    @NotNull
    public final SignInOptions copy(boolean showAccount, boolean isFromAppLaunch, @NotNull AccountTab initialTab, boolean openLaunchScreenOnBack, String source, String redirectUrl) {
        Intrinsics.checkNotNullParameter(initialTab, "initialTab");
        return new SignInOptions(showAccount, isFromAppLaunch, initialTab, openLaunchScreenOnBack, source, redirectUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInOptions)) {
            return false;
        }
        SignInOptions signInOptions = (SignInOptions) other;
        return this.showAccount == signInOptions.showAccount && this.isFromAppLaunch == signInOptions.isFromAppLaunch && this.initialTab == signInOptions.initialTab && this.openLaunchScreenOnBack == signInOptions.openLaunchScreenOnBack && Intrinsics.m123810e(this.source, signInOptions.source) && Intrinsics.m123810e(this.redirectUrl, signInOptions.redirectUrl);
    }

    @NotNull
    public final AccountTab getInitialTab() {
        return this.initialTab;
    }

    public final boolean getOpenLaunchScreenOnBack() {
        return this.openLaunchScreenOnBack;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final boolean getShowAccount() {
        return this.showAccount;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.showAccount) * 31) + Boolean.hashCode(this.isFromAppLaunch)) * 31) + this.initialTab.hashCode()) * 31) + Boolean.hashCode(this.openLaunchScreenOnBack)) * 31;
        String str = this.source;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.redirectUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isFromAppLaunch() {
        return this.isFromAppLaunch;
    }

    @NotNull
    public String toString() {
        return "SignInOptions(showAccount=" + this.showAccount + ", isFromAppLaunch=" + this.isFromAppLaunch + ", initialTab=" + this.initialTab + ", openLaunchScreenOnBack=" + this.openLaunchScreenOnBack + ", source=" + this.source + ", redirectUrl=" + this.redirectUrl + ")";
    }

    public SignInOptions(boolean z14, boolean z15, @NotNull AccountTab initialTab, boolean z16, String str, String str2) {
        Intrinsics.checkNotNullParameter(initialTab, "initialTab");
        this.showAccount = z14;
        this.isFromAppLaunch = z15;
        this.initialTab = initialTab;
        this.openLaunchScreenOnBack = z16;
        this.source = str;
        this.redirectUrl = str2;
    }

    public /* synthetic */ SignInOptions(boolean z14, boolean z15, AccountTab accountTab, boolean z16, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? AccountTab.SIGN_IN : accountTab, (i14 & 8) != 0 ? true : z16, (i14 & 16) != 0 ? null : str, (i14 & 32) != 0 ? null : str2);
    }
}
