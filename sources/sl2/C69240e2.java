package sl2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import b22.C5886h;
import b22.InterfaceC5881c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import mo.RandomAccessOneQuery;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContentElement;
import p214em.ShoppingProductContentElementGroup;
import p214em.ShoppingProductContentSection;
import p214em.ShoppingProductContentSectionGroupContainer;
import p214em.ShoppingProductContentSubSection;
import sl2.AbstractC69301z;
import uz2.AbstractC76863d;

/* compiled from: ShoppingProductContentSubSection.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0081\u0001\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001aI\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001ak\u0010(\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u001e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\b2\u001e\u0010'\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110&H\u0001¢\u0006\u0004\b(\u0010)\u001a=\u00100\u001a\u00020\u00112\u0012\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00110.H\u0007¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/jx2;", "productIdentifierInput", "Lem/t1$d;", "subSection", "", "hasTabsContent", "", "selectedTabIndex", "isNativePLVCEnabled", "Lkotlin/Pair;", "", "ugcState", "alternateIconRequired", "Lkotlin/Function1;", "Lsl2/z;", "", "interaction", "m", "(Landroidx/compose/ui/Modifier;Lmd0/jx2;Lem/t1$d;ZIZLkotlin/Pair;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lem/z0;", "elementData", "q", "(Landroidx/compose/ui/Modifier;Lem/z0;ZIZZLandroidx/compose/runtime/a;II)V", "Lem/z1;", "contentData", "isDialogContent", "k", "(Lem/z1;ZZILandroidx/compose/runtime/a;II)V", "T", "", "items", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", LayoutGridElement.JSON_PROPERTY_COLUMNS, "Lkotlin/Function3;", "itemContent", "i", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;ILkotlin/jvm/functions/Function5;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lmo/a$b;", "ugcResponseState", "Lkotlin/Function0;", "onLinkClicked", "s", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sl2.e2 */
/* loaded from: classes2.dex */
public final class C69240e2 {

    /* compiled from: ShoppingProductContentSubSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sl2.e2$a */
    public static final class a implements Function5<ShoppingProductContentSubSection.Element, Modifier, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f277537d;

        /* renamed from: e */
        public final /* synthetic */ int f277538e;

        /* renamed from: f */
        public final /* synthetic */ boolean f277539f;

        /* renamed from: g */
        public final /* synthetic */ boolean f277540g;

        public a(boolean z14, int i14, boolean z15, boolean z16) {
            this.f277537d = z14;
            this.f277538e = i14;
            this.f277539f = z15;
            this.f277540g = z16;
        }

        /* renamed from: a */
        public final void m216357a(ShoppingProductContentSubSection.Element element, Modifier itemModifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(itemModifier, "itemModifier");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1836982003, i15, -1, "com.eg.shareduicomponents.product.common.ShoppingProductContentSubSection.<anonymous>.<anonymous> (ShoppingProductContentSubSection.kt:100)");
            }
            C69240e2.m216352q(itemModifier, element.getShoppingProductContentElementGroup(), this.f277537d, this.f277538e, this.f277539f, this.f277540g, interfaceC3048a, (i15 >> 3) & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(ShoppingProductContentSubSection.Element element, Modifier modifier, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m216357a(element, modifier, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingProductContentSubSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sl2.e2$b */
    public static final class b implements Function5<ShoppingProductContentElementGroup.Element, Modifier, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f277541d;

        /* renamed from: e */
        public final /* synthetic */ boolean f277542e;

        /* renamed from: f */
        public final /* synthetic */ boolean f277543f;

        public b(boolean z14, boolean z15, boolean z16) {
            this.f277541d = z14;
            this.f277542e = z15;
            this.f277543f = z16;
        }

        /* renamed from: a */
        public final void m216358a(ShoppingProductContentElementGroup.Element element, Modifier itemModifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(itemModifier, "itemModifier");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1101873582, i15, -1, "com.eg.shareduicomponents.product.common.ShoppingProductContentSubSectionElement.<anonymous> (ShoppingProductContentSubSection.kt:135)");
            }
            ShoppingProductContentElement.OnShoppingProductContent onShoppingProductContent = element.getShoppingProductContentElement().getOnShoppingProductContent();
            C69287u0.m216420u(itemModifier, onShoppingProductContent != null ? onShoppingProductContent.getShoppingProductContent() : null, this.f277541d, this.f277542e, this.f277543f, null, interfaceC3048a, (i15 >> 3) & 14, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(ShoppingProductContentElementGroup.Element element, Modifier modifier, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m216358a(element, modifier, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingProductContentSubSection.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"sl2/e2$c", "Lb22/c;", "Lb22/b;", "action", "", "onAction", "(Lb22/b;)V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sl2.e2$c */
    public static final class c implements InterfaceC5881c {

        /* renamed from: a */
        public final /* synthetic */ Function0<Unit> f277544a;

        public c(Function0<Unit> function0) {
            this.f277544a = function0;
        }

        @Override // b22.InterfaceC5881c
        public void onAction(AbstractC5880b action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof AbstractC5880b.OnLinkClick) {
                this.f277544a.invoke();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0168  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m216344i(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final java.util.List<? extends T> r24, androidx.compose.foundation.layout.C2008g.m r25, androidx.compose.foundation.layout.C2008g.e r26, int r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function5<? super T, ? super androidx.compose.p019ui.Modifier, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69240e2.m216344i(androidx.compose.ui.Modifier, java.util.List, androidx.compose.foundation.layout.g$m, androidx.compose.foundation.layout.g$e, int, kotlin.jvm.functions.Function5, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m216345j(Modifier modifier, List list, C2008g.m mVar, C2008g.e eVar, int i14, Function5 function5, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m216344i(modifier, list, mVar, eVar, i14, function5, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0230  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216346k(@org.jetbrains.annotations.NotNull final p214em.ShoppingProductContentSectionGroupContainer r21, boolean r22, boolean r23, int r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69240e2.m216346k(em.z1, boolean, boolean, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m216347l(ShoppingProductContentSectionGroupContainer shoppingProductContentSectionGroupContainer, boolean z14, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m216346k(shoppingProductContentSectionGroupContainer, z14, z15, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216348m(androidx.compose.p019ui.Modifier r24, md0.ProductIdentifierInput r25, @org.jetbrains.annotations.NotNull final p214em.ShoppingProductContentSection.SubSection r26, boolean r27, int r28, boolean r29, kotlin.Pair<java.lang.Boolean, java.lang.String> r30, boolean r31, kotlin.jvm.functions.Function1<? super sl2.AbstractC69301z, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69240e2.m216348m(androidx.compose.ui.Modifier, md0.jx2, em.t1$d, boolean, int, boolean, kotlin.Pair, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m216349n(AbstractC69301z it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m216350o(Function1 function1) {
        function1.invoke(AbstractC69301z.c.f277747a);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m216351p(Modifier modifier, ProductIdentifierInput productIdentifierInput, ShoppingProductContentSection.SubSection subSection, boolean z14, int i14, boolean z15, Pair pair, boolean z16, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m216348m(modifier, productIdentifierInput, subSection, z14, i14, z15, pair, z16, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216352q(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final p214em.ShoppingProductContentElementGroup r18, boolean r19, int r20, boolean r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69240e2.m216352q(androidx.compose.ui.Modifier, em.z0, boolean, int, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m216353r(Modifier modifier, ShoppingProductContentElementGroup shoppingProductContentElementGroup, boolean z14, int i14, boolean z15, boolean z16, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m216352q(modifier, shoppingProductContentElementGroup, z14, i14, z15, z16, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m216354s(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> ugcResponseState, Modifier modifier, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(ugcResponseState, "ugcResponseState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1263718597);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(ugcResponseState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(748294803);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sl2.b2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69240e2.m216355t();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1263718597, i16, -1, "com.eg.shareduicomponents.product.common.UGCComponent (ShoppingProductContentSubSection.kt:230)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C5886h.m26539c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C69241f.f277545a.m216359a(), ugcResponseState, new c(function0), interfaceC3048aMo12172C, ((i16 << 6) & 896) | 54, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final Function0<Unit> function02 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sl2.c2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69240e2.m216356u(ugcResponseState, modifier2, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m216355t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m216356u(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216354s(interfaceC53426d3, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
