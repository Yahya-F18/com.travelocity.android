package com.expedia.bookings.androidcommon.searchentry;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import cq2.ProductSelectorWithFocusedSearchEntryItem;
import dq2.ProductSelectorGridItem;
import dq2.ProductSelectorGridList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59868b;
import s10.ProductSelectorQuery;
import u10.SearchFormProductFragment;

/* compiled from: ProductSelectorMapper.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorMapper;", "", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;", "productSelectorActionFactory", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;", "productSelectorHelper", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;)V", "Ls10/a$d;", "productSelector", "", "tryOverrideIcon", "", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItem;", "mapToAppGlobalNavItems", "(Ls10/a$d;Z)Ljava/util/List;", "Lcq2/d;", "mapToTabGlobalNavItems", "(Ls10/a$d;)Ljava/util/List;", "Ldq2/f;", "mapToGridList", "(Ls10/a$d;Z)Ldq2/f;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ProductSelectorMapper {

    @NotNull
    public static final String FALLBACK_ICON_TOKEN = "ic_lob_light_packages_lobs";

    @NotNull
    private final ProductSelectorActionFactory productSelectorActionFactory;

    @NotNull
    private final ProductSelectorHelper productSelectorHelper;

    @NotNull
    private final ResourceFinder resourceFinder;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int FALLBACK_ICON = C10001R.drawable.ic_lob_light_packages_lobs;

    /* compiled from: ProductSelectorMapper.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058GX\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00020\u00078G¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorMapper$Companion;", "", "<init>", "()V", "FALLBACK_ICON_TOKEN", "", "FALLBACK_ICON", "", "getFALLBACK_ICON", "()I", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getFALLBACK_ICON() {
            return ProductSelectorMapper.FALLBACK_ICON;
        }

        private Companion() {
        }
    }

    public ProductSelectorMapper(@NotNull ResourceFinder resourceFinder, @NotNull ProductSelectorActionFactory productSelectorActionFactory, @NotNull ProductSelectorHelper productSelectorHelper) {
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        Intrinsics.checkNotNullParameter(productSelectorActionFactory, "productSelectorActionFactory");
        Intrinsics.checkNotNullParameter(productSelectorHelper, "productSelectorHelper");
        this.resourceFinder = resourceFinder;
        this.productSelectorActionFactory = productSelectorActionFactory;
        this.productSelectorHelper = productSelectorHelper;
    }

    public static /* synthetic */ List mapToAppGlobalNavItems$default(ProductSelectorMapper productSelectorMapper, ProductSelectorQuery.ProductSelector productSelector, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return productSelectorMapper.mapToAppGlobalNavItems(productSelector, z14);
    }

    public static /* synthetic */ ProductSelectorGridList mapToGridList$default(ProductSelectorMapper productSelectorMapper, ProductSelectorQuery.ProductSelector productSelector, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return productSelectorMapper.mapToGridList(productSelector, z14);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItem> mapToAppGlobalNavItems(@org.jetbrains.annotations.NotNull s10.ProductSelectorQuery.ProductSelector r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "productSelector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.List r7 = r7.m210115a()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.C41064g.m123540y(r7, r1)
            r0.<init>(r1)
            java.util.Iterator r7 = r7.iterator()
        L1b:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L73
            java.lang.Object r1 = r7.next()
            s10.a$c r1 = (s10.ProductSelectorQuery.Product) r1
            u10.a r1 = r1.getSearchFormProductFragment()
            u10.a$b r2 = r1.getIcon()
            if (r2 == 0) goto L56
            com.bex.graphqlmodels.egds.fragment.Icon r2 = r2.getIcon()
            if (r2 == 0) goto L56
            java.lang.String r2 = r2.getToken()
            if (r2 == 0) goto L56
            com.expedia.bookings.androidcommon.utils.ResourceFinder r3 = r6.resourceFinder
            if (r8 == 0) goto L4b
            com.expedia.bookings.androidcommon.searchentry.ProductSelectorHelper r4 = r6.productSelectorHelper
            md0.s73 r5 = r1.getType()
            java.lang.String r2 = r4.overrideIconTokenIfShould(r2, r5)
        L4b:
            java.lang.Integer r2 = r3.getDrawableResId(r2)
            if (r2 == 0) goto L56
            int r2 = r2.intValue()
            goto L58
        L56:
            int r2 = com.expedia.bookings.androidcommon.searchentry.ProductSelectorMapper.FALLBACK_ICON
        L58:
            java.lang.String r3 = r1.getLabel()
            md0.s73 r4 = r1.getType()
            com.expedia.bookings.androidcommon.searchentry.ProductSelectorActionFactory r5 = r6.productSelectorActionFactory
            md0.s73 r1 = r1.getType()
            com.expedia.bookings.androidcommon.action.LobAction r1 = r5.lobAction(r1)
            com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItem r5 = new com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItem
            r5.<init>(r2, r3, r1, r4)
            r0.add(r5)
            goto L1b
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.searchentry.ProductSelectorMapper.mapToAppGlobalNavItems(s10.a$d, boolean):java.util.List");
    }

    @NotNull
    public final ProductSelectorGridList mapToGridList(@NotNull ProductSelectorQuery.ProductSelector productSelector, boolean tryOverrideIcon) {
        String token;
        Icon icon;
        Intrinsics.checkNotNullParameter(productSelector, "productSelector");
        List<ProductSelectorQuery.Product> listM210115a = productSelector.m210115a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM210115a, 10));
        Iterator<T> it = listM210115a.iterator();
        while (it.hasNext()) {
            SearchFormProductFragment searchFormProductFragment = ((ProductSelectorQuery.Product) it.next()).getSearchFormProductFragment();
            SearchFormProductFragment.Icon icon2 = searchFormProductFragment.getIcon();
            boolean z14 = false;
            if (icon2 != null && (icon = icon2.getIcon()) != null && (token = icon.getToken()) != null) {
                if (tryOverrideIcon) {
                    String strOverrideIconTokenIfShould = this.productSelectorHelper.overrideIconTokenIfShould(token, searchFormProductFragment.getType());
                    z14 = !Intrinsics.m123810e(token, strOverrideIconTokenIfShould);
                    token = strOverrideIconTokenIfShould;
                }
                if (token == null) {
                }
                arrayList.add(new ProductSelectorGridItem(token, searchFormProductFragment.getLabel(), EnumC59868b.f237987i, searchFormProductFragment.getType(), z14, null, 32, null));
            }
            token = FALLBACK_ICON_TOKEN;
            arrayList.add(new ProductSelectorGridItem(token, searchFormProductFragment.getLabel(), EnumC59868b.f237987i, searchFormProductFragment.getType(), z14, null, 32, null));
        }
        return new ProductSelectorGridList(arrayList);
    }

    @NotNull
    public final List<ProductSelectorWithFocusedSearchEntryItem> mapToTabGlobalNavItems(@NotNull ProductSelectorQuery.ProductSelector productSelector) {
        Intrinsics.checkNotNullParameter(productSelector, "productSelector");
        List<ProductSelectorQuery.Product> listM210115a = productSelector.m210115a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM210115a, 10));
        Iterator<T> it = listM210115a.iterator();
        while (it.hasNext()) {
            SearchFormProductFragment searchFormProductFragment = ((ProductSelectorQuery.Product) it.next()).getSearchFormProductFragment();
            String label = searchFormProductFragment.getLabel();
            s73 type = searchFormProductFragment.getType();
            SearchFormProductFragment.ClickAnalytics clickAnalytics = searchFormProductFragment.getClickAnalytics();
            arrayList.add(new ProductSelectorWithFocusedSearchEntryItem(label, type, clickAnalytics != null ? clickAnalytics.getClientSideAnalytics() : null));
        }
        return arrayList;
    }
}
