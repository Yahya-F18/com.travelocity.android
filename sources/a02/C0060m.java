package a02;

import a02.C0060m;
import a02.InterfaceC0049e;
import a02.InterfaceC0051f;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import c02.ContentSizeBreakPoints;
import com.expediagroup.egds.components.core.composables.AbstractC18442m;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsImageLinkCard;
import java.util.ArrayList;
import java.util.List;
import jo.DemandSurgeCard;
import jo.DiscoveryCard;
import jo.DiscoveryCardMedia;
import jo.DiscoveryItemsGroup;
import jo.DiscoveryMediaItem;
import jo.GenericDismissibleDiscoveryCard;
import ke.Image;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import tz2.InterfaceC74589u;
import vq1.ScreenBorderRatio;
import xv3.InterfaceC84103o0;
import zz1.C89008u;
import zz1.DiscoveryCardsProperties;
import zz1.InterfaceC89010v;
import zz2.C89027h;

/* compiled from: DiscoveryCarousel.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001ag\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001as\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\t2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a/\u0010&\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010'\u001as\u0010,\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020(2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010+\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b,\u0010-\u001a\u001f\u00100\u001a\u00020(2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b0\u00101\u001a\u0017\u00102\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b2\u00103\u001a'\u00105\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\u00040\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b5\u00106¨\u0006:²\u0006\f\u00108\u001a\u0002078\nX\u008a\u0084\u0002²\u0006\u000e\u00109\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "singleCarouselIdentifier", "Lp02/c;", "moduleProperties", "", "Ljo/y5$a;", "cards", "Lzz1/w;", "cardsProperties", "", "tripId", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "componentName", "La02/u;", "carouselViewModel", "La02/f;", "implementation", "h", "(ILp02/c;Ljava/util/List;Lzz1/w;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;La02/u;La02/f;Landroidx/compose/runtime/a;II)V", "g", "(ILjava/util/List;Lzz1/w;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;La02/u;La02/f;Landroidx/compose/runtime/a;II)V", "cardsToDisplay", "Landroidx/compose/foundation/layout/f1;", "contentPaddingValues", "Lcom/expediagroup/egds/components/core/composables/m;", "style", "La02/e;", "onCarouselEvent", "p", "(ILjava/util/List;Ljava/util/List;Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Lzz1/w;Lcom/expediagroup/egds/components/core/composables/m;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/u;", "telemetryProvider", "Ljo/b2;", "cardData", "pageIndex", "z", "(Ltz2/u;Ljo/b2;Ljava/lang/String;I)V", "Lcom/expediagroup/egds/components/core/composables/m$b;", "Ll2/h;", "missingHeightList", "cardWidth", "m", "(ILcom/expediagroup/egds/components/core/composables/m$b;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lzz1/w;FLa02/f;Landroidx/compose/runtime/a;II)V", "Lc02/e;", "breakpoints", "y", "(Lc02/e;La02/f;Landroidx/compose/runtime/a;I)Lcom/expediagroup/egds/components/core/composables/m$b;", "w", "(La02/f;Landroidx/compose/runtime/a;I)F", "", "x", "(Ljava/util/List;)Ljava/util/List;", "La02/t;", "carouselState", "cardWidthInPx", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a02.m */
/* loaded from: classes19.dex */
public final class C0060m {

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.m$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC0049e, Unit> {
        public a(Object obj) {
            super(1, obj, InterfaceC0068u.class, "onEvent", "onEvent(Lcom/eg/shareduicomponents/discovery/carousel/DiscoveryCarouselEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0049e interfaceC0049e) {
            m177r(interfaceC0049e);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m177r(InterfaceC0049e p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((InterfaceC0068u) this.receiver).mo201x1(p04);
        }
    }

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.m$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f265d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f265d = function3;
        }

        /* renamed from: a */
        public final void m178a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-88966832, i15, -1, "com.eg.shareduicomponents.discovery.carousel.DiscoveryScrollable.<anonymous> (DiscoveryCarousel.kt:270)");
            }
            this.f265d.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf(((i15 >> 3) & 14) | 48));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m178a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.m$c */
    public static final class c implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f266d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f266d = function3;
        }

        /* renamed from: a */
        public final void m179a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(287669608, i15, -1, "com.eg.shareduicomponents.discovery.carousel.DiscoveryScrollable.<anonymous>.<anonymous>.<anonymous> (DiscoveryCarousel.kt:284)");
            }
            this.f266d.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf(((i15 >> 3) & 14) | 48));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m179a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.m$d */
    public static final class d implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DiscoveryItemsGroup.Card> f267d;

        /* renamed from: e */
        public final /* synthetic */ float f268e;

        /* renamed from: f */
        public final /* synthetic */ List<C42759h> f269f;

        /* renamed from: g */
        public final /* synthetic */ DiscoveryCardsProperties f270g;

        /* renamed from: h */
        public final /* synthetic */ String f271h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f272i;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<DiscoveryItemsGroup.Card> list, float f14, List<C42759h> list2, DiscoveryCardsProperties discoveryCardsProperties, String str, Function1<? super AbstractC7318s, Unit> function1) {
            this.f267d = list;
            this.f268e = f14;
            this.f269f = list2;
            this.f270g = discoveryCardsProperties;
            this.f271h = str;
            this.f272i = function1;
        }

        /* renamed from: a */
        public final void m180a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1531229291, i16, -1, "com.eg.shareduicomponents.discovery.carousel.DiscoveryScrollable.<anonymous> (DiscoveryCarousel.kt:250)");
            }
            C89008u.m279657d(C2043r1.m7557A(Modifier.INSTANCE, this.f268e), this.f270g, this.f267d.get(i14).getDiscoveryCard(), i14, this.f271h, this.f272i, null, new InterfaceC89010v.Static(this.f269f.get(i14).m134769v(), null), null, null, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3) | ((i16 << 9) & 7168), 832);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m180a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.m$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryCardsProperties f273d;

        public e(DiscoveryCardsProperties discoveryCardsProperties) {
            this.f273d = discoveryCardsProperties;
        }

        /* renamed from: a */
        public final void m181a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-396168862, i14, -1, "com.eg.shareduicomponents.discovery.carousel.PreparationCarousel.<anonymous> (DiscoveryCarousel.kt:166)");
            }
            C0066s.m193b(this.f273d.getContentSize(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m181a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a02.m$f */
    public static final class f implements Function3<List<? extends C42759h>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<List<Object>> f274d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC0049e, Unit> f275e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC42755d f276f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53434f1 f277g;

        /* compiled from: DiscoveryCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.carousel.DiscoveryCarouselKt$PreparationCarousel$2$1$1", m123675f = "DiscoveryCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: a02.m$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f278d;

            /* renamed from: e */
            public final /* synthetic */ Function1<InterfaceC0049e, Unit> f279e;

            /* renamed from: f */
            public final /* synthetic */ List<C42759h> f280f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC42755d f281g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53434f1 f282h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC0049e, Unit> function1, List<C42759h> list, InterfaceC42755d interfaceC42755d, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f279e = function1;
                this.f280f = list;
                this.f281g = interfaceC42755d;
                this.f282h = interfaceC53434f1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f279e, this.f280f, this.f281g, this.f282h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f278d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f279e.invoke(new InterfaceC0049e.LayoutRendered(this.f280f, this.f281g.mo6764w(C0060m.m167q(this.f282h)), null));
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(List<? extends List<? extends Object>> list, Function1<? super InterfaceC0049e, Unit> function1, InterfaceC42755d interfaceC42755d, InterfaceC53434f1 interfaceC53434f1) {
            this.f274d = list;
            this.f275e = function1;
            this.f276f = interfaceC42755d;
            this.f277g = interfaceC53434f1;
        }

        /* renamed from: a */
        public final void m182a(List<C42759h> missingHeightList, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(missingHeightList, "missingHeightList");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1948284881, i14, -1, "com.eg.shareduicomponents.discovery.carousel.PreparationCarousel.<anonymous> (DiscoveryCarousel.kt:170)");
            }
            List<List<Object>> list = this.f274d;
            interfaceC3048a.mo12271u(-660737009);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f275e) | interfaceC3048a.mo12203Q(missingHeightList) | interfaceC3048a.mo12268t(this.f276f) | interfaceC3048a.mo12268t(this.f277g);
            Function1<InterfaceC0049e, Unit> function1 = this.f275e;
            InterfaceC42755d interfaceC42755d = this.f276f;
            InterfaceC53434f1 interfaceC53434f1 = this.f277g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(function1, missingHeightList, interfaceC42755d, interfaceC53434f1, null);
                interfaceC3048a.mo12187I(aVar);
                objMo12199O = aVar;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(list, (Function2) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends C42759h> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m182a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a02.m$g */
    public static final class g implements Function5<InterfaceC2021k, Integer, C42759h, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DiscoveryItemsGroup.Card> f283d;

        /* renamed from: e */
        public final /* synthetic */ List<DiscoveryItemsGroup.Card> f284e;

        /* renamed from: f */
        public final /* synthetic */ List<List<Object>> f285f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC0049e, Unit> f286g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f287h;

        /* renamed from: i */
        public final /* synthetic */ DiscoveryCardsProperties f288i;

        /* renamed from: j */
        public final /* synthetic */ String f289j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74589u f290k;

        /* renamed from: l */
        public final /* synthetic */ String f291l;

        /* compiled from: DiscoveryCarousel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.carousel.DiscoveryCarouselKt$PreparationCarousel$3$1$1$1", m123675f = "DiscoveryCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: a02.m$g$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f292d;

            /* renamed from: e */
            public final /* synthetic */ Function1<InterfaceC0049e, Unit> f293e;

            /* renamed from: f */
            public final /* synthetic */ int f294f;

            /* renamed from: g */
            public final /* synthetic */ DiscoveryItemsGroup.Card f295g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC0049e, Unit> function1, int i14, DiscoveryItemsGroup.Card card, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f293e = function1;
                this.f294f = i14;
                this.f295g = card;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f293e, this.f294f, this.f295g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f292d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f293e.invoke(new InterfaceC0049e.CardLoaded(this.f294f, this.f295g));
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(List<DiscoveryItemsGroup.Card> list, List<DiscoveryItemsGroup.Card> list2, List<? extends List<? extends Object>> list3, Function1<? super InterfaceC0049e, Unit> function1, InterfaceC53434f1 interfaceC53434f1, DiscoveryCardsProperties discoveryCardsProperties, String str, InterfaceC74589u interfaceC74589u, String str2) {
            this.f283d = list;
            this.f284e = list2;
            this.f285f = list3;
            this.f286g = function1;
            this.f287h = interfaceC53434f1;
            this.f288i = discoveryCardsProperties;
            this.f289j = str;
            this.f290k = interfaceC74589u;
            this.f291l = str2;
        }

        /* renamed from: m */
        public static final Unit m187m(InterfaceC53434f1 interfaceC53434f1, InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            C0060m.m168r(interfaceC53434f1, C42769r.m134846g(layoutCoordinates.mo14052b()));
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m188n(AbstractC7318s it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m189r(Function1 function1, int i14, DiscoveryItemsGroup.Card card) {
            function1.invoke(new InterfaceC0049e.CardImageLoaded(i14, card));
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m190v(InterfaceC74589u interfaceC74589u, DiscoveryItemsGroup.Card card, String str, int i14, Function1 function1) {
            C0060m.m176z(interfaceC74589u, card.getDiscoveryCard(), str, i14);
            function1.invoke(new InterfaceC0049e.CardImageError(i14, card));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, C42759h c42759h, InterfaceC3048a interfaceC3048a, Integer num2) {
            m191k(interfaceC2021k, num.intValue(), c42759h.m134769v(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m191k(InterfaceC2021k AdaptiveHeightScrollable, final int i14, float f14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            final DiscoveryItemsGroup.Card card;
            Intrinsics.checkNotNullParameter(AdaptiveHeightScrollable, "$this$AdaptiveHeightScrollable");
            if ((i15 & 48) == 0) {
                i16 = (interfaceC3048a.mo12283y(i14) ? 32 : 16) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 384) == 0) {
                i16 |= interfaceC3048a.mo12277w(f14) ? 256 : 128;
            }
            int i17 = i16;
            if ((i17 & 1169) == 1168 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(526315866, i17, -1, "com.eg.shareduicomponents.discovery.carousel.PreparationCarousel.<anonymous> (DiscoveryCarousel.kt:181)");
            }
            if (this.f283d.isEmpty()) {
                card = this.f284e.get(i14);
            } else {
                List<DiscoveryItemsGroup.Card> list = this.f283d;
                card = (i14 < 0 || i14 >= list.size()) ? null : list.get(i14);
            }
            if ((card != null ? card.getDiscoveryCard() : null) != null) {
                List<List<Object>> list2 = this.f285f;
                final Function1<InterfaceC0049e, Unit> function1 = this.f286g;
                final InterfaceC53434f1 interfaceC53434f1 = this.f287h;
                DiscoveryCardsProperties discoveryCardsProperties = this.f288i;
                String str = this.f289j;
                final InterfaceC74589u interfaceC74589u = this.f290k;
                final String str2 = this.f291l;
                interfaceC3048a.mo12271u(-161650988);
                int i18 = i17 & 112;
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | (i18 == 32) | interfaceC3048a.mo12203Q(card);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i14, card, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(list2, (Function2) objMo12199O, interfaceC3048a, 0);
                DiscoveryCard discoveryCard = card.getDiscoveryCard();
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-161639058);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC53434f1);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: a02.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C0060m.g.m187m(interfaceC53434f1, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM14150a = C3343t0.m14150a(companion, (Function1) objMo12199O2);
                InterfaceC89010v.Static r74 = new InterfaceC89010v.Static(f14, null);
                interfaceC3048a.mo12271u(-161642169);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: a02.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C0060m.g.m188n((AbstractC7318s) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                Function1 function12 = (Function1) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-161631615);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(function1) | (i18 == 32) | interfaceC3048a.mo12203Q(card);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: a02.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C0060m.g.m189r(function1, i14, card);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                Function0 function0 = (Function0) objMo12199O4;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-161627337);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74589u) | interfaceC3048a.mo12203Q(card) | interfaceC3048a.mo12268t(str2) | (i18 == 32) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O5 == companion2.m12453a()) {
                    Object obj = new Function0() { // from class: a02.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C0060m.g.m190v(interfaceC74589u, card, str2, i14, function1);
                        }
                    };
                    interfaceC3048a.mo12187I(obj);
                    objMo12199O5 = obj;
                }
                interfaceC3048a.mo12262r();
                C89008u.m279657d(modifierM14150a, discoveryCardsProperties, discoveryCard, i14, str, function12, null, r74, function0, (Function0) objMo12199O5, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3) | 196608 | ((i17 << 6) & 7168), 64);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m157g(final int r19, @org.jetbrains.annotations.NotNull final java.util.List<jo.DiscoveryItemsGroup.Card> r20, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, java.lang.String r24, a02.InterfaceC0068u r25, @org.jetbrains.annotations.NotNull final a02.InterfaceC0051f r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.C0060m.m157g(int, java.util.List, zz1.w, kotlin.jvm.functions.Function1, java.lang.String, java.lang.String, a02.u, a02.f, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    @kotlin.Deprecated
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m158h(final int r18, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r19, @org.jetbrains.annotations.NotNull final java.util.List<jo.DiscoveryItemsGroup.Card> r20, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r21, java.lang.String r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, a02.InterfaceC0068u r25, a02.InterfaceC0051f r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.C0060m.m158h(int, p02.c, java.util.List, zz1.w, java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, a02.u, a02.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m159i(int i14, DiscoveryModuleProperties discoveryModuleProperties, List list, DiscoveryCardsProperties discoveryCardsProperties, String str, Function1 function1, String str2, InterfaceC0068u interfaceC0068u, InterfaceC0051f interfaceC0051f, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m158h(i14, discoveryModuleProperties, list, discoveryCardsProperties, str, function1, str2, interfaceC0068u, interfaceC0051f, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m160j(int i14, List list, DiscoveryCardsProperties discoveryCardsProperties, Function1 function1, String str, String str2, InterfaceC0068u interfaceC0068u, InterfaceC0051f interfaceC0051f, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m157g(i14, list, discoveryCardsProperties, function1, str, str2, interfaceC0068u, interfaceC0051f, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final DiscoveryCarouselState m161k(InterfaceC53426d3<DiscoveryCarouselState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: l */
    public static final Unit m162l(int i14, List list, DiscoveryCardsProperties discoveryCardsProperties, Function1 function1, String str, String str2, InterfaceC0068u interfaceC0068u, InterfaceC0051f interfaceC0051f, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m157g(i14, list, discoveryCardsProperties, function1, str, str2, interfaceC0068u, interfaceC0051f, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0102  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163m(final int r28, final com.expediagroup.egds.components.core.composables.AbstractC18442m.b r29, final java.util.List<jo.DiscoveryItemsGroup.Card> r30, java.lang.String r31, final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r32, final java.util.List<p396l2.C42759h> r33, final zz1.DiscoveryCardsProperties r34, final float r35, final a02.InterfaceC0051f r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.C0060m.m163m(int, com.expediagroup.egds.components.core.composables.m$b, java.util.List, java.lang.String, kotlin.jvm.functions.Function1, java.util.List, zz1.w, float, a02.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m164n(List list, Function3 function3, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        InterfaceC2252x.m8446e(LazyRow, list.size(), null, null, C76975c.m241306c(287669608, true, new c(function3)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m165o(int i14, AbstractC18442m.b bVar, List list, String str, Function1 function1, List list2, DiscoveryCardsProperties discoveryCardsProperties, float f14, InterfaceC0051f interfaceC0051f, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m163m(i14, bVar, list, str, function1, list2, discoveryCardsProperties, f14, interfaceC0051f, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0101  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166p(final int r22, final java.util.List<jo.DiscoveryItemsGroup.Card> r23, final java.util.List<jo.DiscoveryItemsGroup.Card> r24, java.lang.String r25, final androidx.compose.foundation.layout.InterfaceC2006f1 r26, final zz1.DiscoveryCardsProperties r27, final com.expediagroup.egds.components.core.composables.AbstractC18442m r28, final java.lang.String r29, final kotlin.jvm.functions.Function1<? super a02.InterfaceC0049e, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.C0060m.m166p(int, java.util.List, java.util.List, java.lang.String, androidx.compose.foundation.layout.f1, zz1.w, com.expediagroup.egds.components.core.composables.m, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final int m167q(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: r */
    public static final void m168r(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: s */
    public static final Unit m169s(int i14, List list, List list2, String str, InterfaceC2006f1 interfaceC2006f1, DiscoveryCardsProperties discoveryCardsProperties, AbstractC18442m abstractC18442m, String str2, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166p(i14, list, list2, str, interfaceC2006f1, discoveryCardsProperties, abstractC18442m, str2, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final float m173w(InterfaceC0051f interfaceC0051f, InterfaceC3048a interfaceC3048a, int i14) {
        float horizontalPadding;
        interfaceC3048a.mo12271u(-1055371620);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1055371620, i14, -1, "com.eg.shareduicomponents.discovery.carousel.getContentPadding (DiscoveryCarousel.kt:313)");
        }
        if (interfaceC0051f instanceof InterfaceC0051f.EGDSCarousel) {
            horizontalPadding = ((InterfaceC0051f.EGDSCarousel) interfaceC0051f).getCarouselConfig().getHorizontalPadding();
        } else {
            if (!(interfaceC0051f instanceof InterfaceC0051f.LazyRow)) {
                throw new NoWhenBranchMatchedException();
            }
            horizontalPadding = ((InterfaceC0051f.LazyRow) interfaceC0051f).getHorizontalPadding();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return horizontalPadding;
    }

    @NotNull
    /* renamed from: x */
    public static final List<List<Object>> m174x(@NotNull List<DiscoveryItemsGroup.Card> list) {
        EgdsImageLinkCard egdsImageLinkCard;
        DemandSurgeCard demandSurgeCard;
        GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<DiscoveryItemsGroup.Card> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (DiscoveryItemsGroup.Card card : list2) {
            DiscoveryCard.OnGenericDismissibleDiscoveryCard onGenericDismissibleDiscoveryCard = card.getDiscoveryCard().getOnGenericDismissibleDiscoveryCard();
            if (onGenericDismissibleDiscoveryCard != null && (genericDismissibleDiscoveryCard = onGenericDismissibleDiscoveryCard.getGenericDismissibleDiscoveryCard()) != null) {
                C41063f.m123530q(genericDismissibleDiscoveryCard.getDetailedContent(), genericDismissibleDiscoveryCard.getDismiss(), genericDismissibleDiscoveryCard.getGraphic(), genericDismissibleDiscoveryCard.getImpressionTracking(), genericDismissibleDiscoveryCard.getPrimary(), genericDismissibleDiscoveryCard.m112294i());
            }
            DiscoveryCard.OnDemandSurgeCard onDemandSurgeCard = card.getDiscoveryCard().getOnDemandSurgeCard();
            if (onDemandSurgeCard != null && (demandSurgeCard = onDemandSurgeCard.getDemandSurgeCard()) != null) {
                C41063f.m123530q(demandSurgeCard.getDetailedContent(), demandSurgeCard.getDismiss(), demandSurgeCard.getGraphic(), demandSurgeCard.getImpressionTracking(), demandSurgeCard.getPrimary(), demandSurgeCard.m112558f());
            }
            DiscoveryCard.OnEGDSImageLinkCard onEGDSImageLinkCard = card.getDiscoveryCard().getOnEGDSImageLinkCard();
            if (onEGDSImageLinkCard != null && (egdsImageLinkCard = onEGDSImageLinkCard.getEgdsImageLinkCard()) != null) {
                C41063f.m123530q(egdsImageLinkCard.getDescription(), egdsImageLinkCard.getEgdsElementId(), egdsImageLinkCard.getSubTitle(), egdsImageLinkCard.getTitle(), egdsImageLinkCard.getLink());
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = card.getDiscoveryCard().getOnGenericDiscoveryCard();
            arrayList.add(onGenericDiscoveryCard != null ? C41063f.m123530q(onGenericDiscoveryCard.getHeading(), onGenericDiscoveryCard.getMedia(), onGenericDiscoveryCard.getDetailsList(), onGenericDiscoveryCard.getBadges(), onGenericDiscoveryCard.getLegacyPrice(), onGenericDiscoveryCard.getRating()) : null);
        }
        return arrayList;
    }

    /* renamed from: y */
    public static final AbstractC18442m.b m175y(ContentSizeBreakPoints contentSizeBreakPoints, InterfaceC0051f interfaceC0051f, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48120B5;
        interfaceC3048a.mo12271u(-2017593399);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2017593399, i14, -1, "com.eg.shareduicomponents.discovery.carousel.getStyle (DiscoveryCarousel.kt:295)");
        }
        AbstractC18442m.VisibleItemsConfig visibleItemsConfig = new AbstractC18442m.VisibleItemsConfig(contentSizeBreakPoints.getSizeS(), contentSizeBreakPoints.getSizeM(), contentSizeBreakPoints.getSizeLorXL(), contentSizeBreakPoints.getSizeLorXL(), contentSizeBreakPoints.getSizeLorXL());
        if (interfaceC0051f instanceof InterfaceC0051f.EGDSCarousel) {
            interfaceC3048a.mo12271u(2026333268);
            fM48120B5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (!(interfaceC0051f instanceof InterfaceC0051f.LazyRow)) {
                interfaceC3048a.mo12271u(2026330319);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(2026335796);
            fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        AbstractC18442m.b bVar = new AbstractC18442m.b(true, false, fM48120B5, visibleItemsConfig, 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bVar;
    }

    /* renamed from: z */
    public static final void m176z(InterfaceC74589u interfaceC74589u, DiscoveryCard discoveryCard, String str, int i14) {
        DiscoveryCard.Media media;
        DiscoveryCardMedia discoveryCardMedia;
        DiscoveryCardMedia.OnDiscoveryMediaItem onDiscoveryMediaItem;
        DiscoveryMediaItem discoveryMediaItem;
        DiscoveryMediaItem.Media media2;
        DiscoveryMediaItem.OnImage onImage;
        Image image;
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
        C89027h.m279697d(interfaceC74589u, str, "Error during the loading of the image", C41077t.m123594n(TuplesKt.m122991a("card", String.valueOf(i14)), TuplesKt.m122991a("url", String.valueOf((onGenericDiscoveryCard == null || (media = onGenericDiscoveryCard.getMedia()) == null || (discoveryCardMedia = media.getDiscoveryCardMedia()) == null || (onDiscoveryMediaItem = discoveryCardMedia.getOnDiscoveryMediaItem()) == null || (discoveryMediaItem = onDiscoveryMediaItem.getDiscoveryMediaItem()) == null || (media2 = discoveryMediaItem.getMedia()) == null || (onImage = media2.getOnImage()) == null || (image = onImage.getImage()) == null) ? null : image.m120543g()))));
    }
}
