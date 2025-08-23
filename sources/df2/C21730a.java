package df2;

import af2.GuestRating;
import af2.GuestRatingSection;
import af2.SummarySection;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardGuestRating;
import p497oy.LodgingCardProductSummarySection;

/* compiled from: TopRatedSentimentExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Laf2/h;", "Loy/g2$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Laf2/h;)Loy/g2$d;", "", "Laf2/b0;", "Loy/m5$o;", "b", "(Ljava/util/List;)Loy/m5$o;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: df2.a */
/* loaded from: classes19.dex */
public final class C21730a {
    /* renamed from: a */
    public static final LodgingCardGuestRating.OnEGDSGraphicText m63821a(@NotNull GuestRatingSection guestRatingSection) {
        Object next;
        LodgingCardGuestRating.TopRatedSentiment topRatedSentiment;
        Intrinsics.checkNotNullParameter(guestRatingSection, "<this>");
        Iterator<T> it = guestRatingSection.m2527b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((GuestRating) next).getTopRatedSentiment() != null) {
                break;
            }
        }
        GuestRating guestRating = (GuestRating) next;
        if (guestRating == null || (topRatedSentiment = guestRating.getTopRatedSentiment()) == null) {
            return null;
        }
        return topRatedSentiment.getOnEGDSGraphicText();
    }

    /* renamed from: b */
    public static final LodgingCardProductSummarySection.OnEGDSGraphicText m63822b(@NotNull List<SummarySection> list) {
        Object next;
        LodgingCardProductSummarySection.TopRatedSentimentV2 topRatedSentiment;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((SummarySection) next).getTopRatedSentiment() != null) {
                break;
            }
        }
        SummarySection summarySection = (SummarySection) next;
        if (summarySection == null || (topRatedSentiment = summarySection.getTopRatedSentiment()) == null) {
            return null;
        }
        return topRatedSentiment.getOnEGDSGraphicText();
    }
}
