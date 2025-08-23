package mp1;

import a03.C0083j;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.clickstream.schema_v5.Event;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.BreadCrumbLogEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleValidationFailedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleValidationSuccessEvent;
import du3.C23268a;
import ge.EgdsHeading;
import hp1.C32701f;
import hp1.EnumC32703h;
import hp1.FormAttributes;
import hp1.SmartFormTrackingData;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37210b1;
import jm1.C37256n;
import jm1.C37268r;
import jm1.C37276t1;
import jm1.C37278u0;
import jm1.C37290y0;
import jm1.C37293z0;
import jm1.EnumC37215c2;
import jm1.EnumC37216d;
import jm1.EnumC37291y1;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import kp1.InterfaceC41421c0;
import md0.ContextInput;
import md0.um0;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import mp1.C52901s;
import op1.C58180h;
import p212ek.SmartFormQuery;
import p268gk.SmartFormSection;
import p607t1.C71330i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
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

/* compiled from: SmartFormContainer.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a{\u0010\u0014\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u008d\u0003\u00101\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u001e\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00180\u001c0\u001b2\u001e\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0018\u0012\u0004\u0012\u00020\u00100\u001e2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100 2$\u0010\"\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00180\u001c\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010#\u001a\u00020\u00122\u0018\u0010%\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0018\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100 2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052 \u0010*\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100)2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030 2\u0018\u0010/\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u0018\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b1\u00102\u001a)\u00105\u001a\u00020\u00102\u000e\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0003¢\u0006\u0004\b5\u00106\u001aM\u00109\u001a\u00020\u00102\f\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00182\u0018\u0010%\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0018\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u00108\u001a\u0002072\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030 H\u0002¢\u0006\u0004\b9\u0010:¨\u0006@²\u0006\u000e\u0010#\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020$0\u00188\n@\nX\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\u0014\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\u00188\nX\u008a\u0084\u0002²\u0006\u000e\u0010?\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lek/b$c;", "result", "", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroidx/compose/ui/Modifier;", "modifier", "Lop1/h;", "smartFormViewModel", "sessionToken", "legacyUrl", "Liz2/c;", "refreshDataAction", "Lkotlin/Function1;", "", "onShowToast", "", "shouldNavigateToConfirmationScreen", "p", "(Luz2/d;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lop1/h;Ljava/lang/String;Ljava/lang/String;Liz2/c;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Lgk/q1$b;", "heading", "", "Lgk/q1$a;", "sectionElements", "Law3/s0;", "", "inputValueFlow", "Lkotlin/Function2;", "onValueChange", "Lkotlin/Function0;", "publishPrefillSignal", "onMultipleValuesChange", "shouldValidateSections", "Ljm1/b2;", "onValidationCheck", "onUserInteraction", "Lhp1/g;", "trackFormEvent", "Lkotlin/Function3;", "updateErrorFieldsState", "setFormFieldEntry", "getOnlyCountryCodeValue", "getBookingIdentifier", "Lgk/g0$a;", "updateMultiRoomMappingList", "autofillMultiRoomFields", "K", "(Lgk/q1$b;Ljava/util/List;Law3/s0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lkp1/c0;", "sections", "Q", "(Ljava/util/List;Lgk/q1$b;Landroidx/compose/runtime/a;I)V", "Lvj0/d;", "signalProvider", "a0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lvj0/d;Lkotlin/jvm/functions/Function0;)V", "validationErrors", "token", "Lek/b$d;", "shareableInputIds", "resetErrors", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mp1.s */
/* loaded from: classes18.dex */
public final class C52901s {

    /* compiled from: SmartFormContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.standard.SmartFormContainerKt$SmartFormContainer$1$1", m123675f = "SmartFormContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mp1.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f211937d;

        /* renamed from: e */
        public final /* synthetic */ C58180h f211938e;

        /* renamed from: f */
        public final /* synthetic */ boolean f211939f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC74583o f211940g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C58180h c58180h, boolean z14, AbstractC74583o abstractC74583o, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f211938e = c58180h;
            this.f211939f = z14;
            this.f211940g = abstractC74583o;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f211938e, this.f211939f, this.f211940g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f211937d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f211938e.m181989S3(this.f211939f);
            this.f211938e.m181991V3(C76115c.m238277c(this.f211940g));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.standard.SmartFormContainerKt$SmartFormContainer$5$1", m123675f = "SmartFormContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mp1.s$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f211941d;

        /* renamed from: e */
        public /* synthetic */ Object f211942e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f211943f;

        /* renamed from: g */
        public final /* synthetic */ C58180h f211944g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f211945h;

        /* renamed from: i */
        public final /* synthetic */ String f211946i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f211947j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f211948k;

        /* renamed from: l */
        public final /* synthetic */ ContextInput f211949l;

        /* renamed from: m */
        public final /* synthetic */ C0083j f211950m;

        /* renamed from: n */
        public final /* synthetic */ boolean f211951n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53426d3<List<SmartFormQuery.ShareableInputId>> f211952o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53426d3<String> f211953p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC84103o0 f211954q;

        /* renamed from: r */
        public final /* synthetic */ boolean f211955r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53449i1<List<ValidationError>> f211956s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC35841c f211957t;

        /* renamed from: u */
        public final /* synthetic */ boolean f211958u;

        /* compiled from: SmartFormContainer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.standard.SmartFormContainerKt$SmartFormContainer$5$1$3$1", m123675f = "SmartFormContainer.kt", m123676l = {225, 227}, m123677m = "invokeSuspend")
        /* renamed from: mp1.s$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f211959d;

            /* renamed from: e */
            public final /* synthetic */ boolean f211960e;

            /* renamed from: f */
            public final /* synthetic */ C58180h f211961f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<List<ValidationError>> f211962g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z14, C58180h c58180h, InterfaceC53449i1<List<ValidationError>> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f211960e = z14;
                this.f211961f = c58180h;
                this.f211962g = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f211960e, this.f211961f, this.f211962g, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
            
                if (r5.invoke(r4) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
            
                if (r5.invoke(r4) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r4.f211959d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1b
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L17:
                    kotlin.ResultKt.m122984b(r5)
                    goto L56
                L1b:
                    kotlin.ResultKt.m122984b(r5)
                    boolean r5 = r4.f211960e
                    if (r5 == 0) goto L39
                    op1.h r5 = r4.f211961f
                    jm1.b2 r5 = r5.m181997y3()
                    if (r5 == 0) goto L56
                    kotlin.jvm.functions.Function1 r5 = r5.m111362a()
                    if (r5 == 0) goto L56
                    r4.f211959d = r3
                    java.lang.Object r4 = r5.invoke(r4)
                    if (r4 != r0) goto L56
                    goto L55
                L39:
                    n0.i1<java.util.List<jm1.b2>> r5 = r4.f211962g
                    java.util.List r5 = mp1.C52901s.m166323T(r5)
                    java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
                    jm1.b2 r5 = (jm1.ValidationError) r5
                    if (r5 == 0) goto L56
                    kotlin.jvm.functions.Function1 r5 = r5.m111362a()
                    if (r5 == 0) goto L56
                    r4.f211959d = r2
                    java.lang.Object r4 = r5.invoke(r4)
                    if (r4 != r0) goto L56
                L55:
                    return r0
                L56:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: mp1.C52901s.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: SmartFormContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mp1.s$b$b, reason: collision with other inner class name */
        public /* synthetic */ class C89979b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f211963a;

            static {
                int[] iArr = new int[EnumC37216d.values().length];
                try {
                    iArr[EnumC37216d.f143037w.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f211963a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC77835d interfaceC77835d, C58180h c58180h, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC53449i1<Boolean> interfaceC53449i1, ContextInput contextInput, C0083j c0083j, boolean z14, InterfaceC53426d3<? extends List<SmartFormQuery.ShareableInputId>> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32, InterfaceC84103o0 interfaceC84103o0, boolean z15, InterfaceC53449i1<List<ValidationError>> interfaceC53449i12, InterfaceC35841c interfaceC35841c, boolean z16, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f211943f = interfaceC77835d;
            this.f211944g = c58180h;
            this.f211945h = interfaceC74589u;
            this.f211946i = str;
            this.f211947j = xx1Var;
            this.f211948k = interfaceC53449i1;
            this.f211949l = contextInput;
            this.f211950m = c0083j;
            this.f211951n = z14;
            this.f211952o = interfaceC53426d3;
            this.f211953p = interfaceC53426d32;
            this.f211954q = interfaceC84103o0;
            this.f211955r = z15;
            this.f211956s = interfaceC53449i12;
            this.f211957t = interfaceC35841c;
            this.f211958u = z16;
        }

        /* renamed from: C */
        public static final Unit m166357C(C58180h c58180h, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC53449i1 interfaceC53449i1, C37293z0 c37293z0) {
            if (Intrinsics.m123810e(c37293z0.getTopic(), "checkout")) {
                if (c58180h.m181994Z3(c37293z0.getPayload().getBookingIdentifier())) {
                    C52901s.m166355y(interfaceC53449i1, true);
                } else {
                    C37256n.m111425c(C37256n.f143137a, interfaceC74589u, new BreadCrumbLogEvent("smartform", "multiple_booking_flow_with_same_bookingIdentifier", null, str, xx1Var, C41076s.m123584f(new Pair("bookingIdentifier", c37293z0.getPayload().getBookingIdentifier())), 4, null), null, 4, null);
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: D */
        public static final Unit m166358D(C58180h c58180h, ContextInput contextInput, String str, C0083j c0083j, InterfaceC77835d interfaceC77835d, xx1 xx1Var, InterfaceC74589u interfaceC74589u, boolean z14, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, C37210b1 c37210b1) {
            if (Intrinsics.m123810e(c37210b1.getTopic(), "checkout")) {
                List<SmartFormQuery.ShareableInputId> listM166310G = C52901s.m166310G(interfaceC53426d3);
                if (listM166310G == null) {
                    listM166310G = C41063f.m123527n();
                }
                c58180h.m181993X3(contextInput, str, c0083j, interfaceC77835d, xx1Var, interfaceC74589u, listM166310G, C52901s.m166309F(interfaceC53426d32), z14);
            }
            return Unit.f159932a;
        }

        /* renamed from: E */
        public static final Unit m166359E(InterfaceC84103o0 interfaceC84103o0, boolean z14, C58180h c58180h, InterfaceC53449i1 interfaceC53449i1, C37278u0 c37278u0) {
            if (Intrinsics.m123810e(c37278u0.getTopic(), "smartform")) {
                C84086k.m264625d(interfaceC84103o0, null, null, new a(z14, c58180h, interfaceC53449i1, null), 3, null);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: F */
        public static final Unit m166360F(InterfaceC35841c interfaceC35841c, C37276t1 c37276t1) {
            if (C89979b.f211963a[c37276t1.getPayload().getSignal().ordinal()] == 1) {
                interfaceC35841c.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: H */
        public static final Unit m166361H(C58180h c58180h, boolean z14, C37268r c37268r) {
            if (Intrinsics.m123810e(c37268r.getTopic(), "checkout")) {
                c58180h.m181988R3(true);
                C52901s.m166312I(z14, c58180h);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f211943f, this.f211944g, this.f211945h, this.f211946i, this.f211947j, this.f211948k, this.f211949l, this.f211950m, this.f211951n, this.f211952o, this.f211953p, this.f211954q, this.f211955r, this.f211956s, this.f211957t, this.f211958u, continuation);
            bVar.f211942e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f211941d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f211942e;
            InterfaceC77835d interfaceC77835d = this.f211943f;
            final C58180h c58180h = this.f211944g;
            final InterfaceC74589u interfaceC74589u = this.f211945h;
            final String str = this.f211946i;
            final xx1 xx1Var = this.f211947j;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f211948k;
            Function1 function1 = new Function1() { // from class: mp1.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C52901s.b.m166357C(c58180h, interfaceC74589u, str, xx1Var, interfaceC53449i1, (C37293z0) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37293z0.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            final InterfaceC77835d interfaceC77835d2 = this.f211943f;
            final C58180h c58180h2 = this.f211944g;
            final ContextInput contextInput = this.f211949l;
            final String str2 = this.f211946i;
            final C0083j c0083j = this.f211950m;
            final xx1 xx1Var2 = this.f211947j;
            final InterfaceC74589u interfaceC74589u2 = this.f211945h;
            final boolean z14 = this.f211951n;
            final InterfaceC53426d3<List<SmartFormQuery.ShareableInputId>> interfaceC53426d3 = this.f211952o;
            final InterfaceC53426d3<String> interfaceC53426d32 = this.f211953p;
            Function1 function12 = new Function1() { // from class: mp1.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C52901s.b.m166358D(c58180h2, contextInput, str2, c0083j, interfaceC77835d2, xx1Var2, interfaceC74589u2, z14, interfaceC53426d3, interfaceC53426d32, (C37210b1) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C37210b1.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            InterfaceC77835d interfaceC77835d3 = this.f211943f;
            final InterfaceC84103o0 interfaceC84103o02 = this.f211954q;
            final boolean z15 = this.f211955r;
            final C58180h c58180h3 = this.f211944g;
            final InterfaceC53449i1<List<ValidationError>> interfaceC53449i12 = this.f211956s;
            Function1 function13 = new Function1() { // from class: mp1.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C52901s.b.m166359E(interfaceC84103o02, z15, c58180h3, interfaceC53449i12, (C37278u0) obj2);
                }
            };
            interfaceC77835d3.subscribe(Reflection.m123839c(C37278u0.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
            InterfaceC77835d interfaceC77835d4 = this.f211943f;
            final InterfaceC35841c interfaceC35841c = this.f211957t;
            Function1 function14 = new Function1() { // from class: mp1.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C52901s.b.m166360F(interfaceC35841c, (C37276t1) obj2);
                }
            };
            interfaceC77835d4.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function14);
            InterfaceC77835d interfaceC77835d5 = this.f211943f;
            final C58180h c58180h4 = this.f211944g;
            final boolean z16 = this.f211958u;
            Function1 function15 = new Function1() { // from class: mp1.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C52901s.b.m166361H(c58180h4, z16, (C37268r) obj2);
                }
            };
            interfaceC77835d5.subscribe(Reflection.m123839c(C37268r.class), interfaceC84103o0, C84060e1.m264496c(), null, function15);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp1.s$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f211964d;

        /* renamed from: e */
        public final /* synthetic */ C58180h f211965e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, C58180h c58180h) {
            super(0, Intrinsics.Kotlin.class, "publishCardholderNamePrefillSignal", "SmartFormContainer$publishCardholderNamePrefillSignal(ZLcom/eg/shareduicomponents/checkout/smartform/presentation/viewModel/standard/SmartFormViewModel;)V", 0);
            this.f211964d = z14;
            this.f211965e = c58180h;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C52901s.m166312I(this.f211964d, this.f211965e);
        }
    }

    /* compiled from: SmartFormContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp1.s$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C58180h f211966d;

        /* renamed from: e */
        public final /* synthetic */ String f211967e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f211968f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f211969g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C58180h c58180h, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            super(0, Intrinsics.Kotlin.class, "onUserInteraction", "SmartFormContainer$onUserInteraction(Lcom/eg/shareduicomponents/checkout/smartform/presentation/viewModel/standard/SmartFormViewModel;Ljava/lang/String;Lcom/bex/graphqlmodels/type/LineOfBusinessDomain;Lcom/eg/shareduicore/providers/Tracking;)V", 0);
            this.f211966d = c58180h;
            this.f211967e = str;
            this.f211968f = xx1Var;
            this.f211969g = interfaceC74590v;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C52901s.m166311H(this.f211966d, this.f211967e, this.f211968f, this.f211969g);
        }
    }

    /* compiled from: SmartFormContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp1.s$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<SmartFormTrackingData, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f211970d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f211971e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f211972f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            super(1, Intrinsics.Kotlin.class, "trackFormEvent", "SmartFormContainer$trackFormEvent(Ljava/lang/String;Lcom/bex/graphqlmodels/type/LineOfBusinessDomain;Lcom/eg/shareduicore/providers/Tracking;Lcom/eg/shareduicomponents/checkout/smartform/analytics/SmartFormTrackingData;)V", 0);
            this.f211970d = str;
            this.f211971e = xx1Var;
            this.f211972f = interfaceC74590v;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SmartFormTrackingData smartFormTrackingData) {
            m166367r(smartFormTrackingData);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m166367r(SmartFormTrackingData p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C52901s.m166313J(this.f211970d, this.f211971e, this.f211972f, p04);
        }
    }

    /* compiled from: SmartFormContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.standard.SmartFormContainerKt$SmartFormContainerSectionElements$3$1", m123675f = "SmartFormContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mp1.s$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f211973d;

        /* renamed from: e */
        public final /* synthetic */ List<InterfaceC41421c0> f211974e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<ValidationError>, Unit> f211975f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f211976g;

        /* renamed from: h */
        public final /* synthetic */ Function0<String> f211977h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(List<? extends InterfaceC41421c0> list, Function1<? super List<ValidationError>, Unit> function1, InterfaceC77835d interfaceC77835d, Function0<String> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f211974e = list;
            this.f211975f = function1;
            this.f211976g = interfaceC77835d;
            this.f211977h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f211974e, this.f211975f, this.f211976g, this.f211977h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f211973d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<InterfaceC41421c0> listM123527n = this.f211974e;
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            C52901s.m166331a0(listM123527n, this.f211975f, this.f211976g, this.f211977h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final String m166304A(C58180h c58180h) {
        return c58180h.getBookingIdentifierId();
    }

    /* renamed from: B */
    public static final Unit m166305B(C58180h c58180h, String inputId) {
        Intrinsics.checkNotNullParameter(inputId, "inputId");
        c58180h.m181995v3(inputId);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m166306C(AbstractC76863d abstractC76863d, String str, xx1 xx1Var, Modifier modifier, C58180h c58180h, String str2, String str3, InterfaceC35841c interfaceC35841c, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166346p(abstractC76863d, str, xx1Var, modifier, c58180h, str2, str3, interfaceC35841c, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final List<ValidationError> m166307D(InterfaceC53449i1<List<ValidationError>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: E */
    public static final void m166308E(InterfaceC53449i1<List<ValidationError>> interfaceC53449i1, List<ValidationError> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: F */
    public static final String m166309F(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: G */
    public static final List<SmartFormQuery.ShareableInputId> m166310G(InterfaceC53426d3<? extends List<SmartFormQuery.ShareableInputId>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: H */
    public static final void m166311H(C58180h c58180h, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
        if (c58180h.getIsFirstInteraction()) {
            m166313J(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122974e, null, null, null, null, null, null, null, null, null, 1022, null));
            c58180h.m181990T3(false);
        }
    }

    /* renamed from: I */
    public static final void m166312I(boolean z14, C58180h c58180h) {
        if (z14) {
            c58180h.m181987Q3();
        }
    }

    /* renamed from: J */
    public static final void m166313J(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, SmartFormTrackingData smartFormTrackingData) {
        Event eventM96864a = C32701f.f122961a.m96864a(str, smartFormTrackingData, xx1Var);
        if (eventM96864a != null) {
            InterfaceC74590v.a.m234671e(interfaceC74590v, eventM96864a, xx1Var.name(), null, 4, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166314K(final p268gk.SmartFormSection.SmartFormHeading r41, final java.util.List<p268gk.SmartFormSection.Element> r42, final aw3.InterfaceC5625s0<? extends java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>> r43, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.List<java.lang.String>, kotlin.Unit> r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, final kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>, kotlin.Unit> r46, final boolean r47, final kotlin.jvm.functions.Function1<? super java.util.List<jm1.ValidationError>, kotlin.Unit> r48, final kotlin.jvm.functions.Function0<kotlin.Unit> r49, final kotlin.jvm.functions.Function1<? super hp1.SmartFormTrackingData, kotlin.Unit> r50, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r51, final java.lang.String r52, final md0.xx1 r53, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super jm1.ValidationError, ? super java.lang.Boolean, kotlin.Unit> r54, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r55, final kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.String> r56, final kotlin.jvm.functions.Function0<java.lang.String> r57, final kotlin.jvm.functions.Function1<? super java.util.List<p268gk.SmartFormMergeToggle.DataMapping>, kotlin.Unit> r58, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r59, androidx.compose.runtime.InterfaceC3048a r60, final int r61, final int r62, final int r63) {
        /*
            Method dump skipped, instructions count: 1141
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mp1.C52901s.m166314K(gk.q1$b, java.util.List, aw3.s0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, md0.xx1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m166315L() {
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final boolean m166316M(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: N */
    public static final void m166317N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public static final Unit m166318O(InterfaceC53449i1 interfaceC53449i1) {
        m166317N(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m166319P(SmartFormSection.SmartFormHeading smartFormHeading, List list, InterfaceC5625s0 interfaceC5625s0, Function2 function2, Function0 function0, Function1 function1, boolean z14, Function1 function12, Function0 function02, Function1 function13, Function1 function14, String str, xx1 xx1Var, Function3 function3, Function1 function15, Function1 function16, Function0 function03, Function1 function17, Function1 function18, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166314K(smartFormHeading, list, interfaceC5625s0, function2, function0, function1, z14, function12, function02, function13, function14, str, xx1Var, function3, function15, function16, function03, function17, function18, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m166320Q(final List<? extends InterfaceC41421c0> list, final SmartFormSection.SmartFormHeading smartFormHeading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48152F5;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3070c.Companion companion;
        float f14;
        int i16;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1194180049);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(smartFormHeading) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1194180049, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.standard.SmartFormContainerSectionElementsContainer (SmartFormContainer.kt:495)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i17));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (C76115c.m238276b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(1488683909);
                fM48152F5 = c18518c.m48112A5(interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1488733509);
                fM48152F5 = c18518c.m48152F5(interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(-506163425);
            if (smartFormHeading == null) {
                i16 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                companion = companion3;
                f14 = fM48152F5;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                companion = companion3;
                f14 = fM48152F5;
                i16 = 0;
                C62931l.m195906b(C3519q2.m15206a(companion2, "SmartFormSectionHeading"), new EgdsHeading(smartFormHeading.getText(), um0.f202304k), null, null, 0, interfaceC3048a2, 6, 28);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "RequiredText");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48517z5(interfaceC3048a2, i17)), companion.m12809l(), interfaceC3048a2, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            C18465v0.m46468a("*", new AbstractC52073a.d(null, EnumC52075c.f208137h, 0, null, 13, null), null, 0, 0, null, interfaceC3048a4, (AbstractC52073a.d.f208128f << 3) | 6, 60);
            C18465v0.m46468a(C71330i.m223057b(C9031R.string.required_text, interfaceC3048a4, i16), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a4, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048a3 = interfaceC3048a4;
            interfaceC3048a3.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(f14), companion.m12808k(), interfaceC3048a3, i16);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a3, i16);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a3, companion2);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            interfaceC3048a3.mo12271u(-1549308873);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC41421c0) it.next()).mo105511a(Modifier.INSTANCE, interfaceC3048a3, 6);
                }
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mp1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52901s.m166321R(list, smartFormHeading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m166321R(List list, SmartFormSection.SmartFormHeading smartFormHeading, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166320Q(list, smartFormHeading, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m166331a0(List<? extends InterfaceC41421c0> list, Function1<? super List<ValidationError>, Unit> function1, InterfaceC77835d interfaceC77835d, Function0<String> function0) {
        interfaceC77835d.publish(new C37293z0("smartform", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, function0.invoke(), 9, null)));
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:350:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011b  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166346p(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p212ek.SmartFormQuery.Data> r63, @org.jetbrains.annotations.NotNull final java.lang.String r64, @org.jetbrains.annotations.NotNull final md0.xx1 r65, androidx.compose.p019ui.Modifier r66, op1.C58180h r67, @org.jetbrains.annotations.NotNull final java.lang.String r68, java.lang.String r69, iz2.InterfaceC35841c r70, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r71, boolean r72, androidx.compose.runtime.InterfaceC3048a r73, final int r74, final int r75) {
        /*
            Method dump skipped, instructions count: 2311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mp1.C52901s.m166346p(uz2.d, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, op1.h, java.lang.String, java.lang.String, iz2.c, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final boolean m166347q() {
        return true;
    }

    /* renamed from: r */
    public static final Unit m166348r(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m166349s(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, AbstractC76863d.Error errorResponse) {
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
        m166313J(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(enumC32703h, arrayList, null, null, null, null, null, null, null, null, 1020, null));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final boolean m166350t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final Unit m166351u(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC77835d interfaceC77835d, C58180h c58180h, boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC74590v interfaceC74590v, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m166308E(interfaceC53449i1, it);
        m166355y(interfaceC53449i12, false);
        if (m166307D(interfaceC53449i1).isEmpty()) {
            C37256n.f143137a.m111428d(interfaceC74589u, new ModuleValidationSuccessEvent("smartform", null, null, str, xx1Var, 6, null));
            interfaceC77835d.publish(new C37210b1("smartform", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, c58180h.getBookingIdentifierId(), 9, null)));
        } else {
            C37256n c37256n = C37256n.f143137a;
            int iIntValue = z14 ? c58180h.m181998z3().invoke().intValue() : m166307D(interfaceC53449i1).size();
            List<ValidationError> listM166307D = m166307D(interfaceC53449i1);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM166307D, 10));
            Iterator<T> it4 = listM166307D.iterator();
            while (it4.hasNext()) {
                arrayList.add(((ValidationError) it4.next()).getInputId());
            }
            C37256n.m111425c(c37256n, interfaceC74589u, new ModuleValidationFailedEvent("smartform", null, null, str, xx1Var, iIntValue, arrayList, null, 134, null), null, 4, null);
            interfaceC77835d.publish(new C37290y0("smartform", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, Integer.valueOf(z14 ? c58180h.m181998z3().invoke().intValue() : m166307D(interfaceC53449i1).size()), c58180h.getBookingIdentifierId(), 1, null)));
            m166313J(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122979j, C41062e.m123518e(CollectionsKt.m123302E0(m166307D(interfaceC53449i1), "|", null, null, 0, null, new Function1() { // from class: mp1.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C52901s.m166352v((ValidationError) obj);
                }
            }, 30, null)), null, null, "smartform_module", null, null, null, "book_button_click_validation_error", "Smartform Validation Error", 236, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final CharSequence m166352v(ValidationError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return String.valueOf(CollectionsKt.firstOrNull(StringsKt.split$default(error.getInputId(), new String[]{"||"}, false, 0, 6, null)));
    }

    /* renamed from: w */
    public static final Unit m166353w(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, String str2, InterfaceC74590v interfaceC74590v) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("smartform", null, null, str, null, xx1Var, 22, null));
        m166313J(str, xx1Var, interfaceC74590v, new SmartFormTrackingData(EnumC32703h.f122973d, null, null, new FormAttributes(null, null, null, null, str2, 15, null), null, null, null, null, null, null, 1014, null));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m166354x(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m166355y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public static final String m166356z(String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return "";
    }
}
