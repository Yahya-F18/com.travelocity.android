package com.expedia.packages.network.changeSelectedProduct;

import android.net.Uri;
import cd.MultiItemSearchContextCreatedResponse;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidMishopSharedUIChangeSelectedProductMutation;

/* compiled from: ChangeSelectedProductExt.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lwb/c$a;", "Lkotlin/Pair;", "", "extractSessionIDAndPriceToken", "(Lwb/c$a;)Lkotlin/Pair;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ChangeSelectedProductExtKt {
    public static final Pair<String, String> extractSessionIDAndPriceToken(@NotNull AndroidMishopSharedUIChangeSelectedProductMutation.ChangeSelectedProduct changeSelectedProduct) {
        Uri uri;
        Intrinsics.checkNotNullParameter(changeSelectedProduct, "<this>");
        MultiItemSearchContextCreatedResponse multiItemSearchContextCreatedResponse = changeSelectedProduct.getMultiItemSearchContextResult().getMultiItemSearchContextCreatedResponse();
        if (multiItemSearchContextCreatedResponse == null || multiItemSearchContextCreatedResponse.getRedirectUrl() == null) {
            return null;
        }
        String redirectUrl = multiItemSearchContextCreatedResponse.getRedirectUrl();
        if (redirectUrl == null || (uri = Uri.parse(redirectUrl)) == null) {
            uri = Uri.EMPTY;
        }
        String queryParameter = uri.getQueryParameter("misId");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("mipt");
        return new Pair<>(queryParameter, queryParameter2 != null ? queryParameter2 : "");
    }
}
