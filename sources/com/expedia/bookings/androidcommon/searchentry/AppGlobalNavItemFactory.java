package com.expedia.bookings.androidcommon.searchentry;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import dq2.ProductSelectorGridItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppGlobalNavItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "lob", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItem;", "globalNavItem", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItem;", "Ldq2/e;", "productSelector", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Ldq2/e;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AppGlobalNavItemFactory {
    @NotNull
    AppGlobalNavItem globalNavItem(@NotNull LineOfBusiness lob);

    @NotNull
    ProductSelectorGridItem productSelector(@NotNull LineOfBusiness lob);
}
