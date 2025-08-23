package com.expedia.bookings.androidcommon.viewmodel;

import android.content.Intent;
import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.tracking.AppReviewTracking;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserReviewDialogViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0018\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u001c\u0010\u001a\u001a\u00020\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/viewmodel/UserReviewDialogViewModelImpl;", "Lcom/expedia/bookings/androidcommon/viewmodel/UserReviewDialogViewModel;", "packageName", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "appReviewTracking", "Lcom/expedia/bookings/androidcommon/tracking/AppReviewTracking;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "<init>", "(Ljava/lang/String;Landroid/content/SharedPreferences;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/androidcommon/tracking/AppReviewTracking;Lcom/expedia/bookings/utils/intent/EGIntentFactory;)V", "userHasSeenReviewPromptKey", "lastReviewPromptShownKey", "closeDialogCompletion", "Lkotlin/Function0;", "", "deepLinkIntentCompletion", "Lkotlin/Function1;", "Landroid/content/Intent;", "setCloseDialogCompletion", "completion", "setDeepLinkCompletion", "openAppReview", "closeDialogAndTrack", "startDeepLink", "link", "updateSharedPreferencesForShowingReviewDialog", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UserReviewDialogViewModelImpl extends UserReviewDialogViewModel {
    public static final int $stable = 8;

    @NotNull
    private final AppReviewTracking appReviewTracking;

    @NotNull
    private Function0<Unit> closeDialogCompletion;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private Function1<? super Intent, Unit> deepLinkIntentCompletion;

    @NotNull
    private final EGIntentFactory intentFactory;

    @NotNull
    private final String lastReviewPromptShownKey;

    @NotNull
    private final String packageName;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final String userHasSeenReviewPromptKey;

    public UserReviewDialogViewModelImpl(@NotNull String packageName, @NotNull SharedPreferences sharedPreferences, @NotNull StringSource stringProvider, @NotNull DateTimeSource dateTimeSource, @NotNull AppReviewTracking appReviewTracking, @NotNull EGIntentFactory intentFactory) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(appReviewTracking, "appReviewTracking");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        this.packageName = packageName;
        this.sharedPreferences = sharedPreferences;
        this.dateTimeSource = dateTimeSource;
        this.appReviewTracking = appReviewTracking;
        this.intentFactory = intentFactory;
        this.userHasSeenReviewPromptKey = stringProvider.fetch(C10001R.string.preference_user_has_seen_review_prompt);
        this.lastReviewPromptShownKey = stringProvider.fetch(C10001R.string.preference_date_last_review_prompt_shown);
        this.closeDialogCompletion = new Function0() { // from class: com.expedia.bookings.androidcommon.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.deepLinkIntentCompletion = new Function1() { // from class: com.expedia.bookings.androidcommon.viewmodel.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserReviewDialogViewModelImpl.deepLinkIntentCompletion$lambda$1((Intent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deepLinkIntentCompletion$lambda$1(Intent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private final void startDeepLink(String link) {
        this.deepLinkIntentCompletion.invoke(this.intentFactory.create(link));
        updateSharedPreferencesForShowingReviewDialog();
    }

    private final void updateSharedPreferencesForShowingReviewDialog() {
        this.sharedPreferences.edit().putBoolean(this.userHasSeenReviewPromptKey, true).apply();
        this.sharedPreferences.edit().putLong(this.lastReviewPromptShownKey, this.dateTimeSource.now().getMillis()).apply();
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.UserReviewDialogViewModel
    public void closeDialogAndTrack() {
        updateSharedPreferencesForShowingReviewDialog();
        this.appReviewTracking.trackItinAppRatingClickNo();
        this.closeDialogCompletion.invoke();
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.UserReviewDialogViewModel
    public void openAppReview() {
        startDeepLink("market://details?id=" + this.packageName);
        this.appReviewTracking.trackItinAppRatingClickReview();
        this.closeDialogCompletion.invoke();
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.UserReviewDialogViewModel
    public void setCloseDialogCompletion(@NotNull Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.closeDialogCompletion = completion;
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.UserReviewDialogViewModel
    public void setDeepLinkCompletion(@NotNull Function1<? super Intent, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.deepLinkIntentCompletion = completion;
    }
}
