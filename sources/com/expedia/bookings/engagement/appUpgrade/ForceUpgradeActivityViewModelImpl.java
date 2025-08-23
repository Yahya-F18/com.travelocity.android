package com.expedia.bookings.engagement.appUpgrade;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import e12.SDUIAppUpgradeData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForceUpgradeActivityViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/engagement/appUpgrade/ForceUpgradeActivityViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/engagement/appUpgrade/ForceUpgradeActivityViewModel;", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;", "appUpgradeSessionStore", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeResourcesProvider;", "appUpgradeResourcesProvider", "<init>", "(Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeResourcesProvider;)V", "Law3/i0;", "Le12/d;", "getSessionStoreData", "()Law3/i0;", "", "isDarkMode", "", "getPhoneFrameResources", "(Z)I", "getAppMarkResource", "()I", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeResourcesProvider;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ForceUpgradeActivityViewModelImpl extends AbstractC4086d1 implements ForceUpgradeActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final AppUpgradeResourcesProvider appUpgradeResourcesProvider;

    @NotNull
    private final AppUpgradeSessionStore appUpgradeSessionStore;

    public ForceUpgradeActivityViewModelImpl(@NotNull AppUpgradeSessionStore appUpgradeSessionStore, @NotNull AppUpgradeResourcesProvider appUpgradeResourcesProvider) {
        Intrinsics.checkNotNullParameter(appUpgradeSessionStore, "appUpgradeSessionStore");
        Intrinsics.checkNotNullParameter(appUpgradeResourcesProvider, "appUpgradeResourcesProvider");
        this.appUpgradeSessionStore = appUpgradeSessionStore;
        this.appUpgradeResourcesProvider = appUpgradeResourcesProvider;
    }

    @Override // com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModel
    public int getAppMarkResource() {
        return this.appUpgradeResourcesProvider.getMarkApp();
    }

    @Override // com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModel
    public int getPhoneFrameResources(boolean isDarkMode) {
        return this.appUpgradeResourcesProvider.getPhoneFrameResources(isDarkMode);
    }

    @Override // com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModel
    @NotNull
    public InterfaceC5605i0<SDUIAppUpgradeData> getSessionStoreData() {
        return this.appUpgradeSessionStore.getAppUpgradeSessionData();
    }
}
