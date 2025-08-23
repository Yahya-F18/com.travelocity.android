package qd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingGalleryData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lqd2/b;", "", "", "description", "url", "id", "trackingId", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lke/l;", "()Lke/l;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qd2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ImageMediaItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String url;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String trackingId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    public ImageMediaItem(@NotNull String description, String str, String str2, String str3, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.description = description;
        this.url = str;
        this.id = str2;
        this.trackingId = str3;
        this.clientSideAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: d, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* renamed from: e, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageMediaItem)) {
            return false;
        }
        ImageMediaItem imageMediaItem = (ImageMediaItem) other;
        return Intrinsics.m123810e(this.description, imageMediaItem.description) && Intrinsics.m123810e(this.url, imageMediaItem.url) && Intrinsics.m123810e(this.id, imageMediaItem.id) && Intrinsics.m123810e(this.trackingId, imageMediaItem.trackingId) && Intrinsics.m123810e(this.clientSideAnalytics, imageMediaItem.clientSideAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.description.hashCode() * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trackingId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return iHashCode4 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageMediaItem(description=" + this.description + ", url=" + this.url + ", id=" + this.id + ", trackingId=" + this.trackingId + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }

    public /* synthetic */ ImageMediaItem(String str, String str2, String str3, String str4, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : clientSideAnalytics);
    }
}
