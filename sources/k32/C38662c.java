package k32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsSpannableText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p783yo.FlightsSpannableText;

/* compiled from: FlightsSpannableTextExtension.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lyo/a;", "Lge/n7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyo/a;)Lge/n7;", "Lyo/a$a;", "Lge/n7$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyo/a$a;)Lge/n7$a;", "Lyo/a$b;", "Lge/n7$b;", "b", "(Lyo/a$b;)Lge/n7$b;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k32.c */
/* loaded from: classes19.dex */
public final class C38662c {
    @NotNull
    /* renamed from: a */
    public static final EgdsSpannableText.Content m115585a(@NotNull FlightsSpannableText.Content content) {
        Intrinsics.checkNotNullParameter(content, "<this>");
        return new EgdsSpannableText.Content(content.get__typename(), content.getEgdsHeading(), content.getEgdsIconText(), content.getEgdsPlainText(), content.getEgdsParagraph(), content.getEgdsStylizedText(), content.getEgdsStandardLink(), null, content.getEgdsGraphicText());
    }

    @NotNull
    /* renamed from: b */
    public static final EgdsSpannableText.InlineContent m115586b(@NotNull FlightsSpannableText.InlineContent inlineContent) {
        Intrinsics.checkNotNullParameter(inlineContent, "<this>");
        return new EgdsSpannableText.InlineContent(inlineContent.get__typename(), inlineContent.getEgdsGraphicText(), inlineContent.getEgdsPlainText(), inlineContent.getEgdsHeading(), inlineContent.getEgdsStandardLink(), null, inlineContent.getEgdsStylizedText());
    }

    @NotNull
    /* renamed from: c */
    public static final EgdsSpannableText m115587c(@NotNull FlightsSpannableText flightsSpannableText) {
        Intrinsics.checkNotNullParameter(flightsSpannableText, "<this>");
        List<FlightsSpannableText.Content> listM269371a = flightsSpannableText.m269371a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM269371a, 10));
        Iterator<T> it = listM269371a.iterator();
        while (it.hasNext()) {
            arrayList.add(m115585a((FlightsSpannableText.Content) it.next()));
        }
        List<FlightsSpannableText.InlineContent> listM269372b = flightsSpannableText.m269372b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM269372b, 10));
        Iterator<T> it4 = listM269372b.iterator();
        while (it4.hasNext()) {
            arrayList2.add(m115586b((FlightsSpannableText.InlineContent) it4.next()));
        }
        return new EgdsSpannableText(arrayList, arrayList2, flightsSpannableText.getText());
    }
}
