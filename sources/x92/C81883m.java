package x92;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nu.InsurtechExperienceDialogTrigger;
import nu.InsurtechIconListItem;
import nu.InsurtechShoppingModuleFooter;
import nu.InsurtechShoppingModuleSelectionFooter;
import nu.InsurtechTextList;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurancePricePresentation;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechBenefitSection;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechGraphicStylizedText;
import p390ku.InsurtechModuleHeading;
import p390ku.InsurtechPrimaryButtonFragment;
import p390ku.InsurtechProductSelectAction;
import p390ku.InsurtechSelectionSection;
import p607t1.C71326e;
import p653uu.PostPurchaseInsurtechShoppingQuery;
import p716wu.InsurtechShoppingOffersFragment;
import p716wu.PostPurchaseInsurtechShoppingModule;
import pc3.EnumC59867a;
import qq1.C62919e0;
import qq1.C62931l;
import qr1.C62963h;
import t92.C71932b;
import tc3.EnumC72105i;
import x92.C81883m;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import y82.C85037m0;
import y92.C85122f;

/* compiled from: InsurtechShoppingOffersCarousel.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\\\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001ad\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aZ\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010\"\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0003¢\u0006\u0004\b\"\u0010#\u001a!\u0010(\u001a\u00020\r2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020&H\u0003¢\u0006\u0004\b,\u0010-\u001a`\u00100\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b0\u00101\u001aP\u00104\u001a\u00020\r2\u0006\u00103\u001a\u0002022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b4\u00105\u001aD\u00106\u001a\u00020\r2\u0006\u0010/\u001a\u00020.2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b6\u00107\u001aD\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u0002082\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Lwu/b0;", "carouselData", "Landroidx/compose/ui/Modifier;", "modifier", "", "selectedProductId", "Luu/b$i;", "pageLevelInfo", "Lkotlin/Function1;", "Lku/t5;", "Lkotlin/ParameterName;", "name", "action", "", "onSelectButtonClicked", "D", "(Lwu/b0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Luu/b$i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lwu/o0;", "data", "", "minHeight", "q", "(Lwu/o0;Ljava/lang/String;Landroidx/compose/ui/Modifier;ILuu/b$i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "s", "(Lwu/o0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Luu/b$i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lku/x3;", "insurtechModuleHeading", "Lku/e;", "pricePresentation", "B", "(Lku/x3;Lku/e;Landroidx/compose/runtime/a;II)V", "", "Lwu/o0$a;", "contentList", "u", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lku/u0;", "insurtechBenefitSectionFragmentSelections", "", "isFromDialog", "F", "(Lku/u0;ZLandroidx/compose/runtime/a;II)V", "Lnu/g0;", "insurtechIconListItem", "H", "(Lnu/g0;ZLandroidx/compose/runtime/a;I)V", "Lnu/v2;", "insurtechShoppingModuleFooter", "o", "(Ljava/util/List;Lnu/v2;Ljava/lang/String;Luu/b$i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lnu/b0;", "dialogTrigger", "m", "(Lnu/b0;Ljava/lang/String;Luu/b$i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "w", "(Lnu/v2;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lku/a8;", "insurtechSelectionSection", "y", "(Lku/a8;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x92.m */
/* loaded from: classes19.dex */
public final class C81883m {

    /* compiled from: InsurtechShoppingOffersCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x92.m$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PostPurchaseInsurtechShoppingModule f338681d;

        /* renamed from: e */
        public final /* synthetic */ String f338682e;

        /* renamed from: f */
        public final /* synthetic */ PostPurchaseInsurtechShoppingQuery.PageLevelInfo f338683f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InsurtechProductSelectAction, Unit> f338684g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(PostPurchaseInsurtechShoppingModule postPurchaseInsurtechShoppingModule, String str, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1<? super InsurtechProductSelectAction, Unit> function1) {
            this.f338681d = postPurchaseInsurtechShoppingModule;
            this.f338682e = str;
            this.f338683f = pageLevelInfo;
            this.f338684g = function1;
        }

        /* renamed from: a */
        public final void m259324a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1995001058, i14, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.InsurtechShoppingCard.<anonymous> (InsurtechShoppingOffersCarousel.kt:148)");
            }
            C81883m.m259316s(this.f338681d, C1998d1.m7347j(Modifier.INSTANCE, paddingValues), this.f338682e, this.f338683f, this.f338684g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m259324a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechShoppingOffersCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x92.m$b */
    public static final class b implements Function5<Integer, Integer, Function0<? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InsurtechShoppingOffersFragment.Item> f338685d;

        /* renamed from: e */
        public final /* synthetic */ String f338686e;

        /* renamed from: f */
        public final /* synthetic */ PostPurchaseInsurtechShoppingQuery.PageLevelInfo f338687f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InsurtechProductSelectAction, Unit> f338688g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<InsurtechShoppingOffersFragment.Item> list, String str, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1<? super InsurtechProductSelectAction, Unit> function1) {
            this.f338685d = list;
            this.f338686e = str;
            this.f338687f = pageLevelInfo;
            this.f338688g = function1;
        }

        /* renamed from: h */
        public static final Unit m259326h(Function0 function0, Function1 function1, InsurtechProductSelectAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            function0.invoke();
            function1.invoke(action);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m259327g(int i14, int i15, final Function0<Unit> cardFocus, InterfaceC3048a interfaceC3048a, int i16) {
            int i17;
            Intrinsics.checkNotNullParameter(cardFocus, "cardFocus");
            if ((i16 & 6) == 0) {
                i17 = (interfaceC3048a.mo12283y(i14) ? 4 : 2) | i16;
            } else {
                i17 = i16;
            }
            if ((i16 & 48) == 0) {
                i17 |= interfaceC3048a.mo12283y(i15) ? 32 : 16;
            }
            if ((i16 & 384) == 0) {
                i17 |= interfaceC3048a.mo12203Q(cardFocus) ? 256 : 128;
            }
            if ((i17 & 1171) == 1170 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1996266393, i17, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.InsurtechShoppingOffersCarousel.<anonymous> (InsurtechShoppingOffersCarousel.kt:112)");
            }
            InsurtechShoppingOffersFragment.OnInsurtechShoppingModule onInsurtechShoppingModule = this.f338685d.get(i14).getOnInsurtechShoppingModule();
            PostPurchaseInsurtechShoppingModule postPurchaseInsurtechShoppingModule = onInsurtechShoppingModule != null ? onInsurtechShoppingModule.getPostPurchaseInsurtechShoppingModule() : null;
            if (postPurchaseInsurtechShoppingModule != null) {
                PostPurchaseInsurtechShoppingModule postPurchaseInsurtechShoppingModule2 = postPurchaseInsurtechShoppingModule;
                String str = this.f338686e;
                PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo = this.f338687f;
                final Function1<InsurtechProductSelectAction, Unit> function1 = this.f338688g;
                interfaceC3048a.mo12271u(1186608609);
                boolean zMo12268t = ((i17 & 896) == 256) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: x92.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C81883m.b.m259326h(cardFocus, function1, (InsurtechProductSelectAction) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C81883m.m259314q(postPurchaseInsurtechShoppingModule2, str, null, i15, pageLevelInfo, (Function1) objMo12199O, interfaceC3048a, (i17 << 6) & 7168, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Function0<? extends Unit> function0, InterfaceC3048a interfaceC3048a, Integer num3) {
            m259327g(num.intValue(), num2.intValue(), function0, interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m259287A(InsurtechSelectionSection insurtechSelectionSection, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m259322y(insurtechSelectionSection, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259288B(final p390ku.InsurtechModuleHeading r22, p390ku.InsurancePricePresentation r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x92.C81883m.m259288B(ku.x3, ku.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m259289C(InsurtechModuleHeading insurtechModuleHeading, InsurancePricePresentation insurancePricePresentation, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259288B(insurtechModuleHeading, insurancePricePresentation, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259290D(@org.jetbrains.annotations.NotNull final p716wu.InsurtechShoppingOffersFragment r16, androidx.compose.p019ui.Modifier r17, java.lang.String r18, p653uu.PostPurchaseInsurtechShoppingQuery.PageLevelInfo r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x92.C81883m.m259290D(wu.b0, androidx.compose.ui.Modifier, java.lang.String, uu.b$i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m259291E(InsurtechShoppingOffersFragment insurtechShoppingOffersFragment, Modifier modifier, String str, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259290D(insurtechShoppingOffersFragment, modifier, str, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m259292F(@NotNull final InsurtechBenefitSection insurtechBenefitSectionFragmentSelections, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(insurtechBenefitSectionFragmentSelections, "insurtechBenefitSectionFragmentSelections");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-653831880);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(insurtechBenefitSectionFragmentSelections) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            int i18 = 0;
            if (i17 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-653831880, i16, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.PostPurchaseBenefitSection (InsurtechShoppingOffersCarousel.kt:229)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Post Purchase Benefit Section");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-885444317);
            interfaceC3048aMo12172C.mo12271u(-885442932);
            if (!insurtechBenefitSectionFragmentSelections.getList().getInsurtechTextList().m175038a().isEmpty()) {
                for (Object obj : insurtechBenefitSectionFragmentSelections.getList().getInsurtechTextList().m175038a()) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        C41063f.m123537x();
                    }
                    InsurtechIconListItem insurtechIconListItem = ((InsurtechTextList.Item) obj).getInsurtechIconListItem();
                    interfaceC3048aMo12172C.mo12271u(-2136250517);
                    if (insurtechIconListItem != null) {
                        m259294H(insurtechIconListItem, z14, interfaceC3048aMo12172C, i16 & 112);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i18 = i19;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C81883m.m259293G(insurtechBenefitSectionFragmentSelections, z14, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m259293G(InsurtechBenefitSection insurtechBenefitSection, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259292F(insurtechBenefitSection, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m259294H(final InsurtechIconListItem insurtechIconListItem, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2039693520);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechIconListItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2039693520, i15, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.PostPurchaseBenefitSectionCoverageListElement (InsurtechShoppingOffersCarousel.kt:253)");
            }
            String subLabel = insurtechIconListItem.getSubLabel();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i17));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Integer numM195972m = C62963h.m195972m(insurtechIconListItem.getIcon().getIcon().getId(), "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12271u(-1521265662);
            if (numM195972m == null) {
                str = subLabel;
                i16 = 0;
            } else {
                str = subLabel;
                i16 = 0;
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), EnumC59867a.f237976g, null, null, null, interfaceC3048aMo12172C, 48, 28);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1315678742);
            if (insurtechIconListItem.getLabel().length() > 0) {
                C62931l.m195906b(null, new EgdsHeading(insurtechIconListItem.getLabel(), null), null, um0.f202306m, 0, interfaceC3048aMo12172C, 3072, 21);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1315687284);
            if (z14) {
                C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i16);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1315690954);
            if (str != null && str.length() != 0) {
                C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81883m.m259295I(insurtechIconListItem, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m259295I(InsurtechIconListItem insurtechIconListItem, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m259294H(insurtechIconListItem, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259310m(final nu.InsurtechExperienceDialogTrigger r25, final java.lang.String r26, p653uu.PostPurchaseInsurtechShoppingQuery.PageLevelInfo r27, final kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x92.C81883m.m259310m(nu.b0, java.lang.String, uu.b$i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m259311n(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, String str, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259310m(insurtechExperienceDialogTrigger, str, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a2  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259312o(final java.util.List<p716wu.PostPurchaseInsurtechShoppingModule.Content> r16, final nu.InsurtechShoppingModuleFooter r17, java.lang.String r18, p653uu.PostPurchaseInsurtechShoppingQuery.PageLevelInfo r19, kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x92.C81883m.m259312o(java.util.List, nu.v2, java.lang.String, uu.b$i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m259313p(List list, InsurtechShoppingModuleFooter insurtechShoppingModuleFooter, String str, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259312o(list, insurtechShoppingModuleFooter, str, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259314q(final p716wu.PostPurchaseInsurtechShoppingModule r23, final java.lang.String r24, androidx.compose.p019ui.Modifier r25, int r26, p653uu.PostPurchaseInsurtechShoppingQuery.PageLevelInfo r27, final kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x92.C81883m.m259314q(wu.o0, java.lang.String, androidx.compose.ui.Modifier, int, uu.b$i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m259315r(PostPurchaseInsurtechShoppingModule postPurchaseInsurtechShoppingModule, String str, Modifier modifier, int i14, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m259314q(postPurchaseInsurtechShoppingModule, str, modifier, i14, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259316s(p716wu.PostPurchaseInsurtechShoppingModule r20, androidx.compose.p019ui.Modifier r21, final java.lang.String r22, p653uu.PostPurchaseInsurtechShoppingQuery.PageLevelInfo r23, final kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x92.C81883m.m259316s(wu.o0, androidx.compose.ui.Modifier, java.lang.String, uu.b$i, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m259317t(PostPurchaseInsurtechShoppingModule postPurchaseInsurtechShoppingModule, Modifier modifier, String str, PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259316s(postPurchaseInsurtechShoppingModule, modifier, str, pageLevelInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m259318u(final List<PostPurchaseInsurtechShoppingModule.Content> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1741076983);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1741076983, i15, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.InsurtechShoppingContentSection (InsurtechShoppingOffersCarousel.kt:213)");
            }
            if (!list.isEmpty()) {
                Iterator<PostPurchaseInsurtechShoppingModule.Content> it = list.iterator();
                while (it.hasNext()) {
                    InsurtechBenefitSection insurtechBenefitSection = it.next().getOnInsurtechShoppingModuleSection().getInsurtechBenefitSection();
                    interfaceC3048aMo12172C.mo12271u(2081149367);
                    if (insurtechBenefitSection != null) {
                        m259292F(insurtechBenefitSection, false, interfaceC3048aMo12172C, 0, 2);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81883m.m259319v(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m259319v(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m259318u(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m259320w(final InsurtechShoppingModuleFooter insurtechShoppingModuleFooter, final String str, final Function1<? super InsurtechProductSelectAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<InsurtechShoppingModuleSelectionFooter.Content> listM174967a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-157551797);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechShoppingModuleFooter) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-157551797, i16, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.InsurtechShoppingFooterSection (InsurtechShoppingOffersCarousel.kt:351)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "InsuranceShoppingFooterSection");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(modifierM15206a, companion2.m12798a(), false, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18452r.m46347a(C1998d1.m7350m(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), interfaceC3048aMo12172C, 0);
            InsurtechShoppingModuleSelectionFooter insurtechShoppingModuleSelectionFooter = insurtechShoppingModuleFooter.getInsurtechShoppingModuleSelectionFooter();
            InsurtechShoppingModuleSelectionFooter.Content content = (insurtechShoppingModuleSelectionFooter == null || (listM174967a = insurtechShoppingModuleSelectionFooter.m174967a()) == null) ? null : (InsurtechShoppingModuleSelectionFooter.Content) CollectionsKt.firstOrNull(listM174967a);
            interfaceC3048aMo12172C.mo12271u(1944992555);
            if (content != null) {
                C85122f.m267631b(content.getInsurtechTextWrapperElement(), null, EnumC72105i.f289075f, interfaceC3048aMo12172C, 384, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            InsurtechShoppingModuleSelectionFooter insurtechShoppingModuleSelectionFooter2 = insurtechShoppingModuleFooter.getInsurtechShoppingModuleSelectionFooter();
            InsurtechShoppingModuleSelectionFooter.SelectionSection selectionSection = insurtechShoppingModuleSelectionFooter2 != null ? insurtechShoppingModuleSelectionFooter2.getSelectionSection() : null;
            interfaceC3048aMo12172C.mo12271u(1945003087);
            if (selectionSection != null) {
                m259322y(selectionSection.getInsurtechSelectionSection(), str, function1, interfaceC3048aMo12172C, i16 & 1008);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81883m.m259321x(insurtechShoppingModuleFooter, str, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m259321x(InsurtechShoppingModuleFooter insurtechShoppingModuleFooter, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m259320w(insurtechShoppingModuleFooter, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m259322y(final InsurtechSelectionSection insurtechSelectionSection, final String str, Function1<? super InsurtechProductSelectAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment;
        InsurtechPrimaryButtonFragment.ButtonAction buttonAction;
        InsurtechActionFragment insurtechActionFragment;
        final Function1<? super InsurtechProductSelectAction, Unit> function12 = function1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1741189547);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechSelectionSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1741189547, i16, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.InsurtechShoppingFooterView (InsurtechShoppingOffersCarousel.kt:382)");
            }
            InsurtechButtonFragment insurtechButtonFragment = insurtechSelectionSection.getClickableElement().getInsurtechButtonFragment();
            final InsurtechProductSelectAction insurtechProductSelectAction = (insurtechButtonFragment == null || (insurtechPrimaryButtonFragment = insurtechButtonFragment.getInsurtechPrimaryButtonFragment()) == null || (buttonAction = insurtechPrimaryButtonFragment.getButtonAction()) == null || (insurtechActionFragment = buttonAction.getInsurtechActionFragment()) == null) ? null : insurtechActionFragment.getInsurtechProductSelectAction();
            String id4 = insurtechProductSelectAction != null ? insurtechProductSelectAction.getId() : null;
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "InsuranceShoppingFooterView");
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
            String str2 = id4;
            Modifier modifierM7573h = C2043r1.m7573h(modifierM7352o, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C85037m0.m267430b(insurtechSelectionSection.getPrice().getInsurancePricePresentation(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), new AbstractC52073a.a(null, null, 0, null, 15, null), null, true, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 24576 | (AbstractC52073a.a.f208125f << 6), 8);
            InterfaceC3070c interfaceC3070cM12802e = companion.m12802e();
            Modifier modifierM7574i = C2043r1.m7574i(companion2, c18518c.m48477u5(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (str == null || !Intrinsics.m123810e(str, str2)) {
                interfaceC3048aMo12172C.mo12271u(-904259830);
                InsurtechButtonFragment insurtechButtonFragment2 = insurtechSelectionSection.getClickableElement().getInsurtechButtonFragment();
                InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment2 = insurtechButtonFragment2 != null ? insurtechButtonFragment2.getInsurtechPrimaryButtonFragment() : null;
                if (insurtechPrimaryButtonFragment2 == null) {
                    function12 = function1;
                } else {
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, insurtechPrimaryButtonFragment2.getButton().getUiPrimaryButtonFragment().getOnEGDSButton().getEgdsButtonFragment().getPrimary(), false, false, false, null, 122, null);
                    Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "Insurtech Shopping Footer Select Button");
                    interfaceC3048aMo12172C.mo12271u(644166181);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(insurtechProductSelectAction) | ((i16 & 896) == 256);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        function12 = function1;
                        objMo12199O = new Function0() { // from class: x92.j
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C81883m.m259323z(insurtechProductSelectAction, function12);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    } else {
                        function12 = function1;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a2, null, interfaceC3048aMo12172C, 384, 8);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-904766494);
                InsurtechSelectionSection.SelectedText selectedText = insurtechSelectionSection.getSelectedText();
                InsurtechGraphicStylizedText insurtechGraphicStylizedText = selectedText != null ? selectedText.getInsurtechGraphicStylizedText() : null;
                if (insurtechGraphicStylizedText != null) {
                    InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i17)), companion.m12806i(), interfaceC3048aMo12172C, 48);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
                    Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                    C71932b.m224511b(insurtechGraphicStylizedText.getGrapic().getInsurtechUIGraphic(), null, interfaceC3048aMo12172C, 0, 2);
                    C62919e0.m195855b(null, insurtechGraphicStylizedText.getStylizedText().getEgdsStylizedText(), 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                function12 = function1;
            }
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81883m.m259287A(insurtechSelectionSection, str, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m259323z(InsurtechProductSelectAction insurtechProductSelectAction, Function1 function1) {
        if (insurtechProductSelectAction != null) {
            function1.invoke(insurtechProductSelectAction);
        }
        return Unit.f159932a;
    }
}
