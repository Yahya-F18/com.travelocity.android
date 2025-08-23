package com.expedia.bookings.androidcommon.viewmodel;

import android.content.Intent;
import androidx.view.AbstractC4086d1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserReviewDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H&¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000bH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/viewmodel/UserReviewDialogViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "openAppReview", "closeDialogAndTrack", "Lkotlin/Function0;", "completion", "setCloseDialogCompletion", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Landroid/content/Intent;", "setDeepLinkCompletion", "(Lkotlin/jvm/functions/Function1;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class UserReviewDialogViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void closeDialogAndTrack();

    public abstract void openAppReview();

    public abstract void setCloseDialogCompletion(@NotNull Function0<Unit> completion);

    public abstract void setDeepLinkCompletion(@NotNull Function1<? super Intent, Unit> completion);
}
