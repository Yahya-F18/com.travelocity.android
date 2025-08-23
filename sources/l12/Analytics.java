package l12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesBannerData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll12/a;", "", "Lke/l;", "impression", "click", "load", "<init>", "(Lke/l;Lke/l;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "b", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Analytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics impression;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics click;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics load;

    public Analytics(ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, ClientSideAnalytics clientSideAnalytics3) {
        this.impression = clientSideAnalytics;
        this.click = clientSideAnalytics2;
        this.load = clientSideAnalytics3;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClick() {
        return this.click;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getImpression() {
        return this.impression;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getLoad() {
        return this.load;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Analytics)) {
            return false;
        }
        Analytics analytics = (Analytics) other;
        return Intrinsics.m123810e(this.impression, analytics.impression) && Intrinsics.m123810e(this.click, analytics.click) && Intrinsics.m123810e(this.load, analytics.load);
    }

    public int hashCode() {
        ClientSideAnalytics clientSideAnalytics = this.impression;
        int iHashCode = (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.click;
        int iHashCode2 = (iHashCode + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics3 = this.load;
        return iHashCode2 + (clientSideAnalytics3 != null ? clientSideAnalytics3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Analytics(impression=" + this.impression + ", click=" + this.click + ", load=" + this.load + ")";
    }
}
