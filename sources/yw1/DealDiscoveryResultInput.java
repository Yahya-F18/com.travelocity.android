package yw1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelerDetailsInput;
import md0.fp3;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealDiscoveryResultInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJV\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b \u0010\u001a¨\u0006!"}, m122960d2 = {"Lyw1/d;", "", "Lma/w0;", "", "originAirportCode", "destinationCode", "", "Lmd0/dp3;", "travelers", "Lmd0/ge3;", "secondaryCriteria", "<init>", "(Lma/w0;Lma/w0;Ljava/util/List;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Ljava/util/List;Lma/w0;)Lyw1/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "d", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "e", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yw1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealDiscoveryResultInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> originAirportCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> destinationCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerDetailsInput> travelers;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria;

    public DealDiscoveryResultInput() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ DealDiscoveryResultInput m270723b(DealDiscoveryResultInput dealDiscoveryResultInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, List list, AbstractC46506w0 abstractC46506w03, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = dealDiscoveryResultInput.originAirportCode;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = dealDiscoveryResultInput.destinationCode;
        }
        if ((i14 & 4) != 0) {
            list = dealDiscoveryResultInput.travelers;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w03 = dealDiscoveryResultInput.secondaryCriteria;
        }
        return dealDiscoveryResultInput.m270724a(abstractC46506w0, abstractC46506w02, list, abstractC46506w03);
    }

    @NotNull
    /* renamed from: a */
    public final DealDiscoveryResultInput m270724a(@NotNull AbstractC46506w0<String> originAirportCode, @NotNull AbstractC46506w0<String> destinationCode, @NotNull List<TravelerDetailsInput> travelers, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria) {
        Intrinsics.checkNotNullParameter(originAirportCode, "originAirportCode");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(secondaryCriteria, "secondaryCriteria");
        return new DealDiscoveryResultInput(originAirportCode, destinationCode, travelers, secondaryCriteria);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m270725c() {
        return this.destinationCode;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m270726d() {
        return this.originAirportCode;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m270727e() {
        return this.secondaryCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealDiscoveryResultInput)) {
            return false;
        }
        DealDiscoveryResultInput dealDiscoveryResultInput = (DealDiscoveryResultInput) other;
        return Intrinsics.m123810e(this.originAirportCode, dealDiscoveryResultInput.originAirportCode) && Intrinsics.m123810e(this.destinationCode, dealDiscoveryResultInput.destinationCode) && Intrinsics.m123810e(this.travelers, dealDiscoveryResultInput.travelers) && Intrinsics.m123810e(this.secondaryCriteria, dealDiscoveryResultInput.secondaryCriteria);
    }

    @NotNull
    /* renamed from: f */
    public final List<TravelerDetailsInput> m270728f() {
        return this.travelers;
    }

    public int hashCode() {
        return (((((this.originAirportCode.hashCode() * 31) + this.destinationCode.hashCode()) * 31) + this.travelers.hashCode()) * 31) + this.secondaryCriteria.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealDiscoveryResultInput(originAirportCode=" + this.originAirportCode + ", destinationCode=" + this.destinationCode + ", travelers=" + this.travelers + ", secondaryCriteria=" + this.secondaryCriteria + ")";
    }

    public DealDiscoveryResultInput(@NotNull AbstractC46506w0<String> originAirportCode, @NotNull AbstractC46506w0<String> destinationCode, @NotNull List<TravelerDetailsInput> travelers, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria) {
        Intrinsics.checkNotNullParameter(originAirportCode, "originAirportCode");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(secondaryCriteria, "secondaryCriteria");
        this.originAirportCode = originAirportCode;
        this.destinationCode = destinationCode;
        this.travelers = travelers;
        this.secondaryCriteria = secondaryCriteria;
    }

    public /* synthetic */ DealDiscoveryResultInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, List list, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? C41062e.m123518e(new TravelerDetailsInput(AbstractC46506w0.a.f186573b, fp3.f191230g)) : list, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
