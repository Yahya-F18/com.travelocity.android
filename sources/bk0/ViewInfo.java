package bk0;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewInfo.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lbk0/b;", "", "", "pageName", CarConstants.KEY_PAGE_IDENTIFIER, "", "viewNodes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getPageIdentifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "getViewNodes", "()Ljava/util/List;", "view-metadata_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bk0.b, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ViewInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageIdentifier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> viewNodes;

    public ViewInfo(@NotNull String pageName, @NotNull String pageIdentifier, @NotNull List<String> viewNodes) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        Intrinsics.checkNotNullParameter(viewNodes, "viewNodes");
        this.pageName = pageName;
        this.pageIdentifier = pageIdentifier;
        this.viewNodes = viewNodes;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewInfo)) {
            return false;
        }
        ViewInfo viewInfo = (ViewInfo) other;
        return Intrinsics.m123810e(this.pageName, viewInfo.pageName) && Intrinsics.m123810e(this.pageIdentifier, viewInfo.pageIdentifier) && Intrinsics.m123810e(this.viewNodes, viewInfo.viewNodes);
    }

    public int hashCode() {
        return (((this.pageName.hashCode() * 31) + this.pageIdentifier.hashCode()) * 31) + this.viewNodes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ViewInfo(pageName=" + this.pageName + ", pageIdentifier=" + this.pageIdentifier + ", viewNodes=" + this.viewNodes + ")";
    }
}
