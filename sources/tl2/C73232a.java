package tl2;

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
import md0.np0;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContentSectionGroup;
import p658v0.C76975c;
import p825zx.ShoppingOverlay;
import p825zx.ShoppingOverlayContainer;
import ql2.AbstractC62635p;
import ql2.InterfaceC62620a;
import sl2.C69240e2;
import sl2.C69291v1;
import tz2.InterfaceC74590v;

/* compiled from: SectionGroupContentProvider.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b \u0010!R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Ltl2/a;", "Lql2/p;", "Lem/y1$a;", "", "contents", "<init>", "(Ljava/util/List;)V", "Lzx/d0;", "data", "Lzx/c0$b;", "J", "(Lzx/d0;)Lzx/c0$b;", "egdsSheet", "", "isTablet", "Lmd0/lp0;", "K", "(Lzx/c0$b;Z)Lmd0/lp0;", "contentData", "overlayData", "", "P", "(Lem/y1$a;Lzx/d0;)Ljava/lang/String;", "O", "contentId", "N", "(Ljava/lang/String;)Lem/y1$a;", "Lql2/a;", "actionPattern", "Ltz2/v;", "tracking", "", "b", "(Lql2/a;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Ljava/util/List;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tl2.a */
/* loaded from: classes2.dex */
public class C73232a extends AbstractC62635p<ShoppingProductContentSectionGroup.Content> {

    /* renamed from: b, reason: from kotlin metadata */
    public final List<ShoppingProductContentSectionGroup.Content> contents;

    /* compiled from: SectionGroupContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl2.a$a */
    public static final class a implements Function4<ShoppingProductContentSectionGroup.Content, lp0, InterfaceC3048a, Integer, Unit> {
        public a() {
        }

        /* renamed from: a */
        public final void m230842a(ShoppingProductContentSectionGroup.Content contentData, lp0 sheetType, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(contentData, "contentData");
            Intrinsics.checkNotNullParameter(sheetType, "sheetType");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-131060079, i14, -1, "com.eg.shareduicomponents.product.common.actionprovider.SectionGroupContentProvider.Content.<anonymous> (SectionGroupContentProvider.kt:70)");
            }
            if (sheetType == lp0.f195142i || sheetType == lp0.f195140g) {
                interfaceC3048a.mo12271u(463868241);
                C69291v1.m216451Y(contentData.getShoppingProductContentSectionGroupContainer(), C73232a.this.contents, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(464090759);
                C69240e2.m216346k(contentData.getShoppingProductContentSectionGroupContainer(), false, true, 0, interfaceC3048a, 384, 10);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(ShoppingProductContentSectionGroup.Content content, lp0 lp0Var, InterfaceC3048a interfaceC3048a, Integer num) {
            m230842a(content, lp0Var, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C73232a(List<ShoppingProductContentSectionGroup.Content> list) {
        this.contents = list;
    }

    @Override // ql2.AbstractC62635p
    /* renamed from: J */
    public ShoppingOverlay.OnEGDSSheet mo194929J(@NotNull ShoppingOverlayContainer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ShoppingOverlay.OnEGDSSheet onEGDSSheetMo194929J = super.mo194929J(data);
        return (onEGDSSheetMo194929J != null ? onEGDSSheetMo194929J.getSheetType() : null) == lp0.f195141h ? ShoppingOverlay.OnEGDSSheet.m279207b(onEGDSSheetMo194929J, null, null, null, lp0.f195142i, null, 23, null) : onEGDSSheetMo194929J;
    }

    @Override // ql2.AbstractC62635p
    /* renamed from: K */
    public lp0 mo194930K(ShoppingOverlay.OnEGDSSheet egdsSheet, boolean isTablet) {
        List<ShoppingOverlay.SheetType> listM279213g;
        Object next;
        lp0 sheetType;
        if (egdsSheet != null && (listM279213g = egdsSheet.m279213g()) != null) {
            Iterator<T> it = listM279213g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingOverlay.SheetType sheetType2 = (ShoppingOverlay.SheetType) next;
                if (isTablet) {
                    if (sheetType2.getViewSize() == np0.f196516g) {
                        break;
                    }
                } else if (sheetType2.getViewSize() == np0.f196518i) {
                    break;
                }
            }
            ShoppingOverlay.SheetType sheetType3 = (ShoppingOverlay.SheetType) next;
            if (sheetType3 != null && (sheetType = sheetType3.getSheetType()) != null) {
                return sheetType;
            }
        }
        if (egdsSheet != null) {
            return egdsSheet.getSheetType();
        }
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public ShoppingProductContentSectionGroup.Content mo63541e(String contentId) {
        List<ShoppingProductContentSectionGroup.Content> list = this.contents;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((ShoppingProductContentSectionGroup.Content) next).getShoppingProductContentSectionGroupContainer().getContentId(), contentId)) {
                obj = next;
                break;
            }
        }
        return (ShoppingProductContentSectionGroup.Content) obj;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public String mo63540c(@NotNull ShoppingProductContentSectionGroup.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public String mo63542f(@NotNull ShoppingProductContentSectionGroup.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        ShoppingOverlay.OnEGDSSheet onEGDSSheetMo194929J = mo194929J(overlayData);
        if (onEGDSSheetMo194929J != null) {
            return onEGDSSheetMo194929J.getCloseText();
        }
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: b */
    public void mo63539b(@NotNull InterfaceC62620a actionPattern, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionPattern, "actionPattern");
        interfaceC3048a.mo12271u(2037935863);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2037935863, i14, -1, "com.eg.shareduicomponents.product.common.actionprovider.SectionGroupContentProvider.Content (SectionGroupContentProvider.kt:68)");
        }
        m194925B(interfaceC74590v, null, null, C76975c.m241308e(-131060079, true, new a(), interfaceC3048a, 54), interfaceC3048a, ((i14 >> 3) & 14) | 3072 | ((i14 << 6) & 57344), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
