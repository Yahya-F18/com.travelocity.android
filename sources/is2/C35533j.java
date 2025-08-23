package is2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import android.content.res.Configuration;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import c02.AbstractC7318s;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import fo.DiscoveryRecommendationsModuleQuery;
import io.ably.lib.transport.Defaults;
import jo.DiscoveryCard;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryItemsGroup;
import js2.C37957e;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import md0.nh0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import s72.C68042r;
import tj0.ComponentContentReady;
import tj0.ComponentContentStart;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentRenderStart;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: TravelAdsCarouselContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aP\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006H\u0002¢\u0006\u0004\b \u0010!\u001a)\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010+\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b+\u0010,\u001a\u001f\u00101\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lmd0/jx2;", "productIdentifierInput", "Landroidx/compose/ui/Modifier;", "modifier", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lc02/s;", "Lkotlin/ParameterName;", "name", "interaction", "", "j", "(Lmd0/jx2;Landroidx/compose/ui/Modifier;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Luz2/d;", "Lfo/d$b;", "result", "Lmd0/nh0;", "contentSize", "p", "(Luz2/d;Landroidx/compose/ui/Modifier;Lmd0/nh0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Ljo/c3;", "data", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "y", "(Ltz2/v;Ljo/c3;Lmd0/vr0;)V", "Ljo/y5;", "discoveryItemsGroupData", "beaconCallback", "w", "(Lc02/s;Ltz2/v;Ljo/y5;Lkotlin/jvm/functions/Function1;)V", "Lmd0/u40;", "useContext", "", "isTabletMode", "Lfo/d;", Defaults.ABLY_VERSION_PARAM, "(Lmd0/u40;Lmd0/jx2;Z)Lfo/d;", "Ll2/h;", "internalPadding", "u", "(FLandroidx/compose/runtime/a;II)F", "Ltz2/u;", "telemetry", "", "additionalDataMessage", "x", "(Ltz2/u;Ljava/lang/String;)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: is2.j */
/* loaded from: classes2.dex */
public final class C35533j {

    /* compiled from: TravelAdsCarouselContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.traveladscarousel.TravelAdsCarouselContainerKt$TravelAdsCarousel$2$1$1", m123675f = "TravelAdsCarouselContainer.kt", m123676l = {89}, m123677m = "invokeSuspend")
    /* renamed from: is2.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135743d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<DiscoveryRecommendationsModuleQuery.Data> f135744e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryRecommendationsModuleQuery f135745f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC72640c0 f135746g;

        /* compiled from: TravelAdsCarouselContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: is2.j$a$a, reason: collision with other inner class name */
        public static final class C89809a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC72640c0 f135747d;

            public C89809a(InterfaceC72640c0 interfaceC72640c0) {
                this.f135747d = interfaceC72640c0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                InterfaceC72669x componentFailed;
                if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    componentFailed = new ComponentContentStart("", "SponsoredContentTravelAdsPdpCarousel", null, 4, null);
                } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                    componentFailed = new ComponentContentReady("", "SponsoredContentTravelAdsPdpCarousel", null, 4, null);
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    componentFailed = new ComponentFailed("", "SponsoredContentTravelAdsPdpCarousel", 0, ((AbstractC76863d.Error) abstractC76863d).getThrowable(), null, 20, null);
                }
                this.f135747d.trackEvent(componentFailed);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<DiscoveryRecommendationsModuleQuery.Data> interfaceC0087n, DiscoveryRecommendationsModuleQuery discoveryRecommendationsModuleQuery, InterfaceC72640c0 interfaceC72640c0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f135744e = interfaceC0087n;
            this.f135745f = discoveryRecommendationsModuleQuery;
            this.f135746g = interfaceC72640c0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f135744e, this.f135745f, this.f135746g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f135743d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0087n.a.m243a(this.f135744e, this.f135745f, null, null, false, 14, null);
                InterfaceC5605i0 state = this.f135744e.getState();
                C89809a c89809a = new C89809a(this.f135746g);
                this.f135743d = 1;
                if (state.collect(c89809a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelAdsCarouselContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: is2.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends DiscoveryRecommendationsModuleQuery.Data>>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0087n<DiscoveryRecommendationsModuleQuery.Data> f135748d;

        public b(InterfaceC0087n<DiscoveryRecommendationsModuleQuery.Data> interfaceC0087n) {
            this.f135748d = interfaceC0087n;
        }

        /* renamed from: a */
        public final InterfaceC5625s0<AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data>> m106098a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1402149731);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1402149731, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.traveladscarousel.TravelAdsCarousel.<anonymous>.<anonymous> (TravelAdsCarouselContainer.kt:102)");
            }
            InterfaceC5625s0 state = this.f135748d.getState();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return state;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC5625s0<? extends AbstractC76863d<? extends DiscoveryRecommendationsModuleQuery.Data>> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m106098a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: TravelAdsCarouselContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: is2.j$c */
    public static final class c implements Function3<AbstractC76863d<? extends DiscoveryRecommendationsModuleQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f135749d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC72640c0 f135750e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryRecommendationsModuleQuery f135751f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f135752g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f135753h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC72640c0 interfaceC72640c0, DiscoveryRecommendationsModuleQuery discoveryRecommendationsModuleQuery, Modifier modifier, Function1<? super AbstractC7318s, Unit> function1) {
            this.f135749d = interfaceC53449i1;
            this.f135750e = interfaceC72640c0;
            this.f135751f = discoveryRecommendationsModuleQuery;
            this.f135752g = modifier;
            this.f135753h = function1;
        }

        /* renamed from: a */
        public final void m106099a(AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1078274535, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.traveladscarousel.TravelAdsCarousel.<anonymous>.<anonymous> (TravelAdsCarouselContainer.kt:105)");
            }
            if (!this.f135749d.getValue().booleanValue()) {
                this.f135749d.setValue(Boolean.TRUE);
                this.f135750e.trackEvent(new ComponentRenderStart("", "SponsoredContentTravelAdsPdpCarousel", null, 4, null));
            }
            C35533j.m106087p(result, this.f135752g, this.f135751f.getCardContentSize(), this.f135753h, interfaceC3048a, AbstractC76863d.f311893d | (i14 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends DiscoveryRecommendationsModuleQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m106099a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c5 A[Catch: all -> 0x01b6, TryCatch #2 {all -> 0x01b6, blocks: (B:103:0x01b2, B:111:0x01c5, B:113:0x01f0, B:116:0x01ff, B:118:0x0219, B:119:0x0221, B:115:0x01f6), top: B:141:0x0190 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012f A[Catch: all -> 0x0138, TryCatch #3 {all -> 0x0138, blocks: (B:80:0x010d, B:82:0x012f, B:85:0x013b, B:89:0x014c, B:91:0x015a, B:92:0x0173, B:96:0x019b, B:121:0x0256), top: B:142:0x010d }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015a A[Catch: all -> 0x0138, TryCatch #3 {all -> 0x0138, blocks: (B:80:0x010d, B:82:0x012f, B:85:0x013b, B:89:0x014c, B:91:0x015a, B:92:0x0173, B:96:0x019b, B:121:0x0256), top: B:142:0x010d }] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106081j(@org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r24, androidx.compose.p019ui.Modifier r25, ah1.ChoreographyConfig r26, kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: is2.C35533j.m106081j(md0.jx2, androidx.compose.ui.Modifier, ah1.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m106082k(AbstractC7318s it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m106083l(ProductIdentifierInput productIdentifierInput, Modifier modifier, ChoreographyConfig choreographyConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106081j(productIdentifierInput, modifier, choreographyConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final InterfaceC53449i1 m106084m() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: n */
    public static final Unit m106085n(ProductIdentifierInput productIdentifierInput, Modifier modifier, ChoreographyConfig choreographyConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106081j(productIdentifierInput, modifier, choreographyConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final InterfaceC53449i1 m106086o() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0119  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106087p(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<fo.DiscoveryRecommendationsModuleQuery.Data> r32, androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final md0.nh0 r34, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: is2.C35533j.m106087p(uz2.d, androidx.compose.ui.Modifier, md0.nh0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final InterfaceC53449i1 m106088q() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: r */
    public static final Unit m106089r(InterfaceC53449i1 interfaceC53449i1, InterfaceC72640c0 interfaceC72640c0, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            interfaceC72640c0.trackEvent(new ComponentReadyForInteraction("", "SponsoredContentTravelAdsPdpCarousel", 0, null, 8, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m106090s(InterfaceC74590v interfaceC74590v, DiscoveryItemsGroup discoveryItemsGroup, Function1 function1, AbstractC7318s discoveryInteraction) {
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        m106094w(discoveryInteraction, interfaceC74590v, discoveryItemsGroup, function1);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m106091t(AbstractC76863d abstractC76863d, Modifier modifier, nh0 nh0Var, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106087p(abstractC76863d, modifier, nh0Var, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final float m106092u(float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        float fM134762p;
        interfaceC3048a.mo12271u(598408188);
        if ((i15 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(598408188, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.traveladscarousel.getPaddingBasedOnDeviceTypeWithInternalAdjustment (TravelAdsCarouselContainer.kt:343)");
        }
        if (C37957e.m113775e(C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp))) {
            interfaceC3048a.mo12271u(-821532931);
            fM134762p = C42759h.m134762p(C18518c.f60317a.m48208M5(interfaceC3048a, C18518c.f60318b) - f14);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-821443651);
            fM134762p = C42759h.m134762p(C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b) - f14);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2 A[Catch: all -> 0x000c, TryCatch #0 {all -> 0x000c, blocks: (B:3:0x0001, B:9:0x0011, B:11:0x002e, B:13:0x0034, B:15:0x003c, B:18:0x0044, B:20:0x004a, B:22:0x0052, B:25:0x005a, B:27:0x0060, B:30:0x006a, B:33:0x0072, B:36:0x007a, B:38:0x0080, B:40:0x0086, B:43:0x0090, B:45:0x0096, B:47:0x009c, B:50:0x00a6, B:52:0x00af, B:54:0x00bd, B:55:0x00c1, B:57:0x00d9, B:62:0x00eb, B:64:0x00f1, B:65:0x0102, B:67:0x0108, B:69:0x011e, B:70:0x012d, B:72:0x0133, B:73:0x0145, B:78:0x014f, B:82:0x015e, B:81:0x0158, B:85:0x016a, B:90:0x0183, B:94:0x0194, B:93:0x018d, B:88:0x017a, B:60:0x00e2), top: B:103:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0158 A[Catch: all -> 0x000c, TryCatch #0 {all -> 0x000c, blocks: (B:3:0x0001, B:9:0x0011, B:11:0x002e, B:13:0x0034, B:15:0x003c, B:18:0x0044, B:20:0x004a, B:22:0x0052, B:25:0x005a, B:27:0x0060, B:30:0x006a, B:33:0x0072, B:36:0x007a, B:38:0x0080, B:40:0x0086, B:43:0x0090, B:45:0x0096, B:47:0x009c, B:50:0x00a6, B:52:0x00af, B:54:0x00bd, B:55:0x00c1, B:57:0x00d9, B:62:0x00eb, B:64:0x00f1, B:65:0x0102, B:67:0x0108, B:69:0x011e, B:70:0x012d, B:72:0x0133, B:73:0x0145, B:78:0x014f, B:82:0x015e, B:81:0x0158, B:85:0x016a, B:90:0x0183, B:94:0x0194, B:93:0x018d, B:88:0x017a, B:60:0x00e2), top: B:103:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017a A[Catch: all -> 0x000c, TryCatch #0 {all -> 0x000c, blocks: (B:3:0x0001, B:9:0x0011, B:11:0x002e, B:13:0x0034, B:15:0x003c, B:18:0x0044, B:20:0x004a, B:22:0x0052, B:25:0x005a, B:27:0x0060, B:30:0x006a, B:33:0x0072, B:36:0x007a, B:38:0x0080, B:40:0x0086, B:43:0x0090, B:45:0x0096, B:47:0x009c, B:50:0x00a6, B:52:0x00af, B:54:0x00bd, B:55:0x00c1, B:57:0x00d9, B:62:0x00eb, B:64:0x00f1, B:65:0x0102, B:67:0x0108, B:69:0x011e, B:70:0x012d, B:72:0x0133, B:73:0x0145, B:78:0x014f, B:82:0x015e, B:81:0x0158, B:85:0x016a, B:90:0x0183, B:94:0x0194, B:93:0x018d, B:88:0x017a, B:60:0x00e2), top: B:103:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018d A[Catch: all -> 0x000c, TryCatch #0 {all -> 0x000c, blocks: (B:3:0x0001, B:9:0x0011, B:11:0x002e, B:13:0x0034, B:15:0x003c, B:18:0x0044, B:20:0x004a, B:22:0x0052, B:25:0x005a, B:27:0x0060, B:30:0x006a, B:33:0x0072, B:36:0x007a, B:38:0x0080, B:40:0x0086, B:43:0x0090, B:45:0x0096, B:47:0x009c, B:50:0x00a6, B:52:0x00af, B:54:0x00bd, B:55:0x00c1, B:57:0x00d9, B:62:0x00eb, B:64:0x00f1, B:65:0x0102, B:67:0x0108, B:69:0x011e, B:70:0x012d, B:72:0x0133, B:73:0x0145, B:78:0x014f, B:82:0x015e, B:81:0x0158, B:85:0x016a, B:90:0x0183, B:94:0x0194, B:93:0x018d, B:88:0x017a, B:60:0x00e2), top: B:103:0x0001 }] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final fo.DiscoveryRecommendationsModuleQuery m106093v(md0.ContextInput r28, md0.ProductIdentifierInput r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: is2.C35533j.m106093v(md0.u40, md0.jx2, boolean):fo.d");
    }

    /* renamed from: w */
    public static final void m106094w(AbstractC7318s abstractC7318s, InterfaceC74590v interfaceC74590v, DiscoveryItemsGroup discoveryItemsGroup, Function1<? super AbstractC7318s, Unit> function1) {
        DiscoveryCard.Render render;
        DiscoveryClientSideAnalytics discoveryClientSideAnalytics;
        if (abstractC7318s instanceof AbstractC7318s.p) {
            DiscoveryClientSideAnalytics data = ((AbstractC7318s.p) abstractC7318s).getData();
            if (data != null) {
                m106096y(interfaceC74590v, data, vr0.f205001h);
            }
            function1.invoke(abstractC7318s);
            return;
        }
        if (abstractC7318s instanceof AbstractC7318s.j) {
            m106096y(interfaceC74590v, ((AbstractC7318s.j) abstractC7318s).getData().getDiscoveryUILinkAction().getAnalytics().getDiscoveryClientSideAnalytics(), vr0.f205000g);
            function1.invoke(abstractC7318s);
            return;
        }
        if (abstractC7318s instanceof AbstractC7318s.l) {
            m106096y(interfaceC74590v, ((AbstractC7318s.l) abstractC7318s).getData(), vr0.f205001h);
            function1.invoke(abstractC7318s);
            return;
        }
        if (abstractC7318s instanceof AbstractC7318s.k) {
            int i14 = 0;
            for (Object obj : discoveryItemsGroup.m112619c()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = ((DiscoveryItemsGroup.Card) obj).getDiscoveryCard().getOnGenericDiscoveryCard();
                if (onGenericDiscoveryCard != null && (render = onGenericDiscoveryCard.getRender()) != null && (discoveryClientSideAnalytics = render.getDiscoveryClientSideAnalytics()) != null) {
                    function1.invoke(new AbstractC7318s.k(discoveryClientSideAnalytics, i14));
                }
                i14 = i15;
            }
        }
    }

    /* renamed from: x */
    public static final void m106095x(@NotNull InterfaceC74589u telemetry, @NotNull String additionalDataMessage) {
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(additionalDataMessage, "additionalDataMessage");
        C74588t.m234663a(telemetry, new AbstractC74587s.Error("PDP_TRAVEL_ADS_CAROUSEL", "No data found", C41077t.m123594n(TuplesKt.m122991a("QueryReturn", additionalDataMessage), TuplesKt.m122991a("Page", "PDP"))));
    }

    /* renamed from: y */
    public static final void m106096y(InterfaceC74590v interfaceC74590v, DiscoveryClientSideAnalytics discoveryClientSideAnalytics, vr0 vr0Var) {
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(discoveryClientSideAnalytics.getLinkName(), discoveryClientSideAnalytics.getReferrerId(), vr0Var));
    }
}
