package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.tripstore.data.Insurance;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinInsuranceUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;", "", "<init>", "()V", "getInsurance", "Lcom/expedia/bookings/itin/tripstore/data/Insurance;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinInsuranceUtil {
    public static final int $stable = 0;

    public final Insurance getInsurance(@NotNull Itin itin, String identifier) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        List<Insurance> insurance = itin.getInsurance();
        Object obj = null;
        if (insurance == null) {
            return null;
        }
        Iterator<T> it = insurance.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(TripExtensionsKt.normalizeUniqueId(((Insurance) next).getInsuredItemUniqueID()), TripExtensionsKt.normalizeUniqueId(identifier))) {
                obj = next;
                break;
            }
        }
        return (Insurance) obj;
    }
}
