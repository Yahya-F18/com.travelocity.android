package ch2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p497oy.Highlight;
import p497oy.ReviewSummaryHighlight;
import rf2.LodgingPropertyItem;

/* compiled from: ReviewSummary.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lrf2/m;", "Loy/sd;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrf2/m;)Loy/sd;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "b", "(Lrf2/m;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lge/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrf2/m;)Lge/c4;", "Llq/fi;", "d", "(Loy/sd;)Llq/fi;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ch2.b */
/* loaded from: classes19.dex */
public final class C8200b {
    /* renamed from: a */
    public static final EgdsGraphicText m33560a(@NotNull LodgingPropertyItem lodgingPropertyItem) {
        ReviewSummaryHighlight.Header header;
        Intrinsics.checkNotNullParameter(lodgingPropertyItem, "<this>");
        ReviewSummaryHighlight reviewSummaryHighlightM33562c = m33562c(lodgingPropertyItem);
        if (reviewSummaryHighlightM33562c == null || (header = reviewSummaryHighlightM33562c.getHeader()) == null) {
            return null;
        }
        return header.getEgdsGraphicText();
    }

    /* renamed from: b */
    public static final Icon m33561b(@NotNull LodgingPropertyItem lodgingPropertyItem) {
        UIGraphicFragment uIGraphicFragmentM33563d;
        UIGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(lodgingPropertyItem, "<this>");
        ReviewSummaryHighlight reviewSummaryHighlightM33562c = m33562c(lodgingPropertyItem);
        if (reviewSummaryHighlightM33562c == null || (uIGraphicFragmentM33563d = m33563d(reviewSummaryHighlightM33562c)) == null || (onIcon = uIGraphicFragmentM33563d.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIcon();
    }

    /* renamed from: c */
    public static final ReviewSummaryHighlight m33562c(@NotNull LodgingPropertyItem lodgingPropertyItem) {
        Highlight.ReviewSummaryHighlight reviewSummaryHighlight;
        Intrinsics.checkNotNullParameter(lodgingPropertyItem, "<this>");
        Highlight highlight = lodgingPropertyItem.getHighlight();
        if (highlight == null || (reviewSummaryHighlight = highlight.getReviewSummaryHighlight()) == null) {
            return null;
        }
        return reviewSummaryHighlight.getReviewSummaryHighlight();
    }

    /* renamed from: d */
    public static final UIGraphicFragment m33563d(ReviewSummaryHighlight reviewSummaryHighlight) {
        EgdsGraphicText egdsGraphicText;
        EgdsGraphicText.Graphic graphic;
        ReviewSummaryHighlight.Header header = reviewSummaryHighlight.getHeader();
        if (header == null || (egdsGraphicText = header.getEgdsGraphicText()) == null || (graphic = egdsGraphicText.getGraphic()) == null) {
            return null;
        }
        return graphic.getUIGraphicFragment();
    }
}
