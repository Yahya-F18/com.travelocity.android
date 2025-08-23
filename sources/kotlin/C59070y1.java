package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C59070y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ma3.C46540c;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollItemSpacingStyle;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationsGalleryQuery;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xa3.C81911b;
import xv3.InterfaceC84103o0;

/* compiled from: DiscoverDestinationsView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001aC\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\"²\u0006\u000e\u0010\u001d\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwm/k$j;", "data", "Lkotlin/Function1;", "", "", "onCategoryClick", "", "onHeadingVisibilityChanged", "u", "(Lwm/k$j;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lwm/k$n;", "heading", "s", "(Lwm/k$n;Landroidx/compose/runtime/a;I)V", "onVisibilityChanged", "n", "(Lwm/k$n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwm/k$g;", "carousel", "Lke/l;", "scrollAnalytics", "j", "(Lwm/k$g;Lke/l;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwm/k$u;", "item", "Landroidx/compose/ui/Modifier;", "modifier", "w", "(Lwm/k$u;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "isVisible", "", "scrollImpressionTriggered", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oy1.y1 */
/* loaded from: classes18.dex */
public final class C59070y1 {

    /* compiled from: DiscoverDestinationsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy1.y1$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Pair<DestinationsGalleryQuery.Item, DestinationsGalleryQuery.Item>> f234833d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f234834e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<Pair<DestinationsGalleryQuery.Item, DestinationsGalleryQuery.Item>> list, Function1<? super String, Unit> function1) {
            this.f234833d = list;
            this.f234834e = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m184861k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m184862m(Ref.FloatRef floatRef, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, floatRef.f160325d);
            floatRef.f160325d += 1.0f;
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m184863n(Ref.FloatRef floatRef, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, floatRef.f160325d);
            floatRef.f160325d += 1.0f;
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m184864i(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2069890002, i15, -1, "com.eg.shareduicomponents.destination.gallery.DiscoverDestinationsCarousel.<anonymous> (DiscoverDestinationsView.kt:175)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-396365544);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: oy1.v1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C59070y1.a.m184861k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            List<Pair<DestinationsGalleryQuery.Item, DestinationsGalleryQuery.Item>> list = this.f234833d;
            Function1<String, Unit> function1 = this.f234834e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Pair<DestinationsGalleryQuery.Item, DestinationsGalleryQuery.Item> pair = list.get(i14);
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            C59070y1.m184854w(pair.m122970e(), C77028m.m241498f(companion, false, new Function1() { // from class: oy1.w1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C59070y1.a.m184862m(floatRef, (InterfaceC77038w) obj);
                }
            }, 1, null), function1, interfaceC3048a, 0, 0);
            DestinationsGalleryQuery.Item itemM122971f = pair.m122971f();
            interfaceC3048a.mo12271u(2145956398);
            if (itemM122971f == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C59070y1.m184854w(itemM122971f, C77028m.m241498f(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), false, new Function1() { // from class: oy1.x1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C59070y1.a.m184863n(floatRef, (InterfaceC77038w) obj);
                    }
                }, 1, null), function1, interfaceC3048a2, 0, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m184864i(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoverDestinationsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.gallery.DiscoverDestinationsViewKt$DiscoverDestinationsCarousel$2$1", m123675f = "DiscoverDestinationsView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: oy1.y1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f234835d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f234836e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f234837f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Integer> f234838g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53449i1<Integer> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f234836e = interfaceC74590v;
            this.f234837f = clientSideAnalytics;
            this.f234838g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f234836e, this.f234837f, this.f234838g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f234835d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            int iM184842k = C59070y1.m184842k(this.f234838g);
            if (iM184842k == 0) {
                C59070y1.m184843l(this.f234838g, C59070y1.m184842k(this.f234838g) + 1);
            } else if (iM184842k == 1) {
                C68042r.m213549l(this.f234836e, this.f234837f);
                C59070y1.m184843l(this.f234838g, C59070y1.m184842k(this.f234838g) + 1);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DiscoverDestinationsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.gallery.DiscoverDestinationsViewKt$DiscoverDestinationsView$1$1$1", m123675f = "DiscoverDestinationsView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: oy1.y1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f234839d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f234840e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f234841f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f234840e = interfaceC74590v;
            this.f234841f = clientSideAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f234840e, this.f234841f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f234839d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f234840e, this.f234841f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DiscoverDestinationsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy1.y1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationsGalleryQuery.Item f234842d;

        /* compiled from: DiscoverDestinationsView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: oy1.y1$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ DestinationsGalleryQuery.Item f234843d;

            public a(DestinationsGalleryQuery.Item item) {
                this.f234843d = item;
            }

            /* renamed from: a */
            public final void m184866a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1355109499, i14, -1, "com.eg.shareduicomponents.destination.gallery.EGDSCardCarouselItem.<anonymous>.<anonymous> (DiscoverDestinationsView.kt:266)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                String strM143720j = C45622e0.m143720j(this.f234843d);
                if (strM143720j == null) {
                    strM143720j = "";
                }
                C18465v0.m46468a(strM143720j, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null), companion, 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m184866a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: DiscoverDestinationsView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: oy1.y1$d$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ DestinationsGalleryQuery.Item f234844d;

            public b(DestinationsGalleryQuery.Item item) {
                this.f234844d = item;
            }

            /* renamed from: a */
            public final void m184867a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(528314057, i14, -1, "com.eg.shareduicomponents.destination.gallery.EGDSCardCarouselItem.<anonymous>.<anonymous> (DiscoverDestinationsView.kt:277)");
                }
                EnumC62199a enumC62199a = EnumC62199a.f247572i;
                DestinationsGalleryQuery.Image imageM143717i = C45622e0.m143717i(this.f234844d);
                String url = imageM143717i != null ? imageM143717i.getUrl() : null;
                if (url == null) {
                    url = "";
                }
                C18399a0.m45666b(new AbstractC62206h.Remote(url, false, null, false, 14, null), null, null, null, enumC62199a, null, null, 0, false, null, null, null, null, interfaceC3048a, 24576, 0, 8174);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m184867a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public d(DestinationsGalleryQuery.Item item) {
            this.f234842d = item;
        }

        /* renamed from: a */
        public final void m184865a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2060009967, i14, -1, "com.eg.shareduicomponents.destination.gallery.EGDSCardCarouselItem.<anonymous> (DiscoverDestinationsView.kt:263)");
            }
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(1355109499, true, new a(this.f234842d), interfaceC3048a, 54))), null, C76975c.m241308e(528314057, true, new b(this.f234842d), interfaceC3048a, 54), interfaceC3048a, AbstractC6422c.a.f33425b | 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m184865a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m184825A(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: B */
    public static final Unit m184826B(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m184856y(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m184825A(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m184827C(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v) {
        if (clientSideAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, ClientSideAnalytics.m120728b(clientSideAnalytics, null, clientSideAnalytics.getReferrerId() + ".impression", vr0.f205001h, 1, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m184828D(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function1 function1, DestinationsGalleryQuery.Item item) {
        ClientSideAnalytics clientSideAnalyticsM120728b;
        DestinationsGalleryQuery.Card card;
        DestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard;
        String id4 = null;
        if (clientSideAnalytics != null) {
            clientSideAnalyticsM120728b = ClientSideAnalytics.m120728b(clientSideAnalytics, null, clientSideAnalytics.getReferrerId() + ".interaction", null, 5, null);
        } else {
            clientSideAnalyticsM120728b = null;
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM120728b);
        DestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem = item.getOnEGDSCardCarouselItem();
        if (onEGDSCardCarouselItem != null && (card = onEGDSCardCarouselItem.getCard()) != null && (onEGDSImageCard = card.getOnEGDSImageCard()) != null) {
            id4 = onEGDSImageCard.getId();
        }
        if (id4 == null) {
            id4 = "";
        }
        function1.invoke(id4);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m184829E(DestinationsGalleryQuery.Item item, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m184854w(item, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m184841j(@NotNull final DestinationsGalleryQuery.Carousel carousel, @NotNull final ClientSideAnalytics scrollAnalytics, @NotNull final Function1<? super String, Unit> onCategoryClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(carousel, "carousel");
        Intrinsics.checkNotNullParameter(scrollAnalytics, "scrollAnalytics");
        Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(169495332);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carousel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(scrollAnalytics) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCategoryClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(169495332, i15, -1, "com.eg.shareduicomponents.destination.gallery.DiscoverDestinationsCarousel (DiscoverDestinationsView.kt:145)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            List listM143708f = C45622e0.m143708f(carousel.m252656b());
            interfaceC3048aMo12172C.mo12271u(929523816);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            int size = listM143708f.size();
            CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle = new CarouselFreeScrollVisibleItemStyle(2, 4, 4);
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C46540c.m146583h(size, C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "DiscoverDestinationsCarousel"), cVarM12809l, lazyListStateM7737c, new CarouselFreeScrollItemSpacingStyle(c18518c.m48120B5(interfaceC3048aMo12172C, i16), null), carouselFreeScrollVisibleItemStyle, new CarouselFreeScrollPeekStyle(c18518c.m48128C5(interfaceC3048aMo12172C, i16), null), new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048aMo12172C, i16), null), null, false, false, null, null, null, null, C76975c.m241308e(-2069890002, true, new a(listM143708f, onCategoryClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (CarouselFreeScrollItemSpacingStyle.f216060d << 12) | 384 | (CarouselFreeScrollVisibleItemStyle.f216068d << 15) | (CarouselFreeScrollPeekStyle.f216064d << 18) | (AbstractC53901a.a.f216054e << 21), 196608, 32512);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (!lazyListStateM7737c.getCanScrollForward() && m184842k(interfaceC53449i1) < 2) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(929593913);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(scrollAnalytics);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new b(tracking, scrollAnalytics, interfaceC53449i1, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59070y1.m184844m(carousel, scrollAnalytics, onCategoryClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final int m184842k(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: l */
    public static final void m184843l(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: m */
    public static final Unit m184844m(DestinationsGalleryQuery.Carousel carousel, ClientSideAnalytics clientSideAnalytics, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184841j(carousel, clientSideAnalytics, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m184845n(@NotNull final DestinationsGalleryQuery.Heading heading, final Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(heading, "heading");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-779402880);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-779402880, i15, -1, "com.eg.shareduicomponents.destination.gallery.DiscoverDestinationsHeading (DiscoverDestinationsView.kt:108)");
            }
            final float density = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).getDensity();
            interfaceC3048aMo12172C.mo12271u(1115742233);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), "DiscoverDestinationsHeading");
            interfaceC3048aMo12172C.mo12271u(1115752149);
            boolean zMo12277w = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12277w(density);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: oy1.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C59070y1.m184846o(density, function1, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45685a(C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O2), new EGDSTypographyAttributes(heading.getDestinationRecommendationHeading().getTitle(), null, true, null, null, 0, 58, null), AbstractC52077e.g.f208213b, interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59070y1.m184847p(heading, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m184846o(float f14, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        C21063i c21063iM14158c = C3350x.m14158c(coordinates);
        InterfaceC3348w interfaceC3348wMo14055k0 = coordinates.mo14055k0();
        boolean z14 = false;
        int iM134845f = interfaceC3348wMo14055k0 != null ? C42769r.m134845f(interfaceC3348wMo14055k0.mo14052b()) : 0;
        float fM61933r = c21063iM14158c.m61933r() / f14;
        float fM61924i = c21063iM14158c.m61924i() / f14;
        if (fM61933r < iM134845f && fM61924i > 0.0f) {
            z14 = true;
        }
        if (z14 != m184848q(interfaceC53449i1)) {
            m184849r(interfaceC53449i1, z14);
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(m184848q(interfaceC53449i1)));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m184847p(DestinationsGalleryQuery.Heading heading, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184845n(heading, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final boolean m184848q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m184849r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final void m184850s(@NotNull final DestinationsGalleryQuery.Heading heading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(heading, "heading");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(96089712);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(96089712, i15, -1, "com.eg.shareduicomponents.destination.gallery.DiscoverDestinationsSuperHeading (DiscoverDestinationsView.kt:86)");
            }
            String superTitle = heading.getDestinationRecommendationHeading().getSuperTitle();
            if (superTitle != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), "DiscoverDestinationsSuperHeading"), new EGDSTypographyAttributes(superTitle, null, true, null, null, 0, 58, null), AbstractC52077e.e.f208193b, interfaceC3048aMo12172C, (AbstractC52077e.e.f208202k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59070y1.m184851t(heading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m184851t(DestinationsGalleryQuery.Heading heading, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184850s(heading, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m184852u(@NotNull final DestinationsGalleryQuery.DiscoverDestinations data, @NotNull final Function1<? super String, Unit> onCategoryClick, Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(460399874);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCategoryClick) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                function1 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(460399874, i16, -1, "com.eg.shareduicomponents.destination.gallery.DiscoverDestinationsView (DiscoverDestinationsView.kt:65)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ClientSideAnalytics clientSideAnalyticsM143710f1 = C45622e0.m143710f1(data);
            ClientSideAnalytics clientSideAnalyticsM143722j1 = C45622e0.m143722j1(data);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-439237937);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143710f1);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(tracking, clientSideAnalyticsM143710f1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            m184850s(data.getHeading(), interfaceC3048aMo12172C, 0);
            m184845n(data.getHeading(), function1, interfaceC3048aMo12172C, (i16 >> 3) & 112);
            m184841j(data.getCarousel(), clientSideAnalyticsM143722j1, onCategoryClick, interfaceC3048aMo12172C, (i16 << 3) & 896);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function1<? super Boolean, Unit> function12 = function1;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59070y1.m184853v(data, onCategoryClick, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m184853v(DestinationsGalleryQuery.DiscoverDestinations discoverDestinations, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m184852u(discoverDestinations, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m184854w(@org.jetbrains.annotations.NotNull final p709wm.DestinationsGalleryQuery.Item r27, androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C59070y1.m184854w(wm.k$u, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final int m184855x(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: y */
    public static final void m184856y(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: z */
    public static final int m184857z(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }
}
