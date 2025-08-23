package yi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lyi1/q;", "", "Lyi1/f;", "activityCardTextListContent", "Lyi1/b;", "activityCardTextContentFragment", "Lyi1/a;", "activityCardHtmlContent", "<init>", "(Lyi1/f;Lyi1/b;Lyi1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyi1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lyi1/f;", "b", "Lyi1/b;", "()Lyi1/b;", "Lyi1/a;", "()Lyi1/a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.q, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class StaticDetailsContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final CardTextContent activityCardTextListContent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityCardText activityCardTextContentFragment;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityCardHtml activityCardHtmlContent;

    public StaticDetailsContent(CardTextContent cardTextContent, ActivityCardText activityCardText, ActivityCardHtml activityCardHtml) {
        this.activityCardTextListContent = cardTextContent;
        this.activityCardTextContentFragment = activityCardText;
        this.activityCardHtmlContent = activityCardHtml;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityCardHtml getActivityCardHtmlContent() {
        return this.activityCardHtmlContent;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityCardText getActivityCardTextContentFragment() {
        return this.activityCardTextContentFragment;
    }

    /* renamed from: c, reason: from getter */
    public final CardTextContent getActivityCardTextListContent() {
        return this.activityCardTextListContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticDetailsContent)) {
            return false;
        }
        StaticDetailsContent staticDetailsContent = (StaticDetailsContent) other;
        return Intrinsics.m123810e(this.activityCardTextListContent, staticDetailsContent.activityCardTextListContent) && Intrinsics.m123810e(this.activityCardTextContentFragment, staticDetailsContent.activityCardTextContentFragment) && Intrinsics.m123810e(this.activityCardHtmlContent, staticDetailsContent.activityCardHtmlContent);
    }

    public int hashCode() {
        CardTextContent cardTextContent = this.activityCardTextListContent;
        int iHashCode = (cardTextContent == null ? 0 : cardTextContent.hashCode()) * 31;
        ActivityCardText activityCardText = this.activityCardTextContentFragment;
        int iHashCode2 = (iHashCode + (activityCardText == null ? 0 : activityCardText.hashCode())) * 31;
        ActivityCardHtml activityCardHtml = this.activityCardHtmlContent;
        return iHashCode2 + (activityCardHtml != null ? activityCardHtml.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StaticDetailsContent(activityCardTextListContent=" + this.activityCardTextListContent + ", activityCardTextContentFragment=" + this.activityCardTextContentFragment + ", activityCardHtmlContent=" + this.activityCardHtmlContent + ")";
    }
}
