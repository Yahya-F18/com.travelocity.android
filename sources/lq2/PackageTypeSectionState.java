package lq2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e20.PackagesSearchFormSelectionItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageTypeSectionState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Llq2/g;", "", "", "loaded", "", "Le20/r;", Constants.SERVICE_PACKAGES, "<init>", "(ZLjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLjava/util/List;)Llq2/g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.g, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackageTypeSectionState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean loaded;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PackagesSearchFormSelectionItem> packages;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageTypeSectionState() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ PackageTypeSectionState m142209b(PackageTypeSectionState packageTypeSectionState, boolean z14, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = packageTypeSectionState.loaded;
        }
        if ((i14 & 2) != 0) {
            list = packageTypeSectionState.packages;
        }
        return packageTypeSectionState.m142210a(z14, list);
    }

    @NotNull
    /* renamed from: a */
    public final PackageTypeSectionState m142210a(boolean loaded, @NotNull List<PackagesSearchFormSelectionItem> packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        return new PackageTypeSectionState(loaded, packages);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getLoaded() {
        return this.loaded;
    }

    @NotNull
    /* renamed from: d */
    public final List<PackagesSearchFormSelectionItem> m142212d() {
        return this.packages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageTypeSectionState)) {
            return false;
        }
        PackageTypeSectionState packageTypeSectionState = (PackageTypeSectionState) other;
        return this.loaded == packageTypeSectionState.loaded && Intrinsics.m123810e(this.packages, packageTypeSectionState.packages);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.loaded) * 31) + this.packages.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackageTypeSectionState(loaded=" + this.loaded + ", packages=" + this.packages + ")";
    }

    public PackageTypeSectionState(boolean z14, @NotNull List<PackagesSearchFormSelectionItem> packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        this.loaded = z14;
        this.packages = packages;
    }

    public /* synthetic */ PackageTypeSectionState(boolean z14, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
