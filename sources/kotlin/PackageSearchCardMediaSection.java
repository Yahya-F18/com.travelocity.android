package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldh1/p;", "Ljava/io/Serializable;", "Lge/s;", "badge", "Ldh1/q;", "gallery", "<init>", "(Lge/s;Ldh1/q;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lge/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/s;", "e", "Ldh1/q;", "b", "()Ldh1/q;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.p, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackageSearchCardMediaSection implements Serializable {

    /* renamed from: f */
    public static final int f75541f = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EgdsBadge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PackageSearchCardMediaSectionGallery gallery;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageSearchCardMediaSection() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBadge getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final PackageSearchCardMediaSectionGallery getGallery() {
        return this.gallery;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchCardMediaSection)) {
            return false;
        }
        PackageSearchCardMediaSection packageSearchCardMediaSection = (PackageSearchCardMediaSection) other;
        return Intrinsics.m123810e(this.badge, packageSearchCardMediaSection.badge) && Intrinsics.m123810e(this.gallery, packageSearchCardMediaSection.gallery);
    }

    public int hashCode() {
        EgdsBadge egdsBadge = this.badge;
        int iHashCode = (egdsBadge == null ? 0 : egdsBadge.hashCode()) * 31;
        PackageSearchCardMediaSectionGallery packageSearchCardMediaSectionGallery = this.gallery;
        return iHashCode + (packageSearchCardMediaSectionGallery != null ? packageSearchCardMediaSectionGallery.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageSearchCardMediaSection(badge=" + this.badge + ", gallery=" + this.gallery + ")";
    }

    public PackageSearchCardMediaSection(EgdsBadge egdsBadge, PackageSearchCardMediaSectionGallery packageSearchCardMediaSectionGallery) {
        this.badge = egdsBadge;
        this.gallery = packageSearchCardMediaSectionGallery;
    }

    public /* synthetic */ PackageSearchCardMediaSection(EgdsBadge egdsBadge, PackageSearchCardMediaSectionGallery packageSearchCardMediaSectionGallery, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsBadge, (i14 & 2) != 0 ? null : packageSearchCardMediaSectionGallery);
    }
}
