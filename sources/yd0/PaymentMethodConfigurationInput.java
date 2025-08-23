package yd0;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentMethodConfigurationInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u001cR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001cR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b!\u0010\u001cR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u001cR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b#\u0010\u001c¨\u0006$"}, m122960d2 = {"Lyd0/o0;", "", "Lma/w0;", "Lyd0/d0;", "applePayConfiguration", "", "bin", "challenge3DsResult", "encodedBrowserMetadata", "etzToken", "Lyd0/x;", "kcpConfiguration", "providerConfirmationStatus", "Lyd0/u0;", "storedCardInstrument", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.o0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentMethodConfigurationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaymentApplePayConfigurationInput> applePayConfiguration;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> bin;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> challenge3DsResult;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> encodedBrowserMetadata;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> etzToken;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<KCPConfigurationInput> kcpConfiguration;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> providerConfirmationStatus;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<StoredCardInstrumentInput> storedCardInstrument;

    public PaymentMethodConfigurationInput() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<PaymentApplePayConfigurationInput> m268009a() {
        return this.applePayConfiguration;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m268010b() {
        return this.bin;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m268011c() {
        return this.challenge3DsResult;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m268012d() {
        return this.encodedBrowserMetadata;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m268013e() {
        return this.etzToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodConfigurationInput)) {
            return false;
        }
        PaymentMethodConfigurationInput paymentMethodConfigurationInput = (PaymentMethodConfigurationInput) other;
        return Intrinsics.m123810e(this.applePayConfiguration, paymentMethodConfigurationInput.applePayConfiguration) && Intrinsics.m123810e(this.bin, paymentMethodConfigurationInput.bin) && Intrinsics.m123810e(this.challenge3DsResult, paymentMethodConfigurationInput.challenge3DsResult) && Intrinsics.m123810e(this.encodedBrowserMetadata, paymentMethodConfigurationInput.encodedBrowserMetadata) && Intrinsics.m123810e(this.etzToken, paymentMethodConfigurationInput.etzToken) && Intrinsics.m123810e(this.kcpConfiguration, paymentMethodConfigurationInput.kcpConfiguration) && Intrinsics.m123810e(this.providerConfirmationStatus, paymentMethodConfigurationInput.providerConfirmationStatus) && Intrinsics.m123810e(this.storedCardInstrument, paymentMethodConfigurationInput.storedCardInstrument);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<KCPConfigurationInput> m268014f() {
        return this.kcpConfiguration;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m268015g() {
        return this.providerConfirmationStatus;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<StoredCardInstrumentInput> m268016h() {
        return this.storedCardInstrument;
    }

    public int hashCode() {
        return (((((((((((((this.applePayConfiguration.hashCode() * 31) + this.bin.hashCode()) * 31) + this.challenge3DsResult.hashCode()) * 31) + this.encodedBrowserMetadata.hashCode()) * 31) + this.etzToken.hashCode()) * 31) + this.kcpConfiguration.hashCode()) * 31) + this.providerConfirmationStatus.hashCode()) * 31) + this.storedCardInstrument.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentMethodConfigurationInput(applePayConfiguration=" + this.applePayConfiguration + ", bin=" + this.bin + ", challenge3DsResult=" + this.challenge3DsResult + ", encodedBrowserMetadata=" + this.encodedBrowserMetadata + ", etzToken=" + this.etzToken + ", kcpConfiguration=" + this.kcpConfiguration + ", providerConfirmationStatus=" + this.providerConfirmationStatus + ", storedCardInstrument=" + this.storedCardInstrument + ")";
    }

    public PaymentMethodConfigurationInput(@NotNull AbstractC46506w0<PaymentApplePayConfigurationInput> applePayConfiguration, @NotNull AbstractC46506w0<String> bin, @NotNull AbstractC46506w0<String> challenge3DsResult, @NotNull AbstractC46506w0<String> encodedBrowserMetadata, @NotNull AbstractC46506w0<String> etzToken, @NotNull AbstractC46506w0<KCPConfigurationInput> kcpConfiguration, @NotNull AbstractC46506w0<String> providerConfirmationStatus, @NotNull AbstractC46506w0<StoredCardInstrumentInput> storedCardInstrument) {
        Intrinsics.checkNotNullParameter(applePayConfiguration, "applePayConfiguration");
        Intrinsics.checkNotNullParameter(bin, "bin");
        Intrinsics.checkNotNullParameter(challenge3DsResult, "challenge3DsResult");
        Intrinsics.checkNotNullParameter(encodedBrowserMetadata, "encodedBrowserMetadata");
        Intrinsics.checkNotNullParameter(etzToken, "etzToken");
        Intrinsics.checkNotNullParameter(kcpConfiguration, "kcpConfiguration");
        Intrinsics.checkNotNullParameter(providerConfirmationStatus, "providerConfirmationStatus");
        Intrinsics.checkNotNullParameter(storedCardInstrument, "storedCardInstrument");
        this.applePayConfiguration = applePayConfiguration;
        this.bin = bin;
        this.challenge3DsResult = challenge3DsResult;
        this.encodedBrowserMetadata = encodedBrowserMetadata;
        this.etzToken = etzToken;
        this.kcpConfiguration = kcpConfiguration;
        this.providerConfirmationStatus = providerConfirmationStatus;
        this.storedCardInstrument = storedCardInstrument;
    }

    public /* synthetic */ PaymentMethodConfigurationInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08);
    }
}
