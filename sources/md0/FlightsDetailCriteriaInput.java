package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0002\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\u0014\u0010\u0015JÂ\u0001\u0010\u0016\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b&\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b'\u0010#R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010\u0019R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b+\u0010#R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028\u0006¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b,\u0010#R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b-\u0010#R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b.\u0010#¨\u0006/"}, m122960d2 = {"Lmd0/x21;", "", "Lma/w0;", "", "Lmd0/e6;", "additionalShoppedAncillaries", "", "ancillaryId", "Lmd0/iz;", "channelType", "Lmd0/mc1;", "currentStep", "Lmd0/f81;", "flightsOneClickFareUpgradeCardType", "journeyContinuationId", "lastSelectedOfferToken", "Lmd0/c81;", "lastSelectedOfferTokensInformation", UrlParamsAndKeys.obidParam, FlightsConstants.UPSELL_OFFER_TOKEN, "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lmd0/x21;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "e", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", "h", "i", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.x21, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsDetailCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<EnumC47527e6>> additionalShoppedAncillaries;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> ancillaryId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC48519iz> channelType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<mc1> currentStep;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<f81> flightsOneClickFareUpgradeCardType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String journeyContinuationId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> lastSelectedOfferToken;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsOneClickFareLastSelectedTokensInput> lastSelectedOfferTokensInformation;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> originalBookingId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> upsellOfferToken;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsDetailCriteriaInput(@NotNull AbstractC46506w0<? extends List<? extends EnumC47527e6>> additionalShoppedAncillaries, @NotNull AbstractC46506w0<String> ancillaryId, @NotNull AbstractC46506w0<? extends EnumC48519iz> channelType, @NotNull AbstractC46506w0<? extends mc1> currentStep, @NotNull AbstractC46506w0<? extends f81> flightsOneClickFareUpgradeCardType, @NotNull String journeyContinuationId, @NotNull AbstractC46506w0<String> lastSelectedOfferToken, @NotNull AbstractC46506w0<FlightsOneClickFareLastSelectedTokensInput> lastSelectedOfferTokensInformation, @NotNull AbstractC46506w0<String> originalBookingId, @NotNull AbstractC46506w0<String> upsellOfferToken) {
        Intrinsics.checkNotNullParameter(additionalShoppedAncillaries, "additionalShoppedAncillaries");
        Intrinsics.checkNotNullParameter(ancillaryId, "ancillaryId");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeCardType, "flightsOneClickFareUpgradeCardType");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(lastSelectedOfferToken, "lastSelectedOfferToken");
        Intrinsics.checkNotNullParameter(lastSelectedOfferTokensInformation, "lastSelectedOfferTokensInformation");
        Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
        Intrinsics.checkNotNullParameter(upsellOfferToken, "upsellOfferToken");
        this.additionalShoppedAncillaries = additionalShoppedAncillaries;
        this.ancillaryId = ancillaryId;
        this.channelType = channelType;
        this.currentStep = currentStep;
        this.flightsOneClickFareUpgradeCardType = flightsOneClickFareUpgradeCardType;
        this.journeyContinuationId = journeyContinuationId;
        this.lastSelectedOfferToken = lastSelectedOfferToken;
        this.lastSelectedOfferTokensInformation = lastSelectedOfferTokensInformation;
        this.originalBookingId = originalBookingId;
        this.upsellOfferToken = upsellOfferToken;
    }

    /* renamed from: b */
    public static /* synthetic */ FlightsDetailCriteriaInput m162037b(FlightsDetailCriteriaInput flightsDetailCriteriaInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, String str, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = flightsDetailCriteriaInput.additionalShoppedAncillaries;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = flightsDetailCriteriaInput.ancillaryId;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = flightsDetailCriteriaInput.channelType;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = flightsDetailCriteriaInput.currentStep;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = flightsDetailCriteriaInput.flightsOneClickFareUpgradeCardType;
        }
        if ((i14 & 32) != 0) {
            str = flightsDetailCriteriaInput.journeyContinuationId;
        }
        if ((i14 & 64) != 0) {
            abstractC46506w06 = flightsDetailCriteriaInput.lastSelectedOfferToken;
        }
        if ((i14 & 128) != 0) {
            abstractC46506w07 = flightsDetailCriteriaInput.lastSelectedOfferTokensInformation;
        }
        if ((i14 & 256) != 0) {
            abstractC46506w08 = flightsDetailCriteriaInput.originalBookingId;
        }
        if ((i14 & 512) != 0) {
            abstractC46506w09 = flightsDetailCriteriaInput.upsellOfferToken;
        }
        AbstractC46506w0 abstractC46506w010 = abstractC46506w08;
        AbstractC46506w0 abstractC46506w011 = abstractC46506w09;
        AbstractC46506w0 abstractC46506w012 = abstractC46506w06;
        AbstractC46506w0 abstractC46506w013 = abstractC46506w07;
        AbstractC46506w0 abstractC46506w014 = abstractC46506w05;
        String str2 = str;
        return flightsDetailCriteriaInput.m162038a(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w014, str2, abstractC46506w012, abstractC46506w013, abstractC46506w010, abstractC46506w011);
    }

    @NotNull
    /* renamed from: a */
    public final FlightsDetailCriteriaInput m162038a(@NotNull AbstractC46506w0<? extends List<? extends EnumC47527e6>> additionalShoppedAncillaries, @NotNull AbstractC46506w0<String> ancillaryId, @NotNull AbstractC46506w0<? extends EnumC48519iz> channelType, @NotNull AbstractC46506w0<? extends mc1> currentStep, @NotNull AbstractC46506w0<? extends f81> flightsOneClickFareUpgradeCardType, @NotNull String journeyContinuationId, @NotNull AbstractC46506w0<String> lastSelectedOfferToken, @NotNull AbstractC46506w0<FlightsOneClickFareLastSelectedTokensInput> lastSelectedOfferTokensInformation, @NotNull AbstractC46506w0<String> originalBookingId, @NotNull AbstractC46506w0<String> upsellOfferToken) {
        Intrinsics.checkNotNullParameter(additionalShoppedAncillaries, "additionalShoppedAncillaries");
        Intrinsics.checkNotNullParameter(ancillaryId, "ancillaryId");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeCardType, "flightsOneClickFareUpgradeCardType");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(lastSelectedOfferToken, "lastSelectedOfferToken");
        Intrinsics.checkNotNullParameter(lastSelectedOfferTokensInformation, "lastSelectedOfferTokensInformation");
        Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
        Intrinsics.checkNotNullParameter(upsellOfferToken, "upsellOfferToken");
        return new FlightsDetailCriteriaInput(additionalShoppedAncillaries, ancillaryId, channelType, currentStep, flightsOneClickFareUpgradeCardType, journeyContinuationId, lastSelectedOfferToken, lastSelectedOfferTokensInformation, originalBookingId, upsellOfferToken);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<EnumC47527e6>> m162039c() {
        return this.additionalShoppedAncillaries;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m162040d() {
        return this.ancillaryId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<EnumC48519iz> m162041e() {
        return this.channelType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailCriteriaInput)) {
            return false;
        }
        FlightsDetailCriteriaInput flightsDetailCriteriaInput = (FlightsDetailCriteriaInput) other;
        return Intrinsics.m123810e(this.additionalShoppedAncillaries, flightsDetailCriteriaInput.additionalShoppedAncillaries) && Intrinsics.m123810e(this.ancillaryId, flightsDetailCriteriaInput.ancillaryId) && Intrinsics.m123810e(this.channelType, flightsDetailCriteriaInput.channelType) && Intrinsics.m123810e(this.currentStep, flightsDetailCriteriaInput.currentStep) && Intrinsics.m123810e(this.flightsOneClickFareUpgradeCardType, flightsDetailCriteriaInput.flightsOneClickFareUpgradeCardType) && Intrinsics.m123810e(this.journeyContinuationId, flightsDetailCriteriaInput.journeyContinuationId) && Intrinsics.m123810e(this.lastSelectedOfferToken, flightsDetailCriteriaInput.lastSelectedOfferToken) && Intrinsics.m123810e(this.lastSelectedOfferTokensInformation, flightsDetailCriteriaInput.lastSelectedOfferTokensInformation) && Intrinsics.m123810e(this.originalBookingId, flightsDetailCriteriaInput.originalBookingId) && Intrinsics.m123810e(this.upsellOfferToken, flightsDetailCriteriaInput.upsellOfferToken);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<mc1> m162042f() {
        return this.currentStep;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<f81> m162043g() {
        return this.flightsOneClickFareUpgradeCardType;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public int hashCode() {
        return (((((((((((((((((this.additionalShoppedAncillaries.hashCode() * 31) + this.ancillaryId.hashCode()) * 31) + this.channelType.hashCode()) * 31) + this.currentStep.hashCode()) * 31) + this.flightsOneClickFareUpgradeCardType.hashCode()) * 31) + this.journeyContinuationId.hashCode()) * 31) + this.lastSelectedOfferToken.hashCode()) * 31) + this.lastSelectedOfferTokensInformation.hashCode()) * 31) + this.originalBookingId.hashCode()) * 31) + this.upsellOfferToken.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m162045i() {
        return this.lastSelectedOfferToken;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<FlightsOneClickFareLastSelectedTokensInput> m162046j() {
        return this.lastSelectedOfferTokensInformation;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<String> m162047k() {
        return this.originalBookingId;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<String> m162048l() {
        return this.upsellOfferToken;
    }

    @NotNull
    public String toString() {
        return "FlightsDetailCriteriaInput(additionalShoppedAncillaries=" + this.additionalShoppedAncillaries + ", ancillaryId=" + this.ancillaryId + ", channelType=" + this.channelType + ", currentStep=" + this.currentStep + ", flightsOneClickFareUpgradeCardType=" + this.flightsOneClickFareUpgradeCardType + ", journeyContinuationId=" + this.journeyContinuationId + ", lastSelectedOfferToken=" + this.lastSelectedOfferToken + ", lastSelectedOfferTokensInformation=" + this.lastSelectedOfferTokensInformation + ", originalBookingId=" + this.originalBookingId + ", upsellOfferToken=" + this.upsellOfferToken + ")";
    }

    public /* synthetic */ FlightsDetailCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, String str, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, str, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09);
    }
}
