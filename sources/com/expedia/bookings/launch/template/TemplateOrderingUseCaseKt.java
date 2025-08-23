package com.expedia.bookings.launch.template;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateOrderingUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ALLOWED_MODULE_IDS", "", "", "getALLOWED_MODULE_IDS", "()Ljava/util/Set;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TemplateOrderingUseCaseKt {

    @NotNull
    private static final Set<String> ALLOWED_MODULE_IDS;

    static {
        EnumEntries<TemplateID> entries = TemplateID.getEntries();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(entries, 10));
        Iterator<TemplateID> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        ALLOWED_MODULE_IDS = CollectionsKt.m123362v1(arrayList);
    }

    @NotNull
    public static final Set<String> getALLOWED_MODULE_IDS() {
        return ALLOWED_MODULE_IDS;
    }
}
