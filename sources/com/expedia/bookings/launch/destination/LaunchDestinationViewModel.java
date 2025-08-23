package com.expedia.bookings.launch.destination;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchDestinationViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0006H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\u000f\u0010\t\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/launch/destination/LaunchDestinationViewModel;", "", "getLeftImageResId", "", "()Ljava/lang/Integer;", "getTitle", "", "getSubtitle", "getSecondSubtitle", "getRightImageResId", "getCardViewContentDescription", "", "onCardViewClick", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LaunchDestinationViewModel {

    /* compiled from: LaunchDestinationViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static CharSequence getSecondSubtitle(@NotNull LaunchDestinationViewModel launchDestinationViewModel) {
            return null;
        }
    }

    @NotNull
    String getCardViewContentDescription();

    Integer getLeftImageResId();

    Integer getRightImageResId();

    CharSequence getSecondSubtitle();

    @NotNull
    CharSequence getSubtitle();

    @NotNull
    CharSequence getTitle();

    void onCardViewClick();
}
