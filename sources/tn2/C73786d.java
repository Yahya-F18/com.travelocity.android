package tn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j30.TravellerSearchQuery;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l30.HighlightedText;
import l30.PlainText;
import l30.Theme;
import l30.TravellerSearchSummary;
import md0.bm0;
import org.jetbrains.annotations.NotNull;
import re.EgdsStylizedTextFragment;
import ze3.EnumC87178c;
import ze3.SearchHighlightData;
import ze3.SearchHighlightDataItem;

/* compiled from: TravelerQAHighlightsExtensions.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0006\u001a\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0017\u0010\f\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\f\u0010\u0006\u001a\u0017\u0010\r\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\r\u0010\t\u001a\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u0006\u001a\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lj30/b$d;", "Ll30/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj30/b$d;)Ll30/m;", "", "d", "(Lj30/b$d;)Ljava/lang/String;", "Ll30/l2$b;", "b", "(Lj30/b$d;)Ll30/l2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "Ll30/y0;", "j", "(Lj30/b$d;)Ll30/y0;", "Lze3/a;", "i", "(Ll30/m;)Lze3/a;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tn2.d */
/* loaded from: classes2.dex */
public final class C73786d {
    /* renamed from: a */
    public static final HighlightedText m232647a(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Content content;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.HighlightedText highlightedText;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (content = travellerSearch.getContent()) == null || (travellerSearchSummary = content.getTravellerSearchSummary()) == null || (highlightedText = travellerSearchSummary.getHighlightedText()) == null) {
            return null;
        }
        return highlightedText.getHighlightedText();
    }

    /* renamed from: b */
    public static final TravellerSearchSummary.Graphic m232648b(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Content content;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.Description description;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (content = travellerSearch.getContent()) == null || (travellerSearchSummary = content.getTravellerSearchSummary()) == null || (description = travellerSearchSummary.getDescription()) == null) {
            return null;
        }
        return description.getGraphic();
    }

    /* renamed from: c */
    public static final String m232649c(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Content content;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.Description description;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (content = travellerSearch.getContent()) == null || (travellerSearchSummary = content.getTravellerSearchSummary()) == null || (description = travellerSearchSummary.getDescription()) == null) {
            return null;
        }
        return description.getText();
    }

    /* renamed from: d */
    public static final String m232650d(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Content content;
        TravellerSearchSummary travellerSearchSummary;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (content = travellerSearch.getContent()) == null || (travellerSearchSummary = content.getTravellerSearchSummary()) == null) {
            return null;
        }
        return travellerSearchSummary.getHeading();
    }

    /* renamed from: e */
    public static final HighlightedText m232651e(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.HighlightedText highlightedText;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null || (highlightedText = travellerSearchSummary.getHighlightedText()) == null) {
            return null;
        }
        return highlightedText.getHighlightedText();
    }

    /* renamed from: f */
    public static final String m232652f(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.HighlightedText highlightedText;
        HighlightedText highlightedText2;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null || (highlightedText = travellerSearchSummary.getHighlightedText()) == null || (highlightedText2 = highlightedText.getHighlightedText()) == null) {
            return null;
        }
        return highlightedText2.getText();
    }

    /* renamed from: g */
    public static final TravellerSearchSummary.Graphic m232653g(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.Description description;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null || (description = travellerSearchSummary.getDescription()) == null) {
            return null;
        }
        return description.getGraphic();
    }

    /* renamed from: h */
    public static final String m232654h(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Review review;
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchSummary.Description description;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (review = travellerSearch.getReview()) == null || (travellerSearchSummary = review.getTravellerSearchSummary()) == null || (description = travellerSearchSummary.getDescription()) == null) {
            return null;
        }
        return description.getText();
    }

    @NotNull
    /* renamed from: i */
    public static final SearchHighlightData m232655i(@NotNull HighlightedText highlightedText) {
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        PlainText plainText;
        String text;
        Intrinsics.checkNotNullParameter(highlightedText, "<this>");
        ArrayList arrayList = new ArrayList();
        for (HighlightedText.InlineContent inlineContent : highlightedText.m135264a()) {
            HighlightedText.OnEGDSPlainText onEGDSPlainText = inlineContent.getOnEGDSPlainText();
            EgdsStylizedTextFragment egdsStylizedTextFragment2 = null;
            if (onEGDSPlainText != null && (plainText = onEGDSPlainText.getPlainText()) != null && (text = plainText.getText()) != null) {
                if (StringsKt.m130339n0(text)) {
                    text = null;
                }
                if (text != null) {
                    arrayList.add(new SearchHighlightDataItem(text, null, 2, null));
                }
            }
            HighlightedText.OnEGDSStylizedText onEGDSStylizedText = inlineContent.getOnEGDSStylizedText();
            if (onEGDSStylizedText != null && (egdsStylizedTextFragment = onEGDSStylizedText.getEgdsStylizedTextFragment()) != null) {
                if (!StringsKt.m130339n0(egdsStylizedTextFragment.getText()) && egdsStylizedTextFragment.getDecorative() == bm0.f188608g) {
                    egdsStylizedTextFragment2 = egdsStylizedTextFragment;
                }
                if (egdsStylizedTextFragment2 != null) {
                    arrayList.add(new SearchHighlightDataItem(egdsStylizedTextFragment2.getText(), EnumC87178c.f360863e));
                }
            }
        }
        return new SearchHighlightData(arrayList);
    }

    /* renamed from: j */
    public static final Theme m232656j(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.Theme theme;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (theme = travellerSearch.getTheme()) == null) {
            return null;
        }
        return theme.getTheme();
    }
}
