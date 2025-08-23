package com.expedia.cars.data;

import kotlin.Metadata;

/* compiled from: CarParamData.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m122960d2 = {"getCarParamsFromUrl", "Lcom/expedia/cars/data/CarParamData;", "", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarParamDataKt {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.cars.data.CarParamData getCarParamsFromUrl(@org.jetbrains.annotations.NotNull java.lang.String r3, @org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.pos.IPointOfSale r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "pointOfSale"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L30
            android.net.Uri r1 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L32
            com.expedia.cars.data.CarSearchParamsData r4 = com.expedia.cars.data.CarSearchParamsDataKt.getDataFromUrl(r3, r4)     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = "piid"
            java.lang.String r1 = r1.getQueryParameter(r2)     // Catch: java.lang.Throwable -> L30
            boolean r3 = com.expedia.cars.utils.StringExtensionsKt.isDetailUrl(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L25
            if (r4 == 0) goto L32
        L25:
            if (r1 != 0) goto L2a
            if (r4 != 0) goto L2a
            goto L32
        L2a:
            com.expedia.cars.data.CarParamData r3 = new com.expedia.cars.data.CarParamData     // Catch: java.lang.Throwable -> L30
            r3.<init>(r4, r1)     // Catch: java.lang.Throwable -> L30
            goto L33
        L30:
            r3 = move-exception
            goto L38
        L32:
            r3 = r0
        L33:
            java.lang.Object r3 = kotlin.Result.m122974b(r3)     // Catch: java.lang.Throwable -> L30
            goto L42
        L38:
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
            java.lang.Object r3 = kotlin.ResultKt.m122983a(r3)
            java.lang.Object r3 = kotlin.Result.m122974b(r3)
        L42:
            boolean r4 = kotlin.Result.m122979g(r3)
            if (r4 == 0) goto L49
            goto L4a
        L49:
            r0 = r3
        L4a:
            com.expedia.cars.data.CarParamData r0 = (com.expedia.cars.data.CarParamData) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.data.CarParamDataKt.getCarParamsFromUrl(java.lang.String, com.expedia.bookings.androidcommon.pos.IPointOfSale):com.expedia.cars.data.CarParamData");
    }
}
