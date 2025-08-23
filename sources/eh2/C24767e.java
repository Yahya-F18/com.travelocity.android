package eh2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingOverlayContainer;
import ql2.AbstractC62635p;
import ql2.InterfaceC62620a;
import sy.LodgingPriceInsight;
import sy.PriceInsightDisclaimer;
import tz2.InterfaceC74590v;

/* compiled from: RangeIndicatorContentProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Leh2/e;", "Lql2/p;", "Lsy/k8$c;", "Lsy/k8$e;", "priceInsight", "<init>", "(Lsy/k8$e;)V", "contentData", "Lzx/d0;", "overlayData", "", "O", "(Lsy/k8$c;Lzx/d0;)Ljava/lang/String;", "N", "contentId", "M", "(Ljava/lang/String;)Lsy/k8$c;", "Lql2/a;", "actionPattern", "Ltz2/v;", "tracking", "", "b", "(Lql2/a;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lsy/k8$e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eh2.e */
/* loaded from: classes19.dex */
public class C24767e extends AbstractC62635p<LodgingPriceInsight.Content> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LodgingPriceInsight.PriceInsight priceInsight;

    public C24767e(@NotNull LodgingPriceInsight.PriceInsight priceInsight) {
        Intrinsics.checkNotNullParameter(priceInsight, "priceInsight");
        this.priceInsight = priceInsight;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public LodgingPriceInsight.Content mo63541e(String contentId) {
        List<LodgingPriceInsight.Content> listM220633c = this.priceInsight.m220633c();
        Object obj = null;
        if (listM220633c == null) {
            return null;
        }
        Iterator<T> it = listM220633c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((LodgingPriceInsight.Content) next).getContentId(), contentId)) {
                obj = next;
                break;
            }
        }
        return (LodgingPriceInsight.Content) obj;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public String mo63540c(@NotNull LodgingPriceInsight.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public String mo63542f(@NotNull LodgingPriceInsight.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        PriceInsightDisclaimer.Title title;
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        PriceInsightDisclaimer priceInsightDisclaimer = contentData.getContent().getPriceInsightDisclaimer();
        if (priceInsightDisclaimer == null || (title = priceInsightDisclaimer.getTitle()) == null) {
            return null;
        }
        return title.getText();
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: b */
    public void mo63539b(@NotNull InterfaceC62620a actionPattern, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionPattern, "actionPattern");
        interfaceC3048a.mo12271u(1808498043);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1808498043, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicatorContentProvider.Content (RangeIndicatorContentProvider.kt:34)");
        }
        m194925B(interfaceC74590v, null, null, C24761b.f88717a.m73466a(), interfaceC3048a, ((i14 >> 3) & 14) | 3072 | ((i14 << 6) & 57344), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
