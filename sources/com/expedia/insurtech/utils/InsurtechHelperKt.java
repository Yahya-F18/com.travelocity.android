package com.expedia.insurtech.utils;

import com.expedia.bookings.utils.Constants;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "lob", "Lmd0/xx1;", "mapLobToDomain", "(Ljava/lang/String;)Lmd0/xx1;", "Lmd0/ak2;", "getPackageType", "(Ljava/lang/String;)Lmd0/ak2;", "insurtech_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InsurtechHelperKt {
    public static final ak2 getPackageType(@NotNull String lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a("package_fc", ak2.f187878g), TuplesKt.m122991a("package_fh", ak2.f187879h), TuplesKt.m122991a("package_fhc", ak2.f187880i), TuplesKt.m122991a("package_ha", ak2.f187881j), TuplesKt.m122991a("package_hc", ak2.f187882k));
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = lob.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return (ak2) mapM123594n.getOrDefault(lowerCase, null);
    }

    @NotNull
    public static final xx1 mapLobToDomain(@NotNull String lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Pair pairM122991a = TuplesKt.m122991a("car", xx1.f206404h);
        xx1 xx1Var = xx1.f206406j;
        Pair pairM122991a2 = TuplesKt.m122991a(Constants.PRODUCT_FLIGHT, xx1Var);
        Pair pairM122991a3 = TuplesKt.m122991a("air", xx1Var);
        xx1 xx1Var2 = xx1.f206408l;
        Pair pairM122991a4 = TuplesKt.m122991a("lodging", xx1Var2);
        Pair pairM122991a5 = TuplesKt.m122991a(Constants.PRODUCT_HOTEL, xx1Var2);
        Pair pairM122991a6 = TuplesKt.m122991a("cruise", xx1.f206405i);
        xx1 xx1Var3 = xx1.f206409m;
        Map mapM123594n = C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, TuplesKt.m122991a("package_fc", xx1Var3), TuplesKt.m122991a("package_fh", xx1Var3), TuplesKt.m122991a("package_fhc", xx1Var3), TuplesKt.m122991a("package_ha", xx1Var3), TuplesKt.m122991a("package_hc", xx1Var3));
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = lob.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return (xx1) mapM123594n.getOrDefault(lowerCase, xx1.f206411o);
    }
}
