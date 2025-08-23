package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.AbstractC24458p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.TripItemInput;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideImpressionAnalytics;

/* compiled from: TripsImageSlimCardVM.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0081\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b,\u0010+R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b!\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b$\u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b(\u0010;¨\u0006<"}, m122960d2 = {"Lkb2/a1;", "Lkb2/s0;", "", "primary", "", "secondaries", "Leb2/p;", "primaryAction", "secondaryAction", "Lkb2/j0;", "badges", "Lkb2/c1;", "thumbnail", "Lkb2/p0;", "state", "Lkb2/w0;", "cardIcon", "Lmd0/ir3;", "priceQueryParam", "Lza2/c;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Leb2/p;Leb2/p;Ljava/util/List;Lkb2/c1;Lkb2/p0;Lkb2/w0;Lmd0/ir3;Lza2/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leb2/p;", "e", "()Leb2/p;", "getSecondaryAction", "Lkb2/c1;", "h", "()Lkb2/c1;", "g", "Lkb2/p0;", "()Lkb2/p0;", "Lkb2/w0;", "()Lkb2/w0;", "i", "Lmd0/ir3;", "getPriceQueryParam", "()Lmd0/ir3;", "j", "Lza2/c;", "()Lza2/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.a1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsImageSlimCardVM implements InterfaceC39110s0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AbstractC24458p primaryAction;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AbstractC24458p secondaryAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<TripsBadgeVM> badges;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsImageVM thumbnail;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EnumC39101p0 state;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsIconVM cardIcon;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TripItemInput priceQueryParam;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionAnalytics impressionAnalytics;

    public TripsImageSlimCardVM(@NotNull String primary, @NotNull List<String> secondaries, AbstractC24458p abstractC24458p, AbstractC24458p abstractC24458p2, List<TripsBadgeVM> list, TripsImageVM tripsImageVM, EnumC39101p0 enumC39101p0, TripsIconVM tripsIconVM, TripItemInput tripItemInput, ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.primary = primary;
        this.secondaries = secondaries;
        this.primaryAction = abstractC24458p;
        this.secondaryAction = abstractC24458p2;
        this.badges = list;
        this.thumbnail = tripsImageVM;
        this.state = enumC39101p0;
        this.cardIcon = tripsIconVM;
        this.priceQueryParam = tripItemInput;
        this.impressionAnalytics = clientSideImpressionAnalytics;
    }

    /* renamed from: a */
    public final List<TripsBadgeVM> m116586a() {
        return this.badges;
    }

    /* renamed from: b, reason: from getter */
    public final TripsIconVM getCardIcon() {
        return this.cardIcon;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: e, reason: from getter */
    public final AbstractC24458p getPrimaryAction() {
        return this.primaryAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsImageSlimCardVM)) {
            return false;
        }
        TripsImageSlimCardVM tripsImageSlimCardVM = (TripsImageSlimCardVM) other;
        return Intrinsics.m123810e(this.primary, tripsImageSlimCardVM.primary) && Intrinsics.m123810e(this.secondaries, tripsImageSlimCardVM.secondaries) && Intrinsics.m123810e(this.primaryAction, tripsImageSlimCardVM.primaryAction) && Intrinsics.m123810e(this.secondaryAction, tripsImageSlimCardVM.secondaryAction) && Intrinsics.m123810e(this.badges, tripsImageSlimCardVM.badges) && Intrinsics.m123810e(this.thumbnail, tripsImageSlimCardVM.thumbnail) && this.state == tripsImageSlimCardVM.state && Intrinsics.m123810e(this.cardIcon, tripsImageSlimCardVM.cardIcon) && Intrinsics.m123810e(this.priceQueryParam, tripsImageSlimCardVM.priceQueryParam) && Intrinsics.m123810e(this.impressionAnalytics, tripsImageSlimCardVM.impressionAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m116591f() {
        return this.secondaries;
    }

    /* renamed from: g, reason: from getter */
    public final EnumC39101p0 getState() {
        return this.state;
    }

    /* renamed from: h, reason: from getter */
    public final TripsImageVM getThumbnail() {
        return this.thumbnail;
    }

    public int hashCode() {
        int iHashCode = ((this.primary.hashCode() * 31) + this.secondaries.hashCode()) * 31;
        AbstractC24458p abstractC24458p = this.primaryAction;
        int iHashCode2 = (iHashCode + (abstractC24458p == null ? 0 : abstractC24458p.hashCode())) * 31;
        AbstractC24458p abstractC24458p2 = this.secondaryAction;
        int iHashCode3 = (iHashCode2 + (abstractC24458p2 == null ? 0 : abstractC24458p2.hashCode())) * 31;
        List<TripsBadgeVM> list = this.badges;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        TripsImageVM tripsImageVM = this.thumbnail;
        int iHashCode5 = (iHashCode4 + (tripsImageVM == null ? 0 : tripsImageVM.hashCode())) * 31;
        EnumC39101p0 enumC39101p0 = this.state;
        int iHashCode6 = (iHashCode5 + (enumC39101p0 == null ? 0 : enumC39101p0.hashCode())) * 31;
        TripsIconVM tripsIconVM = this.cardIcon;
        int iHashCode7 = (iHashCode6 + (tripsIconVM == null ? 0 : tripsIconVM.hashCode())) * 31;
        TripItemInput tripItemInput = this.priceQueryParam;
        int iHashCode8 = (iHashCode7 + (tripItemInput == null ? 0 : tripItemInput.hashCode())) * 31;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = this.impressionAnalytics;
        return iHashCode8 + (clientSideImpressionAnalytics != null ? clientSideImpressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsImageSlimCardVM(primary=" + this.primary + ", secondaries=" + this.secondaries + ", primaryAction=" + this.primaryAction + ", secondaryAction=" + this.secondaryAction + ", badges=" + this.badges + ", thumbnail=" + this.thumbnail + ", state=" + this.state + ", cardIcon=" + this.cardIcon + ", priceQueryParam=" + this.priceQueryParam + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }

    public /* synthetic */ TripsImageSlimCardVM(String str, List list, AbstractC24458p abstractC24458p, AbstractC24458p abstractC24458p2, List list2, TripsImageVM tripsImageVM, EnumC39101p0 enumC39101p0, TripsIconVM tripsIconVM, TripItemInput tripItemInput, ClientSideImpressionAnalytics clientSideImpressionAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, abstractC24458p, abstractC24458p2, list2, tripsImageVM, enumC39101p0, tripsIconVM, (i14 & 256) != 0 ? null : tripItemInput, clientSideImpressionAnalytics);
    }
}
