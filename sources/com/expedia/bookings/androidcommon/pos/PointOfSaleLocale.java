package com.expedia.bookings.androidcommon.pos;

import com.expedia.bookings.platformfeatures.json.JSONExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: PointOfSaleLocale.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\b\n\u0002\b1\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0010\u0010\tR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0016\u0010\tR\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001c\u0010\tR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b\u001f\u0010\tR\u001d\u0010!\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b\"\u0010\tR\u001d\u0010$\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b%\u0010\tR\u001d\u0010'\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u000b\u001a\u0004\b(\u0010\tR\u001d\u0010*\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u000b\u001a\u0004\b+\u0010\tR\u001d\u0010-\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u000b\u001a\u0004\b.\u0010\tR\u001d\u00100\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u000b\u001a\u0004\b1\u0010\tR\u001b\u00103\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u000b\u001a\u0004\b5\u00106R\u001d\u00108\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u000b\u001a\u0004\b9\u0010\tR\u001d\u0010;\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u000b\u001a\u0004\b<\u0010\tR\u001b\u0010>\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u000b\u001a\u0004\b?\u0010\tR\u001b\u0010A\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u000b\u001a\u0004\bB\u0010\tR\u001b\u0010D\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u000b\u001a\u0004\bE\u0010\tR\u001d\u0010G\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u000b\u001a\u0004\bH\u0010\tR\u001d\u0010J\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u000b\u001a\u0004\bK\u0010\tR\u001d\u0010M\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u000b\u001a\u0004\bN\u0010\tR\u001d\u0010P\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u000b\u001a\u0004\bQ\u0010\tR\u001d\u0010S\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010\u000b\u001a\u0004\bT\u0010\tR\u001d\u0010V\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010\u000b\u001a\u0004\bW\u0010\tR\u001d\u0010Y\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\u000b\u001a\u0004\bZ\u0010\tR\u001d\u0010\\\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010\u000b\u001a\u0004\b]\u0010\tR\u001d\u0010_\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\u000b\u001a\u0004\b`\u0010\tR\u001d\u0010b\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010\u000b\u001a\u0004\bc\u0010\t¨\u0006e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/pos/PointOfSaleLocale;", "", "data", "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "localeIdentifier", "", "getLocaleIdentifier", "()Ljava/lang/String;", "localeIdentifier$delegate", "Lkotlin/Lazy;", "bookingSupportUrl", "getBookingSupportUrl", "bookingSupportUrl$delegate", "contactUsSupportArticleURL", "getContactUsSupportArticleURL", "contactUsSupportArticleURL$delegate", "supportNumber", "getSupportNumber", "supportNumber$delegate", "appInfoUrl", "getAppInfoUrl", "appInfoUrl$delegate", "websiteUrl", "getWebsiteUrl", "websiteUrl$delegate", "accountPageUrl", "getAccountPageUrl", "accountPageUrl$delegate", "termsAndConditionsUrl", "getTermsAndConditionsUrl", "termsAndConditionsUrl$delegate", "loyaltyTermsAndConditionsUrl", "getLoyaltyTermsAndConditionsUrl", "loyaltyTermsAndConditionsUrl$delegate", "termsOfBookingUrl", "getTermsOfBookingUrl", "termsOfBookingUrl$delegate", "privacyPolicyUrl", "getPrivacyPolicyUrl", "privacyPolicyUrl$delegate", "doNotSellMyPersonalInformationUrl", "getDoNotSellMyPersonalInformationUrl", "doNotSellMyPersonalInformationUrl$delegate", "creditCardUrl", "getCreditCardUrl", "creditCardUrl$delegate", "languageCode", "getLanguageCode", "languageCode$delegate", "languageId", "", "getLanguageId", "()I", "languageId$delegate", "localeBasedPointOfSaleName", "getLocaleBasedPointOfSaleName", "localeBasedPointOfSaleName$delegate", "forgotPasswordUrl", "getForgotPasswordUrl", "forgotPasswordUrl$delegate", "rewardsInfoURL", "getRewardsInfoURL", "rewardsInfoURL$delegate", "hotelResultsSortFaqUrl", "getHotelResultsSortFaqUrl", "hotelResultsSortFaqUrl$delegate", "carsTabWebViewURL", "getCarsTabWebViewURL", "carsTabWebViewURL$delegate", "evolableAsiaUrl", "getEvolableAsiaUrl", "evolableAsiaUrl$delegate", "rewardsHistoryURL", "getRewardsHistoryURL", "rewardsHistoryURL$delegate", "rewardsDetailsInfoURL", "getRewardsDetailsInfoURL", "rewardsDetailsInfoURL$delegate", "goToTravelInfoURL", "getGoToTravelInfoURL", "goToTravelInfoURL$delegate", "coronavirusInfoURL", "getCoronavirusInfoURL", "coronavirusInfoURL$delegate", "legalInformationUrl", "getLegalInformationUrl", "legalInformationUrl$delegate", "accessibilityPolicyUrl", "getAccessibilityPolicyUrl", "accessibilityPolicyUrl$delegate", "airLineRulesURL", "getAirLineRulesURL", "airLineRulesURL$delegate", "contactUsURL", "getContactUsURL", "contactUsURL$delegate", "deleteDataURL", "getDeleteDataURL", "deleteDataURL$delegate", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PointOfSaleLocale {
    public static final int $stable = 8;

    /* renamed from: accessibilityPolicyUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accessibilityPolicyUrl;

    /* renamed from: accountPageUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accountPageUrl;

    /* renamed from: airLineRulesURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy airLineRulesURL;

    /* renamed from: appInfoUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy appInfoUrl;

    /* renamed from: bookingSupportUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookingSupportUrl;

    /* renamed from: carsTabWebViewURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carsTabWebViewURL;

    /* renamed from: contactUsSupportArticleURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy contactUsSupportArticleURL;

    /* renamed from: contactUsURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy contactUsURL;

    /* renamed from: coronavirusInfoURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy coronavirusInfoURL;

    /* renamed from: creditCardUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy creditCardUrl;

    @NotNull
    private final JSONObject data;

    /* renamed from: deleteDataURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deleteDataURL;

    /* renamed from: doNotSellMyPersonalInformationUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy doNotSellMyPersonalInformationUrl;

    /* renamed from: evolableAsiaUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy evolableAsiaUrl;

    /* renamed from: forgotPasswordUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy forgotPasswordUrl;

    /* renamed from: goToTravelInfoURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy goToTravelInfoURL;

    /* renamed from: hotelResultsSortFaqUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy hotelResultsSortFaqUrl;

    /* renamed from: languageCode$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy languageCode;

    /* renamed from: languageId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy languageId;

    /* renamed from: legalInformationUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legalInformationUrl;

    /* renamed from: localeBasedPointOfSaleName$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy localeBasedPointOfSaleName;

    /* renamed from: localeIdentifier$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy localeIdentifier;

    /* renamed from: loyaltyTermsAndConditionsUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy loyaltyTermsAndConditionsUrl;

    /* renamed from: privacyPolicyUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy privacyPolicyUrl;

    /* renamed from: rewardsDetailsInfoURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy rewardsDetailsInfoURL;

    /* renamed from: rewardsHistoryURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy rewardsHistoryURL;

    /* renamed from: rewardsInfoURL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy rewardsInfoURL;

    /* renamed from: supportNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy supportNumber;

    /* renamed from: termsAndConditionsUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy termsAndConditionsUrl;

    /* renamed from: termsOfBookingUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy termsOfBookingUrl;

    /* renamed from: websiteUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy websiteUrl;

    public PointOfSaleLocale(@NotNull JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.localeIdentifier = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.localeIdentifier_delegate$lambda$0(this.f47837d);
            }
        });
        this.bookingSupportUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.bookingSupportUrl_delegate$lambda$1(this.f47841d);
            }
        });
        this.contactUsSupportArticleURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.contactUsSupportArticleURL_delegate$lambda$2(this.f47855d);
            }
        });
        this.supportNumber = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.supportNumber_delegate$lambda$3(this.f47856d);
            }
        });
        this.appInfoUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.appInfoUrl_delegate$lambda$4(this.f47857d);
            }
        });
        this.websiteUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.websiteUrl_delegate$lambda$5(this.f47858d);
            }
        });
        this.accountPageUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.accountPageUrl_delegate$lambda$6(this.f47859d);
            }
        });
        this.termsAndConditionsUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.termsAndConditionsUrl_delegate$lambda$7(this.f47860d);
            }
        });
        this.loyaltyTermsAndConditionsUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.loyaltyTermsAndConditionsUrl_delegate$lambda$8(this.f47861d);
            }
        });
        this.termsOfBookingUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.termsOfBookingUrl_delegate$lambda$9(this.f47862d);
            }
        });
        this.privacyPolicyUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.privacyPolicyUrl_delegate$lambda$10(this.f47852d);
            }
        });
        this.doNotSellMyPersonalInformationUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.doNotSellMyPersonalInformationUrl_delegate$lambda$11(this.f47863d);
            }
        });
        this.creditCardUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.creditCardUrl_delegate$lambda$12(this.f47864d);
            }
        });
        this.languageCode = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.languageCode_delegate$lambda$13(this.f47865d);
            }
        });
        this.languageId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PointOfSaleLocale.languageId_delegate$lambda$14(this.f47866d));
            }
        });
        this.localeBasedPointOfSaleName = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.localeBasedPointOfSaleName_delegate$lambda$15(this.f47838d);
            }
        });
        this.forgotPasswordUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.forgotPasswordUrl_delegate$lambda$16(this.f47840d);
            }
        });
        this.rewardsInfoURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.rewardsInfoURL_delegate$lambda$17(this.f47842d);
            }
        });
        this.hotelResultsSortFaqUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.hotelResultsSortFaqUrl_delegate$lambda$18(this.f47844d);
            }
        });
        this.carsTabWebViewURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.carsTabWebViewURL_delegate$lambda$19(this.f47839d);
            }
        });
        this.evolableAsiaUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.evolableAsiaUrl_delegate$lambda$20(this.f47843d);
            }
        });
        this.rewardsHistoryURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.rewardsHistoryURL_delegate$lambda$21(this.f47845d);
            }
        });
        this.rewardsDetailsInfoURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.rewardsDetailsInfoURL_delegate$lambda$22(this.f47846d);
            }
        });
        this.goToTravelInfoURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.goToTravelInfoURL_delegate$lambda$23(this.f47847d);
            }
        });
        this.coronavirusInfoURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.coronavirusInfoURL_delegate$lambda$24(this.f47848d);
            }
        });
        this.legalInformationUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.legalInformationUrl_delegate$lambda$25(this.f47849d);
            }
        });
        this.accessibilityPolicyUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.accessibilityPolicyUrl_delegate$lambda$26(this.f47850d);
            }
        });
        this.airLineRulesURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.airLineRulesURL_delegate$lambda$27(this.f47851d);
            }
        });
        this.contactUsURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.contactUsURL_delegate$lambda$28(this.f47853d);
            }
        });
        this.deleteDataURL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.pos.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PointOfSaleLocale.deleteDataURL_delegate$lambda$29(this.f47854d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String accessibilityPolicyUrl_delegate$lambda$26(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "accessibilityPolicyURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String accountPageUrl_delegate$lambda$6(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "accountURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String airLineRulesURL_delegate$lambda$27(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "airlineRulesURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String appInfoUrl_delegate$lambda$4(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "appInfoURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bookingSupportUrl_delegate$lambda$1(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "bookingSupportURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String carsTabWebViewURL_delegate$lambda$19(PointOfSaleLocale pointOfSaleLocale) {
        return pointOfSaleLocale.data.optString("carsTabWebViewURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String contactUsSupportArticleURL_delegate$lambda$2(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "contactUsSupportArticleURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String contactUsURL_delegate$lambda$28(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "contactUsURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String coronavirusInfoURL_delegate$lambda$24(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "coronavirusInfoUrl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String creditCardUrl_delegate$lambda$12(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "creditCardUrl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteDataURL_delegate$lambda$29(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "deleteDataURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String doNotSellMyPersonalInformationUrl_delegate$lambda$11(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "doNotSellMyPersonalInformationURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String evolableAsiaUrl_delegate$lambda$20(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "evolableAsiaUrl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forgotPasswordUrl_delegate$lambda$16(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "forgotPasswordURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String goToTravelInfoURL_delegate$lambda$23(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "goToTravelInfoURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String hotelResultsSortFaqUrl_delegate$lambda$18(PointOfSaleLocale pointOfSaleLocale) {
        return pointOfSaleLocale.data.optString("resultsSortFAQLegalLink");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String languageCode_delegate$lambda$13(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "languageCode");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int languageId_delegate$lambda$14(PointOfSaleLocale pointOfSaleLocale) {
        return pointOfSaleLocale.data.optInt("languageIdentifier");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String legalInformationUrl_delegate$lambda$25(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "legalInformation");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String localeBasedPointOfSaleName_delegate$lambda$15(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "localeBasedPointOfSaleName");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String localeIdentifier_delegate$lambda$0(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "localeIdentifier");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String loyaltyTermsAndConditionsUrl_delegate$lambda$8(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "loyaltyTermsAndConditionsURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String privacyPolicyUrl_delegate$lambda$10(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "privacyPolicyURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rewardsDetailsInfoURL_delegate$lambda$22(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "rewardsDetailsInfoURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rewardsHistoryURL_delegate$lambda$21(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "rewardsHistoryURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rewardsInfoURL_delegate$lambda$17(PointOfSaleLocale pointOfSaleLocale) {
        return pointOfSaleLocale.data.optString("rewardsInfoURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String supportNumber_delegate$lambda$3(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "localeSpecificSupportPhoneNumber");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String termsAndConditionsUrl_delegate$lambda$7(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "termsAndConditionsURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String termsOfBookingUrl_delegate$lambda$9(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "termsOfBookingURL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String websiteUrl_delegate$lambda$5(PointOfSaleLocale pointOfSaleLocale) {
        return JSONExtensionsKt.optStringNullFallback(pointOfSaleLocale.data, "websiteURL");
    }

    public final String getAccessibilityPolicyUrl() {
        return (String) this.accessibilityPolicyUrl.getValue();
    }

    public final String getAccountPageUrl() {
        return (String) this.accountPageUrl.getValue();
    }

    public final String getAirLineRulesURL() {
        return (String) this.airLineRulesURL.getValue();
    }

    public final String getAppInfoUrl() {
        return (String) this.appInfoUrl.getValue();
    }

    public final String getBookingSupportUrl() {
        return (String) this.bookingSupportUrl.getValue();
    }

    @NotNull
    public final String getCarsTabWebViewURL() {
        Object value = this.carsTabWebViewURL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getContactUsSupportArticleURL() {
        return (String) this.contactUsSupportArticleURL.getValue();
    }

    public final String getContactUsURL() {
        return (String) this.contactUsURL.getValue();
    }

    public final String getCoronavirusInfoURL() {
        return (String) this.coronavirusInfoURL.getValue();
    }

    public final String getCreditCardUrl() {
        return (String) this.creditCardUrl.getValue();
    }

    public final String getDeleteDataURL() {
        return (String) this.deleteDataURL.getValue();
    }

    public final String getDoNotSellMyPersonalInformationUrl() {
        return (String) this.doNotSellMyPersonalInformationUrl.getValue();
    }

    public final String getEvolableAsiaUrl() {
        return (String) this.evolableAsiaUrl.getValue();
    }

    public final String getForgotPasswordUrl() {
        return (String) this.forgotPasswordUrl.getValue();
    }

    public final String getGoToTravelInfoURL() {
        return (String) this.goToTravelInfoURL.getValue();
    }

    @NotNull
    public final String getHotelResultsSortFaqUrl() {
        Object value = this.hotelResultsSortFaqUrl.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getLanguageCode() {
        return (String) this.languageCode.getValue();
    }

    public final int getLanguageId() {
        return ((Number) this.languageId.getValue()).intValue();
    }

    public final String getLegalInformationUrl() {
        return (String) this.legalInformationUrl.getValue();
    }

    public final String getLocaleBasedPointOfSaleName() {
        return (String) this.localeBasedPointOfSaleName.getValue();
    }

    public final String getLocaleIdentifier() {
        return (String) this.localeIdentifier.getValue();
    }

    public final String getLoyaltyTermsAndConditionsUrl() {
        return (String) this.loyaltyTermsAndConditionsUrl.getValue();
    }

    public final String getPrivacyPolicyUrl() {
        return (String) this.privacyPolicyUrl.getValue();
    }

    public final String getRewardsDetailsInfoURL() {
        return (String) this.rewardsDetailsInfoURL.getValue();
    }

    public final String getRewardsHistoryURL() {
        return (String) this.rewardsHistoryURL.getValue();
    }

    @NotNull
    public final String getRewardsInfoURL() {
        Object value = this.rewardsInfoURL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String getSupportNumber() {
        return (String) this.supportNumber.getValue();
    }

    public final String getTermsAndConditionsUrl() {
        return (String) this.termsAndConditionsUrl.getValue();
    }

    public final String getTermsOfBookingUrl() {
        return (String) this.termsOfBookingUrl.getValue();
    }

    public final String getWebsiteUrl() {
        return (String) this.websiteUrl.getValue();
    }
}
