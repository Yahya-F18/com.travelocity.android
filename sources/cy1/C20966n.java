package cy1;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import ay1.C5716a;
import ay1.C5717b;
import ay1.C5718c;
import ay1.C5719d;
import by1.C7205b;
import by1.DealsTrackingToggleActionInput;
import by1.DealsTrackingToggleData;
import by1.EnumC7207d;
import by1.ToggleOverlay;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cy1.AbstractC20968p;
import du3.C23268a;
import ey1.InterfaceC26105a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealsTrackingToggleUiModel.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u00018B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010 \u001a\u00020\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e¢\u0006\u0004\b \u0010!J!\u0010%\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010&J \u0010(\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020'2\b\u0010/\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0004\b0\u00101J#\u00106\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205032\u0006\u00102\u001a\u00020\u0018H\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001f\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0G8\u0006¢\u0006\f\n\u0004\bP\u0010I\u001a\u0004\bQ\u0010RR\u001c\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010NR\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180G8\u0006¢\u0006\f\n\u0004\b0\u0010I\u001a\u0004\bV\u0010RR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010FR\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020X0Z8\u0006¢\u0006\f\n\u0004\b6\u0010[\u001a\u0004\b\\\u0010]R\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010_R\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0G8F¢\u0006\u0006\u001a\u0004\b`\u0010R¨\u0006a"}, m122960d2 = {"Lcy1/n;", "", "Lay1/c;", "toggleFetchUseCase", "Lay1/d;", "toggleUpdateUseCase", "Lay1/b;", "toggleDisableUseCase", "Lay1/a;", "toggleCreateUseCase", "Lxv3/o0;", "coroutineScope", "<init>", "(Lay1/c;Lay1/d;Lay1/b;Lay1/a;Lxv3/o0;)V", "Lyw1/d;", "input", "Lxv3/b2;", "l", "(Lyw1/d;)Lxv3/b2;", "Lkotlin/Function0;", "", "hasNotificationPermission", Defaults.ABLY_VERSION_PARAM, "(Lkotlin/jvm/functions/Function0;)Lxv3/b2;", "Lby1/d;", "actionId", "u", "(Lby1/d;Lkotlin/jvm/functions/Function0;)Lxv3/b2;", "x", "()Lxv3/b2;", "", "autoOperations", "w", "(Ljava/util/List;)Lxv3/b2;", "Lcy1/p;", "uiState", "isEnabled", "q", "(Lcy1/p;Z)Lcy1/p;", "", "t", "(Lby1/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcy1/b;", "toggleInput", "Law3/i;", "s", "(Lcy1/b;)Law3/i;", "value", "k", "(Lcy1/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerAction", "Ley1/a;", "Lby1/a;", "Lby1/c;", "m", "(Lby1/d;)Ley1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lay1/c;", "b", "Lay1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lay1/b;", "d", "Lay1/a;", "e", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Law3/d0;", PhoneLaunchActivity.TAG, "Law3/d0;", "Law3/s0;", "g", "Law3/s0;", "_uiState", "Law3/e0;", "Lby1/e;", "h", "Law3/e0;", "_toggleOverlayUiState", "i", "p", "()Law3/s0;", "toggleOverlayUiState", "j", "_handleToggleRedirections", "n", "handleToggleRedirections", "Lcy1/q;", "_notifyToggleOperation", "Law3/i0;", "Law3/i0;", "o", "()Law3/i0;", "notifyToggleOperation", "Ljava/util/List;", "r", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cy1.n */
/* loaded from: classes18.dex */
public final class C20966n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5718c toggleFetchUseCase;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C5719d toggleUpdateUseCase;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C5717b toggleDisableUseCase;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C5716a toggleCreateUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<DealsTrackingToggleAction> toggleInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC20968p> _uiState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ToggleOverlay> _toggleOverlayUiState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ToggleOverlay> toggleOverlayUiState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EnumC7207d> _handleToggleRedirections;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<EnumC7207d> handleToggleRedirections;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<NotifyToggleOperation> _notifyToggleOperation;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<NotifyToggleOperation> notifyToggleOperation;

    /* renamed from: n, reason: from kotlin metadata */
    public List<? extends EnumC7207d> autoOperations;

    /* compiled from: DealsTrackingToggleUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcy1/n$a;", "", "Lxv3/o0;", "coroutineScope", "Lcy1/n;", "create", "(Lxv3/o0;)Lcy1/n;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy1.n$a */
    public interface a {
        @NotNull
        C20966n create(@NotNull InterfaceC84103o0 coroutineScope);
    }

    /* compiled from: DealsTrackingToggleUiModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy1.n$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f72255a;

        static {
            int[] iArr = new int[EnumC7207d.values().length];
            try {
                iArr[EnumC7207d.f37503e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7207d.f37504f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7207d.f37505g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC7207d.f37502d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f72255a = iArr;
        }
    }

    /* compiled from: DealsTrackingToggleUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleUiModel$fetchToggleState$1", m123675f = "DealsTrackingToggleUiModel.kt", m123676l = {122}, m123677m = "invokeSuspend")
    /* renamed from: cy1.n$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72256d;

        /* renamed from: e */
        public final /* synthetic */ DealDiscoveryResultInput f72257e;

        /* renamed from: f */
        public final /* synthetic */ C20966n f72258f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DealDiscoveryResultInput dealDiscoveryResultInput, C20966n c20966n, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f72257e = dealDiscoveryResultInput;
            this.f72258f = c20966n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f72257e, this.f72258f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f72256d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                DealsTrackingToggleActionInput dealsTrackingToggleActionInputM30486a = C7205b.m30486a(this.f72257e);
                InterfaceC5595d0 interfaceC5595d0 = this.f72258f.toggleInput;
                DealsTrackingToggleAction dealsTrackingToggleAction = new DealsTrackingToggleAction(dealsTrackingToggleActionInputM30486a, EnumC7207d.f37502d);
                this.f72256d = 1;
                if (interfaceC5595d0.emit(dealsTrackingToggleAction, this) == objM68194g) {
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

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cy1.n$d */
    public static final class d implements InterfaceC5604i<AbstractC20968p> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f72259d;

        /* renamed from: e */
        public final /* synthetic */ DealsTrackingToggleAction f72260e;

        /* renamed from: f */
        public final /* synthetic */ C20966n f72261f;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: cy1.n$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f72262d;

            /* renamed from: e */
            public final /* synthetic */ DealsTrackingToggleAction f72263e;

            /* renamed from: f */
            public final /* synthetic */ C20966n f72264f;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleUiModel$handleToggleInput$$inlined$map$1$2", m123675f = "DealsTrackingToggleUiModel.kt", m123676l = {59, 80, 84, 88, 50}, m123677m = "emit")
            /* renamed from: cy1.n$d$a$a, reason: collision with other inner class name */
            public static final class C89619a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f72265d;

                /* renamed from: e */
                public int f72266e;

                /* renamed from: f */
                public Object f72267f;

                /* renamed from: h */
                public Object f72269h;

                /* renamed from: i */
                public Object f72270i;

                public C89619a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f72265d = obj;
                    this.f72266e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, DealsTrackingToggleAction dealsTrackingToggleAction, C20966n c20966n) {
                this.f72262d = interfaceC5606j;
                this.f72263e = dealsTrackingToggleAction;
                this.f72264f = c20966n;
            }

            /* JADX WARN: Code restructure failed: missing block: B:28:0x00b9, code lost:
            
                if (r2.m61405k(r12, r0) == r1) goto L80;
             */
            /* JADX WARN: Code restructure failed: missing block: B:79:0x01c7, code lost:
            
                if (r13.emit(r11, r0) == r1) goto L80;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0150  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0172 A[PHI: r11 r12 r13
  0x0172: PHI (r11v11 'this' cy1.n$d$a<T>) = (r11v9 'this' cy1.n$d$a<T>), (r11v17 'this' cy1.n$d$a<T>) binds: [B:57:0x014e, B:62:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r12v19 uz2.d) = (r12v17 uz2.d), (r12v22 uz2.d) binds: [B:57:0x014e, B:62:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0172: PHI (r13v5 aw3.j) = (r13v19 aw3.j), (r13v6 aw3.j) binds: [B:57:0x014e, B:62:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x017a  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x01b3  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x01ba  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* JADX WARN: Type inference failed for: r13v13 */
            /* JADX WARN: Type inference failed for: r13v14 */
            /* JADX WARN: Type inference failed for: r13v15 */
            /* JADX WARN: Type inference failed for: r13v16 */
            /* JADX WARN: Type inference failed for: r13v17 */
            /* JADX WARN: Type inference failed for: r13v18 */
            /* JADX WARN: Type inference failed for: r13v7, types: [aw3.j] */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                /*
                    Method dump skipped, instructions count: 467
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: cy1.C20966n.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(InterfaceC5604i interfaceC5604i, DealsTrackingToggleAction dealsTrackingToggleAction, C20966n c20966n) {
            this.f72259d = interfaceC5604i;
            this.f72260e = dealsTrackingToggleAction;
            this.f72261f = c20966n;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC20968p> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f72259d.collect(new a(interfaceC5606j, this.f72260e, this.f72261f), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: DealsTrackingToggleUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleUiModel$onToggleOverlayInput$1", m123675f = "DealsTrackingToggleUiModel.kt", m123676l = {288, 289}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cy1.n$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72271d;

        /* renamed from: f */
        public final /* synthetic */ EnumC7207d f72273f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Boolean> f72274g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EnumC7207d enumC7207d, Function0<Boolean> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f72273f = enumC7207d;
            this.f72274g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C20966n.this.new e(this.f72273f, this.f72274g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
        
            if (r1.m61414t(r5, r3, r4) == r0) goto L17;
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
                int r1 = r4.f72271d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L4c
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L31
            L1e:
                kotlin.ResultKt.m122984b(r5)
                cy1.n r5 = cy1.C20966n.this
                aw3.e0 r5 = cy1.C20966n.m61401g(r5)
                r4.f72271d = r3
                r1 = 0
                java.lang.Object r5 = r5.emit(r1, r4)
                if (r5 != r0) goto L31
                goto L4b
            L31:
                by1.d r5 = r4.f72273f
                if (r5 == 0) goto L4c
                cy1.n r1 = cy1.C20966n.this
                kotlin.jvm.functions.Function0<java.lang.Boolean> r3 = r4.f72274g
                java.lang.Object r3 = r3.invoke()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                r4.f72271d = r2
                java.lang.Object r4 = cy1.C20966n.m61403i(r1, r5, r3, r4)
                if (r4 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: cy1.C20966n.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsTrackingToggleUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleUiModel$onToggleSwitched$1", m123675f = "DealsTrackingToggleUiModel.kt", m123676l = {158, 159}, m123677m = "invokeSuspend")
    /* renamed from: cy1.n$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f72275d;

        /* renamed from: e */
        public int f72276e;

        /* renamed from: g */
        public final /* synthetic */ Function0<Boolean> f72278g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Boolean> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f72278g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C20966n.this.new f(this.f72278g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        
            if (r2.emit(r6, r5) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
        
            if (r6.m61414t(r1, r3, r5) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f72276e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L1b
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                java.lang.Object r5 = r5.f72275d
                by1.d r5 = (by1.EnumC7207d) r5
            L1b:
                kotlin.ResultKt.m122984b(r6)
                goto L78
            L1f:
                kotlin.ResultKt.m122984b(r6)
                cy1.n r6 = cy1.C20966n.this
                aw3.s0 r6 = r6.m61412r()
                java.lang.Object r6 = r6.getValue()
                boolean r1 = r6 instanceof cy1.AbstractC20968p.Success
                r4 = 0
                if (r1 == 0) goto L34
                cy1.p$c r6 = (cy1.AbstractC20968p.Success) r6
                goto L35
            L34:
                r6 = r4
            L35:
                if (r6 == 0) goto L7b
                by1.c r1 = r6.getData()
                if (r1 == 0) goto L7b
                by1.d r1 = r1.getActionId()
                if (r1 != 0) goto L44
                goto L7b
            L44:
                by1.c r6 = r6.getData()
                by1.e r6 = r6.getToggleOverlay()
                if (r6 == 0) goto L5f
                cy1.n r2 = cy1.C20966n.this
                aw3.e0 r2 = cy1.C20966n.m61401g(r2)
                r5.f72275d = r1
                r5.f72276e = r3
                java.lang.Object r5 = r2.emit(r6, r5)
                if (r5 != r0) goto L78
                goto L77
            L5f:
                cy1.n r6 = cy1.C20966n.this
                kotlin.jvm.functions.Function0<java.lang.Boolean> r3 = r5.f72278g
                java.lang.Object r3 = r3.invoke()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                r5.f72275d = r4
                r5.f72276e = r2
                java.lang.Object r5 = cy1.C20966n.m61403i(r6, r1, r3, r5)
                if (r5 != r0) goto L78
            L77:
                return r0
            L78:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L7b:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: cy1.C20966n.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsTrackingToggleUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleUiModel$refreshToggle$1", m123675f = "DealsTrackingToggleUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cy1.n$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72279d;

        /* renamed from: f */
        public final /* synthetic */ List<EnumC7207d> f72281f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends EnumC7207d> list, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f72281f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C20966n.this.new g(this.f72281f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f72279d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C20966n.this.autoOperations = this.f72281f;
            C20966n.this.toggleInput.mo25601h(CollectionsKt.m123304G0(C20966n.this.toggleInput.mo25609a()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsTrackingToggleUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleUiModel$resetToggleRedirection$1", m123675f = "DealsTrackingToggleUiModel.kt", m123676l = {293}, m123677m = "invokeSuspend")
    /* renamed from: cy1.n$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72282d;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C20966n.this.new h(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f72282d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C20966n.this._handleToggleRedirections;
                this.f72282d = 1;
                if (interfaceC5597e0.emit(null, this) == objM68194g) {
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
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleUiModel$special$$inlined$flatMapLatest$1", m123675f = "DealsTrackingToggleUiModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cy1.n$i */
    public static final class i extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC20968p>, DealsTrackingToggleAction, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72284d;

        /* renamed from: e */
        public /* synthetic */ Object f72285e;

        /* renamed from: f */
        public /* synthetic */ Object f72286f;

        /* renamed from: g */
        public final /* synthetic */ C20966n f72287g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Continuation continuation, C20966n c20966n) {
            super(3, continuation);
            this.f72287g = c20966n;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super AbstractC20968p> interfaceC5606j, DealsTrackingToggleAction dealsTrackingToggleAction, Continuation<? super Unit> continuation) {
            i iVar = new i(continuation, this.f72287g);
            iVar.f72285e = interfaceC5606j;
            iVar.f72286f = dealsTrackingToggleAction;
            return iVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f72284d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f72285e;
                InterfaceC5604i interfaceC5604iM61413s = this.f72287g.m61413s((DealsTrackingToggleAction) this.f72286f);
                this.f72284d = 1;
                if (C5608k.m25712y(interfaceC5606j, interfaceC5604iM61413s, this) == objM68194g) {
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
    }

    public C20966n(@NotNull C5718c toggleFetchUseCase, @NotNull C5719d toggleUpdateUseCase, @NotNull C5717b toggleDisableUseCase, @NotNull C5716a toggleCreateUseCase, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(toggleFetchUseCase, "toggleFetchUseCase");
        Intrinsics.checkNotNullParameter(toggleUpdateUseCase, "toggleUpdateUseCase");
        Intrinsics.checkNotNullParameter(toggleDisableUseCase, "toggleDisableUseCase");
        Intrinsics.checkNotNullParameter(toggleCreateUseCase, "toggleCreateUseCase");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.toggleFetchUseCase = toggleFetchUseCase;
        this.toggleUpdateUseCase = toggleUpdateUseCase;
        this.toggleDisableUseCase = toggleDisableUseCase;
        this.toggleCreateUseCase = toggleCreateUseCase;
        this.coroutineScope = coroutineScope;
        InterfaceC5595d0<DealsTrackingToggleAction> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this.toggleInput = interfaceC5595d0M25715b;
        this._uiState = C5608k.m25683d0(C5608k.m25697k0(interfaceC5595d0M25715b, new i(null, this)), coroutineScope, InterfaceC5617o0.INSTANCE.m25748c(), AbstractC20968p.b.f72289a);
        InterfaceC5597e0<ToggleOverlay> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._toggleOverlayUiState = interfaceC5597e0M25784a;
        this.toggleOverlayUiState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<EnumC7207d> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._handleToggleRedirections = interfaceC5597e0M25784a2;
        this.handleToggleRedirections = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5595d0<NotifyToggleOperation> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 6, null);
        this._notifyToggleOperation = interfaceC5595d0M25715b2;
        this.notifyToggleOperation = interfaceC5595d0M25715b2;
    }

    /* renamed from: k */
    public final Object m61405k(AbstractC20968p abstractC20968p, Continuation<? super Unit> continuation) {
        AbstractC20968p.Success success = abstractC20968p instanceof AbstractC20968p.Success ? (AbstractC20968p.Success) abstractC20968p : null;
        DealsTrackingToggleData data = success != null ? success.getData() : null;
        Object objEmit = this._toggleOverlayUiState.emit(data != null ? data.getToggleErrorOverlay() : null, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    @NotNull
    /* renamed from: l */
    public final InterfaceC84046b2 m61406l(@NotNull DealDiscoveryResultInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return C84086k.m264625d(this.coroutineScope, null, null, new c(input, this, null), 3, null);
    }

    /* renamed from: m */
    public final InterfaceC26105a<DealsTrackingToggleActionInput, DealsTrackingToggleData> m61407m(EnumC7207d triggerAction) {
        int i14 = b.f72255a[triggerAction.ordinal()];
        if (i14 == 1) {
            return this.toggleDisableUseCase;
        }
        if (i14 == 2) {
            return this.toggleCreateUseCase;
        }
        if (i14 == 3) {
            return this.toggleUpdateUseCase;
        }
        if (i14 == 4) {
            return this.toggleFetchUseCase;
        }
        throw new IllegalArgumentException("Unable to recognize the given triggerAction and not able to associate it with any of the given use case");
    }

    @NotNull
    /* renamed from: n */
    public final InterfaceC5625s0<EnumC7207d> m61408n() {
        return this.handleToggleRedirections;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC5605i0<NotifyToggleOperation> m61409o() {
        return this.notifyToggleOperation;
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC5625s0<ToggleOverlay> m61410p() {
        return this.toggleOverlayUiState;
    }

    /* renamed from: q */
    public final AbstractC20968p m61411q(AbstractC20968p uiState, boolean isEnabled) {
        Intrinsics.m123813h(uiState, "null cannot be cast to non-null type com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.DealsTrackingToggleUiState.Success");
        return new AbstractC20968p.Success(DealsTrackingToggleData.m30487b(((AbstractC20968p.Success) uiState).getData(), null, isEnabled, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262141, null));
    }

    @NotNull
    /* renamed from: r */
    public final InterfaceC5625s0<AbstractC20968p> m61412r() {
        return this._uiState;
    }

    /* renamed from: s */
    public final InterfaceC5604i<AbstractC20968p> m61413s(DealsTrackingToggleAction toggleInput) {
        return new d(m61407m(toggleInput.getTriggerAction()).invoke(toggleInput.getInput()), toggleInput, this);
    }

    /* renamed from: t */
    public final Object m61414t(EnumC7207d enumC7207d, boolean z14, Continuation<? super Unit> continuation) {
        DealsTrackingToggleData data;
        DealsTrackingToggleData data2;
        AbstractC20968p value = m61412r().getValue();
        ToggleOverlay notificationPermissionOverlay = null;
        AbstractC20968p.Success success = value instanceof AbstractC20968p.Success ? (AbstractC20968p.Success) value : null;
        DealsTrackingToggleAction dealsTrackingToggleAction = new DealsTrackingToggleAction(DealsTrackingToggleActionInput.m30479b(((DealsTrackingToggleAction) CollectionsKt.m123304G0(this.toggleInput.mo25609a())).getInput(), null, null, null, null, AbstractC46506w0.INSTANCE.m146519c((success == null || (data2 = success.getData()) == null) ? null : data2.getSubscriptionId()), 15, null), enumC7207d);
        if (enumC7207d == EnumC7207d.f37507i) {
            Object objEmit = this._handleToggleRedirections.emit(enumC7207d, continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        if (enumC7207d == EnumC7207d.f37510l) {
            Object objEmit2 = this._handleToggleRedirections.emit(EnumC7207d.f37508j, continuation);
            return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
        }
        EnumC7207d enumC7207d2 = EnumC7207d.f37505g;
        if ((enumC7207d == enumC7207d2 || enumC7207d == EnumC7207d.f37504f) && !z14) {
            InterfaceC5597e0<ToggleOverlay> interfaceC5597e0 = this._toggleOverlayUiState;
            if (success != null && (data = success.getData()) != null) {
                notificationPermissionOverlay = data.getNotificationPermissionOverlay();
            }
            Object objEmit3 = interfaceC5597e0.emit(notificationPermissionOverlay, continuation);
            return objEmit3 == C23268a.m68194g() ? objEmit3 : Unit.f159932a;
        }
        if (enumC7207d == EnumC7207d.f37503e || enumC7207d == enumC7207d2 || enumC7207d == EnumC7207d.f37504f) {
            Object objEmit4 = this.toggleInput.emit(dealsTrackingToggleAction, continuation);
            return objEmit4 == C23268a.m68194g() ? objEmit4 : Unit.f159932a;
        }
        if (enumC7207d != EnumC7207d.f37506h) {
            return Unit.f159932a;
        }
        Object objEmit5 = this.toggleInput.emit(DealsTrackingToggleAction.m61362b(dealsTrackingToggleAction, null, enumC7207d2, 1, null), continuation);
        return objEmit5 == C23268a.m68194g() ? objEmit5 : Unit.f159932a;
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC84046b2 m61415u(EnumC7207d actionId, @NotNull Function0<Boolean> hasNotificationPermission) {
        Intrinsics.checkNotNullParameter(hasNotificationPermission, "hasNotificationPermission");
        return C84086k.m264625d(this.coroutineScope, null, null, new e(actionId, hasNotificationPermission, null), 3, null);
    }

    @NotNull
    /* renamed from: v */
    public final InterfaceC84046b2 m61416v(@NotNull Function0<Boolean> hasNotificationPermission) {
        Intrinsics.checkNotNullParameter(hasNotificationPermission, "hasNotificationPermission");
        return C84086k.m264625d(this.coroutineScope, null, null, new f(hasNotificationPermission, null), 3, null);
    }

    @NotNull
    /* renamed from: w */
    public final InterfaceC84046b2 m61417w(@NotNull List<? extends EnumC7207d> autoOperations) {
        Intrinsics.checkNotNullParameter(autoOperations, "autoOperations");
        return C84086k.m264625d(this.coroutineScope, null, null, new g(autoOperations, null), 3, null);
    }

    @NotNull
    /* renamed from: x */
    public final InterfaceC84046b2 m61418x() {
        return C84086k.m264625d(this.coroutineScope, null, null, new h(null), 3, null);
    }
}
