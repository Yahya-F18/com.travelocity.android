package xi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardHtmlContentFragment;
import uk.ActivityCardTextContentFragment;
import uk.ActivityCardTextListContentFragment;
import yi1.ActivityCardHtml;
import yi1.ActivityCardText;
import yi1.CardTextContent;
import yi1.CardTextListContent;

/* compiled from: LXActivityCardMapper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Luk/x;", "Lyi1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luk/x;)Lyi1/b;", "Luk/d;", "Lyi1/a;", "b", "(Luk/d;)Lyi1/a;", "Luk/c0;", "Lyi1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luk/c0;)Lyi1/f;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi1.a */
/* loaded from: classes18.dex */
public final class C83019a {
    @NotNull
    /* renamed from: a */
    public static final CardTextContent m262094a(@NotNull ActivityCardTextListContentFragment activityCardTextListContentFragment) {
        Intrinsics.checkNotNullParameter(activityCardTextListContentFragment, "<this>");
        EgdsTextList egdsTextList = activityCardTextListContentFragment.getList().getEgdsTextList();
        ActivityCardTextListContentFragment.Expando expando = activityCardTextListContentFragment.getExpando();
        ActivityCardTextListContentFragment.Heading heading = activityCardTextListContentFragment.getHeading();
        return new CardTextContent(new CardTextListContent(egdsTextList, activityCardTextListContentFragment.getIcon(), heading != null ? heading.getEgdsHeading() : null, expando));
    }

    @NotNull
    /* renamed from: b */
    public static final ActivityCardHtml m262095b(@NotNull ActivityCardHtmlContentFragment activityCardHtmlContentFragment) {
        Intrinsics.checkNotNullParameter(activityCardHtmlContentFragment, "<this>");
        ActivityCardHtmlContentFragment.Expando expando = activityCardHtmlContentFragment.getExpando();
        String text = activityCardHtmlContentFragment.getText();
        ActivityCardHtmlContentFragment.Heading heading = activityCardHtmlContentFragment.getHeading();
        return new ActivityCardHtml(expando, text, heading != null ? heading.getEgdsHeading() : null);
    }

    @NotNull
    /* renamed from: c */
    public static final ActivityCardText m262096c(@NotNull ActivityCardTextContentFragment activityCardTextContentFragment) {
        Intrinsics.checkNotNullParameter(activityCardTextContentFragment, "<this>");
        ActivityCardTextContentFragment.Expando expando = activityCardTextContentFragment.getExpando();
        ActivityCardTextContentFragment.Heading heading = activityCardTextContentFragment.getHeading();
        return new ActivityCardText(activityCardTextContentFragment.m237647c(), heading != null ? heading.getEgdsHeading() : null, expando);
    }
}
