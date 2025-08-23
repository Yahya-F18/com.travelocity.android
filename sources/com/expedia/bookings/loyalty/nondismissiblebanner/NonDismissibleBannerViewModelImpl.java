package com.expedia.bookings.loyalty.nondismissiblebanner;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5604i;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.platformfeatures.result.EGResult;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.LoyaltyHeritageBlockingScreenFragment;

/* compiled from: NonDismissibleBannerViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModelImpl;", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerRepository;", "nonDismissibleBannerRepository", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerRepository;)V", "Landroid/content/Context;", "context", "", "tripsLink", "", "onTripsLinkCLicked", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "onPrimaryButtonCLicked", "(Landroid/content/Context;Landroid/net/Uri;)V", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/h00;", "getNonDismissibleBannerData", "()Law3/i;", "fetchNonDismissibleBannerData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerRepository;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NonDismissibleBannerViewModelImpl extends AbstractC4086d1 implements NonDismissibleBannerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final NonDismissibleBannerRepository nonDismissibleBannerRepository;

    public NonDismissibleBannerViewModelImpl(@NotNull EGWebViewLauncher egWebViewLauncher, @NotNull NonDismissibleBannerRepository nonDismissibleBannerRepository) {
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(nonDismissibleBannerRepository, "nonDismissibleBannerRepository");
        this.egWebViewLauncher = egWebViewLauncher;
        this.nonDismissibleBannerRepository = nonDismissibleBannerRepository;
    }

    @Override // com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModel
    public Object fetchNonDismissibleBannerData(@NotNull Continuation<? super Unit> continuation) {
        Object objFetchNonDismissibleBannerData = this.nonDismissibleBannerRepository.fetchNonDismissibleBannerData(continuation);
        return objFetchNonDismissibleBannerData == C23268a.m68194g() ? objFetchNonDismissibleBannerData : Unit.f159932a;
    }

    @Override // com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModel
    @NotNull
    public InterfaceC5604i<EGResult<LoyaltyHeritageBlockingScreenFragment>> getNonDismissibleBannerData() {
        return this.nonDismissibleBannerRepository.getNonDismissibleBannerFlow();
    }

    @Override // com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModel
    public void onPrimaryButtonCLicked(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        if (listQueryIntentActivities.size() > 0) {
            context.startActivity(intent);
        }
    }

    @Override // com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModel
    public void onTripsLinkCLicked(@NotNull Context context, @NotNull String tripsLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripsLink, "tripsLink");
        EGWebViewLauncher eGWebViewLauncher = this.egWebViewLauncher;
        String string = context.getString(C9869R.string.brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        eGWebViewLauncher.launchOnboardingStaticWebView(context, string, tripsLink);
    }
}
