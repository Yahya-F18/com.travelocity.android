package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeScreenBottomNavHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "", "items", "", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "getItems", "()Ljava/util/List;", "tabMode", "", "screenWidthDpi", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HomeScreenBottomNavHelper {
    @NotNull
    List<HomeScreenBottomNavItem> getItems();

    int tabMode(int screenWidthDpi);
}
