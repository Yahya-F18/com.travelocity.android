package ma3;

import android.content.Context;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.pager.C2285j;
import androidx.compose.foundation.pager.C2287l;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.InterfaceC2300y;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import jb3.C36375d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import oa3.C57242a;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.C0012h;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSCarouselPaging.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a»\u0001\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\r2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\r2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00120\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\f\u0010\u001c\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Landroidx/compose/ui/graphics/f2;", "clipShape", "", "dotsVisible", "persistButtons", "userScrollEnabled", "offsetButtonsInExpandedWindow", "Landroidx/compose/foundation/gestures/r0;", "flingBehavior", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "pageIndex", "", "onPageChanged", "Ll2/h;", "onCarouselWidthChange", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "pageContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/graphics/f2;ZZZZLandroidx/compose/foundation/gestures/r0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "b", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/gestures/r0;", "isFocused", "hovered", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ma3.d */
/* loaded from: classes7.dex */
public final class C46541d {

    /* compiled from: EGDSCarouselPaging.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ma3.d$c */
    public static final class c extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<C42759h, Unit> f186955d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3172f2 f186956e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f186957f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC1936r0 f186958g;

        /* renamed from: h */
        public final /* synthetic */ boolean f186959h;

        /* renamed from: i */
        public final /* synthetic */ int f186960i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f186961j;

        /* renamed from: k */
        public final /* synthetic */ boolean f186962k;

        /* renamed from: l */
        public final /* synthetic */ boolean f186963l;

        /* renamed from: m */
        public final /* synthetic */ boolean f186964m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Integer, Unit> f186965n;

        /* renamed from: o */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f186966o;

        /* compiled from: EGDSCarouselPaging.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselPagingKt$EGDSCarousel$3$1$1", m123675f = "EGDSCarouselPaging.kt", m123676l = {89}, m123677m = "invokeSuspend")
        /* renamed from: ma3.d$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f186967d;

            /* renamed from: e */
            public final /* synthetic */ float f186968e;

            /* renamed from: f */
            public final /* synthetic */ Function1<C42759h, Unit> f186969f;

            /* compiled from: EGDSCarouselPaging.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/h;", "g", "()F"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.d$c$a$a, reason: collision with other inner class name */
            public static final class C89967a extends Lambda implements Function0<C42759h> {

                /* renamed from: d */
                public final /* synthetic */ float f186970d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89967a(float f14) {
                    super(0);
                    this.f186970d = f14;
                }

                /* renamed from: g */
                public final float m146639g() {
                    return this.f186970d;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ C42759h invoke() {
                    return C42759h.m134760k(m146639g());
                }
            }

            /* compiled from: EGDSCarouselPaging.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/h;", "collectedWidth", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.d$c$a$b */
            public static final class b<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function1<C42759h, Unit> f186971d;

                /* JADX WARN: Multi-variable type inference failed */
                public b(Function1<? super C42759h, Unit> function1) {
                    this.f186971d = function1;
                }

                /* renamed from: a */
                public final Object m146640a(float f14, @NotNull Continuation<? super Unit> continuation) {
                    this.f186971d.invoke(C42759h.m134760k(f14));
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return m146640a(((C42759h) obj).m134769v(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(float f14, Function1<? super C42759h, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f186968e = f14;
                this.f186969f = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f186968e, this.f186969f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f186967d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new C89967a(this.f186968e)));
                    b bVar = new b(this.f186969f);
                    this.f186967d = 1;
                    if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSCarouselPaging.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/pager/u;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/pager/u;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ma3.d$c$b */
        public static final class b extends Lambda implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f186972d;

            /* renamed from: e */
            public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f186973e;

            /* compiled from: EGDSCarouselPaging.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.d$c$b$a */
            public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Context f186974d;

                /* renamed from: e */
                public final /* synthetic */ int f186975e;

                /* renamed from: f */
                public final /* synthetic */ int f186976f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Context context, int i14, int i15) {
                    super(1);
                    this.f186974d = context;
                    this.f186975e = i14;
                    this.f186976f = i15;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C77035t.m241632d0(semantics, C46538a.m146563a(this.f186974d, this.f186975e, this.f186976f));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(int i14, Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(4);
                this.f186972d = i14;
                this.f186973e = function3;
            }

            /* renamed from: g */
            private static final boolean m146641g(InterfaceC53426d3<Boolean> interfaceC53426d3) {
                return interfaceC53426d3.getValue().booleanValue();
            }

            /* renamed from: a */
            public final void m146642a(@NotNull InterfaceC2296u pageScope, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(pageScope, "$this$pageScope");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1147534447, i15, -1, "com.expediagroup.egds.components.core.composables.carousel.EGDSCarousel.<anonymous>.<anonymous> (EGDSCarouselPaging.kt:101)");
                }
                Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                interfaceC3048a.mo12271u(543473566);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C0015k.m16a();
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
                interfaceC3048a.mo12262r();
                InterfaceC53426d3<Boolean> interfaceC53426d3M10a = C0009e.m10a(interfaceC0016l, interfaceC3048a, 6);
                InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
                Modifier modifierM108757d = C36375d.m108757d(FocusableKt.m6657c(C77028m.m241497e(Modifier.INSTANCE, true, new a(context, i14, this.f186972d)), false, interfaceC0016l, 1, null), m146641g(interfaceC53426d3M10a));
                Function3<Integer, InterfaceC3048a, Integer, Unit> function3 = this.f186973e;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM108757d);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function3.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m146642a(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSCarouselPaging.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ma3.d$c$c, reason: collision with other inner class name */
        public static final class C89968c extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f186977d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f186978e;

            /* compiled from: EGDSCarouselPaging.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselPagingKt$EGDSCarousel$3$3$1", m123675f = "EGDSCarouselPaging.kt", m123676l = {138}, m123677m = "invokeSuspend")
            /* renamed from: ma3.d$c$c$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f186979d;

                /* renamed from: e */
                public final /* synthetic */ PagerState f186980e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PagerState pagerState, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f186980e = pagerState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f186980e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f186979d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        PagerState pagerState = this.f186980e;
                        int currentPage = pagerState.getCurrentPage() - 1;
                        this.f186979d = 1;
                        if (PagerState.animateScrollToPage$default(pagerState, currentPage, 0.0f, null, this, 6, null) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89968c(InterfaceC84103o0 interfaceC84103o0, PagerState pagerState) {
                super(0);
                this.f186977d = interfaceC84103o0;
                this.f186978e = pagerState;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f186977d, null, null, new a(this.f186978e, null), 3, null);
            }
        }

        /* compiled from: EGDSCarouselPaging.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ma3.d$c$d */
        public static final class d extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f186981d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f186982e;

            /* compiled from: EGDSCarouselPaging.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselPagingKt$EGDSCarousel$3$4$1", m123675f = "EGDSCarouselPaging.kt", m123676l = {149}, m123677m = "invokeSuspend")
            /* renamed from: ma3.d$c$d$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f186983d;

                /* renamed from: e */
                public final /* synthetic */ PagerState f186984e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PagerState pagerState, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f186984e = pagerState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f186984e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f186983d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        PagerState pagerState = this.f186984e;
                        int currentPage = pagerState.getCurrentPage() + 1;
                        this.f186983d = 1;
                        if (PagerState.animateScrollToPage$default(pagerState, currentPage, 0.0f, null, this, 6, null) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(InterfaceC84103o0 interfaceC84103o0, PagerState pagerState) {
                super(0);
                this.f186981d = interfaceC84103o0;
                this.f186982e = pagerState;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f186981d, null, null, new a(this.f186982e, null), 3, null);
            }
        }

        /* compiled from: EGDSCarouselPaging.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselPagingKt$EGDSCarousel$3$5$1", m123675f = "EGDSCarouselPaging.kt", m123676l = {161}, m123677m = "invokeSuspend")
        /* renamed from: ma3.d$c$e */
        public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f186985d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f186986e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Integer, Unit> f186987f;

            /* compiled from: EGDSCarouselPaging.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.d$c$e$a */
            public static final class a extends Lambda implements Function0<Integer> {

                /* renamed from: d */
                public final /* synthetic */ PagerState f186988d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PagerState pagerState) {
                    super(0);
                    this.f186988d = pagerState;
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                /* renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Integer invoke() {
                    return Integer.valueOf(this.f186988d.getCurrentPage());
                }
            }

            /* compiled from: EGDSCarouselPaging.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.d$c$e$b */
            public static final class b<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function1<Integer, Unit> f186989d;

                /* JADX WARN: Multi-variable type inference failed */
                public b(Function1<? super Integer, Unit> function1) {
                    this.f186989d = function1;
                }

                /* renamed from: a */
                public final Object m146644a(int i14, @NotNull Continuation<? super Unit> continuation) {
                    this.f186989d.invoke(Boxing.m123672d(i14));
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return m146644a(((Number) obj).intValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public e(PagerState pagerState, Function1<? super Integer, Unit> function1, Continuation<? super e> continuation) {
                super(2, continuation);
                this.f186986e = pagerState;
                this.f186987f = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new e(this.f186986e, this.f186987f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f186985d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f186986e)));
                    b bVar = new b(this.f186987f);
                    this.f186985d = 1;
                    if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super C42759h, Unit> function1, InterfaceC3172f2 interfaceC3172f2, PagerState pagerState, InterfaceC1936r0 interfaceC1936r0, boolean z14, int i14, InterfaceC0016l interfaceC0016l, boolean z15, boolean z16, boolean z17, Function1<? super Integer, Unit> function12, Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(3);
            this.f186955d = function1;
            this.f186956e = interfaceC3172f2;
            this.f186957f = pagerState;
            this.f186958g = interfaceC1936r0;
            this.f186959h = z14;
            this.f186960i = i14;
            this.f186961j = interfaceC0016l;
            this.f186962k = z15;
            this.f186963l = z16;
            this.f186964m = z17;
            this.f186965n = function12;
            this.f186966o = function3;
        }

        /* renamed from: g */
        private static final boolean m146637g(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: a */
        public final void m146638a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(75988941, i15, -1, "com.expediagroup.egds.components.core.composables.carousel.EGDSCarousel.<anonymous> (EGDSCarouselPaging.kt:84)");
            }
            float fMo7530f = BoxWithConstraints.mo7530f();
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(785897244);
            boolean zMo12277w = interfaceC3048a.mo12277w(fMo7530f) | interfaceC3048a.mo12268t(this.f186955d);
            Function1<C42759h, Unit> function1 = this.f186955d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(fMo7530f, function1, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 70);
            Modifier.Companion companion = Modifier.INSTANCE;
            C2287l.m8566a(this.f186957f, C2043r1.m7573h(C3080h.m12843a(companion, this.f186956e), 0.0f, 1, null), null, null, 0, 0.0f, null, this.f186958g, this.f186959h, false, null, null, null, C76975c.m241308e(1147534447, true, new b(this.f186960i, this.f186966o), interfaceC3048a, 54), interfaceC3048a, 0, 3072, 7804);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            boolean z14 = (this.f186962k || m146637g(C0012h.m13a(this.f186961j, interfaceC3048a, 6)) || !this.f186963l) && (this.f186960i > 1);
            float fM146567c = C46539b.m146567c(this.f186964m, fMo7530f, interfaceC3048a, 0);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            C46539b.m146566b(BoxWithConstraints.mo7508d(companion, companion3.m12805h()), C42759h.m134762p((-1) * fM146567c), this.f186957f.getCurrentPage() != 0 && z14, new C89968c(coroutineScope, this.f186957f), interfaceC3048a, 0, 0);
            C46539b.m146565a(BoxWithConstraints.mo7508d(companion, companion3.m12803f()), fM146567c, this.f186957f.getCurrentPage() != this.f186960i + (-1) && z14, new d(coroutineScope, this.f186957f), interfaceC3048a, 0, 0);
            C57242a.m178477f(this.f186957f, BoxWithConstraints.mo7508d(companion, companion3.m12799b()), this.f186963l, interfaceC3048a, 0, 0);
            PagerState pagerState = this.f186957f;
            interfaceC3048a.mo12271u(785984859);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f186957f) | interfaceC3048a.mo12268t(this.f186965n);
            PagerState pagerState2 = this.f186957f;
            Function1<Integer, Unit> function12 = this.f186965n;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new e(pagerState2, function12, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(pagerState, (Function2) objMo12199O3, interfaceC3048a, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m146638a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselPaging.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.d$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f186990d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f186991e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3172f2 f186992f;

        /* renamed from: g */
        public final /* synthetic */ boolean f186993g;

        /* renamed from: h */
        public final /* synthetic */ boolean f186994h;

        /* renamed from: i */
        public final /* synthetic */ boolean f186995i;

        /* renamed from: j */
        public final /* synthetic */ boolean f186996j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC1936r0 f186997k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f186998l;

        /* renamed from: m */
        public final /* synthetic */ Function1<C42759h, Unit> f186999m;

        /* renamed from: n */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f187000n;

        /* renamed from: o */
        public final /* synthetic */ int f187001o;

        /* renamed from: p */
        public final /* synthetic */ int f187002p;

        /* renamed from: q */
        public final /* synthetic */ int f187003q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Modifier modifier, PagerState pagerState, InterfaceC3172f2 interfaceC3172f2, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC1936r0 interfaceC1936r0, Function1<? super Integer, Unit> function1, Function1<? super C42759h, Unit> function12, Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15, int i16) {
            super(2);
            this.f186990d = modifier;
            this.f186991e = pagerState;
            this.f186992f = interfaceC3172f2;
            this.f186993g = z14;
            this.f186994h = z15;
            this.f186995i = z16;
            this.f186996j = z17;
            this.f186997k = interfaceC1936r0;
            this.f186998l = function1;
            this.f186999m = function12;
            this.f187000n = function3;
            this.f187001o = i14;
            this.f187002p = i15;
            this.f187003q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46541d.m146633a(this.f186990d, this.f186991e, this.f186992f, this.f186993g, this.f186994h, this.f186995i, this.f186996j, this.f186997k, this.f186998l, this.f186999m, this.f187000n, interfaceC3048a, C53512x1.m167679a(this.f187001o | 1), C53512x1.m167679a(this.f187002p), this.f187003q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146633a(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.PagerState r24, androidx.compose.p019ui.graphics.InterfaceC3172f2 r25, boolean r26, boolean r27, boolean r28, boolean r29, androidx.compose.foundation.gestures.InterfaceC1936r0 r30, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r31, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, int r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ma3.C46541d.m146633a(androidx.compose.ui.Modifier, androidx.compose.foundation.pager.PagerState, androidx.compose.ui.graphics.f2, boolean, boolean, boolean, boolean, androidx.compose.foundation.gestures.r0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: b */
    public static final InterfaceC1936r0 m146634b(PagerState pagerState, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1963431650);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1963431650, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.defaultTargetedFlingBehavior (EGDSCarouselPaging.kt:168)");
        }
        InterfaceC1936r0 interfaceC1936r0M8562a = C2285j.f11490a.m8562a(pagerState, InterfaceC2300y.INSTANCE.m8617a(1), null, null, 0.0f, interfaceC3048a, (i14 & 14) | (C2285j.f11491b << 15), 28);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC1936r0M8562a;
    }

    /* compiled from: EGDSCarouselPaging.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.d$a */
    public static final class a extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final a f186953d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m146635a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146635a(int i14) {
        }
    }

    /* compiled from: EGDSCarouselPaging.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.d$b */
    public static final class b extends Lambda implements Function1<C42759h, Unit> {

        /* renamed from: d */
        public static final b f186954d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h) {
            m146636a(c42759h.m134769v());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146636a(float f14) {
        }
    }
}
