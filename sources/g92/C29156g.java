package g92;

import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.NetworkExceptions;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import du3.C23268a;
import f92.C26619d;
import f92.EnumC26617b;
import f92.ModuleErrorEvent;
import f92.ModuleInitiatedEvent;
import f92.ModuleLoadRetryEvent;
import f92.ModuleLoadedEvent;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37263p0;
import jm1.C37266q0;
import jm1.C37269r0;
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
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\u001a³\u0001\u0010\u0018\u001a\u00020\u0013\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\r2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020\u00130\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010!\u001a\u00020 *\u00020\u0007H\u0000¢\u0006\u0004\b!\u0010\"\" \u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006+²\u0006\u000e\u0010*\u001a\u00020)8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lma/y0$a;", "T", "Luz2/d;", "result", "", "moduleName", "type", "Lg92/a;", "moduleLevel", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "checkoutSessionId", "Lkotlin/Function0;", "", "moduleHasValidationStep", "paymentNoCPMView", "Lf92/b;", "dataSource", "retryOnLoadFailureEnabled", "", "actionOnLoadFailureRetry", "Lkotlin/Function1;", "Luz2/d$a;", "actionOnLoadFailure", PhoneLaunchActivity.TAG, "(Luz2/d;Ljava/lang/String;Ljava/lang/String;Lg92/a;Lmd0/xx1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lf92/b;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "", "throwable", "", "moduleLoadFailureRetryCount", "u", "(ZLjava/lang/Throwable;I)Z", "Ljm1/h0;", Defaults.ABLY_VERSION_PARAM, "(Lg92/a;)Ljm1/h0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "getLoadFailureRetryStatusCodeList", "()Ljava/util/List;", "loadFailureRetryStatusCodeList", "", "startTime", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g92.g */
/* loaded from: classes19.dex */
public final class C29156g {

    /* renamed from: a */
    @NotNull
    public static final List<Integer> f108265a = C41063f.m123530q(Integer.valueOf(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY), 502, 503, 504, 408, 429, Integer.valueOf(Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE));

    /* compiled from: ModuleMonitoring.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.util.monitoring.ModuleMonitoringKt$ModuleLoadMonitoring$5$1", m123675f = "ModuleMonitoring.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: g92.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108266d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<T> f108267e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f108268f;

        /* renamed from: g */
        public final /* synthetic */ String f108269g;

        /* renamed from: h */
        public final /* synthetic */ String f108270h;

        /* renamed from: i */
        public final /* synthetic */ String f108271i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f108272j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC77835d f108273k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Boolean> f108274l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Boolean> f108275m;

        /* renamed from: n */
        public final /* synthetic */ EnumC26617b f108276n;

        /* renamed from: o */
        public final /* synthetic */ boolean f108277o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f108278p;

        /* renamed from: q */
        public final /* synthetic */ EnumC29150a f108279q;

        /* renamed from: r */
        public final /* synthetic */ Function1<AbstractC76863d.Error<? extends T>, Unit> f108280r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53439g1 f108281s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC53434f1 f108282t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC76863d<? extends T> abstractC76863d, InterfaceC74589u interfaceC74589u, String str, String str2, String str3, xx1 xx1Var, InterfaceC77835d interfaceC77835d, Function0<Boolean> function0, Function0<Boolean> function02, EnumC26617b enumC26617b, boolean z14, Function0<Unit> function03, EnumC29150a enumC29150a, Function1<? super AbstractC76863d.Error<? extends T>, Unit> function1, InterfaceC53439g1 interfaceC53439g1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f108267e = abstractC76863d;
            this.f108268f = interfaceC74589u;
            this.f108269g = str;
            this.f108270h = str2;
            this.f108271i = str3;
            this.f108272j = xx1Var;
            this.f108273k = interfaceC77835d;
            this.f108274l = function0;
            this.f108275m = function02;
            this.f108276n = enumC26617b;
            this.f108277o = z14;
            this.f108278p = function03;
            this.f108279q = enumC29150a;
            this.f108280r = function1;
            this.f108281s = interfaceC53439g1;
            this.f108282t = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f108267e, this.f108268f, this.f108269g, this.f108270h, this.f108271i, this.f108272j, this.f108273k, this.f108274l, this.f108275m, this.f108276n, this.f108277o, this.f108278p, this.f108279q, this.f108280r, this.f108281s, this.f108282t, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List listM123527n;
            Integer numM123672d;
            C23268a.m68194g();
            if (this.f108266d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Object obj2 = this.f108267e;
            if (obj2 instanceof AbstractC76863d.Loading) {
                C29156g.m86797h(this.f108281s, System.currentTimeMillis());
                C26619d c26619d = C26619d.f97075a;
                InterfaceC74589u interfaceC74589u = this.f108268f;
                String str = this.f108269g;
                String str2 = this.f108270h;
                String str3 = this.f108271i;
                c26619d.m78981d(interfaceC74589u, new ModuleInitiatedEvent(str, str2, null, str3 == null ? "" : str3, this.f108272j, 4, null));
                Boxing.m123669a(this.f108273k.publish(new C37266q0(this.f108269g, null, 2, null)));
            } else if (obj2 instanceof AbstractC76863d.Success) {
                C26619d c26619d2 = C26619d.f97075a;
                InterfaceC74589u interfaceC74589u2 = this.f108268f;
                String str4 = this.f108269g;
                String str5 = this.f108270h;
                String str6 = this.f108271i;
                c26619d2.m78981d(interfaceC74589u2, new ModuleLoadedEvent(str4, str5, null, str6 == null ? "" : str6, this.f108272j, this.f108274l.invoke().booleanValue(), this.f108275m.invoke().booleanValue(), null, System.currentTimeMillis() - C29156g.m86804o(this.f108281s), this.f108276n, C29156g.m86798i(this.f108282t), 132, null));
                this.f108273k.publish(new C37269r0(this.f108269g, new ModuleLoadSuccessSignalPayload(this.f108274l.invoke().booleanValue())));
                C29156g.m86799j(this.f108282t, 0);
            } else {
                if (!(obj2 instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (C29156g.m86810u(this.f108277o, ((AbstractC76863d.Error) obj2).getThrowable(), C29156g.m86798i(this.f108282t))) {
                    InterfaceC53434f1 interfaceC53434f1 = this.f108282t;
                    C29156g.m86799j(interfaceC53434f1, C29156g.m86798i(interfaceC53434f1) + 1);
                    this.f108278p.invoke();
                    C26619d c26619d3 = C26619d.f97075a;
                    InterfaceC74589u interfaceC74589u3 = this.f108268f;
                    String str7 = this.f108269g;
                    String str8 = this.f108270h;
                    String str9 = this.f108271i;
                    String str10 = str9 == null ? "" : str9;
                    xx1 xx1Var = this.f108272j;
                    Throwable throwable = ((AbstractC76863d.Error) this.f108267e).getThrowable();
                    ApolloHttpException apolloHttpException = throwable instanceof ApolloHttpException ? (ApolloHttpException) throwable : null;
                    numM123672d = apolloHttpException != null ? Boxing.m123672d(apolloHttpException.getStatusCode()) : null;
                    String simpleName = ((AbstractC76863d.Error) this.f108267e).getThrowable().getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    c26619d3.m78981d(interfaceC74589u3, new ModuleLoadRetryEvent(str7, str8, null, str10, xx1Var, true, numM123672d, simpleName, C29156g.m86798i(this.f108282t), 4, null));
                } else {
                    InterfaceC77835d interfaceC77835d = this.f108273k;
                    String str11 = this.f108269g;
                    EnumC37233h0 enumC37233h0M86811v = C29156g.m86811v(this.f108279q);
                    Throwable throwable2 = ((AbstractC76863d.Error) this.f108267e).getThrowable();
                    List<EGError> listM240754c = ((AbstractC76863d.Error) this.f108267e).m240754c();
                    if (listM240754c == null) {
                        listM240754c = C41063f.m123527n();
                    }
                    interfaceC77835d.publish(new C37263p0(str11, new FailureSignalPayload(throwable2, listM240754c, enumC37233h0M86811v)));
                    this.f108280r.invoke(this.f108267e);
                    C26619d c26619d4 = C26619d.f97075a;
                    InterfaceC74589u interfaceC74589u4 = this.f108268f;
                    String str12 = this.f108269g;
                    String str13 = this.f108270h;
                    String str14 = this.f108271i;
                    String str15 = str14 == null ? "" : str14;
                    xx1 xx1Var2 = this.f108272j;
                    List<EGError> listM240754c2 = ((AbstractC76863d.Error) this.f108267e).m240754c();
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
                    String message = ((AbstractC76863d.Error) this.f108267e).getThrowable().getMessage();
                    if (message == null) {
                        message = "unknown_error";
                    }
                    String str16 = message;
                    int iM86798i = C29156g.m86798i(this.f108282t);
                    Throwable throwable3 = ((AbstractC76863d.Error) this.f108267e).getThrowable();
                    ApolloHttpException apolloHttpException2 = throwable3 instanceof ApolloHttpException ? (ApolloHttpException) throwable3 : null;
                    c26619d4.m78980b(interfaceC74589u4, new ModuleErrorEvent(str12, str13, null, str15, xx1Var2, null, list2, str16, iM86798i, apolloHttpException2 != null ? Boxing.m123672d(apolloHttpException2.getStatusCode()) : null, 36, null), ((AbstractC76863d.Error) this.f108267e).getThrowable());
                    C26619d c26619d5 = C26619d.f97075a;
                    InterfaceC74589u interfaceC74589u5 = this.f108268f;
                    String str17 = this.f108269g;
                    String str18 = this.f108270h;
                    String str19 = this.f108271i;
                    String str20 = str19 == null ? "" : str19;
                    xx1 xx1Var3 = this.f108272j;
                    Throwable throwable4 = ((AbstractC76863d.Error) this.f108267e).getThrowable();
                    ApolloHttpException apolloHttpException3 = throwable4 instanceof ApolloHttpException ? (ApolloHttpException) throwable4 : null;
                    numM123672d = apolloHttpException3 != null ? Boxing.m123672d(apolloHttpException3.getStatusCode()) : null;
                    String simpleName2 = ((AbstractC76863d.Error) this.f108267e).getThrowable().getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    c26619d5.m78981d(interfaceC74589u5, new ModuleLoadRetryEvent(str17, str18, null, str20, xx1Var3, false, numM123672d, simpleName2, C29156g.m86798i(this.f108282t), 4, null));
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
    /* JADX WARN: Removed duplicated region for block: B:148:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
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
    public static final <T extends ma.InterfaceC46510y0.a> void m86795f(@org.jetbrains.annotations.NotNull uz2.AbstractC76863d<? extends T> r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, java.lang.String r34, @org.jetbrains.annotations.NotNull final g92.EnumC29150a r35, @org.jetbrains.annotations.NotNull final md0.xx1 r36, final java.lang.String r37, kotlin.jvm.functions.Function0<java.lang.Boolean> r38, kotlin.jvm.functions.Function0<java.lang.Boolean> r39, f92.EnumC26617b r40, boolean r41, kotlin.jvm.functions.Function0<kotlin.Unit> r42, kotlin.jvm.functions.Function1<? super uz2.AbstractC76863d.Error<? extends T>, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g92.C29156g.m86795f(uz2.d, java.lang.String, java.lang.String, g92.a, md0.xx1, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, f92.b, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: g */
    public static final boolean m86796g() {
        return false;
    }

    /* renamed from: h */
    public static final void m86797h(InterfaceC53439g1 interfaceC53439g1, long j14) {
        interfaceC53439g1.mo12783x(j14);
    }

    /* renamed from: i */
    public static final int m86798i(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: j */
    public static final void m86799j(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: k */
    public static final Unit m86800k(AbstractC76863d abstractC76863d, String str, String str2, EnumC29150a enumC29150a, xx1 xx1Var, String str3, Function0 function0, Function0 function02, EnumC26617b enumC26617b, boolean z14, Function0 function03, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m86795f(abstractC76863d, str, str2, enumC29150a, xx1Var, str3, function0, function02, enumC26617b, z14, function03, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final boolean m86801l() {
        return false;
    }

    /* renamed from: m */
    public static final Unit m86802m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m86803n(AbstractC76863d.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final long m86804o(InterfaceC53439g1 interfaceC53439g1) {
        return interfaceC53439g1.mo12781b();
    }

    /* renamed from: u */
    public static final boolean m86810u(boolean z14, Throwable th4, int i14) {
        ApolloHttpException apolloHttpException = th4 instanceof ApolloHttpException ? (ApolloHttpException) th4 : null;
        return z14 && ((apolloHttpException != null ? f108265a.contains(Integer.valueOf(apolloHttpException.getStatusCode())) : false) || (Intrinsics.m123810e(th4.getClass().getSimpleName(), NetworkExceptions.APOLLO_NO_NETWORK_EXCEPTION) || Intrinsics.m123810e(th4.getClass().getSimpleName(), NetworkExceptions.UNKNOWN_HOST_EXCEPTION))) && i14 < 2;
    }

    @NotNull
    /* renamed from: v */
    public static final EnumC37233h0 m86811v(@NotNull EnumC29150a enumC29150a) {
        Intrinsics.checkNotNullParameter(enumC29150a, "<this>");
        return enumC29150a == EnumC29150a.f108246d ? EnumC37233h0.f143099e : EnumC37233h0.f143098d;
    }
}
