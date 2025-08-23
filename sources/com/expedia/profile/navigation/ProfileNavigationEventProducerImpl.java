package com.expedia.profile.navigation;

import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import com.expedia.bookings.androidcommon.navigation.ProfileAction;
import com.expedia.bookings.androidcommon.navigation.ProfileNavigationEventProducer;
import com.expedia.bookings.androidcommon.utils.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileNavigationEventProducerImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR&\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/navigation/ProfileNavigationEventProducerImpl;", "Lcom/expedia/bookings/androidcommon/navigation/ProfileNavigationEventProducer;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/ProfileAction;", "action", "", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/ProfileAction;)V", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "singletonNavigateToProfile", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "navigateToProfile", "Landroidx/lifecycle/e0;", "getNavigateToProfile", "()Landroidx/lifecycle/e0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileNavigationEventProducerImpl implements ProfileNavigationEventProducer {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC4088e0<Event<ProfileAction>> navigateToProfile;

    @NotNull
    private final C4103j0<Event<ProfileAction>> singletonNavigateToProfile;

    public ProfileNavigationEventProducerImpl() {
        C4103j0<Event<ProfileAction>> c4103j0 = new C4103j0<>();
        this.singletonNavigateToProfile = c4103j0;
        this.navigateToProfile = c4103j0;
    }

    @Override // com.expedia.bookings.androidcommon.navigation.ProfileNavigationEventProducer
    @NotNull
    public AbstractC4088e0<Event<ProfileAction>> getNavigateToProfile() {
        return this.navigateToProfile;
    }

    @Override // com.expedia.bookings.androidcommon.navigation.ProfileNavigationEventProducer
    public void navigate(@NotNull ProfileAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.singletonNavigateToProfile.mo18675p(new Event<>(action));
    }
}
