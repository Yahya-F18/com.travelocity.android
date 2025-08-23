package com.expedia.productdetails.keyComponents;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PageTrackingConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u0004\u0018\u00010\u0005J\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/productdetails/keyComponents/PageTrackingConstants;", "", "<init>", "()V", "toPageName", "", "toPageIdentifier", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PageTrackingConstants {
    public static final int $stable = 0;

    @NotNull
    public static final PageTrackingConstants INSTANCE = new PageTrackingConstants();

    private PageTrackingConstants() {
    }

    @NotNull
    public final String toPageIdentifier(@NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "<this>");
        String lowerCase = lineOfBusiness.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase + ".product.page.details";
    }

    @NotNull
    public final String toPageName(String str) {
        return str + "_content";
    }
}
