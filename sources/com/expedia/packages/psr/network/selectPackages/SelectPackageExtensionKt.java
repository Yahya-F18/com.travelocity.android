package com.expedia.packages.psr.network.selectPackages;

import android.net.Uri;
import com.expedia.bookings.utils.Constants;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidPackageSearchSelectPackagesMutation;

/* compiled from: SelectPackageExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001f\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Lwb/e$g;", "Lkotlin/Pair;", "", "extractSessionIDAndPriceToken", "(Lwb/e$g;)Lkotlin/Pair;", "checkAndExtractIfPropertyDetailsAction", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SelectPackageExtensionKt {
    public static final Pair<String, String> checkAndExtractIfPropertyDetailsAction(@NotNull AndroidPackageSearchSelectPackagesMutation.SelectPackage selectPackage) {
        Uri uri;
        String redirectUrl;
        AndroidPackageSearchSelectPackagesMutation.Action action;
        Intrinsics.checkNotNullParameter(selectPackage, "<this>");
        String lowerCase = null;
        if (selectPackage.getOnMultiItemSearchContextCreatedResponse() != null) {
            AndroidPackageSearchSelectPackagesMutation.OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse = selectPackage.getOnMultiItemSearchContextCreatedResponse();
            if (((onMultiItemSearchContextCreatedResponse == null || (action = onMultiItemSearchContextCreatedResponse.getAction()) == null) ? null : action.getPropertyDetailsMultiItemShoppingAction()) != null) {
                AndroidPackageSearchSelectPackagesMutation.OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse2 = selectPackage.getOnMultiItemSearchContextCreatedResponse();
                if (onMultiItemSearchContextCreatedResponse2 == null || (redirectUrl = onMultiItemSearchContextCreatedResponse2.getRedirectUrl()) == null || (uri = Uri.parse(redirectUrl)) == null) {
                    uri = Uri.EMPTY;
                }
                Pattern pattern = Constants.HOTEL_INFO_SITE_PATTERN;
                String encodedPath = uri.getEncodedPath();
                if (encodedPath != null) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    lowerCase = encodedPath.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                Matcher matcher = pattern.matcher(String.valueOf(lowerCase));
                String queryParameter = uri.getQueryParameter("misId");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                return new Pair<>(matcher.find() ? matcher.group(1) : "", queryParameter);
            }
        }
        return null;
    }

    public static final Pair<String, String> extractSessionIDAndPriceToken(@NotNull AndroidPackageSearchSelectPackagesMutation.SelectPackage selectPackage) {
        Uri uri;
        String redirectUrl;
        AndroidPackageSearchSelectPackagesMutation.Action action;
        Intrinsics.checkNotNullParameter(selectPackage, "<this>");
        if (selectPackage.getOnMultiItemSearchContextCreatedResponse() != null) {
            AndroidPackageSearchSelectPackagesMutation.OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse = selectPackage.getOnMultiItemSearchContextCreatedResponse();
            if (((onMultiItemSearchContextCreatedResponse == null || (action = onMultiItemSearchContextCreatedResponse.getAction()) == null) ? null : action.getPackageDetailsMultiItemShoppingAction()) != null) {
                AndroidPackageSearchSelectPackagesMutation.OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse2 = selectPackage.getOnMultiItemSearchContextCreatedResponse();
                if (onMultiItemSearchContextCreatedResponse2 == null || (redirectUrl = onMultiItemSearchContextCreatedResponse2.getRedirectUrl()) == null || (uri = Uri.parse(redirectUrl)) == null) {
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
        return null;
    }
}
