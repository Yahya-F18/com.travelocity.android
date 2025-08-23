package xn2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import du3.C23268a;
import j30.AnsweringTravellerQuestionsQuery;
import j30.TravellerSearchQuery;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l30.TravelerQAComponent;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import rz2.C66903q;
import sb3.AbstractC68185j;
import sn2.AbstractC69419a;
import tn2.C73784b;
import tn2.C73787e;
import tn2.C73788f;
import tz2.AbstractC74583o;
import vn2.AbstractC78110a;
import vn2.AbstractC78111b;
import wb3.AbstractC79142e;
import wb3.EnumC79139b;
import wb3.EnumC79141d;
import xl2.C83221g;
import xl2.ProductBottomSheetAttributes;
import xn2.C83502l1;
import xv3.InterfaceC84103o0;

/* compiled from: TravelerQAOverlay.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aX\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001ab\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00002!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aL\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u0019\u001a`\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00122!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001eH\u0007¢\u0006\u0004\b \u0010!\u001aV\u0010\"\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lvn2/b;", "travelerQaState", "Lj30/a$c;", "formData", "Lj30/b$d;", "overlayData", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lsn2/a;", "Lkotlin/ParameterName;", "name", "event", "", "onEvent", "C", "(Lvn2/b;Lj30/a$c;Lj30/b$d;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "state", "", "isNativePLVCEnabled", "L", "(Landroidx/compose/ui/Modifier;Lvn2/b;Lkotlin/jvm/functions/Function1;Lj30/a$c;Lj30/b$d;ZLandroidx/compose/runtime/a;II)V", "t", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lj30/a$c;Lvn2/b;Landroidx/compose/runtime/a;I)V", "O", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "S", "(Landroidx/compose/ui/Modifier;Lj30/a$c;Landroidx/compose/runtime/a;II)V", "J", "searchQueryData", "Lkotlin/Function0;", "onClick", "w", "(Landroidx/compose/ui/Modifier;Lj30/b$d;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "F", "(Landroidx/compose/ui/Modifier;Lj30/b$d;Lvn2/b;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn2.l1 */
/* loaded from: classes2.dex */
public final class C83502l1 {

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayKt$TravelerQACTAButton$2$1", m123675f = "TravelerQAOverlay.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xn2.l1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344280d;

        /* renamed from: e */
        public final /* synthetic */ ClickStreamEventFragment f344281e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC69419a, Unit> f344282f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ClickStreamEventFragment clickStreamEventFragment, Function1<? super AbstractC69419a, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f344281e = clickStreamEventFragment;
            this.f344282f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f344281e, this.f344282f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f344280d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClickStreamEventFragment clickStreamEventFragment = this.f344281e;
            if (clickStreamEventFragment != null) {
                this.f344282f.invoke(new AbstractC69419a.i(clickStreamEventFragment));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.l1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AnsweringTravellerQuestionsQuery.Data f344283d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f344284e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f344285f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC78111b f344286g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC69419a, Unit> f344287h;

        /* renamed from: i */
        public final /* synthetic */ TravellerSearchQuery.Data f344288i;

        /* renamed from: j */
        public final /* synthetic */ boolean f344289j;

        /* compiled from: TravelerQAOverlay.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xn2.l1$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f344290d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC78111b f344291e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC69419a, Unit> f344292f;

            /* renamed from: g */
            public final /* synthetic */ AnsweringTravellerQuestionsQuery.Data f344293g;

            /* renamed from: h */
            public final /* synthetic */ TravellerSearchQuery.Data f344294h;

            /* renamed from: i */
            public final /* synthetic */ boolean f344295i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Modifier modifier, AbstractC78111b abstractC78111b, Function1<? super AbstractC69419a, Unit> function1, AnsweringTravellerQuestionsQuery.Data data, TravellerSearchQuery.Data data2, boolean z14) {
                this.f344290d = modifier;
                this.f344291e = abstractC78111b;
                this.f344292f = function1;
                this.f344293g = data;
                this.f344294h = data2;
                this.f344295i = z14;
            }

            /* renamed from: a */
            public final void m263185a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1095084171, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlay.<anonymous>.<anonymous> (TravelerQAOverlay.kt:103)");
                }
                C83502l1.m263149L(this.f344290d, this.f344291e, this.f344292f, this.f344293g, this.f344294h, this.f344295i, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m263185a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(AnsweringTravellerQuestionsQuery.Data data, Function0<Unit> function0, Modifier modifier, AbstractC78111b abstractC78111b, Function1<? super AbstractC69419a, Unit> function1, TravellerSearchQuery.Data data2, boolean z14) {
            this.f344283d = data;
            this.f344284e = function0;
            this.f344285f = modifier;
            this.f344286g = abstractC78111b;
            this.f344287h = function1;
            this.f344288i = data2;
            this.f344289j = z14;
        }

        /* renamed from: a */
        public final void m263184a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-176958368, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlay.<anonymous> (TravelerQAOverlay.kt:96)");
            }
            C73788f c73788f = C73788f.f298122a;
            C83221g.m262565e(new ProductBottomSheetAttributes(false, c73788f.m232675f(this.f344283d), null, c73788f.m232674e(this.f344283d), null, true, 0.0f, 85, null), true, this.f344284e, C76975c.m241308e(-1095084171, true, new a(this.f344285f, this.f344286g, this.f344287h, this.f344283d, this.f344288i, this.f344289j), interfaceC3048a, 54), interfaceC3048a, 3120, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263184a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.l1$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<C42759h> f344296d;

        public c(InterfaceC53426d3<C42759h> interfaceC53426d3) {
            this.f344296d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m263186a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(328607611, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerQAOverlay.kt:338)");
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, this.f344296d.getValue().m134769v()), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m263186a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.l1$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f344297d;

        /* renamed from: e */
        public final /* synthetic */ TravellerSearchQuery.Data f344298e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC78111b f344299f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC69419a, Unit> f344300g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z14, TravellerSearchQuery.Data data, AbstractC78111b abstractC78111b, Function1<? super AbstractC69419a, Unit> function1) {
            this.f344297d = z14;
            this.f344298e = data;
            this.f344299f = abstractC78111b;
            this.f344300g = function1;
        }

        /* renamed from: a */
        public final void m263187a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48461s5;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1172042402, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerQAOverlay.kt:344)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (this.f344297d) {
                interfaceC3048a.mo12271u(893224220);
                fM48461s5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(893225052);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            C83479e.m263087b(this.f344298e, this.f344299f, C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, fM48461s5, 7, null), this.f344297d, this.f344300g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m263187a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.l1$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f344301d;

        /* renamed from: e */
        public final /* synthetic */ boolean f344302e;

        public e(boolean z14, boolean z15) {
            this.f344301d = z14;
            this.f344302e = z15;
        }

        /* renamed from: a */
        public final void m263188a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48112A5;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2097310528, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerQAOverlay.kt:359)");
            }
            if (this.f344301d) {
                interfaceC3048a.mo12271u(2043421836);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(2043425055);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TravelerQAOverlayDivier");
                if (this.f344302e) {
                    interfaceC3048a.mo12271u(2043433613);
                    fM48112A5 = C18518c.f60317a.m48168H5(interfaceC3048a, C18518c.f60318b);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(2043436093);
                    fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b);
                    interfaceC3048a.mo12262r();
                }
                C83502l1.m263147J(C1998d1.m7350m(modifierM15206a, 0.0f, fM48112A5, 1, null), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m263188a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.l1$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC78111b f344303d;

        /* renamed from: e */
        public final /* synthetic */ TravellerSearchQuery.Data f344304e;

        /* renamed from: f */
        public final /* synthetic */ boolean f344305f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC69419a, Unit> f344306g;

        /* JADX WARN: Multi-variable type inference failed */
        public f(AbstractC78111b abstractC78111b, TravellerSearchQuery.Data data, boolean z14, Function1<? super AbstractC69419a, Unit> function1) {
            this.f344303d = abstractC78111b;
            this.f344304e = data;
            this.f344305f = z14;
            this.f344306g = function1;
        }

        /* renamed from: a */
        public final void m263189a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(150249309, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerQAOverlay.kt:375)");
            }
            C83520r1.m263222e(this.f344303d, this.f344304e, Modifier.INSTANCE, this.f344305f, this.f344306g, interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m263189a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xn2.l1$g */
    public static final class g implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravellerSearchQuery.Data f344307d;

        /* renamed from: e */
        public final /* synthetic */ boolean f344308e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC69419a, Unit> f344309f;

        /* JADX WARN: Multi-variable type inference failed */
        public g(TravellerSearchQuery.Data data, boolean z14, Function1<? super AbstractC69419a, Unit> function1) {
            this.f344307d = data;
            this.f344308e = z14;
            this.f344309f = function1;
        }

        /* renamed from: h */
        public static final Unit m263191h(TravellerSearchQuery.Data data, Function1 function1) {
            ClientSideAnalytics clientSideAnalyticsM232629a = C73784b.m232629a(data);
            if (clientSideAnalyticsM232629a != null) {
                function1.invoke(new AbstractC69419a.a(clientSideAnalyticsM232629a));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m263192g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1324066237, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerQAOverlay.kt:380)");
            }
            TravellerSearchQuery.Data data = this.f344307d;
            boolean z14 = this.f344308e;
            Function1<AbstractC69419a, Unit> function1 = this.f344309f;
            interfaceC3048a.mo12271u(893278174);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f344307d) | interfaceC3048a.mo12268t(this.f344309f);
            final TravellerSearchQuery.Data data2 = this.f344307d;
            final Function1<AbstractC69419a, Unit> function12 = this.f344309f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xn2.m1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83502l1.g.m263191h(data2, function12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83502l1.m263180w(null, data, z14, function1, (Function0) objMo12199O, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m263192g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.l1$h */
    public static final class h implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f344310d;

        /* renamed from: e */
        public final /* synthetic */ boolean f344311e;

        public h(String str, boolean z14) {
            this.f344310d = str;
            this.f344311e = z14;
        }

        /* renamed from: a */
        public final void m263193a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(992865571, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerQAOverlay.kt:403)");
            }
            C83503m.m263196b(this.f344310d, this.f344311e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m263193a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.l1$i */
    public static final class i implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f344312d;

        public i(String str) {
            this.f344312d = str;
        }

        /* renamed from: a */
        public final void m263194a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1188752678, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerQAOverlay.kt:409)");
            }
            C83486g0.m263113x(C3519q2.m15206a(Modifier.INSTANCE, "TravelerQAOverlayNoResultsView"), this.f344312d, 0, null, interfaceC3048a, 6, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m263194a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayKt$TravelerQAOverlaySpinner$1$1", m123675f = "TravelerQAOverlay.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xn2.l1$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344313d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f344314e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C3143y c3143y, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f344314e = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f344314e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f344313d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f344314e.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m263138A(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m263139B(Modifier modifier, TravellerSearchQuery.Data data, boolean z14, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263180w(modifier, data, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m263140C(@NotNull final AbstractC78111b travelerQaState, final AnsweringTravellerQuestionsQuery.Data data, final TravellerSearchQuery.Data data2, Modifier modifier, @NotNull final Function1<? super AbstractC69419a, Unit> onEvent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(travelerQaState, "travelerQaState");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1721580716);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(travelerQaState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data2) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onEvent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1721580716, i16, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlay (TravelerQAOverlay.kt:83)");
            }
            boolean zM29135e = C6738a.m29135e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            interfaceC3048aMo12172C.mo12271u(-1150936509);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xn2.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83502l1.m263141D(data, onEvent);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21575f.m63405d(C21575f.m63406e(interfaceC3048aMo12172C, 0), C76975c.m241308e(-176958368, true, new b(data, (Function0) objMo12199O, modifier3, travelerQaState, onEvent, data2, zM29135e), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83502l1.m263142E(travelerQaState, data, data2, modifier2, onEvent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m263141D(AnsweringTravellerQuestionsQuery.Data data, Function1 function1) {
        function1.invoke(new AbstractC69419a.c(C73784b.m232630b(data)));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m263142E(AbstractC78111b abstractC78111b, AnsweringTravellerQuestionsQuery.Data data, TravellerSearchQuery.Data data2, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263140C(abstractC78111b, data, data2, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m263143F(Modifier modifier, final TravellerSearchQuery.Data data, @NotNull final AbstractC78111b state, final boolean z14, @NotNull final Function1<? super AbstractC69419a, Unit> onEvent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        float fM48461s5;
        final float fM48112A5;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(570043605);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(state) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onEvent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i18 = i16;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(570043605, i18, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayContent (TravelerQAOverlay.kt:315)");
            }
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            final AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            final boolean zM29132b = C6738a.m29132b(abstractC74583o);
            if (z14 || zM29132b) {
                interfaceC3048aMo12172C.mo12271u(-1124623487);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1124622655);
                fM48461s5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1124619967);
                fM48112A5 = C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else if (zM29132b) {
                interfaceC3048aMo12172C.mo12271u(-1124618207);
                fM48112A5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1124617023);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(-1124615874);
            int i19 = i18 & 7168;
            boolean zMo12274v = (i19 == 2048) | interfaceC3048aMo12172C.mo12274v(zM29132b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: xn2.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83502l1.m263144G(fM48112A5);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(fM48461s5);
            interfaceC3048aMo12172C.mo12271u(-559469177);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) | interfaceC3048aMo12172C.mo12203Q(data) | (i19 == 2048) | interfaceC3048aMo12172C.mo12203Q(state) | ((57344 & i18) == 16384) | interfaceC3048aMo12172C.mo12274v(zM29132b) | interfaceC3048aMo12172C.mo12203Q(abstractC74583o);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function1() { // from class: xn2.g1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C83502l1.m263145H(data, state, interfaceC53426d3, z14, onEvent, zM29132b, abstractC74583o, (InterfaceC2252x) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            Modifier modifier5 = modifier4;
            C2080b.m7739a(modifier5, lazyListStateM7737c, null, false, fVarM7434o, null, null, false, (Function1) objMo12199O2, interfaceC3048a2, i18 & 14, 236);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C83502l1.m263146I(modifier3, data, state, z14, onEvent, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final C42759h m263144G(float f14) {
        return C42759h.m134760k(f14);
    }

    /* renamed from: H */
    public static final Unit m263145H(TravellerSearchQuery.Data data, AbstractC78111b abstractC78111b, InterfaceC53426d3 interfaceC53426d3, boolean z14, Function1 function1, boolean z15, AbstractC74583o abstractC74583o, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(328607611, true, new c(interfaceC53426d3)), 3, null);
        if (data != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1172042402, true, new d(z14, data, abstractC78111b, function1)), 3, null);
        }
        if (abstractC78111b.getShowOverlayDivider()) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(2097310528, true, new e(z14, z15)), 3, null);
        }
        if (C73787e.m232665i(data) != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(150249309, true, new f(abstractC78111b, data, z14, function1)), 3, null);
        }
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1324066237, true, new g(data, z14, function1)), 3, null);
        String strM232661e = C73787e.m232661e(data);
        if (strM232661e != null) {
            if (!C6738a.m29138h(abstractC74583o)) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C83467a.f344148a.m263079a(), 3, null);
            }
            if (z15) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C83467a.f344148a.m263080b(), 3, null);
            }
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(992865571, true, new h(strM232661e, z14)), 3, null);
        }
        String noResultsMessage = abstractC78111b.getNoResultsMessage();
        if (noResultsMessage != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1188752678, true, new i(noResultsMessage)), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m263146I(Modifier modifier, TravellerSearchQuery.Data data, AbstractC78111b abstractC78111b, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263143F(modifier, data, abstractC78111b, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m263147J(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(880408440);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(880408440, i16, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlaySectionsDivider (TravelerQAOverlay.kt:264)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18452r.m46347a(Modifier.INSTANCE, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83502l1.m263148K(modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m263148K(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263147J(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0171  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263149L(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final vn2.AbstractC78111b r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super sn2.AbstractC69419a, kotlin.Unit> r26, final j30.AnsweringTravellerQuestionsQuery.Data r27, final j30.TravellerSearchQuery.Data r28, boolean r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83502l1.m263149L(androidx.compose.ui.Modifier, vn2.b, kotlin.jvm.functions.Function1, j30.a$c, j30.b$d, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final C42759h m263150M(float f14) {
        return C42759h.m134760k(f14);
    }

    /* renamed from: N */
    public static final Unit m263151N(Modifier modifier, AbstractC78111b abstractC78111b, Function1 function1, AnsweringTravellerQuestionsQuery.Data data, TravellerSearchQuery.Data data2, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263149L(modifier, abstractC78111b, function1, data, data2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m263152O(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(190909354);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(190909354, i16, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlaySpinner (TravelerQAOverlay.kt:217)");
            }
            interfaceC3048aMo12172C.mo12271u(1457291169);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1457293114);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1457294445);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                Boolean bool = Boolean.TRUE;
                interfaceC3048aMo12172C.mo12271u(1457296237);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new j(c3143y, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM13102a = C3144z.m13102a(modifier, c3143y);
            interfaceC3048aMo12172C.mo12271u(1457301933);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: xn2.j1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83502l1.m263153P(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM13102a, (Function1) objMo12199O4);
            interfaceC3048aMo12172C.mo12271u(1457304511);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: xn2.k1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83502l1.m263154Q((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM14150a, false, (Function1) objMo12199O5, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(Modifier.INSTANCE, "TravelerQAOverlaySpinner"), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j | 48, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83502l1.m263155R(modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m263153P(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m263154Q(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241424a());
        C77035t.m241600E0(semantics, 0.0f);
        C77035t.m241632d0(semantics, "Loading Search Results");
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m263155R(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263152O(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m263156S(final Modifier modifier, final AnsweringTravellerQuestionsQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        TravelerQAComponent.Body body;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-39910754);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-39910754, i16, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAResponseErrorBanner (TravelerQAOverlay.kt:252)");
            }
            AbstractC79142e.b bVar = new AbstractC79142e.b(EnumC79139b.f325966e);
            C73788f c73788f = C73788f.f298122a;
            TravelerQAComponent.ErrorMessage errorMessageM232671b = c73788f.m232671b(data);
            String heading = errorMessageM232671b != null ? errorMessageM232671b.getHeading() : null;
            TravelerQAComponent.ErrorMessage errorMessageM232671b2 = c73788f.m232671b(data);
            String text = (errorMessageM232671b2 == null || (body = errorMessageM232671b2.getBody()) == null) ? null : body.getText();
            String strM232672c = c73788f.m232672c(data);
            interfaceC3048aMo12172C.mo12271u(1418634877);
            Integer numM195972m = strM232672c != null ? C62963h.m195972m(strM232672c, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            EnumC79141d enumC79141d = EnumC79141d.f325973f;
            int i18 = (i16 & 14) | 1572864 | (AbstractC79142e.b.f325980c << 3);
            Modifier modifier2 = modifier;
            C18432h.m45947j(modifier2, bVar, heading, text, numM195972m, null, enumC79141d, interfaceC3048aMo12172C, i18, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83502l1.m263157T(modifier, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m263157T(Modifier modifier, AnsweringTravellerQuestionsQuery.Data data, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263156S(modifier, data, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m263177t(Modifier modifier, final Function1<? super AbstractC69419a, Unit> function1, final AnsweringTravellerQuestionsQuery.Data data, AbstractC78111b abstractC78111b, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        final AnsweringTravellerQuestionsQuery.Data data2;
        final Function1<? super AbstractC69419a, Unit> function12;
        final AbstractC78111b abstractC78111b2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1365264020);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(abstractC78111b) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC78111b2 = abstractC78111b;
            data2 = data;
            function12 = function1;
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1365264020, i15, -1, "com.eg.shareduicomponents.product.travelerQA.views.LoadInputView (TravelerQAOverlay.kt:192)");
            }
            interfaceC3048aMo12172C.mo12271u(704116824);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xn2.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83502l1.m263178u(data, function1, (AbstractC78110a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C83519r0.m263207j(modifier, data, function1, abstractC78111b, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112) | ((i15 << 3) & 896) | (i15 & 7168), 0);
            modifier2 = modifier;
            data2 = data;
            function12 = function1;
            abstractC78111b2 = abstractC78111b;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83502l1.m263179v(modifier2, function12, data2, abstractC78111b2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m263178u(AnsweringTravellerQuestionsQuery.Data data, Function1 function1, AbstractC78110a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC78110a.a) {
            function1.invoke(new AbstractC69419a.h(C73784b.m232633e(data)));
        } else {
            if (!(it instanceof AbstractC78110a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(new AbstractC69419a.f(C73784b.m232634f(data)));
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m263179v(Modifier modifier, Function1 function1, AnsweringTravellerQuestionsQuery.Data data, AbstractC78111b abstractC78111b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263177t(modifier, function1, data, abstractC78111b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014a  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263180w(androidx.compose.p019ui.Modifier r24, final j30.TravellerSearchQuery.Data r25, boolean r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super sn2.AbstractC69419a, kotlin.Unit> r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83502l1.m263180w(androidx.compose.ui.Modifier, j30.b$d, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m263181x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m263182y(Modifier modifier, TravellerSearchQuery.Data data, boolean z14, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263180w(modifier, data, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m263183z(Modifier modifier, TravellerSearchQuery.Data data, boolean z14, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263180w(modifier, data, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
