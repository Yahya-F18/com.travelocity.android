package pf2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.lp0;
import org.jetbrains.annotations.NotNull;
import p556qy.LodgingCheaperDatesQuery;
import p658v0.C76975c;
import p825zx.ShoppingOverlayContainer;
import qf2.C62298b;
import ql2.AbstractC62635p;
import ql2.InterfaceC62620a;
import sy.CheaperDatesContentFragment;
import tz2.InterfaceC74590v;

/* compiled from: CheaperDatesContentProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lpf2/a;", "Lql2/p;", "Lqy/f$f;", "Lqy/f$b;", "cheaperDates", "<init>", "(Lqy/f$b;)V", "contentData", "Lzx/d0;", "overlayData", "", "O", "(Lqy/f$f;Lzx/d0;)Ljava/lang/String;", "N", "contentId", "M", "(Ljava/lang/String;)Lqy/f$f;", "Lql2/a;", "actionPattern", "Ltz2/v;", "tracking", "", "b", "(Lql2/a;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lqy/f$b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pf2.a */
/* loaded from: classes19.dex */
public class C59980a extends AbstractC62635p<LodgingCheaperDatesQuery.Content> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LodgingCheaperDatesQuery.CheaperDates cheaperDates;

    /* compiled from: CheaperDatesContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf2.a$a */
    public static final class a implements Function4<LodgingCheaperDatesQuery.Content, lp0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f238465d;

        public a(InterfaceC74590v interfaceC74590v) {
            this.f238465d = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m187372a(LodgingCheaperDatesQuery.Content contentData, lp0 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(contentData, "contentData");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1332870342, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesContentProvider.Content.<anonymous> (CheaperDatesContentProvider.kt:40)");
            }
            CheaperDatesContentFragment.OnCheaperDatesDisclaimer onCheaperDatesDisclaimer = contentData.getContent().getCheaperDatesContentFragment().getOnCheaperDatesDisclaimer();
            if (onCheaperDatesDisclaimer != null) {
                InterfaceC74590v interfaceC74590v = this.f238465d;
                if (interfaceC74590v != null) {
                    C62298b.m194096c(interfaceC74590v);
                }
                C59986d.m187382b(onCheaperDatesDisclaimer, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(LodgingCheaperDatesQuery.Content content, lp0 lp0Var, InterfaceC3048a interfaceC3048a, Integer num) {
            m187372a(content, lp0Var, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C59980a(@NotNull LodgingCheaperDatesQuery.CheaperDates cheaperDates) {
        Intrinsics.checkNotNullParameter(cheaperDates, "cheaperDates");
        this.cheaperDates = cheaperDates;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public LodgingCheaperDatesQuery.Content mo63541e(String contentId) {
        List<LodgingCheaperDatesQuery.Content> listM197185b = this.cheaperDates.m197185b();
        Object obj = null;
        if (listM197185b == null) {
            return null;
        }
        Iterator<T> it = listM197185b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((LodgingCheaperDatesQuery.Content) next).getContentId(), contentId)) {
                obj = next;
                break;
            }
        }
        return (LodgingCheaperDatesQuery.Content) obj;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public String mo63540c(@NotNull LodgingCheaperDatesQuery.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public String mo63542f(@NotNull LodgingCheaperDatesQuery.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        CheaperDatesContentFragment.Title title;
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        CheaperDatesContentFragment.OnCheaperDatesDisclaimer onCheaperDatesDisclaimer = contentData.getContent().getCheaperDatesContentFragment().getOnCheaperDatesDisclaimer();
        if (onCheaperDatesDisclaimer == null || (title = onCheaperDatesDisclaimer.getTitle()) == null) {
            return null;
        }
        return title.getText();
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: b */
    public void mo63539b(@NotNull InterfaceC62620a actionPattern, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionPattern, "actionPattern");
        interfaceC3048a.mo12271u(-65430112);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-65430112, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesContentProvider.Content (CheaperDatesContentProvider.kt:36)");
        }
        m194925B(interfaceC74590v, null, null, C76975c.m241308e(1332870342, true, new a(interfaceC74590v), interfaceC3048a, 54), interfaceC3048a, ((i14 >> 3) & 14) | 3072 | ((i14 << 6) & 57344), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
