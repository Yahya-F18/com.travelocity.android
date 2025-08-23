package com.p063eg.checkout;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.URLUtil;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.checkout.presentation.CheckoutActivity;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.la0;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import yk0.InterfaceC85671k;

/* compiled from: CheckoutNavigator.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00192\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/¨\u00060"}, m122960d2 = {"Lcom/eg/checkout/a;", "", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lyk0/k;", "okccApplicationWebViewLauncher", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "<init>", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lyk0/k;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "checkoutIdentifiers", "", "e", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;)V", "", "url", "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "Landroid/content/Intent;", "d", "(Landroid/content/Context;Ljava/lang/String;Lmd0/pa0;)Landroid/content/Intent;", "", "shouldClearStack", "shouldUseBrandDomainUrl", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroid/content/Context;ZZ)V", "h", "(Ljava/lang/String;Landroid/content/Context;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;)Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "Landroid/net/Uri;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Z)Landroid/net/Uri;", "uri", "b", "(Landroid/net/Uri;)Landroid/content/Intent;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lyk0/k;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.checkout.a */
/* loaded from: classes17.dex */
public final class C8905a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BuildConfigProvider buildConfigProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final StringSource stringSource;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SignInLauncher signInLauncher;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC85671k okccApplicationWebViewLauncher;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EndpointProviderInterface endpointProvider;

    public C8905a(@NotNull BuildConfigProvider buildConfigProvider, @NotNull StringSource stringSource, @NotNull SignInLauncher signInLauncher, @NotNull InterfaceC85671k okccApplicationWebViewLauncher, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(okccApplicationWebViewLauncher, "okccApplicationWebViewLauncher");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.buildConfigProvider = buildConfigProvider;
        this.stringSource = stringSource;
        this.signInLauncher = signInLauncher;
        this.okccApplicationWebViewLauncher = okccApplicationWebViewLauncher;
        this.endpointProvider = endpointProvider;
    }

    /* renamed from: g */
    public static /* synthetic */ void m35590g(C8905a c8905a, String str, Context context, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        c8905a.m35596f(str, context, z14, z15);
    }

    /* renamed from: a */
    public final CheckoutIdentifiers m35591a(CheckoutIdentifiers checkoutIdentifiers) {
        Uri uri;
        String queryParameter;
        String sessionId = checkoutIdentifiers.getSessionId();
        if (sessionId == null || sessionId.length() == 0) {
            return checkoutIdentifiers;
        }
        if (checkoutIdentifiers.getClassicCheckoutRedirectUrl() != null) {
            return checkoutIdentifiers;
        }
        String checkoutUrl = checkoutIdentifiers.getCheckoutUrl();
        return CheckoutIdentifiers.copy$default(checkoutIdentifiers, null, null, null, (checkoutUrl == null || (uri = Uri.parse(checkoutUrl)) == null || (queryParameter = uri.getQueryParameter("legacyUrl")) == null) ? null : this.endpointProvider.getE3EndpointUrlWithPath(queryParameter), null, null, null, null, null, 503, null);
    }

    /* renamed from: b */
    public final Intent m35592b(Uri uri) {
        Intent intent = new Intent();
        intent.setData(uri);
        intent.setAction("android.intent.action.VIEW");
        return intent;
    }

    /* renamed from: c */
    public final Uri m35593c(String url, boolean shouldUseBrandDomainUrl) {
        if (URLUtil.isNetworkUrl(url)) {
            return Uri.parse(url);
        }
        if (!shouldUseBrandDomainUrl) {
            return Uri.parse(this.stringSource.fetchWithPhrase(C8904R.string.deeplink_all_brand_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a(GoogleEngageRepository.BRAND_SCHEME, this.buildConfigProvider.getDeepLinkScheme()), TuplesKt.m122991a("path", url))));
        }
        return Uri.parse("https://www." + this.endpointProvider.getDomainUrl() + url);
    }

    @NotNull
    /* renamed from: d */
    public final Intent m35594d(@NotNull Context context, @NotNull String url, pa0 creditCardType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return this.okccApplicationWebViewLauncher.getOKCCApplicationWebViewIntent(context, url, creditCardType, la0.f194911h);
    }

    /* renamed from: e */
    public final void m35595e(@NotNull Context context, @NotNull CheckoutIdentifiers checkoutIdentifiers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutIdentifiers, "checkoutIdentifiers");
        CheckoutIdentifiers checkoutIdentifiersM35591a = m35591a(checkoutIdentifiers);
        Intent intent = new Intent(context, (Class<?>) CheckoutActivity.class);
        intent.putExtra("CHECKOUT_IDENTIFIERS", checkoutIdentifiersM35591a);
        context.startActivity(intent);
    }

    /* renamed from: f */
    public final void m35596f(@NotNull String url, @NotNull Context context, boolean shouldClearStack, boolean shouldUseBrandDomainUrl) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentM35592b = m35592b(m35593c(url, shouldUseBrandDomainUrl));
        if (shouldClearStack) {
            intentM35592b.addFlags(335577088);
        }
        context.startActivity(intentM35592b);
    }

    /* renamed from: h */
    public final void m35597h(@NotNull String url, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.m130301U(url, "/signin", false, 2, null) || StringsKt.m130301U(url, "/login", false, 2, null)) {
            this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, AccountTab.SIGN_IN, false, "CHECKOUT", null, 34, null));
        } else if (StringsKt.m130301U(url, "/createaccount", false, 2, null)) {
            this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, AccountTab.CREATE_ACCOUNT, false, "CHECKOUT", null, 34, null));
        }
    }
}
