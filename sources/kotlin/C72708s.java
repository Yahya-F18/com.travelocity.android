package kotlin;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import db3.C21571b;
import db3.C21575f;
import du3.C23268a;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
import ke.Image;
import kotlin.C36709a2;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C72708s;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p176dc.AffiliatesGetAllShopsQuery;
import p237fc.AffiliatesGetTravelerShopsFailureResponse;
import p237fc.AffiliatesGetTravelerShopsSuccessResponse;
import p307i2.C33529t;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import uz2.AbstractC76863d;
import xa3.C81911b;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliatesViewMoreShops.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0014\u001a\u00020\u00042\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0018\u001a\u00020\u00042\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a%\u0010#\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a%\u0010&\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020%0\u000f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010$¨\u0006'²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ldc/b$c;", "state", "", "s", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "Lfc/q0;", "successResponse", "q", "(Lfc/q0;Landroidx/compose/runtime/a;I)V", "", "showTitleInToolbar", "o", "(Lfc/q0;ZLandroidx/compose/runtime/a;I)V", "", "Lfc/q0$c;", "viewMoreShopsHeading", "Landroidx/compose/ui/Modifier;", "modifier", "z", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lfc/q0$a;", "viewMoreShopsDescription", "x", "B", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lfc/q0$d;", "heroImage", "l", "(Lfc/q0$d;Landroidx/compose/runtime/a;I)V", "Lfc/q0$e;", "impressionAnalytics", "Ltz2/v;", "tracking", "G", "(Ljava/util/List;Ltz2/v;)V", "Lfc/l0$c;", "F", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tj1.s */
/* loaded from: classes18.dex */
public final class C72708s {

    /* compiled from: AffiliatesViewMoreShops.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tj1.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesGetTravelerShopsSuccessResponse f293558d;

        public a(AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse) {
            this.f293558d = affiliatesGetTravelerShopsSuccessResponse;
        }

        /* renamed from: h */
        public static final boolean m229032h(ScrollState scrollState, float f14) {
            return ((float) scrollState.m6678j()) > f14;
        }

        /* renamed from: i */
        public static final boolean m229033i(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: g */
        public final void m229034g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-775288332, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliateViewMoreTravelShops.<anonymous> (AffiliatesViewMoreShops.kt:145)");
            }
            final ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048a, 0, 1);
            final float fM134762p = C42759h.m134762p(50);
            interfaceC3048a.mo12271u(-182831969);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: tj1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C72708s.a.m229032h(scrollStateM6664c, fM134762p));
                    }
                });
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048a.mo12262r();
            Modifier modifierM6667f = ScrollKt.m6667f(C3519q2.m15206a(Modifier.INSTANCE, "affiliatesViewMoreShopsScrollableColumn"), scrollStateM6664c, false, null, false, 14, null);
            AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse = this.f293558d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C72708s.m229019o(affiliatesGetTravelerShopsSuccessResponse, m229033i(interfaceC53426d3), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (m229033i(interfaceC53426d3)) {
                C72703p0.m228982r(this.f293558d.getTitle(), this.f293558d.getShareButton(), this.f293558d.getDismissButton(), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m229034g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesViewMoreShops.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliatesViewMoreShopsKt$AffiliatesGetAllShops$1$2$1$1", m123675f = "AffiliatesViewMoreShops.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tj1.s$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f293559d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesGetTravelerShopsSuccessResponse f293560e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f293561f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f293560e = affiliatesGetTravelerShopsSuccessResponse;
            this.f293561f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f293560e, this.f293561f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f293559d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C72708s.m229004G(this.f293560e.m79765e(), this.f293561f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesViewMoreShops.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliatesViewMoreShopsKt$AffiliatesGetAllShops$1$3$1$1", m123675f = "AffiliatesViewMoreShops.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tj1.s$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f293562d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesGetTravelerShopsFailureResponse f293563e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f293564f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AffiliatesGetTravelerShopsFailureResponse affiliatesGetTravelerShopsFailureResponse, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f293563e = affiliatesGetTravelerShopsFailureResponse;
            this.f293564f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f293563e, this.f293564f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f293562d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C72708s.m229003F(this.f293563e.m79609c(), this.f293564f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesViewMoreShops.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliatesViewMoreShopsKt$AffiliatesGetAllShops$1$4$1$1", m123675f = "AffiliatesViewMoreShops.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tj1.s$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f293565d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesGetTravelerShopsFailureResponse f293566e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f293567f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AffiliatesGetTravelerShopsFailureResponse affiliatesGetTravelerShopsFailureResponse, InterfaceC74590v interfaceC74590v, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f293566e = affiliatesGetTravelerShopsFailureResponse;
            this.f293567f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f293566e, this.f293567f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f293565d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C72708s.m229003F(this.f293566e.m79609c(), this.f293567f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesViewMoreShops.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tj1.s$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f293568d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f293569e;

        public e(String str, Modifier modifier) {
            this.f293568d = str;
            this.f293569e = modifier;
        }

        /* renamed from: a */
        public final void m229035a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1068191028, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliatesViewMoreShopsHeading.<anonymous> (AffiliatesViewMoreShops.kt:290)");
            }
            C62931l.m195906b(this.f293569e, new EgdsHeading(this.f293568d, um0.f202303j), EnumC39133a.f151750h, null, 0, interfaceC3048a, 384, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m229035a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m228998A(List list, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m229030z(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m228999B(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1435241294);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1435241294, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliatesViewMoreShopsHeroScrim (AffiliatesViewMoreShops.kt:322)");
            }
            modifier2 = modifier;
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C72705q0.f293546a.m228990a())), modifier2, null, interfaceC3048aMo12172C, AbstractC6422c.a.f33425b | ((i15 << 3) & 112), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72708s.m229000C(modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m229000C(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228999B(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m229003F(List<AffiliatesGetTravelerShopsFailureResponse.ImpressionAnalytic> list, InterfaceC74590v interfaceC74590v) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent = ((AffiliatesGetTravelerShopsFailureResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent();
            if (affiliatesImpressionAnalyticEvent != null) {
                C75879b.m237812j(interfaceC74590v, affiliatesImpressionAnalyticEvent);
            }
        }
    }

    /* renamed from: G */
    public static final void m229004G(List<AffiliatesGetTravelerShopsSuccessResponse.ImpressionAnalytic> list, InterfaceC74590v interfaceC74590v) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent = ((AffiliatesGetTravelerShopsSuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent();
            if (affiliatesImpressionAnalyticEvent != null) {
                C75879b.m237816k(interfaceC74590v, affiliatesImpressionAnalyticEvent);
            }
        }
    }

    /* renamed from: l */
    public static final void m229016l(final AffiliatesGetTravelerShopsSuccessResponse.HeroImage heroImage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String strM120543g;
        InterfaceC3048a interfaceC3048a2;
        Image image;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1504853755);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(heroImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1504853755, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliateViewMoreShopHeroImage (AffiliatesViewMoreShops.kt:333)");
            }
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C42759h.m134762p(406));
            interfaceC3048aMo12172C.mo12271u(-1107289372);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tj1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72708s.m229017m((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241495c(modifierM7574i, (Function1) objMo12199O), "affiliatesViewMoreShopsHeroImage");
            if (heroImage == null || (image = heroImage.getImage()) == null || (strM120543g = image.m120543g()) == null) {
                strM120543g = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), modifierM15206a, null, null, EnumC62199a.f247576m, null, EnumC62201c.f247589g, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8108);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72708s.m229018n(heroImage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m229017m(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m229018n(AffiliatesGetTravelerShopsSuccessResponse.HeroImage heroImage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m229016l(heroImage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a1  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m229019o(final p237fc.AffiliatesGetTravelerShopsSuccessResponse r27, final boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C72708s.m229019o(fc.q0, boolean, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: p */
    public static final Unit m229020p(AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m229019o(affiliatesGetTravelerShopsSuccessResponse, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m229021q(@NotNull final AffiliatesGetTravelerShopsSuccessResponse successResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(successResponse, "successResponse");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1601439152);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(successResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1601439152, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliateViewMoreTravelShops (AffiliatesViewMoreShops.kt:143)");
            }
            C2774l3.m10993a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, 0L, 0L, null, 0.0f, C76975c.m241308e(-775288332, true, new a(successResponse), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72708s.m229022r(successResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m229022r(AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m229021q(affiliatesGetTravelerShopsSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m229023s(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesGetAllShopsQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesGetAllShopsQuery.GetTravelerShops getTravelerShops;
        AffiliatesGetAllShopsQuery.GetTravelerShops getTravelerShops2;
        AffiliatesGetAllShopsQuery.GetTravelerShops getTravelerShops3;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1948431991);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1948431991, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliatesGetAllShops (AffiliatesViewMoreShops.kt:81)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AbstractC76863d<AffiliatesGetAllShopsQuery.Data> value = state.getValue();
            AbstractC76863d<AffiliatesGetAllShopsQuery.Data> value2 = state.getValue();
            if (value2 instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(705960478);
                interfaceC3048aMo12172C.mo12271u(1546795572);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: tj1.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C72708s.m229024t(context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90447d0.m228942l((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                Unit unit = null;
                if (value2 instanceof AbstractC76863d.Success) {
                    interfaceC3048aMo12172C.mo12271u(706178563);
                    AffiliatesGetAllShopsQuery.Data dataMo240752a = value.mo240752a();
                    AffiliatesGetAllShopsQuery.AffiliatesTravelerShops affiliatesTravelerShops = dataMo240752a != null ? dataMo240752a.getAffiliatesTravelerShops() : null;
                    AffiliatesGetTravelerShopsSuccessResponse affiliatesGetTravelerShopsSuccessResponse = (affiliatesTravelerShops == null || (getTravelerShops3 = affiliatesTravelerShops.getGetTravelerShops()) == null) ? null : getTravelerShops3.getAffiliatesGetTravelerShopsSuccessResponse();
                    interfaceC3048aMo12172C.mo12271u(1546806050);
                    if (affiliatesGetTravelerShopsSuccessResponse != null) {
                        List<AffiliatesGetTravelerShopsSuccessResponse.ImpressionAnalytic> listM79765e = affiliatesGetTravelerShopsSuccessResponse.m79765e();
                        interfaceC3048aMo12172C.mo12271u(-391542638);
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(affiliatesGetTravelerShopsSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new b(affiliatesGetTravelerShopsSuccessResponse, interfaceC74590vM234673a, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90423g0.m167427g(listM79765e, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                        m229021q(affiliatesGetTravelerShopsSuccessResponse, interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    AffiliatesGetTravelerShopsFailureResponse affiliatesGetTravelerShopsFailureResponse = (affiliatesTravelerShops == null || (getTravelerShops2 = affiliatesTravelerShops.getGetTravelerShops()) == null) ? null : getTravelerShops2.getAffiliatesGetTravelerShopsFailureResponse();
                    if (affiliatesGetTravelerShopsFailureResponse != null) {
                        List<AffiliatesGetTravelerShopsFailureResponse.ImpressionAnalytic> listM79609c = affiliatesGetTravelerShopsFailureResponse.m79609c();
                        interfaceC3048aMo12172C.mo12271u(-391528273);
                        boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(affiliatesGetTravelerShopsFailureResponse) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new c(affiliatesGetTravelerShopsFailureResponse, interfaceC74590vM234673a, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90423g0.m167427g(listM79609c, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12271u(-391519261);
                        boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(context);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: tj1.i
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C72708s.m229026v(context);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90448f.m228957f((Function0) objMo12199O4, affiliatesGetTravelerShopsFailureResponse.getErrorView().getAffiliatesErrorView(), interfaceC3048aMo12172C, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(707380278);
                    AffiliatesGetAllShopsQuery.Data dataMo240752a2 = value.mo240752a();
                    AffiliatesGetAllShopsQuery.AffiliatesTravelerShops affiliatesTravelerShops2 = dataMo240752a2 != null ? dataMo240752a2.getAffiliatesTravelerShops() : null;
                    AffiliatesGetTravelerShopsFailureResponse affiliatesGetTravelerShopsFailureResponse2 = (affiliatesTravelerShops2 == null || (getTravelerShops = affiliatesTravelerShops2.getGetTravelerShops()) == null) ? null : getTravelerShops.getAffiliatesGetTravelerShopsFailureResponse();
                    interfaceC3048aMo12172C.mo12271u(1546845387);
                    if (affiliatesGetTravelerShopsFailureResponse2 != null) {
                        List<AffiliatesGetTravelerShopsFailureResponse.ImpressionAnalytic> listM79609c2 = affiliatesGetTravelerShopsFailureResponse2.m79609c();
                        interfaceC3048aMo12172C.mo12271u(-391503505);
                        boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(affiliatesGetTravelerShopsFailureResponse2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O5 = new d(affiliatesGetTravelerShopsFailureResponse2, interfaceC74590vM234673a, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90423g0.m167427g(listM79609c2, (Function2) objMo12199O5, interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12271u(-391494493);
                        boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(context);
                        Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O6 = new Function0() { // from class: tj1.j
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C72708s.m229025u(context);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90448f.m228957f((Function0) objMo12199O6, affiliatesGetTravelerShopsFailureResponse2.getErrorView().getAffiliatesErrorView(), interfaceC3048aMo12172C, 0);
                        unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    if (unit == null) {
                        C36709a2.m109701M(null, null, null, null, interfaceC3048aMo12172C, 0, 15);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72708s.m229027w(state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m229024t(Context context) {
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m229025u(Context context) {
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m229026v(Context context) {
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m229027w(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m229023s(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m229028x(final List<AffiliatesGetTravelerShopsSuccessResponse.Description> list, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesGetTravelerShopsSuccessResponse.Description description;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-403306246);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-403306246, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliatesViewMoreShopsDescription (AffiliatesViewMoreShops.kt:305)");
            }
            String text = (list == null || (description = (AffiliatesGetTravelerShopsSuccessResponse.Description) CollectionsKt.firstOrNull(list)) == null || (affiliatesSpannableText = description.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.firstOrNull(listM119443b)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            if (text == null) {
                text = "";
            }
            C18465v0.m46468a(text, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), modifier, C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 27648 | ((i15 << 3) & 896), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72708s.m229029y(list, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m229029y(List list, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m229028x(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m229030z(final List<AffiliatesGetTravelerShopsSuccessResponse.Heading> list, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesGetTravelerShopsSuccessResponse.Heading heading;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-983416704);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-983416704, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliatesViewMoreShopsHeading (AffiliatesViewMoreShops.kt:285)");
            }
            String text = (list == null || (heading = (AffiliatesGetTravelerShopsSuccessResponse.Heading) CollectionsKt.firstOrNull(list)) == null || (affiliatesSpannableText = heading.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.firstOrNull(listM119443b)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            if (text == null) {
                text = "";
            }
            C21575f.m63405d(C21571b.m63344a(interfaceC3048aMo12172C, 0), C76975c.m241308e(1068191028, true, new e(text, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72708s.m228998A(list, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
