package qw1;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.clickstream.schema_v5.Event;
import cy.UniversalProfileCompletenessMutation;
import cy.UniversalProfileCompletenessQuery;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import kotlin.C76888c1;
import kotlin.C88646c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.ds4;
import md0.ku4;
import md0.zt4;
import org.jetbrains.annotations.NotNull;
import p222ey.ProfileCompletenessButton;
import p222ey.UniversalProfileCompletenessModule;
import p222ey.UniversalProfileCompletenessModuleEmailEnableAction;
import p222ey.UniversalProfileCompletenessModulePrompt;
import qw1.AbstractC63277x;
import tm.UniversalProfileAccountTakeOverWidget;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileErrorSummary;
import tm.UniversalProfileSuccessResponse;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yv1.AbstractC86171a;
import yv1.InterfaceC86173c;

/* compiled from: ProfileCompletenessViewModel.kt */
@Metadata(m122959d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u001b\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010'\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b0\u0010*J\u0017\u00101\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b1\u0010*J\u0017\u00104\u001a\u00020\u00102\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001e\u00108\u001a\u00020\u00102\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000406H\u0082@¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0010H\u0002¢\u0006\u0004\b:\u0010\u0012J\u000f\u0010;\u001a\u00020\u0010H\u0002¢\u0006\u0004\b;\u0010\u0012J7\u0010=\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020<2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b=\u0010>J%\u0010@\u001a\u00020\u00102\f\u00107\u001a\b\u0012\u0004\u0012\u00020?062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b@\u0010AJ/\u0010C\u001a\u00020B2\u0006\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u0010\u0012J\u001d\u0010I\u001a\u00020\u00102\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0FH\u0002¢\u0006\u0004\bI\u0010JJ\u0019\u0010M\u001a\u00020\u00102\b\u0010L\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\bM\u0010NR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001e\u0010\\\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010^0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010`R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u0002020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR \u0010n\u001a\b\u0012\u0004\u0012\u0002020i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\"\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0o8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t¨\u0006v"}, m122960d2 = {"Lqw1/w;", "Landroidx/lifecycle/d1;", "Lqw1/u;", "La03/n;", "Lcy/c$c;", "profileCompletenessQueryViewModel", "La03/j;", "mutationsViewModel", "Lqw1/a;", "promptDismissManager", "Ltz2/w;", "trackingProvider", "Lyv1/c;", "accountActionHandler", "<init>", "(La03/n;La03/j;Lqw1/a;Ltz2/w;Lyv1/c;)V", "", "A3", "()V", "Lma/y0;", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "isForced", "s0", "(Lma/y0;Lwz2/a;Luz2/f;Z)V", "Ley/i$a;", "action", "Lmd0/ku4;", "promptType", "Lmd0/qu4;", "universalProfileContextInput", "Lmd0/nt4;", "universalProfileClientInfoInput", "Lmd0/u40;", "contextInput", "c3", "(Ley/i$a;Lmd0/ku4;Lmd0/qu4;Lmd0/nt4;Lmd0/u40;)V", "u3", "(Lmd0/ku4;)V", "C3", "Lke/h3;", "banner", "D3", "(Lke/h3;)V", "E3", "B3", "", GrowthMobileProviderImpl.MESSAGE, "F3", "(Ljava/lang/String;)V", "Luz2/d;", "result", "I3", "(Luz2/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y3", "z3", "Ley/o2;", "v3", "(Ley/o2;Lmd0/ku4;Lmd0/qu4;Lmd0/nt4;Lmd0/u40;)V", "Lcy/b$c;", "x3", "(Luz2/d;Lmd0/ku4;)V", "Lcy/b;", "s3", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;Lmd0/ku4;)Lcy/b;", "t3", "", "Ltm/o0;", "atoWidgets", "H3", "(Ljava/util/List;)V", "Ltm/u1;", "event", "G3", "(Ltm/u1;)V", "d", "La03/n;", "e", "La03/j;", PhoneLaunchActivity.TAG, "Lqw1/a;", "g", "Ltz2/w;", "h", "Lyv1/c;", "Lmd0/cs4;", "i", "Ljava/util/List;", "accountTakeOverWidgets", "Law3/e0;", "Lqw1/x;", "j", "Law3/e0;", "promptFlow", "Lqw1/l;", "k", "errorBannerFlow", "Law3/d0;", "l", "Law3/d0;", "toastMessagesFlow", "Law3/i0;", "m", "Law3/i0;", "w1", "()Law3/i0;", "profileCompletenessToastMessages", "Law3/s0;", "Lqw1/t;", "n", "Law3/s0;", "getState", "()Law3/s0;", "state", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qw1.w */
/* loaded from: classes18.dex */
public final class C63276w extends AbstractC4086d1 implements InterfaceC63274u {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<UniversalProfileCompletenessQuery.Data> profileCompletenessQueryViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC63254a promptDismissManager;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74591w trackingProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC86173c accountActionHandler;

    /* renamed from: i, reason: from kotlin metadata */
    public List<UniversalProfileAccountTakeOverWidgetRequestInput> accountTakeOverWidgets;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC63277x> promptFlow;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ProfileCompletenessErrorBanner> errorBannerFlow;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> toastMessagesFlow;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> profileCompletenessToastMessages;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ProfileCompletenessState> state;

    /* compiled from: ProfileCompletenessViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profilecompleteness.ProfileCompletenessViewModelImpl$1", m123675f = "ProfileCompletenessViewModel.kt", m123676l = {99}, m123677m = "invokeSuspend")
    /* renamed from: qw1.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f252350d;

        /* compiled from: ProfileCompletenessViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lcy/c$c;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profilecompleteness.ProfileCompletenessViewModelImpl$1$1", m123675f = "ProfileCompletenessViewModel.kt", m123676l = {100}, m123677m = "invokeSuspend")
        /* renamed from: qw1.w$a$a, reason: collision with other inner class name */
        public static final class C90093a extends SuspendLambda implements Function2<AbstractC76863d<? extends UniversalProfileCompletenessQuery.Data>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f252352d;

            /* renamed from: e */
            public /* synthetic */ Object f252353e;

            /* renamed from: f */
            public final /* synthetic */ C63276w f252354f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90093a(C63276w c63276w, Continuation<? super C90093a> continuation) {
                super(2, continuation);
                this.f252354f = c63276w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C90093a c90093a = new C90093a(this.f252354f, continuation);
                c90093a.f252353e = obj;
                return c90093a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends UniversalProfileCompletenessQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<UniversalProfileCompletenessQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f252352d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    AbstractC76863d abstractC76863d = (AbstractC76863d) this.f252353e;
                    C63276w c63276w = this.f252354f;
                    this.f252352d = 1;
                    if (c63276w.m196758I3(abstractC76863d, this) == objM68194g) {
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

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<UniversalProfileCompletenessQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((C90093a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C63276w.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f252350d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 state = C63276w.this.profileCompletenessQueryViewModel.getState();
                C90093a c90093a = new C90093a(C63276w.this, null);
                this.f252350d = 1;
                if (C5608k.m25696k(state, c90093a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProfileCompletenessViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qw1.w$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f252355a;

        static {
            int[] iArr = new int[ku4.values().length];
            try {
                iArr[ku4.f194609k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ku4.f194607i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ku4.f194605g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ku4.f194606h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ku4.f194608j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f252355a = iArr;
        }
    }

    /* compiled from: ProfileCompletenessViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profilecompleteness.ProfileCompletenessViewModelImpl$showToast$1", m123675f = "ProfileCompletenessViewModel.kt", m123676l = {202}, m123677m = "invokeSuspend")
    /* renamed from: qw1.w$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f252356d;

        /* renamed from: f */
        public final /* synthetic */ String f252358f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f252358f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C63276w.this.new c(this.f252358f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f252356d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C63276w.this.toastMessagesFlow;
                String str = this.f252358f;
                this.f252356d = 1;
                if (interfaceC5595d0.emit(str, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProfileCompletenessViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lqw1/x;", "prompt", "Lqw1/l;", "errorBanner", "Lqw1/t;", "<anonymous>", "(Lqw1/x;Lqw1/l;)Lqw1/t;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profilecompleteness.ProfileCompletenessViewModelImpl$state$1", m123675f = "ProfileCompletenessViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qw1.w$d */
    public static final class d extends SuspendLambda implements Function3<AbstractC63277x, ProfileCompletenessErrorBanner, Continuation<? super ProfileCompletenessState>, Object> {

        /* renamed from: d */
        public int f252359d;

        /* renamed from: e */
        public /* synthetic */ Object f252360e;

        /* renamed from: f */
        public /* synthetic */ Object f252361f;

        public d(Continuation<? super d> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f252359d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return new ProfileCompletenessState((AbstractC63277x) this.f252360e, (ProfileCompletenessErrorBanner) this.f252361f);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC63277x abstractC63277x, ProfileCompletenessErrorBanner profileCompletenessErrorBanner, Continuation<? super ProfileCompletenessState> continuation) {
            d dVar = new d(continuation);
            dVar.f252360e = abstractC63277x;
            dVar.f252361f = profileCompletenessErrorBanner;
            return dVar.invokeSuspend(Unit.f159932a);
        }
    }

    public C63276w(@NotNull InterfaceC0087n<UniversalProfileCompletenessQuery.Data> profileCompletenessQueryViewModel, @NotNull C0083j mutationsViewModel, @NotNull InterfaceC63254a promptDismissManager, @NotNull InterfaceC74591w trackingProvider, @NotNull InterfaceC86173c accountActionHandler) {
        Intrinsics.checkNotNullParameter(profileCompletenessQueryViewModel, "profileCompletenessQueryViewModel");
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(promptDismissManager, "promptDismissManager");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(accountActionHandler, "accountActionHandler");
        this.profileCompletenessQueryViewModel = profileCompletenessQueryViewModel;
        this.mutationsViewModel = mutationsViewModel;
        this.promptDismissManager = promptDismissManager;
        this.trackingProvider = trackingProvider;
        this.accountActionHandler = accountActionHandler;
        InterfaceC5597e0<AbstractC63277x> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this.promptFlow = interfaceC5597e0M25784a;
        InterfaceC5597e0<ProfileCompletenessErrorBanner> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this.errorBannerFlow = interfaceC5597e0M25784a2;
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this.toastMessagesFlow = interfaceC5595d0M25715b;
        this.profileCompletenessToastMessages = interfaceC5595d0M25715b;
        this.state = C5608k.m25683d0(C5608k.m25702o(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, new d(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: A3 */
    private final void m196745A3() {
        C76888c1<Boolean> c76888c1M196715d;
        ProfileCompletenessErrorBanner value = this.errorBannerFlow.getValue();
        if (value == null || (c76888c1M196715d = value.m196715d()) == null) {
            return;
        }
        c76888c1M196715d.m240903i(Boolean.FALSE);
    }

    /* renamed from: w3 */
    public static final Unit m196750w3(C63276w c63276w, ku4 ku4Var, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        c63276w.m196763x3(result, ku4Var);
        return Unit.f159932a;
    }

    /* renamed from: B3 */
    public final void m196751B3(ku4 promptType) {
        InterfaceC5597e0<AbstractC63277x> interfaceC5597e0 = this.promptFlow;
        AbstractC63277x value = interfaceC5597e0.getValue();
        if (value == null) {
            value = null;
        } else if (value instanceof AbstractC63277x.ProfileCompletenessPrompt) {
            AbstractC63277x.ProfileCompletenessPrompt profileCompletenessPrompt = (AbstractC63277x.ProfileCompletenessPrompt) value;
            if (profileCompletenessPrompt.getContent().getType() == promptType) {
                value = AbstractC63277x.ProfileCompletenessPrompt.m196767b(profileCompletenessPrompt, null, false, null, 5, null);
            }
        }
        interfaceC5597e0.setValue(value);
    }

    /* renamed from: C3 */
    public final void m196752C3(ku4 promptType) {
        AbstractC63277x value = this.promptFlow.getValue();
        if (value instanceof AbstractC63277x.ProfileCompletenessPrompt) {
            AbstractC63277x.ProfileCompletenessPrompt profileCompletenessPrompt = (AbstractC63277x.ProfileCompletenessPrompt) value;
            if (profileCompletenessPrompt.getContent().getType() == promptType) {
                profileCompletenessPrompt.m196770d().m240903i(Boolean.FALSE);
            }
        }
    }

    /* renamed from: D3 */
    public final void m196753D3(UiBanner banner) {
        ProfileCompletenessErrorBanner profileCompletenessErrorBanner;
        ProfileCompletenessErrorBanner value = this.errorBannerFlow.getValue();
        if (value == null || (profileCompletenessErrorBanner = ProfileCompletenessErrorBanner.m196712b(value, banner, null, 2, null)) == null) {
            profileCompletenessErrorBanner = new ProfileCompletenessErrorBanner(banner, new C76888c1(Boolean.FALSE));
        }
        InterfaceC5597e0<ProfileCompletenessErrorBanner> interfaceC5597e0 = this.errorBannerFlow;
        profileCompletenessErrorBanner.m196715d().m240903i(Boolean.TRUE);
        interfaceC5597e0.setValue(profileCompletenessErrorBanner);
    }

    /* renamed from: E3 */
    public final void m196754E3(ku4 promptType) {
        InterfaceC5597e0<AbstractC63277x> interfaceC5597e0 = this.promptFlow;
        AbstractC63277x value = interfaceC5597e0.getValue();
        if (value == null) {
            value = null;
        } else if (value instanceof AbstractC63277x.ProfileCompletenessPrompt) {
            AbstractC63277x.ProfileCompletenessPrompt profileCompletenessPrompt = (AbstractC63277x.ProfileCompletenessPrompt) value;
            if (profileCompletenessPrompt.getContent().getType() == promptType) {
                value = AbstractC63277x.ProfileCompletenessPrompt.m196767b(profileCompletenessPrompt, null, true, null, 5, null);
            }
        }
        interfaceC5597e0.setValue(value);
    }

    /* renamed from: F3 */
    public final void m196755F3(String message) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(message, null), 3, null);
    }

    /* renamed from: G3 */
    public final void m196756G3(UniversalProfileAnalyticEvent event) {
        Event eventM278536b;
        InterfaceC74590v tracking = this.trackingProvider.getTracking();
        if (event == null || (eventM278536b = C88646c.m278536b(event)) == null) {
            return;
        }
        tracking.track(eventM278536b, event.getPayload());
    }

    /* renamed from: H3 */
    public final void m196757H3(List<UniversalProfileAccountTakeOverWidget> atoWidgets) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = atoWidgets.iterator();
        while (it.hasNext()) {
            UniversalProfileAccountTakeOverWidget.OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget = ((UniversalProfileAccountTakeOverWidget) it.next()).getOnUniversalProfileAccountTakeOverCsrfWidget();
            UniversalProfileAccountTakeOverWidgetRequestInput universalProfileAccountTakeOverWidgetRequestInput = onUniversalProfileAccountTakeOverCsrfWidget != null ? new UniversalProfileAccountTakeOverWidgetRequestInput(AbstractC46506w0.INSTANCE.m146518b(onUniversalProfileAccountTakeOverCsrfWidget.getContent()), ds4.f190022h) : null;
            if (universalProfileAccountTakeOverWidgetRequestInput != null) {
                arrayList.add(universalProfileAccountTakeOverWidgetRequestInput);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.accountTakeOverWidgets = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [qw1.x$b] */
    /* JADX WARN: Type inference failed for: r0v3, types: [qw1.x$a] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: I3 */
    public final Object m196758I3(AbstractC76863d<UniversalProfileCompletenessQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
        List<UniversalProfileCompletenessModule.Prompt> listM77006a;
        Object next;
        UniversalProfileCompletenessQuery.UniversalProfile universalProfile;
        UniversalProfileCompletenessQuery.CompletenessModule completenessModule;
        UniversalProfileCompletenessQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        ?? profileCompletenessPrompt = 0;
        profileCompletenessPrompt = 0;
        profileCompletenessPrompt = 0;
        profileCompletenessPrompt = 0;
        UniversalProfileCompletenessModule universalProfileCompletenessModule = (dataMo240752a == null || (universalProfile = dataMo240752a.getUniversalProfile()) == null || (completenessModule = universalProfile.getCompletenessModule()) == null) ? null : completenessModule.getUniversalProfileCompletenessModule();
        if (universalProfileCompletenessModule != null && (listM77006a = universalProfileCompletenessModule.m77006a()) != null) {
            Iterator it = listM77006a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (!this.promptDismissManager.isDismissed(((UniversalProfileCompletenessModule.Prompt) next).getUniversalProfileCompletenessModulePrompt().getType().getRawValue())) {
                    break;
                }
            }
            UniversalProfileCompletenessModule.Prompt prompt = (UniversalProfileCompletenessModule.Prompt) next;
            if (prompt != null) {
                UniversalProfileCompletenessModulePrompt universalProfileCompletenessModulePrompt = prompt.getUniversalProfileCompletenessModulePrompt();
                int i14 = b.f252355a[universalProfileCompletenessModulePrompt.getType().ordinal()];
                if (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) {
                    profileCompletenessPrompt = new AbstractC63277x.ProfileCompletenessPrompt(universalProfileCompletenessModulePrompt, false, new C76888c1(Boxing.m123669a(false)));
                    profileCompletenessPrompt.m196770d().m240903i(Boxing.m123669a(true));
                } else if (i14 == 5) {
                    profileCompletenessPrompt = AbstractC63277x.a.f252362a;
                }
            }
        }
        Object objEmit = this.promptFlow.emit(profileCompletenessPrompt, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    @Override // qw1.InterfaceC63274u
    /* renamed from: c3 */
    public void mo196741c3(@NotNull ProfileCompletenessButton.Action action, @NotNull ku4 promptType, @NotNull UniversalProfileContextInput universalProfileContextInput, @NotNull UniversalProfileClientInfoInput universalProfileClientInfoInput, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(promptType, "promptType");
        Intrinsics.checkNotNullParameter(universalProfileContextInput, "universalProfileContextInput");
        Intrinsics.checkNotNullParameter(universalProfileClientInfoInput, "universalProfileClientInfoInput");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Iterator<T> it = action.m77069a().iterator();
        while (it.hasNext()) {
            m196756G3(((ProfileCompletenessButton.Analytic) it.next()).getUniversalProfileAnalyticEvent());
        }
        if (action.getUniversalProfileCompletenessModuleEmailDismissAction() != null || action.getUniversalProfileCompletenessModulePushDismissAction() != null || action.getUniversalProfileCompletenessModuleAddMobileDismissAction() != null || action.getUniversalProfileCompletenessModuleConfirmMobileDismissAction() != null) {
            m196761u3(promptType);
            return;
        }
        if (action.getUniversalProfileCompletenessModuleEmailEnableAction() != null) {
            m196762v3(action.getUniversalProfileCompletenessModuleEmailEnableAction(), promptType, universalProfileContextInput, universalProfileClientInfoInput, contextInput);
        } else if (action.getUniversalProfileCompletenessModulePushEnableAction() != null) {
            m196764y3();
        } else if (action.getUniversalProfileUpdatePhoneAction() != null) {
            m196765z3();
        }
    }

    @Override // qw1.InterfaceC63274u
    @NotNull
    public InterfaceC5625s0<ProfileCompletenessState> getState() {
        return this.state;
    }

    @Override // qw1.InterfaceC63274u
    /* renamed from: s0 */
    public void mo196742s0(@NotNull InterfaceC46510y0<UniversalProfileCompletenessQuery.Data> query, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        m196745A3();
        m196760t3();
        this.profileCompletenessQueryViewModel.mo241L2(query, cacheStrategy, fetchStrategy, isForced);
    }

    /* renamed from: s3 */
    public final UniversalProfileCompletenessMutation m196759s3(ContextInput contextInput, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, ku4 promptType) {
        AbstractC46506w0 abstractC46506w0M146517a;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(zt4.f207876h);
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(promptType);
        List<UniversalProfileAccountTakeOverWidgetRequestInput> list = this.accountTakeOverWidgets;
        if (list == null || (abstractC46506w0M146517a = companion.m146518b(list)) == null) {
            abstractC46506w0M146517a = companion.m146517a();
        }
        return new UniversalProfileCompletenessMutation(contextInput, UniversalProfileContextInput.m156402b(universalProfileContextInput, abstractC46506w0M146517a, null, null, null, presentM146518b, null, presentM146518b2, null, null, null, null, null, null, 8110, null), universalProfileClientInfoInput);
    }

    /* renamed from: t3 */
    public final void m196760t3() {
        this.accountTakeOverWidgets = null;
    }

    /* renamed from: u3 */
    public final void m196761u3(ku4 promptType) {
        this.promptDismissManager.dismiss(promptType.getRawValue());
        m196745A3();
        m196752C3(promptType);
    }

    /* renamed from: v3 */
    public final void m196762v3(UniversalProfileCompletenessModuleEmailEnableAction action, final ku4 promptType, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, ContextInput contextInput) {
        if (this.accountTakeOverWidgets == null) {
            List<UniversalProfileCompletenessModuleEmailEnableAction.AccountTakeOverWidget> listM77202a = action.m77202a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM77202a, 10));
            Iterator<T> it = listM77202a.iterator();
            while (it.hasNext()) {
                arrayList.add(((UniversalProfileCompletenessModuleEmailEnableAction.AccountTakeOverWidget) it.next()).getUniversalProfileAccountTakeOverWidget());
            }
            m196757H3(arrayList);
        }
        C0083j.m233s3(this.mutationsViewModel, m196759s3(contextInput, universalProfileContextInput, universalProfileClientInfoInput, promptType), null, new Function1() { // from class: qw1.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C63276w.m196750w3(this.f252337d, promptType, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @Override // qw1.InterfaceC63274u
    @NotNull
    /* renamed from: w1 */
    public InterfaceC5605i0<String> mo196743w1() {
        return this.profileCompletenessToastMessages;
    }

    /* renamed from: x3 */
    public final void m196763x3(AbstractC76863d<UniversalProfileCompletenessMutation.Data> result, ku4 promptType) {
        UniversalProfileErrorSummary universalProfileErrorSummary;
        UniversalProfileErrorSummary.Summary summary;
        UniversalProfileCompletenessMutation.EditUniversalProfile dVarM61336a;
        UniversalProfileCompletenessMutation.Data cVarMo240752a = result.mo240752a();
        ArrayList arrayList = null;
        UniversalProfileCompletenessMutation.CompletenessModule bVarM61337a = (cVarMo240752a == null || (dVarM61336a = cVarMo240752a.getEditUniversalProfile()) == null) ? null : dVarM61336a.getCompletenessModule();
        if (result instanceof AbstractC76863d.Loading) {
            m196754E3(promptType);
            return;
        }
        if ((bVarM61337a != null ? bVarM61337a.getUniversalProfileSuccessResponse() : null) != null) {
            UniversalProfileSuccessResponse.ClickstreamAnalytic clickstreamAnalytic = (UniversalProfileSuccessResponse.ClickstreamAnalytic) CollectionsKt.firstOrNull(bVarM61337a.getUniversalProfileSuccessResponse().m231405b());
            m196756G3(clickstreamAnalytic != null ? clickstreamAnalytic.getUniversalProfileAnalyticEvent() : null);
            m196755F3(bVarM61337a.getUniversalProfileSuccessResponse().getMessage().getToast().getEgdsToast().getText());
            m196745A3();
            m196752C3(promptType);
            m196751B3(promptType);
            return;
        }
        if ((bVarM61337a != null ? bVarM61337a.getUniversalProfileErrorResponse() : null) == null) {
            if (result instanceof AbstractC76863d.Error) {
                m196752C3(promptType);
                m196745A3();
                m196751B3(promptType);
                return;
            }
            return;
        }
        UniversalProfileErrorResponse.ClickstreamAnalytic clickstreamAnalytic2 = (UniversalProfileErrorResponse.ClickstreamAnalytic) CollectionsKt.firstOrNull(bVarM61337a.getUniversalProfileErrorResponse().m231789c());
        m196756G3(clickstreamAnalytic2 != null ? clickstreamAnalytic2.getUniversalProfileAnalyticEvent() : null);
        UniversalProfileErrorResponse universalProfileErrorResponseM61333a = bVarM61337a.getUniversalProfileErrorResponse();
        UniversalProfileErrorResponse.ErrorSummary errorSummary = universalProfileErrorResponseM61333a.getErrorSummary();
        UiBanner uiBanner = (errorSummary == null || (universalProfileErrorSummary = errorSummary.getUniversalProfileErrorSummary()) == null || (summary = universalProfileErrorSummary.getSummary()) == null) ? null : summary.getUiBanner();
        List<UniversalProfileErrorResponse.AccountTakeOverWidget> listM231787a = universalProfileErrorResponseM61333a.m231787a();
        if (listM231787a != null) {
            List<UniversalProfileErrorResponse.AccountTakeOverWidget> list = listM231787a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((UniversalProfileErrorResponse.AccountTakeOverWidget) it.next()).getUniversalProfileAccountTakeOverWidget());
            }
        }
        if (arrayList != null) {
            m196757H3(arrayList);
        }
        if (uiBanner != null) {
            m196753D3(uiBanner);
        } else {
            m196752C3(promptType);
        }
        m196751B3(promptType);
    }

    /* renamed from: y3 */
    public final void m196764y3() {
        this.accountActionHandler.handle(AbstractC86171a.d.f355485a);
    }

    /* renamed from: z3 */
    public final void m196765z3() {
        this.accountActionHandler.handle(AbstractC86171a.b.f355483a);
    }
}
