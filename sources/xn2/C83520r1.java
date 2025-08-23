package xn2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import du3.C23268a;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import j30.TravellerSearchQuery;
import ke.ClickStreamEventFragment;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l30.HighlightedText;
import l30.ReviewSummaryItems;
import md0.sn3;
import md0.tn3;
import rz2.C66903q;
import sn2.AbstractC69419a;
import tn2.C73786d;
import tn2.C73787e;
import tz2.AbstractC74583o;
import vn2.AbstractC78111b;
import xv3.InterfaceC84103o0;

/* compiled from: TravelerQAReviewsSection.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aX\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lvn2/b;", "state", "Lj30/b$d;", "overlayData", "Landroidx/compose/ui/Modifier;", "modifier", "", "isNativePLVC", "Lkotlin/Function1;", "Lsn2/a;", "Lkotlin/ParameterName;", "name", "event", "", "onEvent", "e", "(Lvn2/b;Lj30/b$d;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "g", "(Lj30/b$d;Landroidx/compose/runtime/a;I)V", "Ll30/k0;", "item", "k", "(Ll30/k0;Landroidx/compose/runtime/a;I)V", "i", "(Landroidx/compose/ui/Modifier;Ll30/k0;Landroidx/compose/runtime/a;II)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lge/n7$a;", "n", "(Ljava/lang/String;)Lge/n7$a;", "m", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn2.r1 */
/* loaded from: classes2.dex */
public final class C83520r1 {

    /* compiled from: TravelerQAReviewsSection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAReviewsSectionKt$TravelerQAOverlayReviewsSection$1$1", m123675f = "TravelerQAReviewsSection.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xn2.r1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344363d;

        /* renamed from: e */
        public final /* synthetic */ ClickStreamEventFragment f344364e;

        /* renamed from: f */
        public final /* synthetic */ int f344365f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC69419a, Unit> f344366g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ClickStreamEventFragment clickStreamEventFragment, int i14, Function1<? super AbstractC69419a, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f344364e = clickStreamEventFragment;
            this.f344365f = i14;
            this.f344366g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f344364e, this.f344365f, this.f344366g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f344363d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClickStreamEventFragment clickStreamEventFragment = this.f344364e;
            if (clickStreamEventFragment != null) {
                int i14 = this.f344365f;
                Function1<AbstractC69419a, Unit> function1 = this.f344366g;
                if (i14 != 0) {
                    function1.invoke(new AbstractC69419a.d(clickStreamEventFragment, i14));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263222e(@org.jetbrains.annotations.NotNull final vn2.AbstractC78111b r27, j30.TravellerSearchQuery.Data r28, androidx.compose.p019ui.Modifier r29, boolean r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super sn2.AbstractC69419a, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1087
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83520r1.m263222e(vn2.b, j30.b$d, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m263223f(AbstractC78111b abstractC78111b, TravellerSearchQuery.Data data, Modifier modifier, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263222e(abstractC78111b, data, modifier, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m263224g(final TravellerSearchQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1621687024);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1621687024, i15, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayReviewsSectionDescription (TravelerQAReviewsSection.kt:175)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TravelerQAReviewsSectionDescription");
            String strM232652f = C73786d.m232652f(data);
            if (strM232652f == null) {
                strM232652f = "";
            }
            C83473c.m263084b(modifierM15206a, false, C73786d.m232651e(data), strM232652f, Integer.MAX_VALUE, interfaceC3048aMo12172C, 24582, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83520r1.m263225h(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m263225h(TravellerSearchQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263224g(data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m263226i(final Modifier modifier, final ReviewSummaryItems reviewSummaryItems, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-10899311);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(reviewSummaryItems) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-10899311, i16, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAReviewItemFooter (TravelerQAReviewsSection.kt:207)");
            }
            String strM232662f = reviewSummaryItems != null ? C73787e.m232662f(reviewSummaryItems) : null;
            if (strM232662f != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(modifier, InterfaceC3070c.INSTANCE.m12798a(), false, 2, null), "TravelerQAReviewsSectionItemFooter");
                EgdsSpannableText.Content contentM263231n = m263231n(strM232662f);
                String strM232663g = C73787e.m232663g(reviewSummaryItems);
                if (strM232663g == null) {
                    strM232663g = "";
                }
                C9098x.m35887w(new EgdsSpannableText(C41063f.m123530q(contentM263231n, m263230m(" " + strM232663g)), C41063f.m123527n(), ""), modifierM15206a, null, null, null, null, null, interfaceC3048aMo12172C, 0, 124);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83520r1.m263227j(modifier, reviewSummaryItems, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m263227j(Modifier modifier, ReviewSummaryItems reviewSummaryItems, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263226i(modifier, reviewSummaryItems, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m263228k(final ReviewSummaryItems reviewSummaryItems, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48128C5;
        String text;
        ReviewSummaryItems.HighlightedText highlightedText;
        HighlightedText highlightedText2;
        ReviewSummaryItems.HighlightedText highlightedText3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-609708470);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(reviewSummaryItems) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-609708470, i15, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAReviewsItem (TravelerQAReviewsSection.kt:185)");
            }
            if (C6738a.m29132b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(538461503);
                fM48128C5 = C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(538503167);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            float f14 = fM48128C5;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion, "TravelerQAReviewsSectionItems"), 0.0f, 0.0f, 0.0f, f14, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            HighlightedText highlightedText4 = (reviewSummaryItems == null || (highlightedText3 = reviewSummaryItems.getHighlightedText()) == null) ? null : highlightedText3.getHighlightedText();
            if (reviewSummaryItems == null || (highlightedText = reviewSummaryItems.getHighlightedText()) == null || (highlightedText2 = highlightedText.getHighlightedText()) == null || (text = highlightedText2.getText()) == null) {
                text = "";
            }
            C83473c.m263084b(null, false, highlightedText4, text, Integer.MAX_VALUE, interfaceC3048aMo12172C, 24576, 3);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            m263226i(null, reviewSummaryItems, interfaceC3048aMo12172C, (i15 << 3) & 112, 1);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83520r1.m263229l(reviewSummaryItems, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m263229l(ReviewSummaryItems reviewSummaryItems, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263228k(reviewSummaryItems, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final EgdsSpannableText.Content m263230m(String str) {
        return new EgdsSpannableText.Content("", null, null, new EgdsPlainText(str, null), null, null, null, null, null);
    }

    /* renamed from: n */
    public static final EgdsSpannableText.Content m263231n(String str) {
        return new EgdsSpannableText.Content("", null, null, null, null, new EgdsStylizedText(str, sn3.f200935l, tn3.f201664g, "font__size__300"), null, null, null);
    }
}
