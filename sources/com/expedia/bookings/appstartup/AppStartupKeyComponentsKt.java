package com.expedia.bookings.appstartup;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppStartupKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m122960d2 = {"getAppStartupKeyComponentIds", "", "", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AppStartupKeyComponentsKt {
    @NotNull
    public static final List<String> getAppStartupKeyComponentIds() {
        EnumEntries<AppStartupComponentId> entries = AppStartupComponentId.getEntries();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(entries, 10));
        Iterator<AppStartupComponentId> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        return arrayList;
    }
}
