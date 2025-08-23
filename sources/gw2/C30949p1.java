package gw2;

import a03.C0083j;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.cars.utils.TimeFormattersKt;
import du3.C23268a;
import e80.SharedUIAndroid_SaveExternalItemsToTripMutation;
import java.util.Set;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.of4;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import rb0.ManageExternalItemsEntryPointManageItemsAction;
import rb0.ManageItemsSubmitButton;
import rb0.SaveExternalItemsPrimer;
import s72.C68042r;
import t50.TripsUIToast;
import tv2.C74233d0;
import tv2.C74247k0;
import tv2.C74250m;
import tv2.C74265t0;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ManageItemsSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R*\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b7\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010>R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030@8\u0006¢\u0006\f\n\u0004\b!\u0010A\u001a\u0004\b'\u0010BR\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001f0=8\u0006¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\b*\u0010ER\u0014\u0010J\u001a\u00020G8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006K"}, m122960d2 = {"Lgw2/p1;", "Lxv3/o0;", "scope", "Lrb0/v0;", "content", "Ltz2/v;", "tracking", "Lmd0/u40;", "contextInput", "Lvj0/d;", "egSignalProvider", "La03/j;", "viewModel", "<init>", "(Lxv3/o0;Lrb0/v0;Ltz2/v;Lmd0/u40;Lvj0/d;La03/j;)V", "Lgw2/m;", "item", "", PhoneLaunchActivity.TAG, "(Lgw2/m;)V", "Lke/m4;", "analytics", "n", "(Lke/m4;)V", "k", "()V", "g", "Lt50/r4;", "toast", "j", "(Lt50/r4;)V", "", "isLoading", "o", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Ltz2/v;", "Lmd0/u40;", "Lvj0/d;", "h", "La03/j;", "Lrb0/l2;", "i", "Lrb0/l2;", "submitButton", "Lrb0/t2;", "Lrb0/t2;", "primer", "", "", "Ljava/util/Set;", "itemIdsToAdd", "l", "itemIdsToRemove", "Lkotlin/Function0;", "m", "Lkotlin/jvm/functions/Function0;", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "onDismiss", "Law3/e0;", "Law3/e0;", "_sheetContent", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "sheetContent", "p", "()Law3/e0;", "showSpinner", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw2.p1 */
/* loaded from: classes2.dex */
public final class C30949p1 implements InterfaceC84103o0 {

    /* renamed from: d */
    public final /* synthetic */ InterfaceC84103o0 f115776d;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d egSignalProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C0083j viewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ManageItemsSubmitButton submitButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final SaveExternalItemsPrimer primer;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Set<String> itemIdsToAdd;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Set<String> itemIdsToRemove;

    /* renamed from: m, reason: from kotlin metadata */
    public Function0<Unit> onDismiss;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ManageExternalItemsEntryPointManageItemsAction> _sheetContent;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ManageExternalItemsEntryPointManageItemsAction> sheetContent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> showSpinner;

    /* compiled from: ManageItemsSheetViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.p1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f115789a;

        static {
            int[] iArr = new int[of4.values().length];
            try {
                iArr[of4.f197043g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[of4.f197044h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f115789a = iArr;
        }
    }

    /* compiled from: ManageItemsSheetViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ManageItemsSheetViewModel$cardClicked$1", m123675f = "ManageItemsSheetViewModel.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE}, m123677m = "invokeSuspend")
    /* renamed from: gw2.p1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115790d;

        /* renamed from: f */
        public final /* synthetic */ ManageExternalItemsEntryPointManageItemsAction f115792f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f115792f = manageExternalItemsEntryPointManageItemsAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30949p1.this.new b(this.f115792f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f115790d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C30949p1.this._sheetContent;
                ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction = this.f115792f;
                this.f115790d = 1;
                if (interfaceC5597e0.emit(manageExternalItemsEntryPointManageItemsAction, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ManageItemsSheetViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ManageItemsSheetViewModel$saveItemsToTrip$1$1", m123675f = "ManageItemsSheetViewModel.kt", m123676l = {86, 92, TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE}, m123677m = "invokeSuspend")
    /* renamed from: gw2.p1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115793d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<SharedUIAndroid_SaveExternalItemsToTripMutation.Data> f115794e;

        /* renamed from: f */
        public final /* synthetic */ C30949p1 f115795f;

        /* renamed from: g */
        public final /* synthetic */ C74247k0 f115796g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC76863d<SharedUIAndroid_SaveExternalItemsToTripMutation.Data> abstractC76863d, C30949p1 c30949p1, C74247k0 c74247k0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f115794e = abstractC76863d;
            this.f115795f = c30949p1;
            this.f115796g = c74247k0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f115794e, this.f115795f, this.f115796g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
        
            if (r7.m92271o(false, r6) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
        
            if (r7.m92271o(false, r6) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
        
            if (r7.m92271o(true, r6) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f115793d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L75
            L1e:
                kotlin.ResultKt.m122984b(r7)
                uz2.d<e80.l$b> r7 = r6.f115794e
                boolean r1 = r7 instanceof uz2.AbstractC76863d.Error
                r5 = 0
                if (r1 == 0) goto L3e
                gw2.p1 r7 = r6.f115795f
                vj0.d r7 = gw2.C30949p1.m92258b(r7)
                tv2.k0 r1 = r6.f115796g
                r7.publish(r1)
                gw2.p1 r7 = r6.f115795f
                r6.f115793d = r4
                java.lang.Object r6 = gw2.C30949p1.m92261e(r7, r5, r6)
                if (r6 != r0) goto L75
                goto L74
            L3e:
                boolean r1 = r7 instanceof uz2.AbstractC76863d.Success
                if (r1 == 0) goto L66
                uz2.d$c r7 = (uz2.AbstractC76863d.Success) r7
                java.lang.Object r7 = r7.mo240752a()
                e80.l$b r7 = (e80.SharedUIAndroid_SaveExternalItemsToTripMutation.Data) r7
                e80.l$c r7 = r7.getSaveExternalItemsToTrip()
                e80.l$d r7 = r7.getToast()
                t50.r4 r7 = r7.getTripsUIToast()
                gw2.p1 r1 = r6.f115795f
                gw2.C30949p1.m92260d(r1, r7)
                gw2.p1 r7 = r6.f115795f
                r6.f115793d = r3
                java.lang.Object r6 = gw2.C30949p1.m92261e(r7, r5, r6)
                if (r6 != r0) goto L75
                goto L74
            L66:
                boolean r7 = r7 instanceof uz2.AbstractC76863d.Loading
                if (r7 == 0) goto L78
                gw2.p1 r7 = r6.f115795f
                r6.f115793d = r2
                java.lang.Object r6 = gw2.C30949p1.m92261e(r7, r4, r6)
                if (r6 != r0) goto L75
            L74:
                return r0
            L75:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            L78:
                kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                r6.<init>()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: gw2.C30949p1.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ManageItemsSheetViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ManageItemsSheetViewModel", m123675f = "ManageItemsSheetViewModel.kt", m123676l = {WebSocketProtocol.PAYLOAD_SHORT, 129}, m123677m = "updateUIState")
    /* renamed from: gw2.p1$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f115797d;

        /* renamed from: e */
        public boolean f115798e;

        /* renamed from: f */
        public /* synthetic */ Object f115799f;

        /* renamed from: h */
        public int f115801h;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f115799f = obj;
            this.f115801h |= Integer.MIN_VALUE;
            return C30949p1.this.m92271o(false, this);
        }
    }

    public C30949p1(@NotNull InterfaceC84103o0 scope, @NotNull ManageExternalItemsEntryPointManageItemsAction content, @NotNull InterfaceC74590v tracking, @NotNull ContextInput contextInput, @NotNull InterfaceC77835d egSignalProvider, @NotNull C0083j viewModel) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f115776d = scope;
        this.tracking = tracking;
        this.contextInput = contextInput;
        this.egSignalProvider = egSignalProvider;
        this.viewModel = viewModel;
        ManageItemsSubmitButton manageItemsSubmitButton = content.getSubmitButton().getManageItemsSubmitButton();
        this.submitButton = manageItemsSubmitButton;
        SaveExternalItemsPrimer saveExternalItemsPrimer = manageItemsSubmitButton.getPrimer().getSaveExternalItemsPrimer();
        this.primer = saveExternalItemsPrimer;
        this.itemIdsToAdd = CollectionsKt.m123360u1(saveExternalItemsPrimer.m199077a());
        this.itemIdsToRemove = CollectionsKt.m123360u1(saveExternalItemsPrimer.m199078b());
        InterfaceC5597e0<ManageExternalItemsEntryPointManageItemsAction> interfaceC5597e0M25784a = C5629u0.m25784a(content);
        this._sheetContent = interfaceC5597e0M25784a;
        this.sheetContent = C5608k.m25678b(interfaceC5597e0M25784a);
        this.showSpinner = C5629u0.m25784a(Boolean.FALSE);
    }

    /* renamed from: l */
    public static final Unit m92262l(C30949p1 c30949p1, C74247k0 c74247k0, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C84086k.m264625d(c30949p1, null, null, new c(result, c30949p1, c74247k0, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public final void m92263f(@NotNull ExternalItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i14 = a.f115789a[item.getType().ordinal()];
        if (i14 == 1) {
            C30952q1.m92275d(this.itemIdsToAdd, item.getId());
        } else if (i14 == 2) {
            C30952q1.m92275d(this.itemIdsToRemove, item.getId());
        }
        ManageExternalItemsEntryPointManageItemsAction value = this._sheetContent.getValue();
        C84086k.m264625d(this, null, null, new b(ManageExternalItemsEntryPointManageItemsAction.m199094b(value, null, null, null, C30952q1.m92274c(value.getSubmitButton(), this.itemIdsToAdd.isEmpty() && this.itemIdsToRemove.isEmpty()), null, null, 55, null), null), 3, null);
    }

    /* renamed from: g */
    public final void m92264g() {
        C68042r.m213549l(this.tracking, this._sheetContent.getValue().getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics());
        Function0<Unit> function0 = this.onDismiss;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f115776d.getCoroutineContext();
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC5625s0<ManageExternalItemsEntryPointManageItemsAction> m92265h() {
        return this.sheetContent;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC5597e0<Boolean> m92266i() {
        return this.showSpinner;
    }

    /* renamed from: j */
    public final void m92267j(TripsUIToast toast) {
        C74247k0 c74247k0 = new C74247k0(C74265t0.m234031a(toast));
        C74250m c74250m = new C74250m();
        C74233d0 c74233d0 = new C74233d0();
        InterfaceC77835d interfaceC77835d = this.egSignalProvider;
        interfaceC77835d.publish(c74247k0);
        interfaceC77835d.publish(c74250m);
        interfaceC77835d.publish(c74233d0);
        Function0<Unit> function0 = this.onDismiss;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: k */
    public final void m92268k() {
        final C74247k0 c74247k0 = new C74247k0(C74265t0.m234031a(this.submitButton.getErrorToast().getTripsUIToast()));
        C0083j c0083j = this.viewModel;
        String tripId = this.primer.getTripId();
        ContextInput contextInput = this.contextInput;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C0083j.m233s3(c0083j, new SharedUIAndroid_SaveExternalItemsToTripMutation(contextInput, companion.m146518b(CollectionsKt.m123352q1(this.itemIdsToAdd)), companion.m146518b(CollectionsKt.m123352q1(this.itemIdsToRemove)), tripId), null, new Function1() { // from class: gw2.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30949p1.m92262l(this.f115769d, c74247k0, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: m */
    public final void m92269m(Function0<Unit> function0) {
        this.onDismiss = function0;
    }

    /* renamed from: n */
    public final void m92270n(UisPrimeClientSideAnalytics analytics) {
        if (analytics != null) {
            C84037a.m264407d(this.tracking, analytics, null, null, 6, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007c, code lost:
    
        if (r13.emit(r14, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m92271o(boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof gw2.C30949p1.d
            if (r0 == 0) goto L13
            r0 = r15
            gw2.p1$d r0 = (gw2.C30949p1.d) r0
            int r1 = r0.f115801h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f115801h = r1
            goto L18
        L13:
            gw2.p1$d r0 = new gw2.p1$d
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f115799f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f115801h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r15)
            goto L7f
        L2c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L34:
            boolean r14 = r0.f115798e
            java.lang.Object r13 = r0.f115797d
            gw2.p1 r13 = (gw2.C30949p1) r13
            kotlin.ResultKt.m122984b(r15)
            goto L54
        L3e:
            kotlin.ResultKt.m122984b(r15)
            aw3.e0<java.lang.Boolean> r15 = r13.showSpinner
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r14)
            r0.f115797d = r13
            r0.f115798e = r14
            r0.f115801h = r4
            java.lang.Object r15 = r15.emit(r2, r0)
            if (r15 != r1) goto L54
            goto L7e
        L54:
            aw3.e0<rb0.v0> r15 = r13._sheetContent
            java.lang.Object r15 = r15.getValue()
            r4 = r15
            rb0.v0 r4 = (rb0.ManageExternalItemsEntryPointManageItemsAction) r4
            rb0.v0$c r15 = r4.getSubmitButton()
            rb0.v0$c r8 = gw2.C30952q1.m92272a(r15, r14)
            r11 = 55
            r12 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            rb0.v0 r14 = rb0.ManageExternalItemsEntryPointManageItemsAction.m199094b(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            aw3.e0<rb0.v0> r13 = r13._sheetContent
            r15 = 0
            r0.f115797d = r15
            r0.f115801h = r3
            java.lang.Object r13 = r13.emit(r14, r0)
            if (r13 != r1) goto L7f
        L7e:
            return r1
        L7f:
            kotlin.Unit r13 = kotlin.Unit.f159932a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30949p1.m92271o(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
