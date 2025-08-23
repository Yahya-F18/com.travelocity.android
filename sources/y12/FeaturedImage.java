package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC46996bm;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardConfig.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ly12/u;", "", "", "description", "url", "Lmd0/bm;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/bm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bm;", "()Lmd0/bm;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.u, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FeaturedImage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC46996bm aspectRatio;

    public FeaturedImage(@NotNull String description, @NotNull String url, EnumC46996bm enumC46996bm) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        this.description = description;
        this.url = url;
        this.aspectRatio = enumC46996bm;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC46996bm getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeaturedImage)) {
            return false;
        }
        FeaturedImage featuredImage = (FeaturedImage) other;
        return Intrinsics.m123810e(this.description, featuredImage.description) && Intrinsics.m123810e(this.url, featuredImage.url) && this.aspectRatio == featuredImage.aspectRatio;
    }

    public int hashCode() {
        int iHashCode = ((this.description.hashCode() * 31) + this.url.hashCode()) * 31;
        EnumC46996bm enumC46996bm = this.aspectRatio;
        return iHashCode + (enumC46996bm == null ? 0 : enumC46996bm.hashCode());
    }

    @NotNull
    public String toString() {
        return "FeaturedImage(description=" + this.description + ", url=" + this.url + ", aspectRatio=" + this.aspectRatio + ")";
    }
}
