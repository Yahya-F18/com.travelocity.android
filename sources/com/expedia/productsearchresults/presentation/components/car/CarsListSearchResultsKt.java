package com.expedia.productsearchresults.presentation.components.car;

import cd2.InterfaceC7947q;
import com.expedia.performance.tracker.model.ScreenId;
import kotlin.Metadata;

/* compiled from: CarsListSearchResults.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "isOneKeyActive", "Lcd2/q;", "getUniversalShopConfig", "(Z)Lcd2/q;", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CarsListSearchResultsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC7947q getUniversalShopConfig(final boolean z14) {
        return new InterfaceC7947q() { // from class: com.expedia.productsearchresults.presentation.components.car.CarsListSearchResultsKt.getUniversalShopConfig.1
            @Override // cd2.InterfaceC7947q
            public boolean fromPackages() {
                return false;
            }

            @Override // cd2.InterfaceC7947q
            public int fullPageSize() {
                return InterfaceC7947q.a.m32671a(this);
            }

            @Override // cd2.InterfaceC7947q
            public String getLegacyScreenId() {
                return ScreenId.UNIVERSAL_CARS_SRP.getId();
            }

            @Override // cd2.InterfaceC7947q
            public boolean isFromVrboBrand() {
                return InterfaceC7947q.a.m32673c(this);
            }

            @Override // cd2.InterfaceC7947q
            public boolean isInstallmentPlanEnabled() {
                return false;
            }

            @Override // cd2.InterfaceC7947q
            /* renamed from: isOneKeyEnabled, reason: from getter */
            public boolean get$isOneKeyActive() {
                return z14;
            }

            public boolean isPlaybackEnabled() {
                return InterfaceC7947q.a.m32674d(this);
            }

            @Override // cd2.InterfaceC7947q
            public boolean isPreBundleBannerActive() {
                return false;
            }

            @Override // cd2.InterfaceC7947q
            public boolean isPrefetchingEnabled() {
                return InterfaceC7947q.a.m32675e(this);
            }

            @Override // cd2.InterfaceC7947q
            public boolean isQuickFilterEnabled() {
                return true;
            }

            @Override // cd2.InterfaceC7947q
            public boolean shouldShowNewPackageLoading() {
                return InterfaceC7947q.a.m32676f(this);
            }
        };
    }
}
