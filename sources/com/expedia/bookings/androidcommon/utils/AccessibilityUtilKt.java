package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import com.expedia.android.design.component.UDSTabs;
import com.expedia.bookings.androidcommon.C10001R;
import com.google.android.material.tabs.TabLayout;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessibilityUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"setContentDescriptionToolbarTabs", "", "context", "Landroid/content/Context;", "tabs", "Lcom/expedia/android/design/component/UDSTabs;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityUtilKt {
    public static final void setContentDescriptionToolbarTabs(@NotNull Context context, @NotNull UDSTabs tabs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        int tabCount = tabs.getTabCount();
        for (int i14 = 0; i14 < tabCount; i14++) {
            TabLayout.C19045f tabAt = tabs.getTabAt(i14);
            if (tabAt != null) {
                tabAt.m51703m(C37921a.m113651c(context, C10001R.string.accessibility_cont_desc_search_type_TEMPLATE).m113662l("tabname", tabAt.m51699i()).m113657b().toString());
            }
        }
    }
}
