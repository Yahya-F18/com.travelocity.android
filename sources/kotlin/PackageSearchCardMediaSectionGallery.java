package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ldh1/q;", "Ljava/io/Serializable;", "", "accessibilityHeadingText", "", "Lke/c2;", "media", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.q, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackageSearchCardMediaSectionGallery implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityHeadingText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Image> media;

    public PackageSearchCardMediaSectionGallery(@NotNull String accessibilityHeadingText, List<Image> list) {
        Intrinsics.checkNotNullParameter(accessibilityHeadingText, "accessibilityHeadingText");
        this.accessibilityHeadingText = accessibilityHeadingText;
        this.media = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityHeadingText() {
        return this.accessibilityHeadingText;
    }

    /* renamed from: b */
    public final List<Image> m64120b() {
        return this.media;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchCardMediaSectionGallery)) {
            return false;
        }
        PackageSearchCardMediaSectionGallery packageSearchCardMediaSectionGallery = (PackageSearchCardMediaSectionGallery) other;
        return Intrinsics.m123810e(this.accessibilityHeadingText, packageSearchCardMediaSectionGallery.accessibilityHeadingText) && Intrinsics.m123810e(this.media, packageSearchCardMediaSectionGallery.media);
    }

    public int hashCode() {
        int iHashCode = this.accessibilityHeadingText.hashCode() * 31;
        List<Image> list = this.media;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "PackageSearchCardMediaSectionGallery(accessibilityHeadingText=" + this.accessibilityHeadingText + ", media=" + this.media + ")";
    }
}
