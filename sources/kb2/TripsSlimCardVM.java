package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import eb2.AbstractC24458p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import s30.TripsSlimCard;
import za2.ClientSideImpressionAnalytics;

/* compiled from: TripsSlimCardVM.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001b\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b\"\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b$\u0010*¨\u0006+"}, m122960d2 = {"Lkb2/a2;", "Lkb2/s0;", "", "primary", "", "secondaries", "Ls30/qm$i;", "slimCardSubTexts", "Leb2/p;", "action", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "contentDescription", "Lza2/c;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Leb2/p;Lqr1/d;Ljava/lang/String;Lza2/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "Leb2/p;", "()Leb2/p;", "Lqr1/d;", "()Lqr1/d;", "Lza2/c;", "()Lza2/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.a2, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsSlimCardVM implements InterfaceC39110s0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<TripsSlimCard.SlimCardSubText> slimCardSubTexts;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AbstractC24458p action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionAnalytics impressionAnalytics;

    public TripsSlimCardVM() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC24458p getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: c, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSlimCardVM)) {
            return false;
        }
        TripsSlimCardVM tripsSlimCardVM = (TripsSlimCardVM) other;
        return Intrinsics.m123810e(this.primary, tripsSlimCardVM.primary) && Intrinsics.m123810e(this.secondaries, tripsSlimCardVM.secondaries) && Intrinsics.m123810e(this.slimCardSubTexts, tripsSlimCardVM.slimCardSubTexts) && Intrinsics.m123810e(this.action, tripsSlimCardVM.action) && Intrinsics.m123810e(this.icon, tripsSlimCardVM.icon) && Intrinsics.m123810e(this.contentDescription, tripsSlimCardVM.contentDescription) && Intrinsics.m123810e(this.impressionAnalytics, tripsSlimCardVM.impressionAnalytics);
    }

    /* renamed from: f */
    public final List<String> m116599f() {
        return this.secondaries;
    }

    /* renamed from: g */
    public final List<TripsSlimCard.SlimCardSubText> m116600g() {
        return this.slimCardSubTexts;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<TripsSlimCard.SlimCardSubText> list2 = this.slimCardSubTexts;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        AbstractC24458p abstractC24458p = this.action;
        int iHashCode4 = (iHashCode3 + (abstractC24458p == null ? 0 : abstractC24458p.hashCode())) * 31;
        C62959d c62959d = this.icon;
        int iHashCode5 = (iHashCode4 + (c62959d == null ? 0 : c62959d.hashCode())) * 31;
        String str2 = this.contentDescription;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = this.impressionAnalytics;
        return iHashCode6 + (clientSideImpressionAnalytics != null ? clientSideImpressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsSlimCardVM(primary=" + this.primary + ", secondaries=" + this.secondaries + ", slimCardSubTexts=" + this.slimCardSubTexts + ", action=" + this.action + ", icon=" + this.icon + ", contentDescription=" + this.contentDescription + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }

    public TripsSlimCardVM(String str, List<String> list, List<TripsSlimCard.SlimCardSubText> list2, AbstractC24458p abstractC24458p, C62959d c62959d, String str2, ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
        this.primary = str;
        this.secondaries = list;
        this.slimCardSubTexts = list2;
        this.action = abstractC24458p;
        this.icon = c62959d;
        this.contentDescription = str2;
        this.impressionAnalytics = clientSideImpressionAnalytics;
    }

    public /* synthetic */ TripsSlimCardVM(String str, List list, List list2, AbstractC24458p abstractC24458p, C62959d c62959d, String str2, ClientSideImpressionAnalytics clientSideImpressionAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : list2, (i14 & 8) != 0 ? null : abstractC24458p, (i14 & 16) != 0 ? null : c62959d, (i14 & 32) != 0 ? null : str2, (i14 & 64) != 0 ? null : clientSideImpressionAnalytics);
    }
}
