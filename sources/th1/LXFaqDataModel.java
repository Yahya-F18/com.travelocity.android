package th1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXFaqDataModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u0016\u0010\u000e¨\u0006!"}, m122960d2 = {"Lth1/a;", "", "Lge/g4;", "heading", "Lke/l;", "analytics", "", "Lth1/b;", "faqList", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Lge/g4;Lke/l;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/g4;", "d", "()Lge/g4;", "b", "Lke/l;", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Ljava/lang/String;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: th1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXFaqDataModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsHeading heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<LXFaqItem> faqList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    public LXFaqDataModel(EgdsHeading egdsHeading, ClientSideAnalytics clientSideAnalytics, List<LXFaqItem> list, String str) {
        this.heading = egdsHeading;
        this.analytics = clientSideAnalytics;
        this.faqList = list;
        this.accessibility = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c */
    public final List<LXFaqItem> m228651c() {
        return this.faqList;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXFaqDataModel)) {
            return false;
        }
        LXFaqDataModel lXFaqDataModel = (LXFaqDataModel) other;
        return Intrinsics.m123810e(this.heading, lXFaqDataModel.heading) && Intrinsics.m123810e(this.analytics, lXFaqDataModel.analytics) && Intrinsics.m123810e(this.faqList, lXFaqDataModel.faqList) && Intrinsics.m123810e(this.accessibility, lXFaqDataModel.accessibility);
    }

    public int hashCode() {
        EgdsHeading egdsHeading = this.heading;
        int iHashCode = (egdsHeading == null ? 0 : egdsHeading.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        List<LXFaqItem> list = this.faqList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.accessibility;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXFaqDataModel(heading=" + this.heading + ", analytics=" + this.analytics + ", faqList=" + this.faqList + ", accessibility=" + this.accessibility + ")";
    }
}
