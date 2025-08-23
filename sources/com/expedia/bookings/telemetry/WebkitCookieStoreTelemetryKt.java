package com.expedia.bookings.telemetry;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* compiled from: WebkitCookieStoreTelemetry.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u001a\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, m122960d2 = {"toKeyValuePair", "Lkotlin/Pair;", "", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class WebkitCookieStoreTelemetryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<String, String> toKeyValuePair(String str) {
        List listSplit$default = StringsKt.split$default(str, new String[]{"="}, false, 0, 6, null);
        String str2 = (String) CollectionsKt.m123365x0(listSplit$default, 0);
        String str3 = (String) CollectionsKt.m123365x0(listSplit$default, 1);
        if (str2 == null || StringsKt.m130339n0(str2) || str3 == null || StringsKt.m130339n0(str3)) {
            return null;
        }
        return TuplesKt.m122991a(str2, str3);
    }
}
