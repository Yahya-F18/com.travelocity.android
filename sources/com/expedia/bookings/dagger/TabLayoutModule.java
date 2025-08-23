package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.androidcommon.tab.TabLayoutSubject;
import com.expedia.bookings.launch.HomeScreenBottomNavHelper;
import com.expedia.bookings.launch.HomeScreenBottomNavHelperImpl;
import com.expedia.bookings.launch.HomeScreenTabLayoutSubject;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TabLayoutModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH'¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TabLayoutModule;", "", "Lcom/expedia/bookings/launch/HomeScreenTabLayoutSubject;", "impl", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutSubject;", "bindsSelectedTabSubject", "(Lcom/expedia/bookings/launch/HomeScreenTabLayoutSubject;)Lcom/expedia/bookings/androidcommon/tab/TabLayoutSubject;", "subject", "Lcom/google/android/material/tabs/TabLayout$d;", "bindsTabLayoutObserver", "(Lcom/expedia/bookings/androidcommon/tab/TabLayoutSubject;)Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "bindsSelectedTabProvider", "(Lcom/expedia/bookings/androidcommon/tab/TabLayoutSubject;)Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelperImpl;", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "bindsBottomNavHelper", "(Lcom/expedia/bookings/launch/HomeScreenBottomNavHelperImpl;)Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TabLayoutModule {
    @NotNull
    HomeScreenBottomNavHelper bindsBottomNavHelper(@NotNull HomeScreenBottomNavHelperImpl impl);

    @NotNull
    TabLayoutEventProducer bindsSelectedTabProvider(@NotNull TabLayoutSubject subject);

    @NotNull
    TabLayoutSubject bindsSelectedTabSubject(@NotNull HomeScreenTabLayoutSubject impl);

    @NotNull
    TabLayout.InterfaceC19043d bindsTabLayoutObserver(@NotNull TabLayoutSubject subject);
}
