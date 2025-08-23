package af2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardGuestRating;
import qr1.C62959d;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010\u001f¨\u0006%"}, m122960d2 = {"Laf2/g;", "", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "", "Laf2/l;", "phraseParts", "Loy/g2$h;", "topRatedSentiment", "Loy/g2$a;", "actionIds", "<init>", "(Lqr1/d;Ljava/util/List;Loy/g2$h;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqr1/d;", "getIcon", "()Lqr1/d;", "setIcon", "(Lqr1/d;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loy/g2$h;", "()Loy/g2$h;", "d", "getActionIds", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GuestRating {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public C62959d icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<LodgingCardPhraseParts> phraseParts;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final LodgingCardGuestRating.TopRatedSentiment topRatedSentiment;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<LodgingCardGuestRating.ActionId> actionIds;

    public GuestRating(C62959d c62959d, @NotNull List<LodgingCardPhraseParts> phraseParts, LodgingCardGuestRating.TopRatedSentiment topRatedSentiment, List<LodgingCardGuestRating.ActionId> list) {
        Intrinsics.checkNotNullParameter(phraseParts, "phraseParts");
        this.icon = c62959d;
        this.phraseParts = phraseParts;
        this.topRatedSentiment = topRatedSentiment;
        this.actionIds = list;
    }

    @NotNull
    /* renamed from: a */
    public final List<LodgingCardPhraseParts> m2524a() {
        return this.phraseParts;
    }

    /* renamed from: b, reason: from getter */
    public final LodgingCardGuestRating.TopRatedSentiment getTopRatedSentiment() {
        return this.topRatedSentiment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestRating)) {
            return false;
        }
        GuestRating guestRating = (GuestRating) other;
        return Intrinsics.m123810e(this.icon, guestRating.icon) && Intrinsics.m123810e(this.phraseParts, guestRating.phraseParts) && Intrinsics.m123810e(this.topRatedSentiment, guestRating.topRatedSentiment) && Intrinsics.m123810e(this.actionIds, guestRating.actionIds);
    }

    public int hashCode() {
        C62959d c62959d = this.icon;
        int iHashCode = (((c62959d == null ? 0 : c62959d.hashCode()) * 31) + this.phraseParts.hashCode()) * 31;
        LodgingCardGuestRating.TopRatedSentiment topRatedSentiment = this.topRatedSentiment;
        int iHashCode2 = (iHashCode + (topRatedSentiment == null ? 0 : topRatedSentiment.hashCode())) * 31;
        List<LodgingCardGuestRating.ActionId> list = this.actionIds;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestRating(icon=" + this.icon + ", phraseParts=" + this.phraseParts + ", topRatedSentiment=" + this.topRatedSentiment + ", actionIds=" + this.actionIds + ")";
    }

    public /* synthetic */ GuestRating(C62959d c62959d, List list, LodgingCardGuestRating.TopRatedSentiment topRatedSentiment, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c62959d, list, (i14 & 4) != 0 ? null : topRatedSentiment, (i14 & 8) != 0 ? null : list2);
    }
}
