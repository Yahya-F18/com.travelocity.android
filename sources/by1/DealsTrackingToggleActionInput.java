package by1;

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

/* compiled from: DealsTrackingToggleActionInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\f\u0010\rJh\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b¨\u0006#"}, m122960d2 = {"Lby1/a;", "", "Lma/w0;", "", "originAirportCode", "destinationCode", "", "Lmd0/dp3;", "travelers", "Lmd0/ge3;", "secondaryCriteria", "subscriptionId", "<init>", "(Lma/w0;Lma/w0;Ljava/util/List;Lma/w0;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Ljava/util/List;Lma/w0;Lma/w0;)Lby1/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "d", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "g", "()Ljava/util/List;", "e", PhoneLaunchActivity.TAG, "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: by1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsTrackingToggleActionInput {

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

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> subscriptionId;

    public DealsTrackingToggleActionInput() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ DealsTrackingToggleActionInput m30479b(DealsTrackingToggleActionInput dealsTrackingToggleActionInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, List list, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = dealsTrackingToggleActionInput.originAirportCode;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = dealsTrackingToggleActionInput.destinationCode;
        }
        if ((i14 & 4) != 0) {
            list = dealsTrackingToggleActionInput.travelers;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w03 = dealsTrackingToggleActionInput.secondaryCriteria;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w04 = dealsTrackingToggleActionInput.subscriptionId;
        }
        AbstractC46506w0 abstractC46506w05 = abstractC46506w04;
        List list2 = list;
        return dealsTrackingToggleActionInput.m30480a(abstractC46506w0, abstractC46506w02, list2, abstractC46506w03, abstractC46506w05);
    }

    @NotNull
    /* renamed from: a */
    public final DealsTrackingToggleActionInput m30480a(@NotNull AbstractC46506w0<String> originAirportCode, @NotNull AbstractC46506w0<String> destinationCode, @NotNull List<TravelerDetailsInput> travelers, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria, @NotNull AbstractC46506w0<String> subscriptionId) {
        Intrinsics.checkNotNullParameter(originAirportCode, "originAirportCode");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(secondaryCriteria, "secondaryCriteria");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        return new DealsTrackingToggleActionInput(originAirportCode, destinationCode, travelers, secondaryCriteria, subscriptionId);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m30481c() {
        return this.destinationCode;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m30482d() {
        return this.originAirportCode;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m30483e() {
        return this.secondaryCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsTrackingToggleActionInput)) {
            return false;
        }
        DealsTrackingToggleActionInput dealsTrackingToggleActionInput = (DealsTrackingToggleActionInput) other;
        return Intrinsics.m123810e(this.originAirportCode, dealsTrackingToggleActionInput.originAirportCode) && Intrinsics.m123810e(this.destinationCode, dealsTrackingToggleActionInput.destinationCode) && Intrinsics.m123810e(this.travelers, dealsTrackingToggleActionInput.travelers) && Intrinsics.m123810e(this.secondaryCriteria, dealsTrackingToggleActionInput.secondaryCriteria) && Intrinsics.m123810e(this.subscriptionId, dealsTrackingToggleActionInput.subscriptionId);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m30484f() {
        return this.subscriptionId;
    }

    @NotNull
    /* renamed from: g */
    public final List<TravelerDetailsInput> m30485g() {
        return this.travelers;
    }

    public int hashCode() {
        return (((((((this.originAirportCode.hashCode() * 31) + this.destinationCode.hashCode()) * 31) + this.travelers.hashCode()) * 31) + this.secondaryCriteria.hashCode()) * 31) + this.subscriptionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealsTrackingToggleActionInput(originAirportCode=" + this.originAirportCode + ", destinationCode=" + this.destinationCode + ", travelers=" + this.travelers + ", secondaryCriteria=" + this.secondaryCriteria + ", subscriptionId=" + this.subscriptionId + ")";
    }

    public DealsTrackingToggleActionInput(@NotNull AbstractC46506w0<String> originAirportCode, @NotNull AbstractC46506w0<String> destinationCode, @NotNull List<TravelerDetailsInput> travelers, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria, @NotNull AbstractC46506w0<String> subscriptionId) {
        Intrinsics.checkNotNullParameter(originAirportCode, "originAirportCode");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(secondaryCriteria, "secondaryCriteria");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        this.originAirportCode = originAirportCode;
        this.destinationCode = destinationCode;
        this.travelers = travelers;
        this.secondaryCriteria = secondaryCriteria;
        this.subscriptionId = subscriptionId;
    }

    public /* synthetic */ DealsTrackingToggleActionInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, List list, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? C41062e.m123518e(new TravelerDetailsInput(AbstractC46506w0.a.f186573b, fp3.f191230g)) : list, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w04);
    }
}
