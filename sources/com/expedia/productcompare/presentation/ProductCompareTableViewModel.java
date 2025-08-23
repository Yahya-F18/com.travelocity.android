package com.expedia.productcompare.presentation;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.data.compare.ProductCompareTableParams;
import com.expedia.deeplink.compare.ProductCompareDeepLinkParserKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCompareTableViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/productcompare/presentation/ProductCompareTableViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lokhttp3/HttpUrl;", "url", "", "extractAndStoreParamsFromUrl$product_compare_release", "(Lokhttp3/HttpUrl;)V", "extractAndStoreParamsFromUrl", "Law3/e0;", "Lcom/expedia/data/compare/ProductCompareTableParams;", "_productCompareTableParams", "Law3/e0;", "Law3/s0;", "getProductCompareTableParams", "()Law3/s0;", "productCompareTableParams", "product-compare_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductCompareTableViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<ProductCompareTableParams> _productCompareTableParams = C5629u0.m25784a(null);

    public final void extractAndStoreParamsFromUrl$product_compare_release(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this._productCompareTableParams.setValue(ProductCompareDeepLinkParserKt.parseComparePropertiesDeepLink(url));
    }

    @NotNull
    public final InterfaceC5625s0<ProductCompareTableParams> getProductCompareTableParams() {
        return C5608k.m25678b(this._productCompareTableParams);
    }
}
