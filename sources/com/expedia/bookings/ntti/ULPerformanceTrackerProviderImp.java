package com.expedia.bookings.ntti;

import com.expedia.performance.tracker.model.ScreenId;
import d23.InterfaceC21207i;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;

/* compiled from: ULPerformanceTrackerProviderImp.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/ntti/ULPerformanceTrackerProviderImp;", "Ld23/i;", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Ltj0/c0;)V", "", "screenId", "componentId", "", "componentReadyForInteraction", "(Ljava/lang/String;Ljava/lang/String;)V", "screenStart", "(Ljava/lang/String;)V", "screenUsable", "Ltj0/c0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ULPerformanceTrackerProviderImp implements InterfaceC21207i {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    public ULPerformanceTrackerProviderImp(@NotNull InterfaceC72640c0 rumTrackerProvider) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        this.rumTrackerProvider = rumTrackerProvider;
    }

    @Override // d23.InterfaceC21207i
    public void componentReadyForInteraction(@NotNull String screenId, @NotNull String componentId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        EnumEntries<ScreenId> entries = ScreenId.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(entries, 10)), 16));
        for (ScreenId screenId2 : entries) {
            linkedHashMap.put(screenId2.getId(), screenId2);
        }
        ScreenId screenId3 = (ScreenId) linkedHashMap.get(screenId);
        if (screenId3 != null) {
            this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(screenId3.getId(), componentId, 0, null, 12, null));
        }
    }

    @Override // d23.InterfaceC21207i
    public void screenStart(@NotNull String screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        EnumEntries<ScreenId> entries = ScreenId.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(entries, 10)), 16));
        for (ScreenId screenId2 : entries) {
            linkedHashMap.put(screenId2.getId(), screenId2);
        }
        ScreenId screenId3 = (ScreenId) linkedHashMap.get(screenId);
        if (screenId3 != null) {
            this.rumTrackerProvider.trackEvent(new ViewInit(screenId3.getId(), screenId3.getId(), LoginKeyComponentsKt.getLoginKeyComponentsIds(), null, 8, null));
        }
    }

    public void screenUsable(@NotNull String screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        EnumEntries<ScreenId> entries = ScreenId.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(entries, 10)), 16));
        for (ScreenId screenId2 : entries) {
            linkedHashMap.put(screenId2.getId(), screenId2);
        }
        ScreenId screenId3 = (ScreenId) linkedHashMap.get(screenId);
        if (screenId3 != null) {
            this.rumTrackerProvider.trackEvent(new ViewUsable(screenId3.getId(), null, 2, null));
        }
    }
}
