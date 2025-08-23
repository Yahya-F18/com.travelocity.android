package com.expedia.universalloginv2.provider;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/NavigationProviderImpl;", "Lcom/expedia/universalloginv2/provider/NavigationProvider;", "<init>", "()V", "Law3/s0;", "Lcom/expedia/universalloginv2/provider/Event;", "Lcom/expedia/universalloginv2/provider/NavigationData;", "navigationState", "()Law3/s0;", "", "resetState", "Law3/e0;", "", "navigateToOneKeyOrigin", "()Law3/e0;", "newState", "updateOneKeyOriginNavigationFlag", "(Z)V", "resetOneKeyOriginNavigationFlag", "updateNavigationState", "(Lcom/expedia/universalloginv2/provider/NavigationData;)V", "navigationDataFlow", "Law3/e0;", "invokeSkipFlow", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NavigationProviderImpl implements NavigationProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Event<NavigationData>> navigationDataFlow = C5629u0.m25784a(new Event(Default.INSTANCE, 0, 2, null));

    @NotNull
    private final InterfaceC5597e0<Boolean> invokeSkipFlow = C5629u0.m25784a(Boolean.FALSE);

    @Override // com.expedia.universalloginv2.provider.NavigationProvider
    @NotNull
    public InterfaceC5597e0<Boolean> navigateToOneKeyOrigin() {
        return this.invokeSkipFlow;
    }

    @Override // com.expedia.universalloginv2.provider.NavigationProvider
    @NotNull
    public InterfaceC5625s0<Event<NavigationData>> navigationState() {
        return this.navigationDataFlow;
    }

    @Override // com.expedia.universalloginv2.provider.NavigationProvider
    public void resetOneKeyOriginNavigationFlag() {
        this.invokeSkipFlow.setValue(Boolean.FALSE);
    }

    @Override // com.expedia.universalloginv2.provider.NavigationProvider
    public void resetState() {
        this.navigationDataFlow.setValue(new Event<>(Default.INSTANCE, 0L, 2, null));
    }

    @Override // com.expedia.universalloginv2.provider.NavigationProvider
    public void updateNavigationState(@NotNull NavigationData newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.navigationDataFlow.setValue(new Event<>(newState, 0L, 2, null));
    }

    @Override // com.expedia.universalloginv2.provider.NavigationProvider
    public void updateOneKeyOriginNavigationFlag(boolean newState) {
        this.invokeSkipFlow.setValue(Boolean.valueOf(newState));
    }
}
