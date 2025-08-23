package com.expedia.offline.toast;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.tab.SelectedTab;
import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.ApiDateUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.performance.TripsPerformanceTracker;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsOfflineAppViewModel.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\"\u0010 \u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0010\"\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b)\u0010*R$\u0010+\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0013078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0013078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b;\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0013078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b=\u00109¨\u0006?"}, m122960d2 = {"Lcom/expedia/offline/toast/TripsOfflineAppViewModelImpl;", "Lcom/expedia/offline/toast/TripsOfflineAppViewModel;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "networkStatusProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "tabLayoutEventProducer", "Lcom/expedia/performance/TripsPerformanceTracker;", "tripsPerformanceTracker", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "offlineNetworkUtil", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;Lcom/expedia/performance/TripsPerformanceTracker;Lcom/expedia/offline/util/OfflineNetworkUtil;)V", "", "shouldShowOfflineError", "()Z", "", "timeStamp", "", "setDateTime", "(J)V", "checkNetworkAndShowError", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs", "componentReadyForInteraction", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "Lcom/expedia/performance/TripsPerformanceTracker;", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "isToastFirstCall", "Z", "setToastFirstCall", "(Z)V", "Law3/d0;", "", "_displaySnackbarOfflineMessage", "Law3/d0;", "displaySnackbarOfflineMessage", "getDisplaySnackbarOfflineMessage", "()Law3/d0;", "lastUpdatedDate", "Ljava/lang/String;", "getLastUpdatedDate", "()Ljava/lang/String;", "setLastUpdatedDate", "(Ljava/lang/String;)V", "lastUpdatedTime", "getLastUpdatedTime", "setLastUpdatedTime", "Law3/s0;", "isOnline", "()Law3/s0;", "Law3/i0;", "getOnNetworkAvailable", "()Law3/i0;", "onNetworkAvailable", "getOnNetworkLost", "onNetworkLost", "getOnNetworkUnavailable", "onNetworkUnavailable", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsOfflineAppViewModelImpl extends TripsOfflineAppViewModel implements EGNetworkStatusProvider {
    public static final int $stable = 8;
    private final /* synthetic */ EGNetworkStatusProvider $$delegate_0;

    @NotNull
    private final InterfaceC5595d0<String> _displaySnackbarOfflineMessage;

    @NotNull
    private final InterfaceC5595d0<String> displaySnackbarOfflineMessage;
    private boolean isToastFirstCall;
    private String lastUpdatedDate;
    private String lastUpdatedTime;

    @NotNull
    private final OfflineNetworkUtil offlineNetworkUtil;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TabLayoutEventProducer tabLayoutEventProducer;

    @NotNull
    private final TripsPerformanceTracker tripsPerformanceTracker;

    /* compiled from: TripsOfflineAppViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.offline.toast.TripsOfflineAppViewModelImpl$1", m123675f = "TripsOfflineAppViewModel.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.offline.toast.TripsOfflineAppViewModelImpl$1 */
    public static final class C163851 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C163851(Continuation<? super C163851> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsOfflineAppViewModelImpl.this.new C163851(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<SelectedTab> onTabSelected = TripsOfflineAppViewModelImpl.this.tabLayoutEventProducer.getOnTabSelected();
                final TripsOfflineAppViewModelImpl tripsOfflineAppViewModelImpl = TripsOfflineAppViewModelImpl.this;
                InterfaceC5606j<? super SelectedTab> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.offline.toast.TripsOfflineAppViewModelImpl.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SelectedTab) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SelectedTab selectedTab, Continuation<? super Unit> continuation) {
                        if (selectedTab.getItem() == HomeScreenBottomNavItem.TRIPS) {
                            tripsOfflineAppViewModelImpl.checkNetworkAndShowError();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onTabSelected.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C163851) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsOfflineAppViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2", m123675f = "TripsOfflineAppViewModel.kt", m123676l = {54}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2 */
    public static final class C163862 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: TripsOfflineAppViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ TripsOfflineAppViewModelImpl this$0;

            public AnonymousClass1(TripsOfflineAppViewModelImpl tripsOfflineAppViewModelImpl) {
                this.this$0 = tripsOfflineAppViewModelImpl;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((Unit) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(kotlin.Unit r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                /*
                    r3 = this;
                    boolean r4 = r5 instanceof com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2$1$emit$1
                    if (r4 == 0) goto L13
                    r4 = r5
                    com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2$1$emit$1 r4 = (com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2$1$emit$1) r4
                    int r0 = r4.label
                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r0 & r1
                    if (r2 == 0) goto L13
                    int r0 = r0 - r1
                    r4.label = r0
                    goto L18
                L13:
                    com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2$1$emit$1 r4 = new com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2$1$emit$1
                    r4.<init>(r3, r5)
                L18:
                    java.lang.Object r5 = r4.result
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r4.label
                    r2 = 1
                    if (r1 == 0) goto L35
                    if (r1 != r2) goto L2d
                    java.lang.Object r3 = r4.L$0
                    com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2$1 r3 = (com.expedia.offline.toast.TripsOfflineAppViewModelImpl.C163862.AnonymousClass1) r3
                    kotlin.ResultKt.m122984b(r5)
                    goto L45
                L2d:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L35:
                    kotlin.ResultKt.m122984b(r5)
                    r4.L$0 = r3
                    r4.label = r2
                    r1 = 2000(0x7d0, double:9.88E-321)
                    java.lang.Object r4 = xv3.C84143y0.m264760b(r1, r4)
                    if (r4 != r0) goto L45
                    return r0
                L45:
                    com.expedia.offline.toast.TripsOfflineAppViewModelImpl r3 = r3.this$0
                    r3.checkNetworkAndShowError()
                    kotlin.Unit r3 = kotlin.Unit.f159932a
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.offline.toast.TripsOfflineAppViewModelImpl.C163862.AnonymousClass1.emit(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C163862(Continuation<? super C163862> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsOfflineAppViewModelImpl.this.new C163862(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25667R = C5608k.m25667R(TripsOfflineAppViewModelImpl.this.getOnNetworkLost(), TripsOfflineAppViewModelImpl.this.getOnNetworkUnavailable());
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(TripsOfflineAppViewModelImpl.this);
                this.label = 1;
                if (interfaceC5604iM25667R.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C163862) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsOfflineAppViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.offline.toast.TripsOfflineAppViewModelImpl$3", m123675f = "TripsOfflineAppViewModel.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.offline.toast.TripsOfflineAppViewModelImpl$3 */
    public static final class C163873 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C163873(Continuation<? super C163873> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsOfflineAppViewModelImpl.this.new C163873(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Unit> onNetworkAvailable = TripsOfflineAppViewModelImpl.this.getOnNetworkAvailable();
                final TripsOfflineAppViewModelImpl tripsOfflineAppViewModelImpl = TripsOfflineAppViewModelImpl.this;
                InterfaceC5606j<? super Unit> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.offline.toast.TripsOfflineAppViewModelImpl.3.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        tripsOfflineAppViewModelImpl.setToastFirstCall(true);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onNetworkAvailable.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C163873) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsOfflineAppViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.offline.toast.TripsOfflineAppViewModelImpl$checkNetworkAndShowError$1", m123675f = "TripsOfflineAppViewModel.kt", m123676l = {84}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.offline.toast.TripsOfflineAppViewModelImpl$checkNetworkAndShowError$1 */
    public static final class C163881 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C163881(Continuation<? super C163881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsOfflineAppViewModelImpl.this.new C163881(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strFetch;
            String lastUpdatedDate;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String lastUpdatedTime = TripsOfflineAppViewModelImpl.this.getLastUpdatedTime();
                if (lastUpdatedTime == null || StringsKt.m130339n0(lastUpdatedTime) || (lastUpdatedDate = TripsOfflineAppViewModelImpl.this.getLastUpdatedDate()) == null || StringsKt.m130339n0(lastUpdatedDate)) {
                    strFetch = TripsOfflineAppViewModelImpl.this.stringSource.fetch(C9867R.string.sdui_snackbar_error_offline_app_fallback);
                } else {
                    StringSource stringSource = TripsOfflineAppViewModelImpl.this.stringSource;
                    int i15 = C9867R.string.sdui_snackbar_error_offline_app;
                    String lastUpdatedTime2 = TripsOfflineAppViewModelImpl.this.getLastUpdatedTime();
                    if (lastUpdatedTime2 == null) {
                        lastUpdatedTime2 = "";
                    }
                    Pair pairM122991a = TuplesKt.m122991a("time", lastUpdatedTime2);
                    String lastUpdatedDate2 = TripsOfflineAppViewModelImpl.this.getLastUpdatedDate();
                    strFetch = stringSource.fetchWithPhrase(i15, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("date", lastUpdatedDate2 != null ? lastUpdatedDate2 : "")));
                }
                InterfaceC5595d0 interfaceC5595d0 = TripsOfflineAppViewModelImpl.this._displaySnackbarOfflineMessage;
                this.label = 1;
                if (interfaceC5595d0.emit(strFetch, this) == objM68194g) {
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
            return ((C163881) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsOfflineAppViewModelImpl(@NotNull EGNetworkStatusProvider networkStatusProvider, @NotNull StringSource stringSource, @NotNull TabLayoutEventProducer tabLayoutEventProducer, @NotNull TripsPerformanceTracker tripsPerformanceTracker, @NotNull OfflineNetworkUtil offlineNetworkUtil) {
        Intrinsics.checkNotNullParameter(networkStatusProvider, "networkStatusProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tabLayoutEventProducer, "tabLayoutEventProducer");
        Intrinsics.checkNotNullParameter(tripsPerformanceTracker, "tripsPerformanceTracker");
        Intrinsics.checkNotNullParameter(offlineNetworkUtil, "offlineNetworkUtil");
        this.$$delegate_0 = networkStatusProvider;
        this.stringSource = stringSource;
        this.tabLayoutEventProducer = tabLayoutEventProducer;
        this.tripsPerformanceTracker = tripsPerformanceTracker;
        this.offlineNetworkUtil = offlineNetworkUtil;
        this.isToastFirstCall = true;
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._displaySnackbarOfflineMessage = interfaceC5595d0M25715b;
        this.displaySnackbarOfflineMessage = interfaceC5595d0M25715b;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C163851(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C163862(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C163873(null), 3, null);
    }

    private final boolean shouldShowOfflineError() {
        return this.tabLayoutEventProducer.getSelectedTab().getValue().getItem() == HomeScreenBottomNavItem.TRIPS && getIsToastFirstCall() && this.offlineNetworkUtil.isTripsListOfflineUIEnabled();
    }

    @Override // com.expedia.offline.toast.TripsOfflineAppViewModel
    public void checkNetworkAndShowError() {
        if (shouldShowOfflineError()) {
            setToastFirstCall(false);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C163881(null), 3, null);
        }
    }

    @Override // com.expedia.offline.toast.TripsOfflineAppViewModel
    public void componentReadyForInteraction(@NotNull TripsViewArgs tripsViewArgs) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "tripsViewArgs");
        if (this.offlineNetworkUtil.isTripsListOfflineUIEnabled()) {
            this.tripsPerformanceTracker.componentReadyForInteraction(tripsViewArgs);
        }
    }

    public final String getLastUpdatedDate() {
        return this.lastUpdatedDate;
    }

    public final String getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkAvailable() {
        return this.$$delegate_0.getOnNetworkAvailable();
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkLost() {
        return this.$$delegate_0.getOnNetworkLost();
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkUnavailable() {
        return this.$$delegate_0.getOnNetworkUnavailable();
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5625s0<Boolean> isOnline() {
        return this.$$delegate_0.isOnline();
    }

    @Override // com.expedia.offline.toast.TripsOfflineAppViewModel
    /* renamed from: isToastFirstCall, reason: from getter */
    public boolean getIsToastFirstCall() {
        return this.isToastFirstCall;
    }

    @Override // com.expedia.offline.toast.TripsOfflineAppViewModel
    public void setDateTime(long timeStamp) {
        this.lastUpdatedDate = ApiDateUtils.getDateFromMilliseconds(Long.valueOf(timeStamp));
        this.lastUpdatedTime = ApiDateUtils.getTimeFromMilliseconds(Long.valueOf(timeStamp));
    }

    public final void setLastUpdatedDate(String str) {
        this.lastUpdatedDate = str;
    }

    public final void setLastUpdatedTime(String str) {
        this.lastUpdatedTime = str;
    }

    @Override // com.expedia.offline.toast.TripsOfflineAppViewModel
    public void setToastFirstCall(boolean z14) {
        this.isToastFirstCall = z14;
    }

    @Override // com.expedia.offline.toast.TripsOfflineAppViewModel
    @NotNull
    public InterfaceC5595d0<String> getDisplaySnackbarOfflineMessage() {
        return this.displaySnackbarOfflineMessage;
    }
}
