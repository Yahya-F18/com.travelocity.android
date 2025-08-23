package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentMethodConfigurationInput.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bñ\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0002\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0002\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b&\u0010%R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b'\u0010%R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b(\u0010%R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b)\u0010%R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b*\u0010%R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b+\u0010%R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b,\u0010%R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028\u0006¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b-\u0010%R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00028\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b.\u0010%R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b/\u0010%R\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00028\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b0\u0010%R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b1\u0010%¨\u00062"}, m122960d2 = {"Lmd0/kp2;", "", "Lma/w0;", "Lmd0/pm2;", "adyenConfiguration", "Lmd0/qm2;", "affirmConfiguration", "Lmd0/tm2;", "applePayConfiguration", "", "bin", "Lmd0/ym2;", "braintreeConfiguration", "challenge3DsResult", "encodedBrowserMetadata", "etzToken", "Lmd0/kx1;", "kcpConfiguration", "Lmd0/wp2;", "paypalConfiguration", "providerConfirmationStatus", "Lmd0/ym3;", "storedCardInstrument", "subMethodUrn", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.kp2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentMethodConfigurationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaymentAdyenConfigurationInput> adyenConfiguration;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaymentAffirmConfigurationInput> affirmConfiguration;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaymentApplePayConfigurationInput> applePayConfiguration;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> bin;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaymentBraintreeConfigurationInput> braintreeConfiguration;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> challenge3DsResult;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> encodedBrowserMetadata;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> etzToken;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<KCPConfigurationInput> kcpConfiguration;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaymentPayPalConfigurationInput> paypalConfiguration;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> providerConfirmationStatus;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<StoredCardInstrumentInput> storedCardInstrument;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> subMethodUrn;

    public PaymentMethodConfigurationInput() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<PaymentAdyenConfigurationInput> m152825a() {
        return this.adyenConfiguration;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PaymentAffirmConfigurationInput> m152826b() {
        return this.affirmConfiguration;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PaymentApplePayConfigurationInput> m152827c() {
        return this.applePayConfiguration;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m152828d() {
        return this.bin;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<PaymentBraintreeConfigurationInput> m152829e() {
        return this.braintreeConfiguration;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodConfigurationInput)) {
            return false;
        }
        PaymentMethodConfigurationInput paymentMethodConfigurationInput = (PaymentMethodConfigurationInput) other;
        return Intrinsics.m123810e(this.adyenConfiguration, paymentMethodConfigurationInput.adyenConfiguration) && Intrinsics.m123810e(this.affirmConfiguration, paymentMethodConfigurationInput.affirmConfiguration) && Intrinsics.m123810e(this.applePayConfiguration, paymentMethodConfigurationInput.applePayConfiguration) && Intrinsics.m123810e(this.bin, paymentMethodConfigurationInput.bin) && Intrinsics.m123810e(this.braintreeConfiguration, paymentMethodConfigurationInput.braintreeConfiguration) && Intrinsics.m123810e(this.challenge3DsResult, paymentMethodConfigurationInput.challenge3DsResult) && Intrinsics.m123810e(this.encodedBrowserMetadata, paymentMethodConfigurationInput.encodedBrowserMetadata) && Intrinsics.m123810e(this.etzToken, paymentMethodConfigurationInput.etzToken) && Intrinsics.m123810e(this.kcpConfiguration, paymentMethodConfigurationInput.kcpConfiguration) && Intrinsics.m123810e(this.paypalConfiguration, paymentMethodConfigurationInput.paypalConfiguration) && Intrinsics.m123810e(this.providerConfirmationStatus, paymentMethodConfigurationInput.providerConfirmationStatus) && Intrinsics.m123810e(this.storedCardInstrument, paymentMethodConfigurationInput.storedCardInstrument) && Intrinsics.m123810e(this.subMethodUrn, paymentMethodConfigurationInput.subMethodUrn);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m152830f() {
        return this.challenge3DsResult;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m152831g() {
        return this.encodedBrowserMetadata;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m152832h() {
        return this.etzToken;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.adyenConfiguration.hashCode() * 31) + this.affirmConfiguration.hashCode()) * 31) + this.applePayConfiguration.hashCode()) * 31) + this.bin.hashCode()) * 31) + this.braintreeConfiguration.hashCode()) * 31) + this.challenge3DsResult.hashCode()) * 31) + this.encodedBrowserMetadata.hashCode()) * 31) + this.etzToken.hashCode()) * 31) + this.kcpConfiguration.hashCode()) * 31) + this.paypalConfiguration.hashCode()) * 31) + this.providerConfirmationStatus.hashCode()) * 31) + this.storedCardInstrument.hashCode()) * 31) + this.subMethodUrn.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<KCPConfigurationInput> m152833i() {
        return this.kcpConfiguration;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<PaymentPayPalConfigurationInput> m152834j() {
        return this.paypalConfiguration;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<String> m152835k() {
        return this.providerConfirmationStatus;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<StoredCardInstrumentInput> m152836l() {
        return this.storedCardInstrument;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<String> m152837m() {
        return this.subMethodUrn;
    }

    @NotNull
    public String toString() {
        return "PaymentMethodConfigurationInput(adyenConfiguration=" + this.adyenConfiguration + ", affirmConfiguration=" + this.affirmConfiguration + ", applePayConfiguration=" + this.applePayConfiguration + ", bin=" + this.bin + ", braintreeConfiguration=" + this.braintreeConfiguration + ", challenge3DsResult=" + this.challenge3DsResult + ", encodedBrowserMetadata=" + this.encodedBrowserMetadata + ", etzToken=" + this.etzToken + ", kcpConfiguration=" + this.kcpConfiguration + ", paypalConfiguration=" + this.paypalConfiguration + ", providerConfirmationStatus=" + this.providerConfirmationStatus + ", storedCardInstrument=" + this.storedCardInstrument + ", subMethodUrn=" + this.subMethodUrn + ")";
    }

    public PaymentMethodConfigurationInput(@NotNull AbstractC46506w0<PaymentAdyenConfigurationInput> adyenConfiguration, @NotNull AbstractC46506w0<PaymentAffirmConfigurationInput> affirmConfiguration, @NotNull AbstractC46506w0<PaymentApplePayConfigurationInput> applePayConfiguration, @NotNull AbstractC46506w0<String> bin, @NotNull AbstractC46506w0<PaymentBraintreeConfigurationInput> braintreeConfiguration, @NotNull AbstractC46506w0<String> challenge3DsResult, @NotNull AbstractC46506w0<String> encodedBrowserMetadata, @NotNull AbstractC46506w0<String> etzToken, @NotNull AbstractC46506w0<KCPConfigurationInput> kcpConfiguration, @NotNull AbstractC46506w0<PaymentPayPalConfigurationInput> paypalConfiguration, @NotNull AbstractC46506w0<String> providerConfirmationStatus, @NotNull AbstractC46506w0<StoredCardInstrumentInput> storedCardInstrument, @NotNull AbstractC46506w0<String> subMethodUrn) {
        Intrinsics.checkNotNullParameter(adyenConfiguration, "adyenConfiguration");
        Intrinsics.checkNotNullParameter(affirmConfiguration, "affirmConfiguration");
        Intrinsics.checkNotNullParameter(applePayConfiguration, "applePayConfiguration");
        Intrinsics.checkNotNullParameter(bin, "bin");
        Intrinsics.checkNotNullParameter(braintreeConfiguration, "braintreeConfiguration");
        Intrinsics.checkNotNullParameter(challenge3DsResult, "challenge3DsResult");
        Intrinsics.checkNotNullParameter(encodedBrowserMetadata, "encodedBrowserMetadata");
        Intrinsics.checkNotNullParameter(etzToken, "etzToken");
        Intrinsics.checkNotNullParameter(kcpConfiguration, "kcpConfiguration");
        Intrinsics.checkNotNullParameter(paypalConfiguration, "paypalConfiguration");
        Intrinsics.checkNotNullParameter(providerConfirmationStatus, "providerConfirmationStatus");
        Intrinsics.checkNotNullParameter(storedCardInstrument, "storedCardInstrument");
        Intrinsics.checkNotNullParameter(subMethodUrn, "subMethodUrn");
        this.adyenConfiguration = adyenConfiguration;
        this.affirmConfiguration = affirmConfiguration;
        this.applePayConfiguration = applePayConfiguration;
        this.bin = bin;
        this.braintreeConfiguration = braintreeConfiguration;
        this.challenge3DsResult = challenge3DsResult;
        this.encodedBrowserMetadata = encodedBrowserMetadata;
        this.etzToken = etzToken;
        this.kcpConfiguration = kcpConfiguration;
        this.paypalConfiguration = paypalConfiguration;
        this.providerConfirmationStatus = providerConfirmationStatus;
        this.storedCardInstrument = storedCardInstrument;
        this.subMethodUrn = subMethodUrn;
    }

    public /* synthetic */ PaymentMethodConfigurationInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013);
    }
}
