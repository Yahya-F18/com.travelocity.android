package com.expedia.bookings.androidcommon.error;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u000bJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0012\u0010\u000bJ\u000f\u0010\u0013\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0003J\u001f\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H&¢\u0006\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/NavigationSource;", "navigationSource", "", "setNavigationSource", "(Lcom/expedia/bookings/androidcommon/navigation/NavigationSource;)V", "", "getToolbarTitle", "()Ljava/lang/String;", "getToolbarSubTitle", "", "getErrorImage", "()I", "getErrorHeading", "getErrorBody", "getErrorButtonText", "handleErrorButtonClick", "handleBackClick", "Lkotlin/Pair;", "getPackagesToolbarData", "()Lkotlin/Pair;", "", "isFromPackage", "()Z", "isNoNearbyFlightsFoundError", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class ErrorFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    public abstract String getErrorBody();

    public abstract String getErrorButtonText();

    @NotNull
    public abstract String getErrorHeading();

    public abstract int getErrorImage();

    public abstract Pair<String, String> getPackagesToolbarData();

    @NotNull
    public abstract String getToolbarSubTitle();

    @NotNull
    public abstract String getToolbarTitle();

    public abstract void handleBackClick();

    public abstract void handleErrorButtonClick();

    public abstract boolean isFromPackage();

    public abstract boolean isNoNearbyFlightsFoundError();

    public abstract void setNavigationSource(@NotNull NavigationSource navigationSource);
}
