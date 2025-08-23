package com.expedia.bookings.loyalty.nondismissiblebanner;

import android.content.Context;
import android.net.Uri;
import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import re.LoyaltyHeritageBlockingScreenFragment;

/* compiled from: NonDismissibleBannerViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModel;", "", "Landroid/content/Context;", "context", "", "tripsLink", "", "onTripsLinkCLicked", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "onPrimaryButtonCLicked", "(Landroid/content/Context;Landroid/net/Uri;)V", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/h00;", "getNonDismissibleBannerData", "()Law3/i;", "fetchNonDismissibleBannerData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface NonDismissibleBannerViewModel {
    Object fetchNonDismissibleBannerData(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5604i<EGResult<LoyaltyHeritageBlockingScreenFragment>> getNonDismissibleBannerData();

    void onPrimaryButtonCLicked(@NotNull Context context, @NotNull Uri uri);

    void onTripsLinkCLicked(@NotNull Context context, @NotNull String tripsLink);
}
