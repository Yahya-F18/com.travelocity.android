package lm1;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.ConfirmationPageButtonClickEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleErrorEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleLoadedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37256n;
import jm1.C37257n0;
import jm1.EnumC37213c0;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import mm1.C52581b;
import mm1.EnumC52582c;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import p207ed.ConfirmationSummaryQuery;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pq1.C60875j;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EGError;
import vq1.C78226i;
import xv3.InterfaceC84103o0;

/* compiled from: ConfirmationSummary.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\u001am\u0010\u0011\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001ak\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\"\u0010#\u001ai\u0010$\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0019\u001a\u00020\u000fH\u0001¢\u0006\u0004\b$\u0010%\u001a7\u0010'\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010(\u001aC\u0010,\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010.\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u000fH\u0003¢\u0006\u0004\b.\u0010/\u001ae\u00101\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00132\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b1\u00102\u001a\u0017\u00103\u001a\u00020\t2\u0006\u00100\u001a\u00020\u0013H\u0003¢\u0006\u0004\b3\u00104¨\u00065²\u0006\f\u0010\u0019\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Luz2/d;", "Led/a$e;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "orderId", "Lkotlin/Function1;", "", "onCtaClick", "Lkotlin/Function0;", "onConfirmationScreenLoaded", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "isHcom", "p", "(Luz2/d;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lmd0/xx1;ZLandroidx/compose/runtime/a;II)V", "Led/a$c;", "confirmationScreenData", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "isLargeScreenSize", "o", "(Landroidx/compose/ui/Modifier;Led/a$c;Ltz2/v;Ltz2/u;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;I)V", "url", "testTag", "contentDescription", "y", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "headingText", "m", "(Ljava/lang/String;Led/a$c;Landroidx/compose/runtime/a;II)V", "C", "(Landroidx/compose/ui/Modifier;Led/a$c;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ltz2/v;Ltz2/u;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "moduleName", "J", "(Ltz2/u;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)V", "Lmm1/c;", "confirmationTrackingEvent", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "K", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Lmm1/c;Lmd0/xx1;Ljava/lang/String;)V", "A", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;I)V", "data", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Ljava/lang/String;Led/a$c;Lkotlin/jvm/functions/Function1;ZLtz2/u;Lmd0/xx1;Ltz2/v;ZLandroidx/compose/runtime/a;II)V", "E", "(Led/a$c;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lm1.r */
/* loaded from: classes18.dex */
public final class C44371r {

    /* compiled from: ConfirmationSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.confirmation.ConfirmationSummaryKt$ConfirmationSummary$1$1", m123675f = "ConfirmationSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lm1.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178044d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f178045e;

        /* renamed from: f */
        public final /* synthetic */ String f178046f;

        /* renamed from: g */
        public final /* synthetic */ String f178047g;

        /* renamed from: h */
        public final /* synthetic */ xx1 f178048h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, String str, String str2, xx1 xx1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f178045e = interfaceC74590v;
            this.f178046f = str;
            this.f178047g = str2;
            this.f178048h = xx1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f178045e, this.f178046f, this.f178047g, this.f178048h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f178044d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C44371r.m139691L(this.f178045e, this.f178046f, this.f178047g, EnumC52582c.f210547f, this.f178048h, null, 32, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmationSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.confirmation.ConfirmationSummaryKt$ConfirmationSummary$2$1", m123675f = "ConfirmationSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: lm1.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178049d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f178050e;

        /* renamed from: f */
        public final /* synthetic */ String f178051f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f178052g;

        /* renamed from: h */
        public final /* synthetic */ String f178053h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC76863d<ConfirmationSummaryQuery.Data> f178054i;

        /* renamed from: j */
        public final /* synthetic */ boolean f178055j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74590v f178056k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, String str2, AbstractC76863d<ConfirmationSummaryQuery.Data> abstractC76863d, boolean z14, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f178050e = interfaceC74589u;
            this.f178051f = str;
            this.f178052g = xx1Var;
            this.f178053h = str2;
            this.f178054i = abstractC76863d;
            this.f178055j = z14;
            this.f178056k = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f178050e, this.f178051f, this.f178052g, this.f178053h, this.f178054i, this.f178055j, this.f178056k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List listM123527n;
            C23268a.m68194g();
            if (this.f178049d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C37256n c37256n = C37256n.f143137a;
            InterfaceC74589u interfaceC74589u = this.f178050e;
            String str = this.f178051f;
            xx1 xx1Var = this.f178052g;
            String str2 = this.f178053h;
            List<EGError> listM240754c = ((AbstractC76863d.Error) this.f178054i).m240754c();
            if (listM240754c != null) {
                List<EGError> list = listM240754c;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    listM123527n.add(((EGError) it.next()).getMessage());
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            List list2 = listM123527n;
            String message = ((AbstractC76863d.Error) this.f178054i).getThrowable().getMessage();
            if (message == null) {
                message = "unknown_error";
            }
            C37256n.m111425c(c37256n, interfaceC74589u, new ModuleErrorEvent(IdentifiersLandingPage.TEST_TAG_CF, null, null, str, xx1Var, str2, list2, message, 0, null, this.f178055j, 774, null), null, 4, null);
            C44371r.m139691L(this.f178056k, this.f178051f, this.f178053h, EnumC52582c.f210546e, this.f178052g, null, 32, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmationSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.confirmation.ConfirmationSummaryKt$ConfirmationSummary$4$1", m123675f = "ConfirmationSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lm1.r$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178057d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f178058e;

        /* renamed from: f */
        public final /* synthetic */ String f178059f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f178060g;

        /* renamed from: h */
        public final /* synthetic */ String f178061h;

        /* renamed from: i */
        public final /* synthetic */ long f178062i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, String str2, long j14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f178058e = interfaceC74589u;
            this.f178059f = str;
            this.f178060g = xx1Var;
            this.f178061h = str2;
            this.f178062i = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f178058e, this.f178059f, this.f178060g, this.f178061h, this.f178062i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f178057d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C37256n.f143137a.m111428d(this.f178058e, new ModuleLoadedEvent(IdentifiersLandingPage.TEST_TAG_CF, null, null, this.f178059f, this.f178060g, false, false, this.f178061h, System.currentTimeMillis() - this.f178062i, EnumC37213c0.f143006d, 0, false, 3174, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmationSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lm1.r$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConfirmationSummaryQuery.ConfirmationSummary f178063d;

        public d(ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary) {
            this.f178063d = confirmationSummary;
        }

        /* renamed from: a */
        public final void m139718a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String strM120543g;
            String strM120541e;
            ConfirmationSummaryQuery.Image image;
            Image image2;
            ConfirmationSummaryQuery.Image image3;
            Image image4;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(241289474, i14, -1, "com.eg.shareduicomponents.checkout.confirmation.ConfirmationSummaryScreenForHcom.<anonymous> (ConfirmationSummary.kt:334)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47440b2(interfaceC3048a, C18516a.f60311b), null, 2, null), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48120B5(interfaceC3048a, i15));
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48144E5(interfaceC3048a, i15));
            ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary = this.f178063d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            if (confirmationSummary == null || (image3 = confirmationSummary.getImage()) == null || (image4 = image3.getImage()) == null || (strM120543g = image4.m120543g()) == null) {
                strM120543g = "https://a.travel-assets.com/travel-assets-manager/hcom-illustrations/Confirmation_2.png";
            }
            String str = strM120543g;
            String str2 = confirmationSummary != null ? "ConfirmationSummaryImage" : "ConfirmationSummaryFallbackImage";
            if (confirmationSummary == null || (image = confirmationSummary.getImage()) == null || (image2 = image.getImage()) == null || (strM120541e = image2.m120541e()) == null) {
                strM120541e = "";
            }
            C44371r.m139716y(str, str2, strM120541e, interfaceC3048a, 0, 0);
            String assuranceHeading = confirmationSummary != null ? confirmationSummary.getAssuranceHeading() : null;
            interfaceC3048a.mo12271u(-1074279051);
            if (assuranceHeading == null) {
                assuranceHeading = C71330i.m223057b(C9031R.string.confirmation_screen_fallback_heading, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C44371r.m139704m(assuranceHeading, confirmationSummary, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m139718a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfirmationSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lm1.r$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConfirmationSummaryQuery.ConfirmationSummary f178064d;

        /* renamed from: e */
        public final /* synthetic */ String f178065e;

        /* renamed from: f */
        public final /* synthetic */ String f178066f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f178067g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f178068h;

        /* renamed from: i */
        public final /* synthetic */ boolean f178069i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f178070j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74589u f178071k;

        /* JADX WARN: Multi-variable type inference failed */
        public e(ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, String str, String str2, xx1 xx1Var, Function1<? super String, Unit> function1, boolean z14, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
            this.f178064d = confirmationSummary;
            this.f178065e = str;
            this.f178066f = str2;
            this.f178067g = xx1Var;
            this.f178068h = function1;
            this.f178069i = z14;
            this.f178070j = interfaceC74590v;
            this.f178071k = interfaceC74589u;
        }

        /* renamed from: a */
        public final void m139719a(InterfaceC3048a interfaceC3048a, int i14) {
            Unit unit;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1155109391, i14, -1, "com.eg.shareduicomponents.checkout.confirmation.ConfirmationSummaryScreenForHcom.<anonymous> (ConfirmationSummary.kt:373)");
            }
            ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary = this.f178064d;
            interfaceC3048a.mo12271u(-1494257330);
            if (confirmationSummary == null) {
                unit = null;
            } else {
                C44371r.m139713v(this.f178065e, this.f178066f, this.f178064d, this.f178068h, this.f178069i, this.f178071k, this.f178067g, this.f178070j, true, interfaceC3048a, 100663296, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            if (unit == null) {
                C44358e.m139675d(this.f178065e, this.f178066f, this.f178067g, this.f178068h, this.f178069i, this.f178070j, this.f178071k, true, interfaceC3048a, 12582912);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m139719a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m139680A(final Modifier modifier, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48167H4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(820604575);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(820604575, i15, -1, "com.eg.shareduicomponents.checkout.confirmation.ConfirmationSummaryLoadingState (ConfirmationSummary.kt:438)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1118056258);
                fM48167H4 = C18518c.f60317a.m48207M4(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1118055426);
                fM48167H4 = C18518c.f60317a.m48167H4(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48167H4;
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48152F5(interfaceC3048aMo12172C, i16));
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "ConfirmationSummaryLoadingState");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C60875j.m190233i(null, null, 0.0f, f14, 0.0f, Float.valueOf(1.0f), false, null, interfaceC3048aMo12172C, 196608, 215);
            C37257n0.m111430b(C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), c18518c.m48127C4(interfaceC3048aMo12172C, i16)), null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lm1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44371r.m139681B(modifier, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m139681B(Modifier modifier, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139680A(modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012a  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139682C(androidx.compose.p019ui.Modifier r26, p207ed.ConfirmationSummaryQuery.ConfirmationSummary r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, @org.jetbrains.annotations.NotNull final md0.xx1 r30, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r31, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74589u r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r33, final boolean r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lm1.C44371r.m139682C(androidx.compose.ui.Modifier, ed.a$c, java.lang.String, java.lang.String, md0.xx1, tz2.v, tz2.u, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m139683D(Modifier modifier, ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, String str, String str2, xx1 xx1Var, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139682C(modifier, confirmationSummary, str, str2, xx1Var, interfaceC74590v, interfaceC74589u, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m139684E(final ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(249482856);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(confirmationSummary) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(249482856, i15, -1, "com.eg.shareduicomponents.checkout.confirmation.ConfirmationSummarySections (ConfirmationSummary.kt:521)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(1622451323);
            int size = confirmationSummary.m72636c().size();
            for (int i16 = 0; i16 < size; i16++) {
                final ConfirmationSummaryQuery.ConfirmationSummarySection confirmationSummarySection = confirmationSummary.m72636c().get(i16);
                C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion3, 0.0f, 1, null), "ConfirmationSummarySection - " + i16);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(-1376207067);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(confirmationSummarySection);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: lm1.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C44371r.m139685F(confirmationSummarySection, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(companion3, false, (Function1) objMo12199O, 1, null);
                String confirmationSummarySectionDescription = confirmationSummarySection.getConfirmationSummarySectionDescription();
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                int i17 = AbstractC52073a.c.f208127f;
                C18465v0.m46468a(confirmationSummarySectionDescription, cVar, modifierM241498f, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
                C18465v0.m46468a(confirmationSummarySection.getConfirmationSummarySectionValue(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 60);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lm1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44371r.m139686G(confirmationSummary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m139685F(ConfirmationSummaryQuery.ConfirmationSummarySection confirmationSummarySection, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = confirmationSummarySection.getAccessibility();
        if (accessibility == null) {
            accessibility = confirmationSummarySection.getConfirmationSummarySectionDescription();
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m139686G(ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139684E(confirmationSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m139689J(InterfaceC74589u interfaceC74589u, String str, String str2, String str3, xx1 xx1Var) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent(str, null, null, str2, str3, xx1Var, 6, null));
    }

    /* renamed from: K */
    public static final void m139690K(InterfaceC74590v interfaceC74590v, String str, String str2, EnumC52582c enumC52582c, xx1 xx1Var, String str3) {
        interfaceC74590v.track(C52581b.m165186b(str, str2, enumC52582c, xx1Var), str3);
    }

    /* renamed from: L */
    public static /* synthetic */ void m139691L(InterfaceC74590v interfaceC74590v, String str, String str2, EnumC52582c enumC52582c, xx1 xx1Var, String str3, int i14, Object obj) {
        if ((i14 & 32) != 0) {
            str3 = null;
        }
        m139690K(interfaceC74590v, str, str2, enumC52582c, xx1Var, str3);
    }

    /* renamed from: m */
    public static final void m139704m(final String str, ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1881638656);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(confirmationSummary) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            confirmationSummary2 = confirmationSummary;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            confirmationSummary2 = i17 != 0 ? null : confirmationSummary;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1881638656, i16, -1, "com.eg.shareduicomponents.checkout.confirmation.ConfirmationHeadingSectionForHcom (ConfirmationSummary.kt:305)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, confirmationSummary2 != null ? "ConfirmationSummarySectionHeading" : "ConfirmationSummaryFallbackSectionHeading"), new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.a.f208155b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.a.f208164k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lm1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44371r.m139705n(str, confirmationSummary2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m139705n(String str, ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139704m(str, confirmationSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m139706o(final Modifier modifier, final ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, final String str, final String str2, final xx1 xx1Var, final Function1<? super String, Unit> function1, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        String str4;
        xx1 xx1Var2;
        Function1<? super String, Unit> function12;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(894652482);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(confirmationSummary) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            str3 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            str3 = str;
        }
        if ((196608 & i14) == 0) {
            str4 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 131072 : 65536;
        } else {
            str4 = str2;
        }
        if ((1572864 & i14) == 0) {
            xx1Var2 = xx1Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((12582912 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        } else {
            function12 = function1;
        }
        if ((i14 & 100663296) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 536870912 : 268435456;
        }
        if ((i15 & 306783379) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(894652482, i15, -1, "com.eg.shareduicomponents.checkout.confirmation.ConfirmationSummary (ConfirmationSummary.kt:220)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "ConfirmationSummary");
            interfaceC3048aMo12172C.mo12271u(-1553663788);
            int i18 = i15 & 3670016;
            boolean zMo12203Q = ((i15 & 57344) == 16384) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i15 & 458752) == 131072) | (i18 == 1048576) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final String str5 = str4;
                i16 = i18;
                i17 = i15;
                final xx1 xx1Var3 = xx1Var2;
                Function0 function0 = new Function0() { // from class: lm1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44371r.m139712u(interfaceC74589u, str3, str5, xx1Var3, interfaceC74590v);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            } else {
                i16 = i18;
                i17 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, IdentifiersLandingPage.TEST_TAG_CF, false, false, (Function0) objMo12199O, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245677h);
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
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(1145999919);
                int i19 = i17 >> 6;
                int i24 = (i17 & WebSocketProtocol.PAYLOAD_SHORT) | (i19 & 896) | (i19 & 7168) | (i19 & 57344);
                int i25 = i17 << 9;
                m139682C(modifier, confirmationSummary, str, str2, xx1Var, interfaceC74590v, interfaceC74589u, function12, z14, interfaceC3048aMo12172C, (29360128 & i17) | i24 | (i25 & 458752) | (i25 & 3670016) | (i17 & 234881024), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1146507823);
                m139716y(confirmationSummary.getImage().getImage().m120543g(), "ConfirmationSummaryImage", confirmationSummary.getImage().getImage().m120541e(), interfaceC3048aMo12172C, 48, 0);
                int i26 = i17 >> 12;
                m139713v(str, str2, confirmationSummary, function1, z14, interfaceC74589u, xx1Var, interfaceC74590v, false, interfaceC3048aMo12172C, (i26 & 57344) | (i26 & WebSocketProtocol.PAYLOAD_SHORT) | ((i17 << 3) & 896) | (i26 & 7168) | ((i17 << 6) & 458752) | i16 | ((i17 << 15) & 29360128), 256);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lm1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44371r.m139709r(modifier, confirmationSummary, interfaceC74590v, interfaceC74589u, str, str2, xx1Var, function1, z14, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012a  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139707p(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p207ed.ConfirmationSummaryQuery.Data> r32, androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, @org.jetbrains.annotations.NotNull final java.lang.String r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, md0.xx1 r38, boolean r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lm1.C44371r.m139707p(uz2.d, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, md0.xx1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final boolean m139708q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final Unit m139709r(Modifier modifier, ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str, String str2, xx1 xx1Var, Function1 function1, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139706o(modifier, confirmationSummary, interfaceC74590v, interfaceC74589u, str, str2, xx1Var, function1, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m139710s(InterfaceC74589u interfaceC74589u, String str, String str2, xx1 xx1Var) {
        m139689J(interfaceC74589u, "confirmation_page_fallback", str, str2, xx1Var);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m139711t(AbstractC76863d abstractC76863d, Modifier modifier, String str, String str2, Function1 function1, Function0 function0, xx1 xx1Var, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139707p(abstractC76863d, modifier, str, str2, function1, function0, xx1Var, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m139712u(InterfaceC74589u interfaceC74589u, String str, String str2, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
        m139689J(interfaceC74589u, IdentifiersLandingPage.TEST_TAG_CF, str, str2, xx1Var);
        m139691L(interfaceC74590v, str, str2, EnumC52582c.f210545d, xx1Var, null, 32, null);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010f  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139713v(final java.lang.String r31, final java.lang.String r32, final p207ed.ConfirmationSummaryQuery.ConfirmationSummary r33, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r34, final boolean r35, final tz2.InterfaceC74589u r36, final md0.xx1 r37, final tz2.InterfaceC74590v r38, boolean r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lm1.C44371r.m139713v(java.lang.String, java.lang.String, ed.a$c, kotlin.jvm.functions.Function1, boolean, tz2.u, md0.xx1, tz2.v, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m139714w(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, InterfaceC74590v interfaceC74590v, String str2, Function1 function1) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ConfirmationPageButtonClickEvent(IdentifiersLandingPage.TEST_TAG_CF, null, null, str, xx1Var, confirmationSummary.getUrl(), 6, null));
        m139691L(interfaceC74590v, str, str2, EnumC52582c.f210548g, xx1Var, null, 32, null);
        function1.invoke(confirmationSummary.getUrl());
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m139715x(String str, String str2, ConfirmationSummaryQuery.ConfirmationSummary confirmationSummary, Function1 function1, boolean z14, InterfaceC74589u interfaceC74589u, xx1 xx1Var, InterfaceC74590v interfaceC74590v, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139713v(str, str2, confirmationSummary, function1, z14, interfaceC74589u, xx1Var, interfaceC74590v, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139716y(@org.jetbrains.annotations.NotNull final java.lang.String r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, java.lang.String r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lm1.C44371r.m139716y(java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m139717z(String str, String str2, String str3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139716y(str, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
