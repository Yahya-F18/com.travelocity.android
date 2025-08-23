package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.data.abacus.AbacusDetails;
import com.expedia.bookings.data.abacus.AbacusResponse;
import com.expedia.bookings.data.abacus.AbacusTest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbacusResponseUtil.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/abacus/AbacusResponseUtil;", "", "<init>", "()V", "createAbacusResponse", "Lcom/expedia/bookings/data/abacus/AbacusResponse;", "abacusDetails", "", "", "", "Lcom/expedia/bookings/data/abacus/AbacusDetails;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AbacusResponseUtil {
    public static final int $stable = 0;

    @NotNull
    public final AbacusResponse createAbacusResponse(@NotNull List<? extends Map<Integer, AbacusDetails>> abacusDetails) {
        Intrinsics.checkNotNullParameter(abacusDetails, "abacusDetails");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = (Map) CollectionsKt.firstOrNull(abacusDetails);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                AbacusTest abacusTest = new AbacusTest();
                abacusTest.f48281id = ((Number) entry.getKey()).intValue();
                abacusTest.instanceId = ((AbacusDetails) entry.getValue()).getInstanceId();
                abacusTest.value = ((AbacusDetails) entry.getValue()).getBucket();
                linkedHashMap.put(entry.getKey(), abacusTest);
            }
        }
        AbacusResponse abacusResponse = new AbacusResponse();
        abacusResponse.setAbacusTestMap(linkedHashMap);
        return abacusResponse;
    }
}
