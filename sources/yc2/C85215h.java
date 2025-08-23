package yc2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import gq1.C30572q;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p794z.C86417h;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import wc2.C79164m;
import xc2.C82456i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yc2.C85215h;
import zc2.AbstractC87103a;

/* compiled from: UniversalFullscreenGallery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0085\u0002\u0010\u001e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u001b\b\u0002\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r¢\u0006\u0002\b\u00142#\b\u0002\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000f0\r2:\b\u0002\u0010\u001d\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\u000e\u0010 \u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Item", "", "items", "Landroidx/compose/ui/Modifier;", "modifier", "", "launchAt", "", "persistButtons", "userScrollEnabled", "offsetButtonsInExpandedWindow", "Lz/h;", "flingBehavior", "Lkotlin/Function1;", "Ll2/h;", "", "onCarouselWidthChange", "Lkotlin/Function0;", "topBar", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "overlay", "Lzc2/a;", "Lkotlin/ParameterName;", "name", "event", "onEvent", "Lkotlin/Function2;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "item", "e", "(Ljava/util/List;Landroidx/compose/ui/Modifier;IZZZLz/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "showOverlay", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yc2.h */
/* loaded from: classes19.dex */
public final class C85215h {

    /* compiled from: UniversalFullscreenGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yc2.h$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C86417h f350802d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f350803e;

        /* renamed from: f */
        public final /* synthetic */ boolean f350804f;

        /* renamed from: g */
        public final /* synthetic */ boolean f350805g;

        /* renamed from: h */
        public final /* synthetic */ boolean f350806h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC87103a, Unit> f350807i;

        /* renamed from: j */
        public final /* synthetic */ Function1<C42759h, Unit> f350808j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f350809k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f350810l;

        /* renamed from: m */
        public final /* synthetic */ List<Item> f350811m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC84103o0 f350812n;

        /* renamed from: o */
        public final /* synthetic */ Function4<Integer, Item, InterfaceC3048a, Integer, Unit> f350813o;

        /* compiled from: UniversalFullscreenGallery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: yc2.h$a$a, reason: collision with other inner class name */
        public static final class C90335a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f350814d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f350815e;

            /* renamed from: f */
            public final /* synthetic */ List<Item> f350816f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f350817g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC87103a, Unit> f350818h;

            /* compiled from: UniversalFullscreenGallery.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.gallery.universal.ui.screen.UniversalFullscreenGalleryKt$UniversalFullscreenGallery$3$1$2$1$1", m123675f = "UniversalFullscreenGallery.kt", m123676l = {112}, m123677m = "invokeSuspend")
            /* renamed from: yc2.h$a$a$a, reason: collision with other inner class name */
            public static final class C90336a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f350819d;

                /* renamed from: e */
                public final /* synthetic */ PagerState f350820e;

                /* renamed from: f */
                public final /* synthetic */ AbstractC87103a f350821f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90336a(PagerState pagerState, AbstractC87103a abstractC87103a, Continuation<? super C90336a> continuation) {
                    super(2, continuation);
                    this.f350820e = pagerState;
                    this.f350821f = abstractC87103a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90336a(this.f350820e, this.f350821f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f350819d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        PagerState pagerState = this.f350820e;
                        int index = ((AbstractC87103a.FullscreenNavBoxTap) this.f350821f).getIndex();
                        this.f350819d = 1;
                        if (PagerState.animateScrollToPage$default(pagerState, index, 0.0f, null, this, 6, null) == objM68194g) {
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
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C90336a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C90335a(Function3<? super InterfaceC2021k, ? super InterfaceC3048a, ? super Integer, Unit> function3, PagerState pagerState, List<? extends Item> list, InterfaceC84103o0 interfaceC84103o0, Function1<? super AbstractC87103a, Unit> function1) {
                this.f350814d = function3;
                this.f350815e = pagerState;
                this.f350816f = list;
                this.f350817g = interfaceC84103o0;
                this.f350818h = function1;
            }

            /* renamed from: h */
            public static final Unit m267855h(InterfaceC84103o0 interfaceC84103o0, Function1 function1, PagerState pagerState, AbstractC87103a event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof AbstractC87103a.FullscreenNavBoxTap) {
                    C84086k.m264625d(interfaceC84103o0, null, null, new C90336a(pagerState, event, null), 3, null);
                    function1.invoke(event);
                } else {
                    function1.invoke(event);
                }
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m267856g(InterfaceC2021k SharedUiCarousel, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Unit unit;
                Intrinsics.checkNotNullParameter(SharedUiCarousel, "$this$SharedUiCarousel");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(SharedUiCarousel) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(426272549, i14, -1, "com.eg.shareduicomponents.lodging.gallery.universal.ui.screen.UniversalFullscreenGallery.<anonymous>.<anonymous> (UniversalFullscreenGallery.kt:105)");
                }
                Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> function3 = this.f350814d;
                interfaceC3048a.mo12271u(-2026339121);
                if (function3 == null) {
                    unit = null;
                } else {
                    function3.invoke(SharedUiCarousel, interfaceC3048a, Integer.valueOf(i14 & 14));
                    unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                if (unit == null) {
                    int currentPage = this.f350815e.getCurrentPage();
                    int size = this.f350816f.size();
                    interfaceC3048a.mo12271u(-2026333365);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f350817g) | interfaceC3048a.mo12268t(this.f350815e) | interfaceC3048a.mo12268t(this.f350818h);
                    final InterfaceC84103o0 interfaceC84103o0 = this.f350817g;
                    final Function1<AbstractC87103a, Unit> function1 = this.f350818h;
                    final PagerState pagerState = this.f350815e;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: yc2.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C85215h.a.C90335a.m267855h(interfaceC84103o0, function1, pagerState, (AbstractC87103a) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C82456i.m260464i(SharedUiCarousel, currentPage, size, (Function1) objMo12199O, interfaceC3048a, i14 & 14, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m267856g(interfaceC2021k, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: UniversalFullscreenGallery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: yc2.h$a$b */
        public static final class b implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<Item> f350822d;

            /* renamed from: e */
            public final /* synthetic */ Function4<Integer, Item, InterfaceC3048a, Integer, Unit> f350823e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC87103a, Unit> f350824f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f350825g;

            /* compiled from: UniversalFullscreenGallery.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: yc2.h$a$b$a, reason: collision with other inner class name */
            public static final class C90337a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Pair<String, String> f350826d;

                public C90337a(Pair<String, String> pair) {
                    this.f350826d = pair;
                }

                /* renamed from: a */
                public final void m267860a(InterfaceC2021k UniversalImage, InterfaceC3048a interfaceC3048a, int i14) {
                    int i15;
                    Intrinsics.checkNotNullParameter(UniversalImage, "$this$UniversalImage");
                    if ((i14 & 6) == 0) {
                        i15 = i14 | (interfaceC3048a.mo12268t(UniversalImage) ? 4 : 2);
                    } else {
                        i15 = i14;
                    }
                    if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(2125853193, i15, -1, "com.eg.shareduicomponents.lodging.gallery.universal.ui.screen.UniversalFullscreenGallery.<anonymous>.<anonymous>.<anonymous> (UniversalFullscreenGallery.kt:136)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                    Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7561E(C2043r1.m7573h(UniversalImage.mo7508d(companion, companion2.m12799b()), 0.0f, 1, null), null, false, 3, null), C18516a.a.f60312a.m48097b(interfaceC3048a, C18516a.a.f60313b), null, 2, null);
                    Pair<String, String> pair = this.f350826d;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    C18465v0.m46468a(pair.m122971f(), new AbstractC52073a.d(null, EnumC52075c.f208141l, 0, null, 13, null), C1998d1.m7348k(companion, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
                    interfaceC3048a.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
                    m267860a(interfaceC2021k, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b(List<? extends Item> list, Function4<? super Integer, ? super Item, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function1<? super AbstractC87103a, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f350822d = list;
                this.f350823e = function4;
                this.f350824f = function1;
                this.f350825g = interfaceC53449i1;
            }

            /* renamed from: h */
            public static final Unit m267858h(Function1 function1, int i14, InterfaceC53449i1 interfaceC53449i1, AbstractC87103a event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof AbstractC87103a.ImageTap) {
                    if (!((AbstractC87103a.ImageTap) event).getZoomedIn()) {
                        C85215h.m267847j(interfaceC53449i1, !C85215h.m267846i(interfaceC53449i1));
                    }
                    function1.invoke(new AbstractC87103a.FullscreenItemTap(i14));
                } else if (event instanceof AbstractC87103a.ImageDoubleTap) {
                    C85215h.m267847j(interfaceC53449i1, !((AbstractC87103a.ImageDoubleTap) event).getZoomedIn());
                    function1.invoke(event);
                } else if (event instanceof AbstractC87103a.ImagePinch) {
                    C85215h.m267847j(interfaceC53449i1, !((AbstractC87103a.ImagePinch) event).getZoomedIn());
                    function1.invoke(event);
                } else {
                    function1.invoke(event);
                }
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m267859g(final int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
                int i16;
                Unit unit;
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
                    C3049b.m12472S(-1619756830, i16, -1, "com.eg.shareduicomponents.lodging.gallery.universal.ui.screen.UniversalFullscreenGallery.<anonymous>.<anonymous> (UniversalFullscreenGallery.kt:124)");
                }
                Pair<String, String> pairM249538I = C79164m.m249538I(this.f350822d.get(i14));
                Function4<Integer, Item, InterfaceC3048a, Integer, Unit> function4 = this.f350823e;
                interfaceC3048a.mo12271u(-2026312190);
                if (function4 == 0) {
                    unit = null;
                } else {
                    function4.invoke(Integer.valueOf(i14), this.f350822d.get(i14), interfaceC3048a, Integer.valueOf(i16 & 14));
                    unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                if (unit == null) {
                    AbstractC62206h.Remote remote = new AbstractC62206h.Remote(pairM249538I.m122970e(), false, null, false, 14, null);
                    String strM122971f = pairM249538I.m122971f();
                    boolean zM267846i = C85215h.m267846i(this.f350825g);
                    EnumC62201c enumC62201c = EnumC62201c.f247586d;
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null), "uni_vr_sal_fullscreen_gallery_item");
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(2125853193, true, new C90337a(pairM249538I), interfaceC3048a, 54);
                    interfaceC3048a.mo12271u(-2026273413);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f350824f) | ((i16 & 14) == 4);
                    final Function1<AbstractC87103a, Unit> function1 = this.f350824f;
                    final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f350825g;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: yc2.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C85215h.a.b.m267858h(function1, i14, interfaceC53449i1, (AbstractC87103a) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C79164m.m249552n(remote, strM122971f, modifierM15206a, null, null, null, enumC62201c, 0, false, false, zM267846i, true, null, null, interfaceC76973aM241308e, null, (Function1) objMo12199O, interfaceC3048a, 1573248, 24624, 46008);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
                m267859g(num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C86417h c86417h, PagerState pagerState, boolean z14, boolean z15, boolean z16, Function1<? super AbstractC87103a, Unit> function1, Function1<? super C42759h, Unit> function12, InterfaceC53449i1<Boolean> interfaceC53449i1, Function3<? super InterfaceC2021k, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<? extends Item> list, InterfaceC84103o0 interfaceC84103o0, Function4<? super Integer, ? super Item, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            this.f350802d = c86417h;
            this.f350803e = pagerState;
            this.f350804f = z14;
            this.f350805g = z15;
            this.f350806h = z16;
            this.f350807i = function1;
            this.f350808j = function12;
            this.f350809k = interfaceC53449i1;
            this.f350810l = function3;
            this.f350811m = list;
            this.f350812n = interfaceC84103o0;
            this.f350813o = function4;
        }

        /* renamed from: h */
        public static final Unit m267852h(Function1 function1, int i14) {
            function1.invoke(new AbstractC87103a.FullscreenPageChange(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m267853g(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-621714887, i15, -1, "com.eg.shareduicomponents.lodging.gallery.universal.ui.screen.UniversalFullscreenGallery.<anonymous> (UniversalFullscreenGallery.kt:94)");
            }
            InterfaceC1936r0 interfaceC1936r0M91254h = this.f350802d;
            interfaceC3048a.mo12271u(-170515656);
            if (interfaceC1936r0M91254h == null) {
                interfaceC1936r0M91254h = C30572q.m91254h(this.f350803e, interfaceC3048a, 0);
            }
            InterfaceC1936r0 interfaceC1936r0 = interfaceC1936r0M91254h;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-170507488);
            InterfaceC76973a interfaceC76973aM241308e = C85215h.m267846i(this.f350809k) ? C76975c.m241308e(426272549, true, new C90335a(this.f350810l, this.f350803e, this.f350811m, this.f350812n, this.f350807i), interfaceC3048a, 54) : null;
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, paddingValues), "uni_vr_sal_fullscreen_gallery");
            PagerState pagerState = this.f350803e;
            boolean z14 = this.f350804f;
            boolean z15 = this.f350805g;
            boolean z16 = this.f350806h;
            interfaceC3048a.mo12271u(-170513013);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f350807i);
            final Function1<AbstractC87103a, Unit> function1 = this.f350807i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: yc2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85215h.a.m267852h(function1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30572q.m91250d(pagerState, modifierM15206a, null, false, z14, z15, z16, interfaceC1936r0, (Function1) objMo12199O, this.f350808j, interfaceC76973aM241308e, C76975c.m241308e(-1619756830, true, new b(this.f350811m, this.f350813o, this.f350807i, this.f350809k), interfaceC3048a, 54), interfaceC3048a, 3072, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m267853g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <Item> void m267842e(@org.jetbrains.annotations.NotNull final java.util.List<? extends Item> r46, androidx.compose.p019ui.Modifier r47, int r48, boolean r49, boolean r50, boolean r51, p794z.C86417h r52, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r53, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r54, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r55, kotlin.jvm.functions.Function1<? super zc2.AbstractC87103a, kotlin.Unit> r56, kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super Item, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r57, androidx.compose.runtime.InterfaceC3048a r58, final int r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.C85215h.m267842e(java.util.List, androidx.compose.ui.Modifier, int, boolean, boolean, boolean, z.h, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m267843f(C42759h c42759h) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m267844g(AbstractC87103a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final int m267845h(List list) {
        return list.size();
    }

    /* renamed from: i */
    public static final boolean m267846i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m267847j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m267848k(List list, Modifier modifier, int i14, boolean z14, boolean z15, boolean z16, C86417h c86417h, Function1 function1, Function2 function2, Function3 function3, Function1 function12, Function4 function4, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m267842e(list, modifier, i14, z14, z15, z16, c86417h, function1, function2, function3, function12, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
