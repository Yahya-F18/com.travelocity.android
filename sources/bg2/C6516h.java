package bg2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import c02.ContentSizeConfig;
import du3.C23268a;
import fo.DiscoveryRecommendationsModuleQuery;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.DiscoveryRecommendationContextInput;
import md0.ProductIdentifierInput;
import okio.Segment;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import sy.PropertyPrice;
import t02.C71291s;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import zz1.DiscoveryCardsProperties;

/* compiled from: IntelligentRecommendationsCarousel.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aS\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aK\u0010\u001e\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006&²\u0006\f\u0010 \u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u0012\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\nX\u008a\u0084\u0002²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/jx2;", "productIdentifierInput", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "cardWidthAdjustBuffer", "Lmd0/u40;", "ctxInput", "Lvz2/e;", "batching", "k", "(Lmd0/jx2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;FLmd0/u40;Lvz2/e;Landroidx/compose/runtime/a;II)V", "Lmd0/xx1;", "lineOfBusinessDomain", "", "pageId", "Lmd0/ri0;", "s", "(Lmd0/jx2;Lmd0/xx1;Ljava/lang/String;)Lmd0/ri0;", "", "Ljo/y5$a;", "cardDataList", "Lc02/f;", "cardConfig", "baseWidth", "onWidthCalculated", "g", "(Ljava/util/List;Lc02/f;FLkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/a;II)V", "recommendationContextInput", "Luz2/d;", "Lfo/d$b;", "result", "Lzz1/w;", "cardsProperties", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bg2.h */
/* loaded from: classes19.dex */
public final class C6516h {

    /* compiled from: IntelligentRecommendationsCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bg2.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContentSizeConfig f34341d;

        /* renamed from: e */
        public final /* synthetic */ PropertyPrice f34342e;

        public a(ContentSizeConfig contentSizeConfig, PropertyPrice propertyPrice) {
            this.f34341d = contentSizeConfig;
            this.f34342e = propertyPrice;
        }

        /* renamed from: a */
        public final void m28350a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-755574952, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.pdpcarousel.CardWidthBasedOnPrice.<anonymous>.<anonymous>.<anonymous>.<anonymous> (IntelligentRecommendationsCarousel.kt:216)");
            }
            C71291s.m222963f(this.f34342e, "", this.f34341d.getAlignment(), null, null, null, null, null, null, null, null, null, null, false, null, null, interfaceC3048a, 48, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m28350a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: IntelligentRecommendationsCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.pdpcarousel.IntelligentRecommendationsCarouselKt$IntelligentRecommendationsCarousel$1$1$1", m123675f = "IntelligentRecommendationsCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bg2.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f34343d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<DiscoveryRecommendationsModuleQuery.Data> f34344e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryRecommendationsModuleQuery f34345f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<DiscoveryRecommendationsModuleQuery.Data> interfaceC0087n, DiscoveryRecommendationsModuleQuery discoveryRecommendationsModuleQuery, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f34344e = interfaceC0087n;
            this.f34345f = discoveryRecommendationsModuleQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f34344e, this.f34345f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f34343d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f34344e.mo242w(this.f34345f, EnumC81214a.f335355e, EnumC76865f.f311914f, false, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28337g(java.util.List<jo.DiscoveryItemsGroup.Card> r27, final c02.ContentSizeConfig r28, final float r29, final kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r30, float r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.C6516h.m28337g(java.util.List, c02.f, float, kotlin.jvm.functions.Function1, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final InterfaceC3324l0 m28338h(InterfaceC42755d interfaceC42755d, float f14, float f15, Function1 function1, ContentSizeConfig contentSizeConfig, PropertyPrice propertyPrice, InterfaceC3328m1 SubcomposeLayout, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
        function1.invoke(C42759h.m134760k(C42759h.m134762p(Math.max(C42759h.m134762p(interfaceC42755d.mo6764w(((InterfaceC3318j0) CollectionsKt.m123361v0(SubcomposeLayout.mo13950C0("price_slot", C76975c.m241306c(-755574952, true, new a(contentSizeConfig, propertyPrice))))).mo14089Y0(C42754c.m134740b(0, 0, 0, 0, 15, null)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) + f14), f15))));
        return InterfaceC3327m0.m14130T0(SubcomposeLayout, 0, 0, null, new Function1() { // from class: bg2.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6516h.m28339i((AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: i */
    public static final Unit m28339i(AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m28340j(List list, ContentSizeConfig contentSizeConfig, float f14, Function1 function1, float f15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28337g(list, contentSizeConfig, f14, function1, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28341k(@org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r39, androidx.compose.p019ui.Modifier r40, float r41, md0.ContextInput r42, vz2.AbstractC78634e r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.C6516h.m28341k(md0.jx2, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, float, md0.u40, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final DiscoveryRecommendationContextInput m28342l(InterfaceC53449i1<DiscoveryRecommendationContextInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final Unit m28343m(InterfaceC53449i1 interfaceC53449i1, C42759h c42759h) {
        DiscoveryCardsProperties discoveryCardsPropertiesM28346p = m28346p(interfaceC53449i1);
        m28347q(interfaceC53449i1, discoveryCardsPropertiesM28346p.m279663a((12287 & 1) != 0 ? discoveryCardsPropertiesM28346p.contentSize : null, (12287 & 2) != 0 ? discoveryCardsPropertiesM28346p.background : null, (12287 & 4) != 0 ? discoveryCardsPropertiesM28346p.border : null, (12287 & 8) != 0 ? discoveryCardsPropertiesM28346p.detailsListOrientation : null, (12287 & 16) != 0 ? discoveryCardsPropertiesM28346p.defaultAspectRatio : null, (12287 & 32) != 0 ? discoveryCardsPropertiesM28346p.shouldBeFullyVisibleForTracking : false, (12287 & 64) != 0 ? discoveryCardsPropertiesM28346p.screenBorderRatio : null, (12287 & 128) != 0 ? discoveryCardsPropertiesM28346p.reportOnNewRecomposition : false, (12287 & 256) != 0 ? discoveryCardsPropertiesM28346p.cardPaddingModifier : null, (12287 & 512) != 0 ? discoveryCardsPropertiesM28346p.shouldShowRatingAndPriceInSingleLine : false, (12287 & 1024) != 0 ? discoveryCardsPropertiesM28346p.guestRatingBadgeConfig : null, (12287 & 2048) != 0 ? discoveryCardsPropertiesM28346p.priceAlignment : null, (12287 & 4096) != 0 ? discoveryCardsPropertiesM28346p.fixedWidth : c42759h, (12287 & Segment.SIZE) != 0 ? discoveryCardsPropertiesM28346p.shouldFocusIndividualComponents : false));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m28344n(Function1 function1, AbstractC7318s it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> m28345o(InterfaceC53426d3<? extends AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: p */
    public static final DiscoveryCardsProperties m28346p(InterfaceC53449i1<DiscoveryCardsProperties> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final void m28347q(InterfaceC53449i1<DiscoveryCardsProperties> interfaceC53449i1, DiscoveryCardsProperties discoveryCardsProperties) {
        interfaceC53449i1.setValue(discoveryCardsProperties);
    }

    /* renamed from: r */
    public static final Unit m28348r(ProductIdentifierInput productIdentifierInput, Function1 function1, Modifier modifier, float f14, ContextInput contextInput, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28341k(productIdentifierInput, function1, modifier, f14, contextInput, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0114  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md0.DiscoveryRecommendationContextInput m28349s(@org.jetbrains.annotations.NotNull md0.ProductIdentifierInput r30, @org.jetbrains.annotations.NotNull md0.xx1 r31, @org.jetbrains.annotations.NotNull java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.C6516h.m28349s(md0.jx2, md0.xx1, java.lang.String):md0.ri0");
    }
}
