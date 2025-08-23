package cs2;

import java.util.ArrayList;
import java.util.List;
import jo.FooterPlainTextFragment;
import jo.FooterTitleSpannableText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;
import p724x1.SpanStyle;
import re.EgdsStylizedTextFragment;
import s72.C68038n;

/* compiled from: MultiListingAdFooterData.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ljo/j9;", "Lcs2/a;", "d", "(Ljo/j9;)Lcs2/a;", "Lx1/d;", "e", "(Lcs2/a;)Lx1/d;", "", "b", "(Lcs2/a;)Ljava/lang/String;", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cs2.d */
/* loaded from: classes2.dex */
public final class C20618d {
    @NotNull
    /* renamed from: b */
    public static final String m60469b(@NotNull MultiListingAdFooterData multiListingAdFooterData) {
        Intrinsics.checkNotNullParameter(multiListingAdFooterData, "<this>");
        return CollectionsKt.m123302E0(multiListingAdFooterData.m60463a(), " ", null, null, 0, null, new Function1() { // from class: cs2.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20618d.m60470c((MultiListingAdFooterDataItem) obj);
            }
        }, 30, null);
    }

    /* renamed from: c */
    public static final CharSequence m60470c(MultiListingAdFooterDataItem multiListingAdFooterDataItem) {
        String accessibility = multiListingAdFooterDataItem != null ? multiListingAdFooterDataItem.getAccessibility() : null;
        return accessibility == null ? "" : accessibility;
    }

    @NotNull
    /* renamed from: d */
    public static final MultiListingAdFooterData m60471d(@NotNull FooterTitleSpannableText footerTitleSpannableText) {
        MultiListingAdFooterDataItem multiListingAdFooterDataItem;
        FooterPlainTextFragment footerPlainTextFragment;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        Intrinsics.checkNotNullParameter(footerTitleSpannableText, "<this>");
        List<FooterTitleSpannableText.InlineContent> listM112031a = footerTitleSpannableText.m112031a();
        ArrayList arrayList = new ArrayList();
        for (FooterTitleSpannableText.InlineContent inlineContent : listM112031a) {
            FooterTitleSpannableText.OnEGDSStylizedText onEGDSStylizedText = inlineContent.getOnEGDSStylizedText();
            if (onEGDSStylizedText == null || (egdsStylizedTextFragment = onEGDSStylizedText.getEgdsStylizedTextFragment()) == null) {
                FooterTitleSpannableText.OnEGDSPlainText onEGDSPlainText = inlineContent.getOnEGDSPlainText();
                if (onEGDSPlainText == null || (footerPlainTextFragment = onEGDSPlainText.getFooterPlainTextFragment()) == null) {
                    multiListingAdFooterDataItem = null;
                } else {
                    String text = footerPlainTextFragment.getText();
                    String accessibility = footerPlainTextFragment.getAccessibility();
                    multiListingAdFooterDataItem = new MultiListingAdFooterDataItem(text, accessibility != null ? accessibility : "", tn3.f201666i, sn3.f200935l);
                }
            } else {
                String text2 = egdsStylizedTextFragment.getText();
                String accessibility2 = egdsStylizedTextFragment.getAccessibility();
                multiListingAdFooterDataItem = new MultiListingAdFooterDataItem(text2, accessibility2 != null ? accessibility2 : "", egdsStylizedTextFragment.getWeight(), egdsStylizedTextFragment.getTheme());
            }
            if (multiListingAdFooterDataItem != null) {
                arrayList.add(multiListingAdFooterDataItem);
            }
        }
        return new MultiListingAdFooterData(arrayList);
    }

    @NotNull
    /* renamed from: e */
    public static final C81400d m60472e(@NotNull MultiListingAdFooterData multiListingAdFooterData) {
        Intrinsics.checkNotNullParameter(multiListingAdFooterData, "<this>");
        C81400d.a aVar = new C81400d.a(0, 1, null);
        for (MultiListingAdFooterDataItem multiListingAdFooterDataItem : multiListingAdFooterData.m60463a()) {
            if (multiListingAdFooterDataItem != null) {
                int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, C68038n.m213520b(multiListingAdFooterDataItem.getWeight()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    aVar.m257448g(multiListingAdFooterDataItem.getText());
                    aVar.m257448g(" ");
                    Unit unit = Unit.f159932a;
                } finally {
                    aVar.m257453l(iM257456o);
                }
            }
        }
        return aVar.m257458q();
    }
}
