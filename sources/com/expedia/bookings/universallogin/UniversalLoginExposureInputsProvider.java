package com.expedia.bookings.universallogin;

import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.utils.ExposureInputs;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71300b;

/* compiled from: UniversalLoginExposureInputsProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginExposureInputsProvider;", "Lt03/b;", "Lcom/expedia/bookings/utils/ExposureInputs;", "exposureInputs", "<init>", "(Lcom/expedia/bookings/utils/ExposureInputs;)V", "", "", "", "getExposureInputs", "()Ljava/util/Map;", "Lcom/expedia/bookings/utils/ExposureInputs;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UniversalLoginExposureInputsProvider implements InterfaceC71300b {
    public static final int $stable = 8;

    @NotNull
    private final ExposureInputs exposureInputs;

    public UniversalLoginExposureInputsProvider(@NotNull ExposureInputs exposureInputs) {
        Intrinsics.checkNotNullParameter(exposureInputs, "exposureInputs");
        this.exposureInputs = exposureInputs;
    }

    @Override // t03.InterfaceC71300b
    @NotNull
    public Map<String, Integer> getExposureInputs() {
        List<ExposureInput> exposureInputs = this.exposureInputs.getExposureInputs();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(exposureInputs, 10)), 16));
        for (ExposureInput exposureInput : exposureInputs) {
            Pair pair = new Pair(exposureInput.getId(), Integer.valueOf(exposureInput.getBucket()));
            linkedHashMap.put(pair.m122970e(), pair.m122971f());
        }
        return linkedHashMap;
    }
}
