package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryFlightDealsCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/gw2;", "", "Lma/w0;", "", "destinationCode", "originAirportCode", "", "Lmd0/dp3;", "travelers", "<init>", "(Lma/w0;Lma/w0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gw2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PrimaryFlightDealsCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> destinationCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> originAirportCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerDetailsInput> travelers;

    public PrimaryFlightDealsCriteriaInput(@NotNull AbstractC46506w0<String> destinationCode, @NotNull AbstractC46506w0<String> originAirportCode, @NotNull List<TravelerDetailsInput> travelers) {
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(originAirportCode, "originAirportCode");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        this.destinationCode = destinationCode;
        this.originAirportCode = originAirportCode;
        this.travelers = travelers;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m150752a() {
        return this.destinationCode;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m150753b() {
        return this.originAirportCode;
    }

    @NotNull
    /* renamed from: c */
    public final List<TravelerDetailsInput> m150754c() {
        return this.travelers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryFlightDealsCriteriaInput)) {
            return false;
        }
        PrimaryFlightDealsCriteriaInput primaryFlightDealsCriteriaInput = (PrimaryFlightDealsCriteriaInput) other;
        return Intrinsics.m123810e(this.destinationCode, primaryFlightDealsCriteriaInput.destinationCode) && Intrinsics.m123810e(this.originAirportCode, primaryFlightDealsCriteriaInput.originAirportCode) && Intrinsics.m123810e(this.travelers, primaryFlightDealsCriteriaInput.travelers);
    }

    public int hashCode() {
        return (((this.destinationCode.hashCode() * 31) + this.originAirportCode.hashCode()) * 31) + this.travelers.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryFlightDealsCriteriaInput(destinationCode=" + this.destinationCode + ", originAirportCode=" + this.originAirportCode + ", travelers=" + this.travelers + ")";
    }

    public /* synthetic */ PrimaryFlightDealsCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, list);
    }
}
