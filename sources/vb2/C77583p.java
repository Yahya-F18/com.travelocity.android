package vb2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleRequest;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.C53423d0;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import md0.n22;
import md0.p32;
import md0.r22;
import p363jy.PriceTrackingHeaderQuery;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xb2.AbstractC82429a;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import yb2.LodgingPriceAlertInfoSignal;
import yb2.LodgingPriceAlertsNonBoundQueryReadySignal;
import yb2.LodgingPriceAlertsUpdateBellSignal;
import zk2.InterfaceC87968d;

/* compiled from: LodgingPriceAlertsButton.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0083\u0001\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a;\u0010\u001e\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0081\u0001\u0010#\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0001¢\u0006\u0004\b#\u0010$\u001aU\u0010.\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010)\u001a\u00020\n2\u001a\u0010-\u001a\u0016\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0015\u0018\u00010*H\u0002¢\u0006\u0004\b.\u0010/\u001aS\u00101\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00150*H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Ljy/c$b;", "result", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "", "isForToolbar", "Lzk2/d;", "permissionHandler", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "triggerActionByDeeplink", "Liz2/c;", "onRefreshData", "Lkotlin/Function1;", "Lxb2/a;", "", "onAction", "r", "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/String;Lma/w0;ZLzk2/d;Lvb2/f;ZLiz2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "currentPrice", "Lvb2/k1;", ModuleRequest.JSON_PROPERTY_LOCAL_STATE, "nonQueryComponentReady", "m", "(Ln0/i1;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "data", "Lvb2/j1;", "viewModel", "j", "(Landroidx/compose/ui/Modifier;Lvb2/k1;Ljava/lang/String;Lma/w0;Ljava/lang/String;ZZLvb2/f;Lzk2/d;Lvb2/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Ltz2/v;", "tracking", "Landroid/content/Context;", "context", "shouldFireClickTracking", "Lkotlin/Function2;", "Lmd0/r22;", "Lmd0/n22;", "completion", "x", "(Lvb2/k1;Ltz2/v;Landroid/content/Context;Lvb2/f;ZLkotlin/jvm/functions/Function2;)V", "mutationCompletion", "z", "(Lvb2/k1;Lvb2/j1;Ljava/lang/String;Ljava/lang/String;Lmd0/w23;Lkotlin/jvm/functions/Function2;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.p */
/* loaded from: classes19.dex */
public final class C77583p {

    /* compiled from: LodgingPriceAlertsButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsButtonKt$BellIconSuccessState$1$1", m123675f = "LodgingPriceAlertsButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vb2.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316370d;

        /* renamed from: e */
        public final /* synthetic */ LodgingPriceAlertsState f316371e;

        /* renamed from: f */
        public final /* synthetic */ C77567j1 f316372f;

        /* renamed from: g */
        public final /* synthetic */ String f316373g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f316374h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LodgingPriceAlertsState lodgingPriceAlertsState, C77567j1 c77567j1, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f316371e = lodgingPriceAlertsState;
            this.f316372f = c77567j1;
            this.f316373g = str;
            this.f316374h = abstractC46506w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f316371e, this.f316372f, this.f316373g, this.f316374h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String subscriptionId;
            C23268a.m68194g();
            if (this.f316370d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f316371e.m243399j() && (subscriptionId = this.f316371e.getSubscriptionId()) != null && (!StringsKt.m130339n0(subscriptionId))) {
                this.f316372f.m243376z3(this.f316371e.getSubscriptionId(), this.f316373g, this.f316374h.m146515a());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsButtonKt$BellIconSuccessState$2$1", m123675f = "LodgingPriceAlertsButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vb2.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316375d;

        /* renamed from: e */
        public final /* synthetic */ boolean f316376e;

        /* renamed from: f */
        public final /* synthetic */ LodgingPriceAlertsState f316377f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f316378g;

        /* renamed from: h */
        public final /* synthetic */ Context f316379h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC77553f f316380i;

        /* renamed from: j */
        public final /* synthetic */ Function2<r22, n22, Unit> f316381j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(boolean z14, LodgingPriceAlertsState lodgingPriceAlertsState, InterfaceC74590v interfaceC74590v, Context context, InterfaceC77553f interfaceC77553f, Function2<? super r22, ? super n22, Unit> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f316376e = z14;
            this.f316377f = lodgingPriceAlertsState;
            this.f316378g = interfaceC74590v;
            this.f316379h = context;
            this.f316380i = interfaceC77553f;
            this.f316381j = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f316376e, this.f316377f, this.f316378g, this.f316379h, this.f316380i, this.f316381j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f316375d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f316376e) {
                C77583p.m243429x(this.f316377f, this.f316378g, this.f316379h, this.f316380i, false, this.f316381j);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsButtonKt$BellIconSuccessState$4$1", m123675f = "LodgingPriceAlertsButton.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
    /* renamed from: vb2.p$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316382d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77553f f316383e;

        /* renamed from: f */
        public final /* synthetic */ LodgingPriceAlertsState f316384f;

        /* renamed from: g */
        public final /* synthetic */ C77567j1 f316385g;

        /* renamed from: h */
        public final /* synthetic */ String f316386h;

        /* renamed from: i */
        public final /* synthetic */ String f316387i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f316388j;

        /* compiled from: LodgingPriceAlertsButton.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vb2.p$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ LodgingPriceAlertsState f316389d;

            /* renamed from: e */
            public final /* synthetic */ C77567j1 f316390e;

            /* renamed from: f */
            public final /* synthetic */ String f316391f;

            /* renamed from: g */
            public final /* synthetic */ String f316392g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f316393h;

            public a(LodgingPriceAlertsState lodgingPriceAlertsState, C77567j1 c77567j1, String str, String str2, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0) {
                this.f316389d = lodgingPriceAlertsState;
                this.f316390e = c77567j1;
                this.f316391f = str;
                this.f316392g = str2;
                this.f316393h = abstractC46506w0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Function2<? super r22, ? super n22, Unit> function2, Continuation<? super Unit> continuation) {
                C77583p.m243431z(this.f316389d, this.f316390e, this.f316391f, this.f316392g, this.f316393h.m146515a(), function2);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77553f interfaceC77553f, LodgingPriceAlertsState lodgingPriceAlertsState, C77567j1 c77567j1, String str, String str2, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f316383e = interfaceC77553f;
            this.f316384f = lodgingPriceAlertsState;
            this.f316385g = c77567j1;
            this.f316386h = str;
            this.f316387i = str2;
            this.f316388j = abstractC46506w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f316383e, this.f316384f, this.f316385g, this.f316386h, this.f316387i, this.f316388j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f316382d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Function2<r22, n22, Unit>> onCompleteAction = this.f316383e.getOnCompleteAction();
                a aVar = new a(this.f316384f, this.f316385g, this.f316386h, this.f316387i, this.f316388j);
                this.f316382d = 1;
                if (onCompleteAction.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsButtonKt$LodgingPriceAlertsButton$3$1", m123675f = "LodgingPriceAlertsButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vb2.p$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316394d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<PriceTrackingHeaderQuery.Data> f316395e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f316396f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f316397g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<LodgingPriceAlertsState> f316398h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC76863d<PriceTrackingHeaderQuery.Data> abstractC76863d, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC77835d interfaceC77835d, InterfaceC53449i1<LodgingPriceAlertsState> interfaceC53449i12, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f316395e = abstractC76863d;
            this.f316396f = interfaceC53449i1;
            this.f316397g = interfaceC77835d;
            this.f316398h = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f316395e, this.f316396f, this.f316397g, this.f316398h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f316394d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if ((this.f316395e instanceof AbstractC76863d.Success) && this.f316396f.getValue().booleanValue()) {
                this.f316397g.publish(new LodgingPriceAlertsUpdateBellSignal(null, this.f316398h.getValue(), 1, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"vb2/p$e", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vb2.p$e */
    public static final class e implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC35841c f316399a;

        public e(InterfaceC35841c interfaceC35841c) {
            this.f316399a = interfaceC35841c;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f316399a.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0134  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243415j(androidx.compose.p019ui.Modifier r27, final vb2.LodgingPriceAlertsState r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, final boolean r32, final boolean r33, @org.jetbrains.annotations.NotNull final vb2.InterfaceC77553f r34, @org.jetbrains.annotations.NotNull final zk2.InterfaceC87968d r35, vb2.C77567j1 r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super xb2.AbstractC82429a, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vb2.C77583p.m243415j(androidx.compose.ui.Modifier, vb2.k1, java.lang.String, ma.w0, java.lang.String, boolean, boolean, vb2.f, zk2.d, vb2.j1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m243416k(LodgingPriceAlertsState lodgingPriceAlertsState, InterfaceC74590v interfaceC74590v, Context context, InterfaceC77553f interfaceC77553f, Function2 function2) {
        m243430y(lodgingPriceAlertsState, interfaceC74590v, context, interfaceC77553f, false, function2, 16, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m243417l(Modifier modifier, LodgingPriceAlertsState lodgingPriceAlertsState, String str, AbstractC46506w0 abstractC46506w0, String str2, boolean z14, boolean z15, InterfaceC77553f interfaceC77553f, InterfaceC87968d interfaceC87968d, C77567j1 c77567j1, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m243415j(modifier, lodgingPriceAlertsState, str, abstractC46506w0, str2, z14, z15, interfaceC77553f, interfaceC87968d, c77567j1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m243418m(final InterfaceC53449i1<String> interfaceC53449i1, final InterfaceC53449i1<LodgingPriceAlertsState> interfaceC53449i12, final InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1912991655);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i13) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1912991655, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.InitSignals (LodgingPriceAlertsButton.kt:122)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1859924103);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vb2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77583p.m243419n(interfaceC53449i1, (LodgingPriceAlertInfoSignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC77835d.subscribe(Reflection.m123839c(LodgingPriceAlertInfoSignal.class), coroutineScope, C84060e1.m264496c(), null, (Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-1859915561);
            boolean z15 = (i15 & 112) == 32;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: vb2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77583p.m243420o(interfaceC53449i12, (LodgingPriceAlertsUpdateBellSignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC77835d.subscribe(Reflection.m123839c(LodgingPriceAlertsUpdateBellSignal.class), coroutineScope, C84060e1.m264496c(), null, (Function1) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(-1859907057);
            boolean z16 = (i15 & 896) == 256;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: vb2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77583p.m243421p(interfaceC53449i13, (LodgingPriceAlertsNonBoundQueryReadySignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC77835d.subscribe(Reflection.m123839c(LodgingPriceAlertsNonBoundQueryReadySignal.class), coroutineScope, C84060e1.m264496c(), null, (Function1) objMo12199O4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77583p.m243422q(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m243419n(InterfaceC53449i1 interfaceC53449i1, LodgingPriceAlertInfoSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        interfaceC53449i1.setValue(signal.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m243420o(InterfaceC53449i1 interfaceC53449i1, LodgingPriceAlertsUpdateBellSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        interfaceC53449i1.setValue(signal.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m243421p(InterfaceC53449i1 interfaceC53449i1, LodgingPriceAlertsNonBoundQueryReadySignal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m243422q(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243418m(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da A[PHI: r17
  0x00da: PHI (r17v13 int) = (r17v1 int), (r17v7 int), (r17v8 int) binds: [B:68:0x00d8, B:78:0x00f5, B:77:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243423r(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p363jy.PriceTrackingHeaderQuery.Data> r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r24, final boolean r25, @org.jetbrains.annotations.NotNull final zk2.InterfaceC87968d r26, vb2.InterfaceC77553f r27, boolean r28, @org.jetbrains.annotations.NotNull final iz2.InterfaceC35841c r29, kotlin.jvm.functions.Function1<? super xb2.AbstractC82429a, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vb2.C77583p.m243423r(androidx.compose.ui.Modifier, uz2.d, java.lang.String, ma.w0, boolean, zk2.d, vb2.f, boolean, iz2.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m243424s(AbstractC82429a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final InterfaceC53418c0 m243425t(InterfaceC35841c interfaceC35841c, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new e(interfaceC35841c);
    }

    /* renamed from: u */
    public static final Unit m243426u(Modifier modifier, AbstractC76863d abstractC76863d, String str, AbstractC46506w0 abstractC46506w0, boolean z14, InterfaceC87968d interfaceC87968d, InterfaceC77553f interfaceC77553f, boolean z15, InterfaceC35841c interfaceC35841c, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243423r(modifier, abstractC76863d, str, abstractC46506w0, z14, interfaceC87968d, interfaceC77553f, z15, interfaceC35841c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m243429x(LodgingPriceAlertsState lodgingPriceAlertsState, InterfaceC74590v interfaceC74590v, Context context, InterfaceC77553f interfaceC77553f, boolean z14, Function2<? super r22, ? super n22, Unit> function2) {
        PriceAlertsAnalytics analytics;
        Map<p32, BellIconAnalytics> mapM243401b;
        BellIconAnalytics bellIconAnalytics;
        ClientSideAnalytics interaction;
        if (z14 && (analytics = lodgingPriceAlertsState.getAnalytics()) != null && (mapM243401b = analytics.m243401b()) != null && (bellIconAnalytics = mapM243401b.get(lodgingPriceAlertsState.getSubscriptionStatusType())) != null && (interaction = bellIconAnalytics.getInteraction()) != null) {
            C68042r.m213549l(interfaceC74590v, interaction);
        }
        interfaceC77553f.onSubscriptionAction(context, function2);
    }

    /* renamed from: y */
    public static /* synthetic */ void m243430y(LodgingPriceAlertsState lodgingPriceAlertsState, InterfaceC74590v interfaceC74590v, Context context, InterfaceC77553f interfaceC77553f, boolean z14, Function2 function2, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            z14 = true;
        }
        m243429x(lodgingPriceAlertsState, interfaceC74590v, context, interfaceC77553f, z14, function2);
    }

    /* renamed from: z */
    public static final void m243431z(LodgingPriceAlertsState lodgingPriceAlertsState, C77567j1 c77567j1, String str, String str2, PropertySearchCriteriaInput propertySearchCriteriaInput, Function2<? super r22, ? super n22, Unit> function2) {
        if (lodgingPriceAlertsState.m243399j()) {
            c77567j1.m243372u3(lodgingPriceAlertsState, function2);
        } else {
            c77567j1.m243371s3(str, str2, propertySearchCriteriaInput, lodgingPriceAlertsState, function2);
        }
    }
}
