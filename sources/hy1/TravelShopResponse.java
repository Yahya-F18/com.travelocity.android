package hy1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardLink;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelShopResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u0017\u0010\"¨\u0006#"}, m122960d2 = {"Lhy1/c;", "", "", "travelShopHeader", "travelShopDescription", "", "Lhy1/a;", "travelShopCards", "Lke/l;", "travelShopImpression", "Lge/x7;", "travelShopBottomLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lke/l;Lge/x7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Lke/l;", "e", "()Lke/l;", "Lge/x7;", "()Lge/x7;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hy1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TravelShopResponse {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelShopHeader;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelShopDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelShopCollectionCard> travelShopCards;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics travelShopImpression;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsStandardLink travelShopBottomLink;

    public TravelShopResponse(@NotNull String travelShopHeader, @NotNull String travelShopDescription, @NotNull List<TravelShopCollectionCard> travelShopCards, ClientSideAnalytics clientSideAnalytics, EgdsStandardLink egdsStandardLink) {
        Intrinsics.checkNotNullParameter(travelShopHeader, "travelShopHeader");
        Intrinsics.checkNotNullParameter(travelShopDescription, "travelShopDescription");
        Intrinsics.checkNotNullParameter(travelShopCards, "travelShopCards");
        this.travelShopHeader = travelShopHeader;
        this.travelShopDescription = travelShopDescription;
        this.travelShopCards = travelShopCards;
        this.travelShopImpression = clientSideAnalytics;
        this.travelShopBottomLink = egdsStandardLink;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsStandardLink getTravelShopBottomLink() {
        return this.travelShopBottomLink;
    }

    @NotNull
    /* renamed from: b */
    public final List<TravelShopCollectionCard> m98620b() {
        return this.travelShopCards;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTravelShopDescription() {
        return this.travelShopDescription;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTravelShopHeader() {
        return this.travelShopHeader;
    }

    /* renamed from: e, reason: from getter */
    public final ClientSideAnalytics getTravelShopImpression() {
        return this.travelShopImpression;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelShopResponse)) {
            return false;
        }
        TravelShopResponse travelShopResponse = (TravelShopResponse) other;
        return Intrinsics.m123810e(this.travelShopHeader, travelShopResponse.travelShopHeader) && Intrinsics.m123810e(this.travelShopDescription, travelShopResponse.travelShopDescription) && Intrinsics.m123810e(this.travelShopCards, travelShopResponse.travelShopCards) && Intrinsics.m123810e(this.travelShopImpression, travelShopResponse.travelShopImpression) && Intrinsics.m123810e(this.travelShopBottomLink, travelShopResponse.travelShopBottomLink);
    }

    public int hashCode() {
        int iHashCode = ((((this.travelShopHeader.hashCode() * 31) + this.travelShopDescription.hashCode()) * 31) + this.travelShopCards.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.travelShopImpression;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        EgdsStandardLink egdsStandardLink = this.travelShopBottomLink;
        return iHashCode2 + (egdsStandardLink != null ? egdsStandardLink.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelShopResponse(travelShopHeader=" + this.travelShopHeader + ", travelShopDescription=" + this.travelShopDescription + ", travelShopCards=" + this.travelShopCards + ", travelShopImpression=" + this.travelShopImpression + ", travelShopBottomLink=" + this.travelShopBottomLink + ")";
    }
}
