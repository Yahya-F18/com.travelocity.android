package yp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.CardinalTemplate;
import ge.EgdsCardinalLocalizedText;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.kr2;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocalizedTextUtils.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u0004\u0018\u00010\u0007*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\u000b\u001a\u0004\u0018\u00010\u0007*\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, m122960d2 = {"", "Lmd0/kr2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Lmd0/kr2;", "", "Lge/t1$d;", "pluralCategory", "", "b", "(Ljava/util/List;Lmd0/kr2;)Ljava/lang/String;", "Lge/t1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yp2.c */
/* loaded from: classes2.dex */
public final class C85874c {
    /* renamed from: a */
    public static final String m269604a(@NotNull List<EgdsCardinalLocalizedText.SecondaryTemplate> list, @NotNull kr2 pluralCategory) {
        Object next;
        CardinalTemplate cardinalTemplate;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(pluralCategory, "pluralCategory");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EgdsCardinalLocalizedText.SecondaryTemplate) next).getCardinalTemplate().getCategory() == pluralCategory) {
                break;
            }
        }
        EgdsCardinalLocalizedText.SecondaryTemplate secondaryTemplate = (EgdsCardinalLocalizedText.SecondaryTemplate) next;
        if (secondaryTemplate == null || (cardinalTemplate = secondaryTemplate.getCardinalTemplate()) == null) {
            return null;
        }
        return cardinalTemplate.getTemplate();
    }

    /* renamed from: b */
    public static final String m269605b(@NotNull List<EgdsCardinalLocalizedText.Template> list, @NotNull kr2 pluralCategory) {
        Object next;
        CardinalTemplate cardinalTemplate;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(pluralCategory, "pluralCategory");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EgdsCardinalLocalizedText.Template) next).getCardinalTemplate().getCategory() == pluralCategory) {
                break;
            }
        }
        EgdsCardinalLocalizedText.Template template = (EgdsCardinalLocalizedText.Template) next;
        if (template == null || (cardinalTemplate = template.getCardinalTemplate()) == null) {
            return null;
        }
        return cardinalTemplate.getTemplate();
    }

    @NotNull
    /* renamed from: c */
    public static final kr2 m269606c(int i14) {
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? kr2.f194518h : kr2.f194521k : kr2.f194519i : kr2.f194522l;
    }
}
