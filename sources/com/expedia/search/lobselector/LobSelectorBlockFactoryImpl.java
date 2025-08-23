package com.expedia.search.lobselector;

import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.androidcommon.searchentry.ProductSelectorHelper;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.search.p141vo.LobSelectorBlock;
import com.expedia.search.utils.SearchFormHelper;
import dq2.ProductSelectorGridItem;
import dq2.ProductSelectorGridList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LobSelectorBlockFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/search/lobselector/LobSelectorBlockFactoryImpl;", "Lcom/expedia/search/lobselector/LobSelectorBlockFactory;", "navItemFactory", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "lobsProvider", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "productSelectorHelper", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;", "<init>", "(Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;)V", "createLobSelectorBlock", "Lcom/expedia/search/vo/LobSelectorBlock;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LobSelectorBlockFactoryImpl implements LobSelectorBlockFactory {
    public static final int $stable = 8;

    @NotNull
    private final GlobalNavLobProvider lobsProvider;

    @NotNull
    private final AppGlobalNavItemFactory navItemFactory;

    @NotNull
    private final ProductSelectorHelper productSelectorHelper;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    public LobSelectorBlockFactoryImpl(@NotNull AppGlobalNavItemFactory navItemFactory, @NotNull GlobalNavLobProvider lobsProvider, @NotNull SearchFormHelper searchFormHelper, @NotNull ProductSelectorHelper productSelectorHelper) {
        Intrinsics.checkNotNullParameter(navItemFactory, "navItemFactory");
        Intrinsics.checkNotNullParameter(lobsProvider, "lobsProvider");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(productSelectorHelper, "productSelectorHelper");
        this.navItemFactory = navItemFactory;
        this.lobsProvider = lobsProvider;
        this.searchFormHelper = searchFormHelper;
        this.productSelectorHelper = productSelectorHelper;
    }

    @Override // com.expedia.search.lobselector.LobSelectorBlockFactory
    @NotNull
    public LobSelectorBlock createLobSelectorBlock() {
        List<LineOfBusiness> listLobs = this.lobsProvider.lobs();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listLobs, 10));
        Iterator<T> it = listLobs.iterator();
        while (it.hasNext()) {
            ProductSelectorGridItem productSelectorGridItemProductSelector = this.navItemFactory.productSelector((LineOfBusiness) it.next());
            if (this.searchFormHelper.isExpedia()) {
                productSelectorGridItemProductSelector = ProductSelectorGridItem.m67303b(productSelectorGridItemProductSelector, this.productSelectorHelper.overrideIconToken(productSelectorGridItemProductSelector.getType()), null, null, null, true, null, 46, null);
            }
            arrayList.add(productSelectorGridItemProductSelector);
        }
        return new LobSelectorBlock.LobSelectorBlockData(new ProductSelectorGridList(arrayList), null, 2, null);
    }
}
