package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import ge.EgdsTextList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardTextListContentFragment;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Lyi1/g;", "", "Lge/ha;", "listContent", "Luk/c0$c;", "listIcon", "Lge/g4;", "heading", "Luk/c0$a;", "expando", "<init>", "(Lge/ha;Luk/c0$c;Lge/g4;Luk/c0$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/ha;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/ha;", "b", "Luk/c0$c;", "d", "()Luk/c0$c;", "Lge/g4;", "()Lge/g4;", "Luk/c0$a;", "()Luk/c0$a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CardTextListContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsTextList listContent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityCardTextListContentFragment.Icon listIcon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsHeading heading;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivityCardTextListContentFragment.Expando expando;

    public CardTextListContent(EgdsTextList egdsTextList, ActivityCardTextListContentFragment.Icon icon, EgdsHeading egdsHeading, ActivityCardTextListContentFragment.Expando expando) {
        this.listContent = egdsTextList;
        this.listIcon = icon;
        this.heading = egdsHeading;
        this.expando = expando;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityCardTextListContentFragment.Expando getExpando() {
        return this.expando;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsTextList getListContent() {
        return this.listContent;
    }

    /* renamed from: d, reason: from getter */
    public final ActivityCardTextListContentFragment.Icon getListIcon() {
        return this.listIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardTextListContent)) {
            return false;
        }
        CardTextListContent cardTextListContent = (CardTextListContent) other;
        return Intrinsics.m123810e(this.listContent, cardTextListContent.listContent) && Intrinsics.m123810e(this.listIcon, cardTextListContent.listIcon) && Intrinsics.m123810e(this.heading, cardTextListContent.heading) && Intrinsics.m123810e(this.expando, cardTextListContent.expando);
    }

    public int hashCode() {
        EgdsTextList egdsTextList = this.listContent;
        int iHashCode = (egdsTextList == null ? 0 : egdsTextList.hashCode()) * 31;
        ActivityCardTextListContentFragment.Icon icon = this.listIcon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        EgdsHeading egdsHeading = this.heading;
        int iHashCode3 = (iHashCode2 + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
        ActivityCardTextListContentFragment.Expando expando = this.expando;
        return iHashCode3 + (expando != null ? expando.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardTextListContent(listContent=" + this.listContent + ", listIcon=" + this.listIcon + ", heading=" + this.heading + ", expando=" + this.expando + ")";
    }
}
