package li1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardHtmlContentFragment;
import uk.ActivityCardTextListContentFragment;

/* compiled from: LXOverviewDataModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lli1/m;", "", "Luk/d;", "htmlContent", "Luk/c0;", "textListContent", "<init>", "(Luk/d;Luk/c0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luk/d;", "()Luk/d;", "b", "Luk/c0;", "()Luk/c0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li1.m, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXRowContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ActivityCardHtmlContentFragment htmlContent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityCardTextListContentFragment textListContent;

    public LXRowContent(ActivityCardHtmlContentFragment c75826d, ActivityCardTextListContentFragment c75825c0) {
        this.htmlContent = c75826d;
        this.textListContent = c75825c0;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityCardHtmlContentFragment getHtmlContent() {
        return this.htmlContent;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityCardTextListContentFragment getTextListContent() {
        return this.textListContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXRowContent)) {
            return false;
        }
        LXRowContent lXRowContent = (LXRowContent) other;
        return Intrinsics.m123810e(this.htmlContent, lXRowContent.htmlContent) && Intrinsics.m123810e(this.textListContent, lXRowContent.textListContent);
    }

    public int hashCode() {
        ActivityCardHtmlContentFragment c75826d = this.htmlContent;
        int iHashCode = (c75826d == null ? 0 : c75826d.hashCode()) * 31;
        ActivityCardTextListContentFragment c75825c0 = this.textListContent;
        return iHashCode + (c75825c0 != null ? c75825c0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXRowContent(htmlContent=" + this.htmlContent + ", textListContent=" + this.textListContent + ")";
    }
}
