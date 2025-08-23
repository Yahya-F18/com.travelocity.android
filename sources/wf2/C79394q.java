package wf2;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.lodging.C9324R;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject;
import du3.C23268a;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import s72.C68042r;
import sy.EtpDialog;
import sy.RatePlan;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xf2.C82672a;
import xf2.C82673b;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: ETPFullSheet.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lsy/qt;", "ratePlan", "Lcom/eg/shareduicomponents/pricesummary/b;", "priceSummaryActionPattern", "Lkotlin/Function2;", "", "", "callback", "Lkotlin/Function0;", "onClose", "d", "(Lsy/qt;Lcom/eg/shareduicomponents/pricesummary/b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wf2.q */
/* loaded from: classes19.dex */
public final class C79394q {

    /* compiled from: ETPFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wf2.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RatePlan f327345d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f327346e;

        /* renamed from: f */
        public final /* synthetic */ C82673b f327347f;

        /* renamed from: g */
        public final /* synthetic */ String f327348g;

        /* renamed from: h */
        public final /* synthetic */ C79378a0 f327349h;

        /* compiled from: ETPFullSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.etp.ETPFullSheetKt$ETPFullSheet$2$1$1", m123675f = "ETPFullSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: wf2.q$a$a, reason: collision with other inner class name */
        public static final class C90288a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f327350d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f327351e;

            /* renamed from: f */
            public final /* synthetic */ C82673b f327352f;

            /* renamed from: g */
            public final /* synthetic */ String f327353g;

            /* renamed from: h */
            public final /* synthetic */ RatePlan f327354h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90288a(InterfaceC74590v interfaceC74590v, C82673b c82673b, String str, RatePlan ratePlan, Continuation<? super C90288a> continuation) {
                super(2, continuation);
                this.f327351e = interfaceC74590v;
                this.f327352f = c82673b;
                this.f327353g = str;
                this.f327354h = ratePlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90288a(this.f327351e, this.f327352f, this.f327353g, this.f327354h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                EtpDialog etpDialog;
                EtpDialog.Toolbar toolbar;
                EtpDialog.ClientSideAnalytics1 clientSideAnalytics;
                C23268a.m68194g();
                if (this.f327350d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InterfaceC74590v.a.m234672f(this.f327351e, this.f327352f.getEventName(), this.f327352f.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), null, this.f327352f.m261150c(), 4, null);
                C82672a.f341326a.m261147e(this.f327351e, this.f327353g);
                RatePlan.ReserveCallToAction reserveCallToAction = this.f327354h.getReserveCallToAction();
                ClientSideAnalytics clientSideAnalytics2 = (reserveCallToAction == null || (etpDialog = reserveCallToAction.getEtpDialog()) == null || (toolbar = etpDialog.getToolbar()) == null || (clientSideAnalytics = toolbar.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getClientSideAnalytics();
                if (clientSideAnalytics2 != null) {
                    C68042r.m213549l(this.f327351e, clientSideAnalytics2);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90288a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(RatePlan ratePlan, InterfaceC74590v interfaceC74590v, C82673b c82673b, String str, C79378a0 c79378a0) {
            this.f327345d = ratePlan;
            this.f327346e = interfaceC74590v;
            this.f327347f = c82673b;
            this.f327348g = str;
            this.f327349h = c79378a0;
        }

        /* renamed from: a */
        public final void m250272a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1836584990, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.ETPFullSheet.<anonymous> (ETPFullSheet.kt:54)");
            }
            RatePlan ratePlan = this.f327345d;
            interfaceC3048a.mo12271u(-406880365);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f327346e) | interfaceC3048a.mo12203Q(this.f327347f) | interfaceC3048a.mo12268t(this.f327348g) | interfaceC3048a.mo12203Q(this.f327345d);
            InterfaceC74590v interfaceC74590v = this.f327346e;
            C82673b c82673b = this.f327347f;
            String str = this.f327348g;
            RatePlan ratePlan2 = this.f327345d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C90288a(interfaceC74590v, c82673b, str, ratePlan2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(ratePlan, (Function2) objMo12199O, interfaceC3048a, 0);
            C79389l.m250245l(this.f327349h, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m250272a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m250267d(@NotNull final RatePlan ratePlan, PriceSummaryActionPatternObject priceSummaryActionPatternObject, @NotNull final Function2<? super Boolean, ? super RatePlan, Unit> callback, @NotNull final Function0<Unit> onClose, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final PriceSummaryActionPatternObject priceSummaryActionPatternObject2;
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1795424761);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummaryActionPatternObject) : interfaceC3048aMo12172C.mo12203Q(priceSummaryActionPatternObject) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(callback) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            priceSummaryActionPatternObject2 = priceSummaryActionPatternObject;
        } else {
            PriceSummaryActionPatternObject priceSummaryActionPatternObject3 = i17 != 0 ? null : priceSummaryActionPatternObject;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1795424761, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.ETPFullSheet (ETPFullSheet.kt:24)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            String payload = null;
            C79378a0 c79378a0 = new C79378a0(ratePlan, callback);
            c79378a0.m250229r3(priceSummaryActionPatternObject3);
            C82673b c82673bM261144a = C82672a.f341326a.m261144a(ratePlan, abstractC74583o);
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            RatePlan.EtpPresentedEvent etpPresentedEvent = ratePlan.getEtpPresentedEvent();
            if (etpPresentedEvent != null) {
                payload = etpPresentedEvent.getPayload();
            }
            String strM223057b = C71330i.m223057b(C9324R.string.payment_option_full_sheet, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1474115938);
            int i18 = i16 & 7168;
            boolean zMo12203Q = (i18 == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wf2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79394q.m250269f(tracking, onClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.f fVar = new AbstractC7990d.f(strM223057b, (Function0) objMo12199O, C71330i.m223057b(C9064R.string.toolbar_close_icon_content_description, interfaceC3048aMo12172C, 0), null, null, null, false, C76975c.m241308e(1836584990, true, new a(ratePlan, tracking, c82673bM261144a, payload, c79378a0), interfaceC3048aMo12172C, 54), 56, null);
            interfaceC3048aMo12172C.mo12271u(1474107610);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | (i18 == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: wf2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79394q.m250270g(tracking, onClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            PriceSummaryActionPatternObject priceSummaryActionPatternObject4 = priceSummaryActionPatternObject3;
            C87006f.m273044b(null, null, (Function0) objMo12199O2, fVar, false, false, interfaceC3048aMo12172C, (AbstractC7990d.f.f41048q << 9) | 221184, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            priceSummaryActionPatternObject2 = priceSummaryActionPatternObject4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79394q.m250271h(ratePlan, priceSummaryActionPatternObject2, callback, onClose, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final void m250268e(InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
        C82672a.m261143d(C82672a.f341326a, interfaceC74590v, null, 1, null);
        function0.invoke();
    }

    /* renamed from: f */
    public static final Unit m250269f(InterfaceC74590v interfaceC74590v, Function0 function0) {
        m250268e(interfaceC74590v, function0);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m250270g(InterfaceC74590v interfaceC74590v, Function0 function0) {
        m250268e(interfaceC74590v, function0);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m250271h(RatePlan ratePlan, PriceSummaryActionPatternObject priceSummaryActionPatternObject, Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m250267d(ratePlan, priceSummaryActionPatternObject, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
