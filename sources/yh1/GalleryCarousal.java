package yh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXGalleryDataModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lyh1/d;", "", "", "Lyh1/b;", "item", "Lke/l;", "leftAnalytics", "rightAnalytics", "<init>", "(Ljava/util/List;Lke/l;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lke/l;", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class GalleryCarousal {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<CarousalItem> item;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics leftAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics rightAnalytics;

    public GalleryCarousal(List<CarousalItem> list, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        this.item = list;
        this.leftAnalytics = clientSideAnalytics;
        this.rightAnalytics = clientSideAnalytics2;
    }

    /* renamed from: a */
    public final List<CarousalItem> m268438a() {
        return this.item;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getLeftAnalytics() {
        return this.leftAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getRightAnalytics() {
        return this.rightAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryCarousal)) {
            return false;
        }
        GalleryCarousal galleryCarousal = (GalleryCarousal) other;
        return Intrinsics.m123810e(this.item, galleryCarousal.item) && Intrinsics.m123810e(this.leftAnalytics, galleryCarousal.leftAnalytics) && Intrinsics.m123810e(this.rightAnalytics, galleryCarousal.rightAnalytics);
    }

    public int hashCode() {
        List<CarousalItem> list = this.item;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.leftAnalytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.rightAnalytics;
        return iHashCode2 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GalleryCarousal(item=" + this.item + ", leftAnalytics=" + this.leftAnalytics + ", rightAnalytics=" + this.rightAnalytics + ")";
    }
}
