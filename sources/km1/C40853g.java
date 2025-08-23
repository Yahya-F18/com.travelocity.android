package km1;

import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.NetworkExceptions;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.p063eg.shareduicomponents.checkout.common.ModuleErrorEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleInitiatedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleLoadRetryEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleLoadedEvent;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37256n;
import jm1.C37263p0;
import jm1.C37266q0;
import jm1.C37269r0;
import jm1.EnumC37213c0;
import jm1.EnumC37233h0;
import jm1.FailureSignalPayload;
import jm1.ModuleLoadSuccessSignalPayload;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53439g1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: ModuleMonitoring.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\u001a³\u0001\u0010\u0018\u001a\u00020\u0013\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\r2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u00130\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010!\u001a\u00020 *\u00020\u0007H\u0000¢\u0006\u0004\b!\u0010\"\" \u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006+²\u0006\u000e\u0010*\u001a\u00020)8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lma/y0$a;", "T", "Luz2/d;", "result", "", "moduleName", "type", "Lkm1/a;", "moduleLevel", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "checkoutSessionId", "Lkotlin/Function0;", "", "moduleHasValidationStep", "paymentNoCPMView", "Ljm1/c0;", "dataSource", "retryOnLoadFailureEnabled", "", "actionOnLoadFailureRetry", "Lkotlin/Function1;", "Luz2/d$a;", "actionOnLoadFailure", PhoneLaunchActivity.TAG, "(Luz2/d;Ljava/lang/String;Ljava/lang/String;Lkm1/a;Lmd0/xx1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljm1/c0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "", "throwable", "", "moduleLoadFailureRetryCount", "u", "(ZLjava/lang/Throwable;I)Z", "Ljm1/h0;", Defaults.ABLY_VERSION_PARAM, "(Lkm1/a;)Ljm1/h0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "getLoadFailureRetryStatusCodeList", "()Ljava/util/List;", "loadFailureRetryStatusCodeList", "", "startTime", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: km1.g */
/* loaded from: classes18.dex */
public final class C40853g {

    /* renamed from: a */
    @NotNull
    public static final List<Integer> f158898a = C41063f.m123530q(Integer.valueOf(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY), 502, 503, 504, 408, 429, Integer.valueOf(Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE));

    /* compiled from: ModuleMonitoring.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.common.monitoring.ModuleMonitoringKt$ModuleLoadMonitoring$5$1", m123675f = "ModuleMonitoring.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: km1.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f158899d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<T> f158900e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f158901f;

        /* renamed from: g */
        public final /* synthetic */ String f158902g;

        /* renamed from: h */
        public final /* synthetic */ String f158903h;

        /* renamed from: i */
        public final /* synthetic */ String f158904i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f158905j;

        /* renamed from: k */
        public final /* synthetic */ boolean f158906k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC77835d f158907l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Boolean> f158908m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Boolean> f158909n;

        /* renamed from: o */
        public final /* synthetic */ EnumC37213c0 f158910o;

        /* renamed from: p */
        public final /* synthetic */ boolean f158911p;

        /* renamed from: q */
        public final /* synthetic */ Function0<Unit> f158912q;

        /* renamed from: r */
        public final /* synthetic */ EnumC40847a f158913r;

        /* renamed from: s */
        public final /* synthetic */ Function1<AbstractC76863d.Error<? extends T>, Unit> f158914s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC53439g1 f158915t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC53434f1 f158916u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC76863d<? extends T> abstractC76863d, InterfaceC74589u interfaceC74589u, String str, String str2, String str3, xx1 xx1Var, boolean z14, InterfaceC77835d interfaceC77835d, Function0<Boolean> function0, Function0<Boolean> function02, EnumC37213c0 enumC37213c0, boolean z15, Function0<Unit> function03, EnumC40847a enumC40847a, Function1<? super AbstractC76863d.Error<? extends T>, Unit> function1, InterfaceC53439g1 interfaceC53439g1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f158900e = abstractC76863d;
            this.f158901f = interfaceC74589u;
            this.f158902g = str;
            this.f158903h = str2;
            this.f158904i = str3;
            this.f158905j = xx1Var;
            this.f158906k = z14;
            this.f158907l = interfaceC77835d;
            this.f158908m = function0;
            this.f158909n = function02;
            this.f158910o = enumC37213c0;
            this.f158911p = z15;
            this.f158912q = function03;
            this.f158913r = enumC40847a;
            this.f158914s = function1;
            this.f158915t = interfaceC53439g1;
            this.f158916u = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f158900e, this.f158901f, this.f158902g, this.f158903h, this.f158904i, this.f158905j, this.f158906k, this.f158907l, this.f158908m, this.f158909n, this.f158910o, this.f158911p, this.f158912q, this.f158913r, this.f158914s, this.f158915t, this.f158916u, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List listM123527n;
            Integer numM123672d;
            C23268a.m68194g();
            if (this.f158899d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Object obj2 = this.f158900e;
            if (obj2 instanceof AbstractC76863d.Loading) {
                C40853g.m122546h(this.f158915t, System.currentTimeMillis());
                C37256n c37256n = C37256n.f143137a;
                InterfaceC74589u interfaceC74589u = this.f158901f;
                String str = this.f158902g;
                String str2 = this.f158903h;
                String str3 = this.f158904i;
                c37256n.m111428d(interfaceC74589u, new ModuleInitiatedEvent(str, str2, null, str3 == null ? "" : str3, this.f158905j, this.f158906k, 4, null));
                Boxing.m123669a(this.f158907l.publish(new C37266q0(this.f158902g, null, 2, null)));
            } else if (obj2 instanceof AbstractC76863d.Success) {
                C37256n c37256n2 = C37256n.f143137a;
                InterfaceC74589u interfaceC74589u2 = this.f158901f;
                String str4 = this.f158902g;
                String str5 = this.f158903h;
                String str6 = this.f158904i;
                c37256n2.m111428d(interfaceC74589u2, new ModuleLoadedEvent(str4, str5, null, str6 == null ? "" : str6, this.f158905j, this.f158908m.invoke().booleanValue(), this.f158909n.invoke().booleanValue(), null, System.currentTimeMillis() - C40853g.m122553o(this.f158915t), this.f158910o, C40853g.m122547i(this.f158916u), this.f158906k, 132, null));
                this.f158907l.publish(new C37269r0(this.f158902g, new ModuleLoadSuccessSignalPayload(this.f158908m.invoke().booleanValue())));
                C40853g.m122548j(this.f158916u, 0);
            } else {
                if (!(obj2 instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (C40853g.m122559u(this.f158911p, ((AbstractC76863d.Error) obj2).getThrowable(), C40853g.m122547i(this.f158916u))) {
                    InterfaceC53434f1 interfaceC53434f1 = this.f158916u;
                    C40853g.m122548j(interfaceC53434f1, C40853g.m122547i(interfaceC53434f1) + 1);
                    this.f158912q.invoke();
                    C37256n c37256n3 = C37256n.f143137a;
                    InterfaceC74589u interfaceC74589u3 = this.f158901f;
                    String str7 = this.f158902g;
                    String str8 = this.f158903h;
                    String str9 = this.f158904i;
                    String str10 = str9 == null ? "" : str9;
                    xx1 xx1Var = this.f158905j;
                    Throwable throwable = ((AbstractC76863d.Error) this.f158900e).getThrowable();
                    ApolloHttpException apolloHttpException = throwable instanceof ApolloHttpException ? (ApolloHttpException) throwable : null;
                    numM123672d = apolloHttpException != null ? Boxing.m123672d(apolloHttpException.getStatusCode()) : null;
                    String simpleName = ((AbstractC76863d.Error) this.f158900e).getThrowable().getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    c37256n3.m111428d(interfaceC74589u3, new ModuleLoadRetryEvent(str7, str8, null, str10, xx1Var, true, numM123672d, simpleName, C40853g.m122547i(this.f158916u), this.f158906k, 4, null));
                } else {
                    InterfaceC77835d interfaceC77835d = this.f158907l;
                    String str11 = this.f158902g;
                    EnumC37233h0 enumC37233h0M122560v = C40853g.m122560v(this.f158913r);
                    Throwable throwable2 = ((AbstractC76863d.Error) this.f158900e).getThrowable();
                    List<EGError> listM240754c = ((AbstractC76863d.Error) this.f158900e).m240754c();
                    if (listM240754c == null) {
                        listM240754c = C41063f.m123527n();
                    }
                    interfaceC77835d.publish(new C37263p0(str11, new FailureSignalPayload(throwable2, listM240754c, enumC37233h0M122560v)));
                    this.f158914s.invoke(this.f158900e);
                    C37256n c37256n4 = C37256n.f143137a;
                    InterfaceC74589u interfaceC74589u4 = this.f158901f;
                    String str12 = this.f158902g;
                    String str13 = this.f158903h;
                    String str14 = this.f158904i;
                    String str15 = str14 == null ? "" : str14;
                    xx1 xx1Var2 = this.f158905j;
                    List<EGError> listM240754c2 = ((AbstractC76863d.Error) this.f158900e).m240754c();
                    if (listM240754c2 != null) {
                        List<EGError> list = listM240754c2;
                        listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            listM123527n.add(((EGError) it.next()).getMessage());
                        }
                    } else {
                        listM123527n = C41063f.m123527n();
                    }
                    List list2 = listM123527n;
                    String message = ((AbstractC76863d.Error) this.f158900e).getThrowable().getMessage();
                    if (message == null) {
                        message = "unknown_error";
                    }
                    String str16 = message;
                    int iM122547i = C40853g.m122547i(this.f158916u);
                    Throwable throwable3 = ((AbstractC76863d.Error) this.f158900e).getThrowable();
                    ApolloHttpException apolloHttpException2 = throwable3 instanceof ApolloHttpException ? (ApolloHttpException) throwable3 : null;
                    c37256n4.m111427b(interfaceC74589u4, new ModuleErrorEvent(str12, str13, null, str15, xx1Var2, null, list2, str16, iM122547i, apolloHttpException2 != null ? Boxing.m123672d(apolloHttpException2.getStatusCode()) : null, this.f158906k, 36, null), ((AbstractC76863d.Error) this.f158900e).getThrowable());
                    C37256n c37256n5 = C37256n.f143137a;
                    InterfaceC74589u interfaceC74589u5 = this.f158901f;
                    String str17 = this.f158902g;
                    String str18 = this.f158903h;
                    String str19 = this.f158904i;
                    String str20 = str19 == null ? "" : str19;
                    xx1 xx1Var3 = this.f158905j;
                    Throwable throwable4 = ((AbstractC76863d.Error) this.f158900e).getThrowable();
                    ApolloHttpException apolloHttpException3 = throwable4 instanceof ApolloHttpException ? (ApolloHttpException) throwable4 : null;
                    numM123672d = apolloHttpException3 != null ? Boxing.m123672d(apolloHttpException3.getStatusCode()) : null;
                    String simpleName2 = ((AbstractC76863d.Error) this.f158900e).getThrowable().getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    c37256n5.m111428d(interfaceC74589u5, new ModuleLoadRetryEvent(str17, str18, null, str20, xx1Var3, false, numM123672d, simpleName2, C40853g.m122547i(this.f158916u), this.f158906k, 4, null));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends ma.InterfaceC46510y0.a> void m122544f(@org.jetbrains.annotations.NotNull uz2.AbstractC76863d<? extends T> r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, java.lang.String r34, @org.jetbrains.annotations.NotNull final km1.EnumC40847a r35, @org.jetbrains.annotations.NotNull final md0.xx1 r36, final java.lang.String r37, kotlin.jvm.functions.Function0<java.lang.Boolean> r38, kotlin.jvm.functions.Function0<java.lang.Boolean> r39, jm1.EnumC37213c0 r40, boolean r41, kotlin.jvm.functions.Function0<kotlin.Unit> r42, kotlin.jvm.functions.Function1<? super uz2.AbstractC76863d.Error<? extends T>, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 1031
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: km1.C40853g.m122544f(uz2.d, java.lang.String, java.lang.String, km1.a, md0.xx1, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, jm1.c0, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: g */
    public static final boolean m122545g() {
        return false;
    }

    /* renamed from: h */
    public static final void m122546h(InterfaceC53439g1 interfaceC53439g1, long j14) {
        interfaceC53439g1.mo12783x(j14);
    }

    /* renamed from: i */
    public static final int m122547i(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: j */
    public static final void m122548j(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: k */
    public static final Unit m122549k(AbstractC76863d abstractC76863d, String str, String str2, EnumC40847a enumC40847a, xx1 xx1Var, String str3, Function0 function0, Function0 function02, EnumC37213c0 enumC37213c0, boolean z14, Function0 function03, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m122544f(abstractC76863d, str, str2, enumC40847a, xx1Var, str3, function0, function02, enumC37213c0, z14, function03, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final boolean m122550l() {
        return false;
    }

    /* renamed from: m */
    public static final Unit m122551m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m122552n(AbstractC76863d.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final long m122553o(InterfaceC53439g1 interfaceC53439g1) {
        return interfaceC53439g1.mo12781b();
    }

    /* renamed from: u */
    public static final boolean m122559u(boolean z14, Throwable th4, int i14) {
        ApolloHttpException apolloHttpException = th4 instanceof ApolloHttpException ? (ApolloHttpException) th4 : null;
        return z14 && ((apolloHttpException != null ? f158898a.contains(Integer.valueOf(apolloHttpException.getStatusCode())) : false) || (Intrinsics.m123810e(th4.getClass().getSimpleName(), NetworkExceptions.APOLLO_NO_NETWORK_EXCEPTION) || Intrinsics.m123810e(th4.getClass().getSimpleName(), NetworkExceptions.UNKNOWN_HOST_EXCEPTION))) && i14 < 2;
    }

    @NotNull
    /* renamed from: v */
    public static final EnumC37233h0 m122560v(@NotNull EnumC40847a enumC40847a) {
        Intrinsics.checkNotNullParameter(enumC40847a, "<this>");
        return enumC40847a == EnumC40847a.f158879d ? EnumC37233h0.f143099e : EnumC37233h0.f143098d;
    }
}
