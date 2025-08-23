package com.expedia.flights.shared.tracking;

import com.expedia.flights.shared.FlightsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExtensionUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/shared/tracking/ExtensionUtil;", "", "<init>", "()V", "supportedAPIs", "", "", "extractExtension", "", "originalExtensions", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ExtensionUtil {
    public static final int $stable = 8;

    @NotNull
    private final List<String> supportedAPIs = C41063f.m123530q(FlightsConstants.BEX_API_FLIGHTS, FlightsConstants.BEX_API_CUSTOMER, FlightsConstants.BEX_API_MULTI_ITEM, FlightsConstants.EXPERIENCE_API_LODGING_SEARCH, FlightsConstants.BEX_API_CARS_SHOPPING);

    public final Map<String, Object> extractExtension(Map<String, ? extends Object> originalExtensions) {
        Object obj;
        if (originalExtensions == null || (obj = originalExtensions.get("analytics")) == null) {
            return null;
        }
        for (HashMap map : (ArrayList) obj) {
            if (CollectionsKt.m123339k0(this.supportedAPIs, map.get("applicationName"))) {
                return map;
            }
        }
        return null;
    }
}
