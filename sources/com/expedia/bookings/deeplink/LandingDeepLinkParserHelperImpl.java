package com.expedia.bookings.deeplink;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: LandingDeepLinkParserHelperImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\f\u0010\u0011\u001a\u00020\u000b*\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/LandingDeepLinkParserHelperImpl;", "Lcom/expedia/bookings/deeplink/LandingDeepLinkParserHelper;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "deepLinkPathPattern", "Lkotlin/text/Regex;", "isLandingDeepLink", "", "url", "Lokhttp3/HttpUrl;", "encodedPath", "", "shouldParseDeepLink", "isWhitelisted", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LandingDeepLinkParserHelperImpl implements LandingDeepLinkParserHelper {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final Regex deepLinkPathPattern;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public LandingDeepLinkParserHelperImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull BrandNameSource brandNameSource) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        this.tnLEvaluator = tnLEvaluator;
        this.brandNameSource = brandNameSource;
        this.deepLinkPathPattern = new Regex("Travel-Guide-(Activities|Cruise)|/(de|nh|re)(\\d+)");
    }

    private final boolean isWhitelisted(String str) {
        return this.deepLinkPathPattern.m130249b(str);
    }

    private final boolean shouldParseDeepLink() {
        boolean zM123810e = Intrinsics.m123810e(this.brandNameSource.getBrandConfigFlavor(), "expedia");
        boolean zM123810e2 = Intrinsics.m123810e(this.brandNameSource.getBrandConfigFlavor(), "hcom");
        if (zM123810e && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.BEX_ANDROID_LP_DEEPLINK_CONVERGENCE, false, 2, null)) {
            return true;
        }
        return zM123810e2 && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.HCOM_ANDROID_LP_DEEPLINK_CONVERGENCE, false, 2, null);
    }

    @Override // com.expedia.bookings.deeplink.LandingDeepLinkParserHelper
    public boolean isLandingDeepLink(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return isLandingDeepLink(url.encodedPath());
    }

    @Override // com.expedia.bookings.deeplink.LandingDeepLinkParserHelper
    public boolean isLandingDeepLink(@NotNull String encodedPath) {
        Intrinsics.checkNotNullParameter(encodedPath, "encodedPath");
        return shouldParseDeepLink() && isWhitelisted(encodedPath);
    }
}
