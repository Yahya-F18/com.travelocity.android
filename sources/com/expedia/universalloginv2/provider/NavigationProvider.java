package com.expedia.universalloginv2.provider;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH&¢\u0006\u0004\b\u0013\u0010\f¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/NavigationProvider;", "", "Law3/s0;", "Lcom/expedia/universalloginv2/provider/Event;", "Lcom/expedia/universalloginv2/provider/NavigationData;", "navigationState", "()Law3/s0;", "newState", "", "updateNavigationState", "(Lcom/expedia/universalloginv2/provider/NavigationData;)V", "resetState", "()V", "Law3/e0;", "", "navigateToOneKeyOrigin", "()Law3/e0;", "updateOneKeyOriginNavigationFlag", "(Z)V", "resetOneKeyOriginNavigationFlag", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface NavigationProvider {
    @NotNull
    InterfaceC5597e0<Boolean> navigateToOneKeyOrigin();

    @NotNull
    InterfaceC5625s0<Event<NavigationData>> navigationState();

    void resetOneKeyOriginNavigationFlag();

    void resetState();

    void updateNavigationState(@NotNull NavigationData newState);

    void updateOneKeyOriginNavigationFlag(boolean newState);
}
