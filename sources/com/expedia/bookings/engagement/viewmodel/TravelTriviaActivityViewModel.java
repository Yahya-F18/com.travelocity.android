package com.expedia.bookings.engagement.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelTriviaActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tH&J$\u0010\n\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/engagement/viewmodel/TravelTriviaActivityViewModel;", "", "isUserAuthenticated", "", "()Z", "onDestroy", "", "onLoginAttemptTerminated", "finish", "Lkotlin/Function0;", "onLoginAttemptComplete", "completion", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TravelTriviaActivityViewModel {
    boolean isUserAuthenticated();

    void onDestroy();

    void onLoginAttemptComplete(@NotNull Function0<Unit> completion, @NotNull Function0<Unit> finish);

    void onLoginAttemptTerminated(@NotNull Function0<Unit> finish);
}
