package af2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.bm0;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p497oy.HighlightMessageSpannableText;
import p724x1.C81400d;
import p724x1.SpanStyle;
import re.EgdsStylizedTextFragment;
import s72.C68038n;

/* compiled from: LodgingHighlightMessageSection.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Loy/m0;", "Laf2/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loy/m0;)Laf2/m;", "Lx1/d;", "b", "(Laf2/m;)Lx1/d;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: af2.v */
/* loaded from: classes19.dex */
public final class C0802v {

    /* compiled from: LodgingHighlightMessageSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af2.v$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3994a;

        static {
            int[] iArr = new int[EnumC0788o.values().length];
            try {
                iArr[EnumC0788o.f3959d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0788o.f3960e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3994a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final LodgingHighlightMessageData m2607a(@NotNull HighlightMessageSpannableText highlightMessageSpannableText) {
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        Intrinsics.checkNotNullParameter(highlightMessageSpannableText, "<this>");
        List<HighlightMessageSpannableText.InlineContent> listM183689a = highlightMessageSpannableText.m183689a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM183689a.iterator();
        while (it.hasNext()) {
            HighlightMessageSpannableText.OnEGDSStylizedText onEGDSStylizedText = ((HighlightMessageSpannableText.InlineContent) it.next()).getOnEGDSStylizedText();
            LodgingHighlightMessageDataItem lodgingHighlightMessageDataItem = null;
            if (onEGDSStylizedText != null && (egdsStylizedTextFragment = onEGDSStylizedText.getEgdsStylizedTextFragment()) != null) {
                if (StringsKt.m130339n0(egdsStylizedTextFragment.getText())) {
                    egdsStylizedTextFragment = null;
                }
                if (egdsStylizedTextFragment != null) {
                    EnumC0788o enumC0788o = egdsStylizedTextFragment.getDecorative() == bm0.f188609h ? EnumC0788o.f3960e : EnumC0788o.f3959d;
                    String text = egdsStylizedTextFragment.getText();
                    tn3 weight = egdsStylizedTextFragment.getWeight();
                    if (weight == null) {
                        weight = tn3.f201666i;
                    }
                    sn3 theme = egdsStylizedTextFragment.getTheme();
                    if (theme == null) {
                        theme = sn3.f200935l;
                    }
                    lodgingHighlightMessageDataItem = new LodgingHighlightMessageDataItem(text, enumC0788o, weight, theme);
                }
            }
            if (lodgingHighlightMessageDataItem != null) {
                arrayList.add(lodgingHighlightMessageDataItem);
            }
        }
        return new LodgingHighlightMessageData(arrayList);
    }

    @NotNull
    /* renamed from: b */
    public static final C81400d m2608b(@NotNull LodgingHighlightMessageData lodgingHighlightMessageData) {
        SpanStyle spanStyle;
        Intrinsics.checkNotNullParameter(lodgingHighlightMessageData, "<this>");
        C81400d.a aVar = new C81400d.a(0, 1, null);
        for (LodgingHighlightMessageDataItem lodgingHighlightMessageDataItem : lodgingHighlightMessageData.m2541a()) {
            int i14 = a.f3994a[lodgingHighlightMessageDataItem.getType().ordinal()];
            if (i14 == 1) {
                spanStyle = new SpanStyle(0L, 0L, C68038n.m213520b(lodgingHighlightMessageDataItem.getWeight()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null);
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                spanStyle = new SpanStyle(0L, 0L, C68038n.m213520b(lodgingHighlightMessageDataItem.getWeight()), null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99539b(), null, null, null, 61435, null);
            }
            int iM257456o = aVar.m257456o(spanStyle);
            try {
                aVar.m257448g(lodgingHighlightMessageDataItem.getText());
                Unit unit = Unit.f159932a;
            } finally {
                aVar.m257453l(iM257456o);
            }
        }
        return aVar.m257458q();
    }
}
