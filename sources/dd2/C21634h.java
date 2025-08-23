package dd2;

import ae2.C0695f;
import ae2.C0709j1;
import ae2.C0712k1;
import ae2.InterfaceC0701h;
import ae2.PropertyMapConfiguration;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.C7980y0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dd2.C21634h;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductShoppingCriteriaInput;
import md0.lp0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.ProductCardContent;
import p658v0.C76975c;
import p825zx.ShoppingOverlayContainer;
import ql2.AbstractC62635p;
import ql2.InterfaceC62620a;
import td2.LodgingPropertiesInputState;
import tz2.InterfaceC74590v;

/* compiled from: PropertyCardContentProvider.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B:\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R/\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ldd2/h;", "Lql2/p;", "Loy/c1$l;", "", "contents", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "", "contentId", "O", "(Ljava/lang/String;)Loy/c1$l;", "contentData", "Lzx/d0;", "overlayData", "Q", "(Loy/c1$l;Lzx/d0;)Ljava/lang/String;", "P", "Lql2/a;", "actionPattern", "Ltz2/v;", "tracking", "b", "(Lql2/a;Ltz2/v;Landroidx/compose/runtime/a;I)V", "content", "", "R", "(Loy/c1$l;)Z", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dd2.h */
/* loaded from: classes19.dex */
public final class C21634h extends AbstractC62635p<LodgingCard.Content> {

    /* renamed from: b, reason: from kotlin metadata */
    public final List<LodgingCard.Content> contents;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC7918j1, Unit> interaction;

    /* compiled from: PropertyCardContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dd2.h$a */
    public static final class a implements Function4<LodgingCard.Content, lp0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f74820e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f74821f;

        public a(InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12) {
            this.f74820e = interfaceC53449i1;
            this.f74821f = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m63545i(int i14) {
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m63546k(C21634h c21634h, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC0701h mapInteraction) {
            Intrinsics.checkNotNullParameter(mapInteraction, "mapInteraction");
            if (mapInteraction instanceof InterfaceC0701h.CardInteraction) {
                c21634h.interaction.invoke(((InterfaceC0701h.CardInteraction) mapInteraction).getCardInteraction());
            } else if (mapInteraction instanceof InterfaceC0701h.SearchLocationTitle) {
                InterfaceC0701h.SearchLocationTitle searchLocationTitle = (InterfaceC0701h.SearchLocationTitle) mapInteraction;
                interfaceC53449i1.setValue(searchLocationTitle.getTitle());
                interfaceC53449i12.setValue(searchLocationTitle.getSubtitle());
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m63547h(LodgingCard.Content content, lp0 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            ProductCardContent.KeyValueParam keyValueParam;
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if (C3049b.m12463J()) {
                C3049b.m12472S(949151337, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.action.PropertyCardContentProvider.Content.<anonymous> (PropertyCardContentProvider.kt:71)");
            }
            if (C21634h.this.m63538R(content)) {
                ProductCardContent.OnShoppingLoadSharedUI onShoppingLoadSharedUI = content.getProductCardContent().getContent().getOnShoppingLoadSharedUI();
                List<ProductCardContent.KeyValueParam> listM184058b = onShoppingLoadSharedUI != null ? onShoppingLoadSharedUI.m184058b() : null;
                ProductShoppingCriteriaInput productShoppingCriteriaInputM63531g = C21629c.m63531g((listM184058b == null || (keyValueParam = (ProductCardContent.KeyValueParam) CollectionsKt.firstOrNull(listM184058b)) == null) ? null : keyValueParam.getValue());
                if (productShoppingCriteriaInputM63531g != null) {
                    final C21634h c21634h = C21634h.this;
                    final InterfaceC53449i1<String> interfaceC53449i1 = this.f74820e;
                    final InterfaceC53449i1<String> interfaceC53449i12 = this.f74821f;
                    ProductCardContent.OnShoppingLoadSharedUI onShoppingLoadSharedUI2 = content.getProductCardContent().getContent().getOnShoppingLoadSharedUI();
                    String componentName = onShoppingLoadSharedUI2 != null ? onShoppingLoadSharedUI2.getComponentName() : null;
                    interfaceC3048a.mo12271u(213693171);
                    if (componentName != null) {
                        interfaceC3048a.mo12271u(-2039834445);
                        boolean zMo12268t = interfaceC3048a.mo12268t(productShoppingCriteriaInputM63531g);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = C53513x2.m167685f(new LodgingPropertiesInputState(null, null, productShoppingCriteriaInputM63531g, null, null, null, null, 123, null), null, 2, null);
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O;
                        interfaceC3048a.mo12262r();
                        C0709j1 c0709j1M2290a = C0712k1.m2290a(C7980y0.m32911a(productShoppingCriteriaInputM63531g.getPrimarySearchCriteria()), String.valueOf(productShoppingCriteriaInputM63531g.hashCode()), null, null, interfaceC3048a, 0, 12);
                        c0709j1M2290a.m2234K4(true);
                        c0709j1M2290a.m2216A4(false);
                        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                        interfaceC3048a.mo12271u(-2039808199);
                        boolean zMo12268t2 = interfaceC3048a.mo12268t(productShoppingCriteriaInputM63531g);
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            Resources resources = context.getResources();
                            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                            objMo12199O2 = C21635i.m63549b(resources, c0709j1M2290a);
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        PropertyMapConfiguration propertyMapConfiguration = (PropertyMapConfiguration) objMo12199O2;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-2039793752);
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O3 == companion.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: dd2.f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C21634h.a.m63545i(((Integer) obj).intValue());
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O3);
                        }
                        Function1 function1 = (Function1) objMo12199O3;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-2039791500);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(c21634h);
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: dd2.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C21634h.a.m63546k(c21634h, interfaceC53449i1, interfaceC53449i12, (InterfaceC0701h) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a.mo12262r();
                        C0695f.m2172d(null, interfaceC53449i13, null, null, propertyMapConfiguration, c0709j1M2290a, false, function1, (Function1) objMo12199O4, null, interfaceC3048a, 12582912, 589);
                    }
                    interfaceC3048a.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(LodgingCard.Content content, lp0 lp0Var, InterfaceC3048a interfaceC3048a, Integer num) {
            m63547h(content, lp0Var, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21634h(List<LodgingCard.Content> list, @NotNull Function1<? super AbstractC7918j1, Unit> interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.contents = list;
        this.interaction = interaction;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public LodgingCard.Content mo63541e(String contentId) {
        List<LodgingCard.Content> list = this.contents;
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
            if (Intrinsics.m123810e(((LodgingCard.Content) next).getProductCardContent().getContentId(), contentId)) {
                obj = next;
                break;
            }
        }
        return (LodgingCard.Content) obj;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public String mo63540c(@NotNull LodgingCard.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        m63538R(contentData);
        return null;
    }

    @Override // ql2.InterfaceC62621b
    @NotNull
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public String mo63542f(@NotNull LodgingCard.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        m63538R(contentData);
        return "";
    }

    /* renamed from: R */
    public final boolean m63538R(LodgingCard.Content content) {
        ProductCardContent.OnShoppingLoadSharedUI onShoppingLoadSharedUI = content.getProductCardContent().getContent().getOnShoppingLoadSharedUI();
        return Intrinsics.m123810e(onShoppingLoadSharedUI != null ? onShoppingLoadSharedUI.getComponentName() : null, "DynamicSearchMap");
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: b */
    public void mo63539b(@NotNull InterfaceC62620a actionPattern, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionPattern, "actionPattern");
        interfaceC3048a.mo12271u(-531451197);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-531451197, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.action.PropertyCardContentProvider.Content (PropertyCardContentProvider.kt:63)");
        }
        interfaceC3048a.mo12271u(-2088133346);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-2088130146);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        m194925B(interfaceC74590v, (String) interfaceC53449i1.getValue(), (String) interfaceC53449i12.getValue(), C76975c.m241308e(949151337, true, new a(interfaceC53449i1, interfaceC53449i12), interfaceC3048a, 54), interfaceC3048a, ((i14 >> 3) & 14) | 3072 | ((i14 << 6) & 57344), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
