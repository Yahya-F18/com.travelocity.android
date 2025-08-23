package com.expedia.bookings.engagement.appUpgrade;

import aw3.InterfaceC5605i0;
import e12.SDUIAppUpgradeData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForceUpgradeActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/engagement/appUpgrade/ForceUpgradeActivityViewModel;", "", "Law3/i0;", "Le12/d;", "getSessionStoreData", "()Law3/i0;", "", "isDarkMode", "", "getPhoneFrameResources", "(Z)I", "getAppMarkResource", "()I", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ForceUpgradeActivityViewModel {
    int getAppMarkResource();

    int getPhoneFrameResources(boolean isDarkMode);

    @NotNull
    InterfaceC5605i0<SDUIAppUpgradeData> getSessionStoreData();
}
