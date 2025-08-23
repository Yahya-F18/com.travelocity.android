package i12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardLink;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgMagazineData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006!"}, m122960d2 = {"Li12/c;", "", "Lke/l;", "magazineAnalytics", "", "magazineTitle", "Lge/x7;", "magazineLink", "", "Li12/b;", "magazineCards", "<init>", "(Lke/l;Ljava/lang/String;Lge/x7;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "()Lke/l;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/x7;", "()Lge/x7;", "Ljava/util/List;", "()Ljava/util/List;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i12.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class EGMagazineData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics magazineAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String magazineTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsStandardLink magazineLink;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGMagazineCards> magazineCards;

    public EGMagazineData(@NotNull ClientSideAnalytics magazineAnalytics, @NotNull String magazineTitle, EgdsStandardLink egdsStandardLink, @NotNull List<EGMagazineCards> magazineCards) {
        Intrinsics.checkNotNullParameter(magazineAnalytics, "magazineAnalytics");
        Intrinsics.checkNotNullParameter(magazineTitle, "magazineTitle");
        Intrinsics.checkNotNullParameter(magazineCards, "magazineCards");
        this.magazineAnalytics = magazineAnalytics;
        this.magazineTitle = magazineTitle;
        this.magazineLink = egdsStandardLink;
        this.magazineCards = magazineCards;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getMagazineAnalytics() {
        return this.magazineAnalytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<EGMagazineCards> m99382b() {
        return this.magazineCards;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsStandardLink getMagazineLink() {
        return this.magazineLink;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMagazineTitle() {
        return this.magazineTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMagazineData)) {
            return false;
        }
        EGMagazineData eGMagazineData = (EGMagazineData) other;
        return Intrinsics.m123810e(this.magazineAnalytics, eGMagazineData.magazineAnalytics) && Intrinsics.m123810e(this.magazineTitle, eGMagazineData.magazineTitle) && Intrinsics.m123810e(this.magazineLink, eGMagazineData.magazineLink) && Intrinsics.m123810e(this.magazineCards, eGMagazineData.magazineCards);
    }

    public int hashCode() {
        int iHashCode = ((this.magazineAnalytics.hashCode() * 31) + this.magazineTitle.hashCode()) * 31;
        EgdsStandardLink egdsStandardLink = this.magazineLink;
        return ((iHashCode + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31) + this.magazineCards.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGMagazineData(magazineAnalytics=" + this.magazineAnalytics + ", magazineTitle=" + this.magazineTitle + ", magazineLink=" + this.magazineLink + ", magazineCards=" + this.magazineCards + ")";
    }
}
