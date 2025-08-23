package com.expedia.bookings.androidcommon.navigation;

import androidx.view.AbstractC4088e0;
import com.expedia.bookings.androidcommon.utils.Event;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileNavigationEventProducer.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/ProfileNavigationEventProducer;", "", "Lcom/expedia/bookings/androidcommon/navigation/ProfileAction;", "action", "", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/ProfileAction;)V", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "getNavigateToProfile", "()Landroidx/lifecycle/e0;", "navigateToProfile", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ProfileNavigationEventProducer {
    @NotNull
    AbstractC4088e0<Event<ProfileAction>> getNavigateToProfile();

    void navigate(@NotNull ProfileAction action);
}
