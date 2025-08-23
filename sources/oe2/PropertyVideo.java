package oe2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ed2.LodgingBadgeData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z20.AdTransparencyTrigger;

/* compiled from: QuickPreviewUiState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Loe2/b;", "", "", "url", "contentDescription", "Lz20/d;", "adTransparencyTrigger", "Led2/a;", "adBadge", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lz20/d;Led2/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lz20/d;", "()Lz20/d;", "Led2/a;", "()Led2/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oe2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyVideo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AdTransparencyTrigger adTransparencyTrigger;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LodgingBadgeData adBadge;

    public PropertyVideo(@NotNull String url, String str, AdTransparencyTrigger adTransparencyTrigger, LodgingBadgeData lodgingBadgeData) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.contentDescription = str;
        this.adTransparencyTrigger = adTransparencyTrigger;
        this.adBadge = lodgingBadgeData;
    }

    /* renamed from: a, reason: from getter */
    public final LodgingBadgeData getAdBadge() {
        return this.adBadge;
    }

    /* renamed from: b, reason: from getter */
    public final AdTransparencyTrigger getAdTransparencyTrigger() {
        return this.adTransparencyTrigger;
    }

    /* renamed from: c, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyVideo)) {
            return false;
        }
        PropertyVideo propertyVideo = (PropertyVideo) other;
        return Intrinsics.m123810e(this.url, propertyVideo.url) && Intrinsics.m123810e(this.contentDescription, propertyVideo.contentDescription) && Intrinsics.m123810e(this.adTransparencyTrigger, propertyVideo.adTransparencyTrigger) && Intrinsics.m123810e(this.adBadge, propertyVideo.adBadge);
    }

    public int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        String str = this.contentDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AdTransparencyTrigger adTransparencyTrigger = this.adTransparencyTrigger;
        int iHashCode3 = (iHashCode2 + (adTransparencyTrigger == null ? 0 : adTransparencyTrigger.hashCode())) * 31;
        LodgingBadgeData lodgingBadgeData = this.adBadge;
        return iHashCode3 + (lodgingBadgeData != null ? lodgingBadgeData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyVideo(url=" + this.url + ", contentDescription=" + this.contentDescription + ", adTransparencyTrigger=" + this.adTransparencyTrigger + ", adBadge=" + this.adBadge + ")";
    }
}
