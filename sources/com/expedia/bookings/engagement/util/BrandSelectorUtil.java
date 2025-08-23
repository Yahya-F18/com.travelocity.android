package com.expedia.bookings.engagement.util;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BrandSelectorUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/engagement/util/BrandSelectorUtil;", "", "<init>", "()V", "isBexOrHcomBrand", "", "brandName", "", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BrandSelectorUtil {
    public static final int $stable = 0;

    @NotNull
    public static final BrandSelectorUtil INSTANCE = new BrandSelectorUtil();

    private BrandSelectorUtil() {
    }

    public final boolean isBexOrHcomBrand(@NotNull String brandName) {
        Intrinsics.checkNotNullParameter(brandName, "brandName");
        List listM123530q = C41063f.m123530q("expedia", "hotels.com");
        String lowerCase = brandName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return listM123530q.contains(lowerCase);
    }
}
