package jh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCarouselDataModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ljh1/g;", "", "Lge/g4;", "heading", "", "Ljh1/e;", "carouselData", "Lke/l;", "analytics", "<init>", "(Lge/g4;Ljava/util/List;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/g4;", "b", "Ljava/util/List;", "()Ljava/util/List;", "Lke/l;", "()Lke/l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXCarouselDataModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsHeading heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<LXCarouselCardData> carouselData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    public LXCarouselDataModel(EgdsHeading egdsHeading, List<LXCarouselCardData> list, ClientSideAnalytics clientSideAnalytics) {
        this.heading = egdsHeading;
        this.carouselData = list;
        this.analytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b */
    public final List<LXCarouselCardData> m109521b() {
        return this.carouselData;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXCarouselDataModel)) {
            return false;
        }
        LXCarouselDataModel lXCarouselDataModel = (LXCarouselDataModel) other;
        return Intrinsics.m123810e(this.heading, lXCarouselDataModel.heading) && Intrinsics.m123810e(this.carouselData, lXCarouselDataModel.carouselData) && Intrinsics.m123810e(this.analytics, lXCarouselDataModel.analytics);
    }

    public int hashCode() {
        EgdsHeading egdsHeading = this.heading;
        int iHashCode = (egdsHeading == null ? 0 : egdsHeading.hashCode()) * 31;
        List<LXCarouselCardData> list = this.carouselData;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXCarouselDataModel(heading=" + this.heading + ", carouselData=" + this.carouselData + ", analytics=" + this.analytics + ")";
    }

    public /* synthetic */ LXCarouselDataModel(EgdsHeading egdsHeading, List list, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(egdsHeading, list, (i14 & 4) != 0 ? null : clientSideAnalytics);
    }
}
