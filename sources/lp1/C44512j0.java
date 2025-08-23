package lp1;

import a03.C0083j;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.clickstream.schema_v5.Event;
import com.p063eg.shareduicomponents.checkout.common.BreadCrumbLogEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleValidationFailedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleValidationSuccessEvent;
import com.p063eg.shareduicomponents.checkout.common.composable.C9060w;
import du3.C23268a;
import ge.EgdsHeading;
import hp1.C32701f;
import hp1.EnumC32703h;
import hp1.FormAttributes;
import hp1.SmartFormTrackingData;
import ip1.C35294b;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.C37210b1;
import jm1.C37256n;
import jm1.C37276t1;
import jm1.C37278u0;
import jm1.C37290y0;
import jm1.C37293z0;
import jm1.EnumC37215c2;
import jm1.EnumC37216d;
import jm1.EnumC37291y1;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import jp1.C37734h;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kp1.C41426f;
import kp1.C41427f0;
import kp1.InterfaceC41421c0;
import lp1.C44512j0;
import md0.ContextInput;
import md0.um0;
import md0.xx1;
import np1.C55832f;
import np1.SmartFormLowScrollModuleState;
import np1.UserCtaData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p165d1.C21063i;
import p212ek.SmartFormQuery;
import p268gk.SmartFormContainer;
import p268gk.SmartFormSection;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pp1.C60778d;
import qq1.C62931l;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uo1.C76115c;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SmartFormCollapsibleContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0012\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aÝ\u0002\u00100\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u001e\u0010\u001f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001a0\u001e0\u001d2\u001e\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001a\u0012\u0004\u0012\u00020\u00100 2$\u0010\"\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001a0\u001e\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010$\u001a\u00020#2\u0018\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001a\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100'2$\u0010-\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001a0\u001e\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030'H\u0003¢\u0006\u0004\b0\u00101\u001a\u0095\u0001\u00105\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140+2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u001a2\b\u00104\u001a\u0004\u0018\u0001022\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100'2$\u0010-\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001a0\u001e\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030'H\u0003¢\u0006\u0004\b5\u00106\u001aM\u00109\u001a\u00020\u00102\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030'2\f\u00103\u001a\b\u0012\u0004\u0012\u0002020\u001a2\u0018\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001a\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:¨\u0006@²\u0006\u000e\u0010$\u001a\u00020#8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020%0\u001a8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\u0014\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\u001a8\nX\u008a\u0084\u0002²\u0006\u000e\u0010?\u001a\u00020#8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lek/b$c;", "result", "", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroidx/compose/ui/Modifier;", "modifier", "Lnp1/f;", "smartFormViewModel", "sessionToken", "legacyUrl", "Liz2/c;", "refreshDataAction", "Lkotlin/Function1;", "", "onShowToast", "u", "(Luz2/d;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lnp1/f;Ljava/lang/String;Ljava/lang/String;Liz2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lnp1/g;", "uiState", "h0", "(Lnp1/g;)Ljava/lang/String;", "Lgk/q1$b;", "heading", "", "Lgk/q1$a;", "sectionElements", "Law3/s0;", "", "inputValueFlow", "Lkotlin/Function2;", "onValueChange", "onMultipleValuesChange", "", "shouldValidateSections", "Ljm1/b2;", "onValidationCheck", "Lkotlin/Function0;", "onUserInteraction", "Lhp1/g;", "trackFormEvent", "Ln0/d3;", "updateCtaState", "resetInputValueMap", "getOnlyCountryCodeValue", "getBookingIdentifier", "Q", "(Lgk/q1$b;Ljava/util/List;Law3/s0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkp1/c0;", "sections", "specialRequestsLink", "Z", "(Lgk/q1$b;Ln0/d3;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Lkp1/c0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lvj0/d;", "signalProvider", "i0", "(Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lvj0/d;)V", "validationErrors", "token", "Lek/b$d;", "shareableInputIds", "resetErrors", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lp1.j0 */
/* loaded from: classes18.dex */
public final class C44512j0 {

    /* compiled from: SmartFormCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormCollapsibleContainerKt$SmartFormCollapsibleContainer$4$1", m123675f = "SmartFormCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: lp1.j0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178737d;

        /* renamed from: e */
        public /* synthetic */ Object f178738e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f178739f;

        /* renamed from: g */
        public final /* synthetic */ C55832f f178740g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f178741h;

        /* renamed from: i */
        public final /* synthetic */ String f178742i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f178743j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f178744k;

        /* renamed from: l */
        public final /* synthetic */ ContextInput f178745l;

        /* renamed from: m */
        public final /* synthetic */ C0083j f178746m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53426d3<List<SmartFormQuery.ShareableInputId>> f178747n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53426d3<String> f178748o;

        /* renamed from: p */
        public final /* synthetic */ float f178749p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC84103o0 f178750q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC2306b f178751r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC35841c f178752s;

        /* compiled from: SmartFormCollapsibleContainer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormCollapsibleContainerKt$SmartFormCollapsibleContainer$4$1$3$1", m123675f = "SmartFormCollapsibleContainer.kt", m123676l = {238}, m123677m = "invokeSuspend")
        /* renamed from: lp1.j0$a$a, reason: collision with other inner class name */
        public static final class C89942a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f178753d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2306b f178754e;

            /* renamed from: f */
            public final /* synthetic */ C21063i f178755f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89942a(InterfaceC2306b interfaceC2306b, C21063i c21063i, Continuation<? super C89942a> continuation) {
                super(2, continuation);
                this.f178754e = interfaceC2306b;
                this.f178755f = c21063i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89942a(this.f178754e, this.f178755f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f178753d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC2306b interfaceC2306b = this.f178754e;
                    C21063i c21063i = this.f178755f;
                    this.f178753d = 1;
                    if (interfaceC2306b.mo8647a(c21063i, this) == objM68194g) {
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
                return ((C89942a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: SmartFormCollapsibleContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: lp1.j0$a$b */
        public /* synthetic */ class b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f178756a;

            static {
                int[] iArr = new int[EnumC37216d.values().length];
                try {
                    iArr[EnumC37216d.f143037w.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f178756a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC77835d interfaceC77835d, C55832f c55832f, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC53449i1<Boolean> interfaceC53449i1, ContextInput contextInput, C0083j c0083j, InterfaceC53426d3<? extends List<SmartFormQuery.ShareableInputId>> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32, float f14, InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b, InterfaceC35841c interfaceC35841c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f178739f = interfaceC77835d;
            this.f178740g = c55832f;
            this.f178741h = interfaceC74589u;
            this.f178742i = str;
            this.f178743j = xx1Var;
            this.f178744k = interfaceC53449i1;
            this.f178745l = contextInput;
            this.f178746m = c0083j;
            this.f178747n = interfaceC53426d3;
            this.f178748o = interfaceC53426d32;
            this.f178749p = f14;
            this.f178750q = interfaceC84103o0;
            this.f178751r = interfaceC2306b;
            this.f178752s = interfaceC35841c;
        }

        /* renamed from: C */
        public static final Unit m140067C(C55832f c55832f, ContextInput contextInput, String str, C0083j c0083j, InterfaceC77835d interfaceC77835d, xx1 xx1Var, InterfaceC74589u interfaceC74589u, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, C37210b1 c37210b1) {
            if (Intrinsics.m123810e(c37210b1.getTopic(), "checkout")) {
                List<SmartFormQuery.ShareableInputId> listM140009D = C44512j0.m140009D(interfaceC53426d3);
                if (listM140009D == null) {
                    listM140009D = C41063f.m123527n();
                }
                c55832f.m174115J3(contextInput, str, c0083j, interfaceC77835d, xx1Var, interfaceC74589u, listM140009D, C44512j0.m140008C(interfaceC53426d32));
            }
            return Unit.f159932a;
        }

        /* renamed from: D */
        public static final Unit m140068D(float f14, InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b, C37278u0 c37278u0) {
            if (Intrinsics.m123810e(c37278u0.getTopic(), "smartform_collapsible")) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C89942a(interfaceC2306b, new C21063i(0.0f, 0.0f, 0.0f, f14 * 1.5f), null), 3, null);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: E */
        public static final Unit m140069E(InterfaceC35841c interfaceC35841c, C37276t1 c37276t1) {
            if (b.f178756a[c37276t1.getPayload().getSignal().ordinal()] == 1) {
                interfaceC35841c.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m140074y(C55832f c55832f, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC53449i1 interfaceC53449i1, C37293z0 c37293z0) {
            if (Intrinsics.m123810e(c37293z0.getTopic(), "checkout")) {
                if (c55832f.m174116L3(c37293z0.getPayload().getBookingIdentifier())) {
                    C44512j0.m140006A(interfaceC53449i1, true);
                } else {
                    C37256n.m111425c(C37256n.f143137a, interfaceC74589u, new BreadCrumbLogEvent("smartform_collapsible", "multiple_booking_flow_with_same_bookingIdentifier", null, str, xx1Var, C41076s.m123584f(new Pair("bookingIdentifier", c37293z0.getPayload().getBookingIdentifier())), 4, null), null, 4, null);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f178739f, this.f178740g, this.f178741h, this.f178742i, this.f178743j, this.f178744k, this.f178745l, this.f178746m, this.f178747n, this.f178748o, this.f178749p, this.f178750q, this.f178751r, this.f178752s, continuation);
            aVar.f178738e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f178737d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f178738e;
            InterfaceC77835d interfaceC77835d = this.f178739f;
            final C55832f c55832f = this.f178740g;
            final InterfaceC74589u interfaceC74589u = this.f178741h;
            final String str = this.f178742i;
            final xx1 xx1Var = this.f178743j;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f178744k;
            Function1 function1 = new Function1() { // from class: lp1.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C44512j0.a.m140074y(c55832f, interfaceC74589u, str, xx1Var, interfaceC53449i1, (C37293z0) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37293z0.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            final InterfaceC77835d interfaceC77835d2 = this.f178739f;
            final C55832f c55832f2 = this.f178740g;
            final ContextInput contextInput = this.f178745l;
            final String str2 = this.f178742i;
            final C0083j c0083j = this.f178746m;
            final xx1 xx1Var2 = this.f178743j;
            final InterfaceC74589u interfaceC74589u2 = this.f178741h;
            final InterfaceC53426d3<List<SmartFormQuery.ShareableInputId>> interfaceC53426d3 = this.f178747n;
            final InterfaceC53426d3<String> interfaceC53426d32 = this.f178748o;
            Function1 function12 = new Function1() { // from class: lp1.g0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C44512j0.a.m140067C(c55832f2, contextInput, str2, c0083j, interfaceC77835d2, xx1Var2, interfaceC74589u2, interfaceC53426d3, interfaceC53426d32, (C37210b1) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C37210b1.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            InterfaceC77835d interfaceC77835d3 = this.f178739f;
            final float f14 = this.f178749p;
            final InterfaceC84103o0 interfaceC84103o02 = this.f178750q;
            final InterfaceC2306b interfaceC2306b = this.f178751r;
            Function1 function13 = new Function1() { // from class: lp1.h0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C44512j0.a.m140068D(f14, interfaceC84103o02, interfaceC2306b, (C37278u0) obj2);
                }
            };
            interfaceC77835d3.subscribe(Reflection.m123839c(C37278u0.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
            InterfaceC77835d interfaceC77835d4 = this.f178739f;
            final InterfaceC35841c interfaceC35841c = this.f178752s;
            Function1 function14 = new Function1() { // from class: lp1.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C44512j0.a.m140069E(interfaceC35841c, (C37276t1) obj2);
                }
            };
            interfaceC77835d4.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function14);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormCollapsibleContainerKt$SmartFormCollapsibleContainer$6$1", m123675f = "SmartFormCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: lp1.j0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178757d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<SmartFormQuery.Data> f178758e;

        /* renamed from: f */
        public final /* synthetic */ C55832f f178759f;

        /* renamed from: g */
        public final /* synthetic */ Context f178760g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC76863d<SmartFormQuery.Data> abstractC76863d, C55832f c55832f, Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f178758e = abstractC76863d;
            this.f178759f = c55832f;
            this.f178760g = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f178758e, this.f178759f, this.f178760g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            C23268a.m68194g();
            if (this.f178757d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<SmartFormQuery.Container> listM74264a = ((SmartFormQuery.Data) ((AbstractC76863d.Success) this.f178758e).mo240752a()).getSmartForm().getView().m74264a();
            C55832f c55832f = this.f178759f;
            Context context = this.f178760g;
            Iterator<T> it = listM74264a.iterator();
            while (it.hasNext()) {
                for (SmartFormContainer.Element element : ((SmartFormQuery.Container) it.next()).getSmartFormContainer().m90427a()) {
                    SmartFormSection smartFormSection = element.getSmartFormSection();
                    SmartFormSection.SmartFormHeading smartFormHeading = null;
                    List<SmartFormSection.Element> listM90433a = smartFormSection != null ? smartFormSection.m90433a() : null;
                    Resources resources = context.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    SmartFormSection smartFormSection2 = element.getSmartFormSection();
                    if (smartFormSection2 != null) {
                        smartFormHeading = smartFormSection2.getSmartFormHeading();
                    }
                    c55832f.m174108B3(listM90433a, resources, smartFormHeading);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormCollapsibleContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp1.j0$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C55832f f178761d;

        /* renamed from: e */
        public final /* synthetic */ String f178762e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f178763f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f178764g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C55832f c55832f, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            super(0, Intrinsics.Kotlin.class, "onUserInteraction", "SmartFormCollapsibleContainer$onUserInteraction(Lcom/eg/shareduicomponents/checkout/smartform/presentation/viewModel/collapsible/SmartFormCollapsibleViewModel;Ljava/lang/String;Lcom/bex/graphqlmodels/type/LineOfBusinessDomain;Lcom/eg/shareduicore/providers/Tracking;)V", 0);
            this.f178761d = c55832f;
            this.f178762e = str;
            this.f178763f = xx1Var;
            this.f178764g = interfaceC74590v;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C44512j0.m140020O(this.f178761d, this.f178762e, this.f178763f, this.f178764g);
        }
    }

    /* compiled from: SmartFormCollapsibleContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp1.j0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<SmartFormTrackingData, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f178765d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f178766e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f178767f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            super(1, Intrinsics.Kotlin.class, "trackFormEvent", "SmartFormCollapsibleContainer$trackFormEvent(Ljava/lang/String;Lcom/bex/graphqlmodels/type/LineOfBusinessDomain;Lcom/eg/shareduicore/providers/Tracking;Lcom/eg/shareduicomponents/checkout/smartform/analytics/SmartFormTrackingData;)V", 0);
            this.f178765d = str;
            this.f178766e = xx1Var;
            this.f178767f = interfaceC74590v;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SmartFormTrackingData smartFormTrackingData) {
            m140075r(smartFormTrackingData);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m140075r(SmartFormTrackingData p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C44512j0.m140021P(this.f178765d, this.f178766e, this.f178767f, p04);
        }
    }

    /* compiled from: SmartFormCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormCollapsibleContainerKt$SmartFormContainerSectionElements$2$1", m123675f = "SmartFormCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lp1.j0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178768d;

        /* renamed from: e */
        public final /* synthetic */ List<InterfaceC41421c0> f178769e;

        /* renamed from: f */
        public final /* synthetic */ Function0<String> f178770f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<ValidationError>, Unit> f178771g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f178772h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<? extends InterfaceC41421c0> list, Function0<String> function0, Function1<? super List<ValidationError>, Unit> function1, InterfaceC77835d interfaceC77835d, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f178769e = list;
            this.f178770f = function0;
            this.f178771g = function1;
            this.f178772h = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f178769e, this.f178770f, this.f178771g, this.f178772h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f178768d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<InterfaceC41421c0> listM123527n = this.f178769e;
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            C44512j0.m140049i0(this.f178770f, listM123527n, this.f178771g, this.f178772h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m140006A(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public static final Unit m140007B(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, AbstractC76863d.Error errorResponse) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        EnumC32703h enumC32703h = EnumC32703h.f122975f;
        List<EGError> listM240754c = errorResponse.m240754c();
        if (listM240754c != null) {
            List<EGError> list = listM240754c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EGError) it.next()).getMessage());
            }
        } else {
            arrayList = null;
        }
        m140021P(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(enumC32703h, arrayList, null, null, null, null, null, null, null, null, 1020, null));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final String m140008C(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: D */
    public static final List<SmartFormQuery.ShareableInputId> m140009D(InterfaceC53426d3<? extends List<SmartFormQuery.ShareableInputId>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: E */
    public static final Unit m140010E(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC77835d interfaceC77835d, C55832f c55832f, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC74590v interfaceC74590v, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m140018M(interfaceC53449i1, it);
        m140006A(interfaceC53449i12, false);
        if (m140017L(interfaceC53449i1).isEmpty()) {
            C37256n.f143137a.m111428d(interfaceC74589u, new ModuleValidationSuccessEvent("smartform_collapsible", null, null, str, xx1Var, 6, null));
            interfaceC77835d.publish(new C37210b1("smartform_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, c55832f.getBookingIdentifierId(), 9, null)));
        } else {
            function0.invoke();
            C37256n c37256n = C37256n.f143137a;
            int size = m140017L(interfaceC53449i1).size();
            List<ValidationError> listM140017L = m140017L(interfaceC53449i1);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM140017L, 10));
            Iterator<T> it4 = listM140017L.iterator();
            while (it4.hasNext()) {
                arrayList.add(((ValidationError) it4.next()).getInputId());
            }
            C37256n.m111425c(c37256n, interfaceC74589u, new ModuleValidationFailedEvent("smartform_collapsible", null, null, str, xx1Var, size, arrayList, null, 134, null), null, 4, null);
            interfaceC77835d.publish(new C37290y0("smartform_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, 1, c55832f.getBookingIdentifierId(), 1, null)));
            m140021P(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122979j, C41062e.m123518e(CollectionsKt.m123302E0(m140017L(interfaceC53449i1), "|", null, null, 0, null, new Function1() { // from class: lp1.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C44512j0.m140011F((ValidationError) obj);
                }
            }, 30, null)), null, null, "smartform_module", null, null, null, "book_button_click_validation_error", "Smartform Validation Error", 236, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final CharSequence m140011F(ValidationError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return String.valueOf(CollectionsKt.firstOrNull(StringsKt.split$default(error.getInputId(), new String[]{"||"}, false, 0, 6, null)));
    }

    /* renamed from: G */
    public static final Unit m140012G(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, String str2, InterfaceC53426d3 interfaceC53426d3, InterfaceC74590v interfaceC74590v) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("smartform_collapsible", null, null, str, null, xx1Var, 22, null));
        m140021P(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122973d, null, null, new FormAttributes(null, null, null, null, str2, 15, null), null, null, "collapsible", m140047h0((SmartFormLowScrollModuleState) interfaceC53426d3.getValue()), null, null, 822, null));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m140013H(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final String m140014I(C55832f c55832f, SmartFormContainer.Element element, String inputString) {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        Function2<List<SmartFormSection.Element>, String, String> function2M174120t3 = c55832f.m174120t3();
        SmartFormSection smartFormSection = element.getSmartFormSection();
        List<SmartFormSection.Element> listM90433a = smartFormSection != null ? smartFormSection.m90433a() : null;
        if (listM90433a == null) {
            listM90433a = C41063f.m123527n();
        }
        return function2M174120t3.invoke(listM90433a, inputString);
    }

    /* renamed from: J */
    public static final String m140015J(C55832f c55832f) {
        return c55832f.getBookingIdentifierId();
    }

    /* renamed from: K */
    public static final Unit m140016K(AbstractC76863d abstractC76863d, String str, xx1 xx1Var, Modifier modifier, C55832f c55832f, String str2, String str3, InterfaceC35841c interfaceC35841c, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m140061u(abstractC76863d, str, xx1Var, modifier, c55832f, str2, str3, interfaceC35841c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final List<ValidationError> m140017L(InterfaceC53449i1<List<ValidationError>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: M */
    public static final void m140018M(InterfaceC53449i1<List<ValidationError>> interfaceC53449i1, List<ValidationError> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: N */
    public static final Unit m140019N(C55832f c55832f) {
        c55832f.m174118N3();
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m140020O(C55832f c55832f, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
        if (c55832f.getIsFirstInteraction()) {
            m140021P(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122974e, null, null, null, null, null, null, null, null, null, 1022, null));
            c55832f.m174114I3(false);
        }
    }

    /* renamed from: P */
    public static final void m140021P(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, SmartFormTrackingData smartFormTrackingData) {
        Event eventM96864a = C32701f.f122961a.m96864a(str, smartFormTrackingData, xx1Var);
        if (eventM96864a != null) {
            InterfaceC74590v.a.m234671e(interfaceC74590v, eventM96864a, xx1Var.name(), null, 4, null);
        }
    }

    /* renamed from: Q */
    public static final void m140022Q(final SmartFormSection.SmartFormHeading smartFormHeading, final List<SmartFormSection.Element> list, final InterfaceC5625s0<? extends Map<String, ? extends List<String>>> interfaceC5625s0, final Function2<? super String, ? super List<String>, Unit> function2, final Function1<? super Map<String, ? extends List<String>>, Unit> function1, final boolean z14, final Function1<? super List<ValidationError>, Unit> function12, final Function0<Unit> function0, final Function1<? super SmartFormTrackingData, Unit> function13, final Function1<? super String, Unit> function14, final String str, final xx1 xx1Var, final InterfaceC53426d3<SmartFormLowScrollModuleState> interfaceC53426d3, final Function0<Unit> function02, final Function1<? super Map<String, ? extends List<String>>, Unit> function15, final Function1<? super String, String> function16, final Function0<String> function03, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC5625s0<? extends Map<String, ? extends List<String>>> interfaceC5625s02;
        Function2<? super String, ? super List<String>, Unit> function22;
        Function1<? super Map<String, ? extends List<String>>, Unit> function17;
        int i17;
        InterfaceC41421c0 interfaceC41421c0;
        Object obj;
        boolean z15;
        List list2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-102597469);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(smartFormHeading) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            interfaceC5625s02 = interfaceC5625s0;
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC5625s02) ? 256 : 128;
        } else {
            interfaceC5625s02 = interfaceC5625s0;
        }
        if ((i14 & 3072) == 0) {
            function22 = function2;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 2048 : 1024;
        } else {
            function22 = function2;
        }
        int i18 = i14 & 24576;
        int i19 = Segment.SIZE;
        if (i18 == 0) {
            function17 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function17) ? 16384 : 8192;
        } else {
            function17 = function1;
        }
        if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 67108864 : 33554432;
        }
        Function1<? super String, Unit> function18 = function14;
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function18) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            if (interfaceC3048aMo12172C.mo12203Q(function15)) {
                i19 = 16384;
            }
            i17 |= i19;
        }
        if ((i15 & 196608) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function16) ? 131072 : 65536;
        }
        if ((i15 & 1572864) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i24 = i17;
        if ((i16 & 306783379) == 306783378 && (599187 & i24) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-102597469, i16, i24, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormContainerSectionElements (SmartFormCollapsibleContainer.kt:456)");
            }
            boolean zM238279e = C76115c.m238279e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(1116130874);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1116134552);
            boolean z16 = (i16 & 7168) == 2048;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C41427f0(new C35294b(new C37734h(function22, null, new C60778d(), function0, function13, interfaceC74589u, xx1Var, str, new Function3() { // from class: lp1.w
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return C44512j0.m140025T((String) obj2, (ValidationError) obj3, ((Boolean) obj4).booleanValue());
                    }
                }, new Function1() { // from class: lp1.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C44512j0.m140026U((String) obj2);
                    }
                }, 2, null), zM238279e, new Function1() { // from class: lp1.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C44512j0.m140027V((String) obj2);
                    }
                }));
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C41427f0 c41427f0 = (C41427f0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1116163187);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(list);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        boolean z17 = zM238279e;
                        InterfaceC41421c0 interfaceC41421c0M130612c = c41427f0.m130612c((SmartFormSection.Element) it.next(), interfaceC5625s02, function17, (1024 & 8) != 0 ? new Function0() { // from class: kp1.d0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C41427f0.m130610e();
                            }
                        } : new Function0() { // from class: lp1.z
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C44512j0.m140028W(interfaceC53449i1);
                            }
                        }, function0, function13, function18, (1024 & 128) != 0 ? false : true, function16, z17, (1024 & 1024) != 0 ? new Function0() { // from class: kp1.e0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C41427f0.m130611f();
                            }
                        } : null, false, new Function1() { // from class: lp1.a0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C44512j0.m140029X((List) obj2);
                            }
                        });
                        if (interfaceC41421c0M130612c != null) {
                            arrayList.add(interfaceC41421c0M130612c);
                        }
                        interfaceC5625s02 = interfaceC5625s0;
                        function17 = function1;
                        function18 = function14;
                        zM238279e = z17;
                    }
                    objMo12199O3 = CollectionsKt.m123352q1(arrayList);
                } else {
                    objMo12199O3 = null;
                }
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            List list3 = (List) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1116189329);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(list3);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                if (list3 != null) {
                    Iterator it4 = list3.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            obj = null;
                            break;
                        }
                        Object next = it4.next();
                        if (((InterfaceC41421c0) next) instanceof C41426f) {
                            obj = next;
                            break;
                        }
                    }
                    interfaceC41421c0 = (InterfaceC41421c0) obj;
                } else {
                    interfaceC41421c0 = null;
                }
                interfaceC3048aMo12172C.mo12187I(interfaceC41421c0);
                objMo12199O4 = interfaceC41421c0;
            }
            InterfaceC41421c0 interfaceC41421c02 = (InterfaceC41421c0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            if (m140023R(interfaceC53449i1)) {
                if (list3 != null) {
                    Iterator it5 = list3.iterator();
                    while (it5.hasNext()) {
                        ((InterfaceC41421c0) it5.next()).mo105515b();
                    }
                    Unit unit = Unit.f159932a;
                }
                z15 = false;
                m140024S(interfaceC53449i1, false);
            } else {
                z15 = false;
            }
            interfaceC3048aMo12172C.mo12271u(1116196595);
            if (z14) {
                InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
                Unit unit2 = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1116200247);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list3) | ((i24 & 3670016) == 1048576 ? true : z15) | ((i16 & 3670016) != 1048576 ? z15 : true) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    list2 = list3;
                    objMo12199O5 = new e(list2, function03, function12, interfaceC77835d, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                } else {
                    list2 = list3;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit2, (Function2) objMo12199O5, interfaceC3048aMo12172C, 6);
            } else {
                list2 = list3;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i25 = i24 << 6;
            int i26 = i24 << 9;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m140031Z(smartFormHeading, interfaceC53426d3, str, xx1Var, list2, interfaceC41421c02, function02, function15, function03, interfaceC3048a2, (i16 & 14) | ((i24 >> 3) & 112) | (i25 & 896) | (i25 & 7168) | (3670016 & i26) | (29360128 & i26) | (234881024 & i25));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lp1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C44512j0.m140030Y(smartFormHeading, list, interfaceC5625s0, function2, function1, z14, function12, function0, function13, function14, str, xx1Var, interfaceC53426d3, function02, function15, function16, function03, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final boolean m140023R(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: S */
    public static final void m140024S(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: T */
    public static final Unit m140025T(String str, ValidationError validationError, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m140026U(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m140027V(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m140028W(InterfaceC53449i1 interfaceC53449i1) {
        m140024S(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m140029X(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m140030Y(SmartFormSection.SmartFormHeading smartFormHeading, List list, InterfaceC5625s0 interfaceC5625s0, Function2 function2, Function1 function1, boolean z14, Function1 function12, Function0 function0, Function1 function13, Function1 function14, String str, xx1 xx1Var, InterfaceC53426d3 interfaceC53426d3, Function0 function02, Function1 function15, Function1 function16, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m140022Q(smartFormHeading, list, interfaceC5625s0, function2, function1, z14, function12, function0, function13, function14, str, xx1Var, interfaceC53426d3, function02, function15, function16, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m140031Z(final SmartFormSection.SmartFormHeading smartFormHeading, final InterfaceC53426d3<SmartFormLowScrollModuleState> interfaceC53426d3, final String str, final xx1 xx1Var, final List<? extends InterfaceC41421c0> list, final InterfaceC41421c0 interfaceC41421c0, final Function0<Unit> function0, final Function1<? super Map<String, ? extends List<String>>, Unit> function1, final Function0<String> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        xx1 xx1Var2;
        Modifier.Companion companion;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1542407800);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(smartFormHeading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            xx1Var2 = xx1Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 2048 : 1024;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= (262144 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC41421c0) : interfaceC3048aMo12172C.mo12203Q(interfaceC41421c0) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1542407800, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.collapsible.SmartFormContainerSectionElementsContainer (SmartFormCollapsibleContainer.kt:549)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C9060w.m35784b(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1119872089);
            if (smartFormHeading == null) {
                companion = companion2;
            } else {
                companion = companion2;
                C62931l.m195906b(C3519q2.m15206a(companion2, "SmartFormSectionHeading"), new EgdsHeading(smartFormHeading.getText(), um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 6, 28);
            }
            interfaceC3048aMo12172C.mo12262r();
            SmartFormLowScrollModuleState value = interfaceC53426d3.getValue();
            interfaceC3048aMo12172C.mo12271u(-1119862223);
            if (value != null) {
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                int i16 = (i15 & 896) | 6 | (i15 & 7168) | (57344 & i15) | (458752 & i15);
                int i17 = i15 << 3;
                C44513k.m140084i(modifierM7573h, value, str, xx1Var2, list, interfaceC41421c0, smartFormHeading != null ? smartFormHeading.getText() : null, function0, function1, function02, interfaceC3048aMo12172C, i16 | (29360128 & i17) | (234881024 & i17) | (i17 & 1879048192));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lp1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44512j0.m140033a0(smartFormHeading, interfaceC53426d3, str, xx1Var, list, interfaceC41421c0, function0, function1, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m140033a0(SmartFormSection.SmartFormHeading smartFormHeading, InterfaceC53426d3 interfaceC53426d3, String str, xx1 xx1Var, List list, InterfaceC41421c0 interfaceC41421c0, Function0 function0, Function1 function1, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m140031Z(smartFormHeading, interfaceC53426d3, str, xx1Var, list, interfaceC41421c0, function0, function1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final String m140047h0(SmartFormLowScrollModuleState smartFormLowScrollModuleState) {
        UserCtaData userData;
        if (smartFormLowScrollModuleState == null || (userData = smartFormLowScrollModuleState.getUserData()) == null) {
            return null;
        }
        return userData.getPhoneNumber() != null ? "firstName|lastName|email|phone" : "firstName|lastName|email";
    }

    /* renamed from: i0 */
    public static final void m140049i0(Function0<String> function0, List<? extends InterfaceC41421c0> list, Function1<? super List<ValidationError>, Unit> function1, InterfaceC77835d interfaceC77835d) {
        interfaceC77835d.publish(new C37293z0("smartform_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, function0.invoke(), 9, null)));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Iterator<T> it4 = ((InterfaceC41421c0) it.next()).validate().iterator();
            while (it4.hasNext()) {
                arrayList.add((ValidationError) it4.next());
            }
        }
        function1.invoke(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:353:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011c  */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v58, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m140061u(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p212ek.SmartFormQuery.Data> r60, @org.jetbrains.annotations.NotNull final java.lang.String r61, @org.jetbrains.annotations.NotNull final md0.xx1 r62, androidx.compose.p019ui.Modifier r63, np1.C55832f r64, @org.jetbrains.annotations.NotNull final java.lang.String r65, java.lang.String r66, iz2.InterfaceC35841c r67, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r68, androidx.compose.runtime.InterfaceC3048a r69, final int r70, final int r71) {
        /*
            Method dump skipped, instructions count: 2515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lp1.C44512j0.m140061u(uz2.d, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, np1.f, java.lang.String, java.lang.String, iz2.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final boolean m140062v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final Unit m140063w(C55832f c55832f, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c55832f.m174125z3().invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m140064x(C55832f c55832f, Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        c55832f.m174117M3(resources);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final boolean m140065y() {
        return true;
    }

    /* renamed from: z */
    public static final Unit m140066z(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }
}
