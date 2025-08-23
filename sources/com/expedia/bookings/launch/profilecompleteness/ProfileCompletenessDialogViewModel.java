package com.expedia.bookings.launch.profilecompleteness;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5597e0;
import bj2.ProfileCompletenessData;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessDialogViewModel.kt */
@kotlin.Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\tH&¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\u0003¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lbj2/a0;", "getProfileCompletenessBottomSheetData", "()Law3/e0;", "", "fetchData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldShowProfileCompletenessDialog", "()Z", "setUserIsOptedIn", "onPostponeButtonClicked", "onDismissClicked", "trackImpressionEvent", "trackFailedMutation", "trackSuccessfulMutation", "trackPrimaryButtonClicked", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class ProfileCompletenessDialogViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract Object fetchData(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    public abstract InterfaceC5597e0<EGResult<ProfileCompletenessData>> getProfileCompletenessBottomSheetData();

    public abstract void onDismissClicked();

    public abstract void onPostponeButtonClicked();

    public abstract void setUserIsOptedIn();

    public abstract boolean shouldShowProfileCompletenessDialog();

    public abstract void trackFailedMutation();

    public abstract void trackImpressionEvent();

    public abstract void trackPrimaryButtonClicked();

    public abstract void trackSuccessfulMutation();
}
