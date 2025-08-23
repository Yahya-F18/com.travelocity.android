package com.expedia.cars.data.dropoff;

import android.net.Uri;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.SelectedValueInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropOffParamsData.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "", "Lmd0/t93;", "getSecondaryParamsForDropOff", "(Ljava/lang/String;)Ljava/util/List;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DropOffParamsDataKt {
    @NotNull
    public static final List<SelectedValueInput> getSecondaryParamsForDropOff(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        ArrayList arrayList = new ArrayList();
        List listM123530q = C41063f.m123530q("locn", CarSearchUrlQueryParams.PARAM_PICK_UP_LATITUDE, CarSearchUrlQueryParams.PARAM_PICK_UP_LONGITUDE, "dpln", "loc2", CarSearchUrlQueryParams.PARAM_DROP_OFF_LATITUDE, CarSearchUrlQueryParams.PARAM_DROP_OFF_LONGITUDE, "drid1", "date1", "date2", "time1", "time2");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            if (!listM123530q.contains(str2)) {
                boolean zM123810e = Intrinsics.m123810e(str2, "vend");
                String str3 = Constants.SELVEN;
                if (!zM123810e) {
                    str3 = Intrinsics.m123810e(str2, Constants.SELVEN) ? "" : str2;
                }
                Intrinsics.m123812g(str3);
                String queryParameter = uri.getQueryParameter(str2);
                arrayList.add(new SelectedValueInput(str3, queryParameter != null ? queryParameter : ""));
            }
        }
        return CollectionsKt.m123352q1(arrayList);
    }
}
