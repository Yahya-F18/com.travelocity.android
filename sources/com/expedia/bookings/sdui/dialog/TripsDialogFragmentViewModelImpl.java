package com.expedia.bookings.sdui.dialog;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.trips.SDUITripItem;
import com.expedia.bookings.data.sdui.trips.SDUITripsDialogButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsModalDialog;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.factory.TripsModalDialogFactory;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u001fH\u0082@¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J \u0010(\u001a\u00020\u00162\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%H\u0082@¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u00162\b\u0010+\u001a\u0004\u0018\u00010*H\u0082@¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020.H\u0082@¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0016H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00162\u0006\u00103\u001a\u00020*H\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010=R$\u0010A\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030@0?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR*\u0010D\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030@0?0C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00160H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR \u0010L\u001a\b\u0012\u0004\u0012\u00020\u00160K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010BR \u0010R\u001a\b\u0012\u0004\u0012\u00020P0C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bR\u0010GR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020*0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010JR \u0010T\u001a\b\u0012\u0004\u0012\u00020*0K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010M\u001a\u0004\bU\u0010O¨\u0006V"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDialogFragmentViewModelImpl;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogFragmentViewModel;", "Lcom/expedia/bookings/sdui/factory/TripsModalDialogFactory;", "modalDialogFactory", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionProducer;", "actionProducer", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "tripsRepo", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "networkStatusProvider", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandler;", "tripsDialogActionHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "tripsActionFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsModalDialogFactory;Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionProducer;Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;)V", "Lcom/expedia/bookings/sdui/dialog/TripsCancelCarAction;", "action", "", "cancelCar", "(Lcom/expedia/bookings/sdui/dialog/TripsCancelCarAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/sdui/dialog/TripsCancelInsuranceAction;", "cancelInsurance", "(Lcom/expedia/bookings/sdui/dialog/TripsCancelInsuranceAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/sdui/dialog/TripsCancelActivityAction;", "cancelActivity", "(Lcom/expedia/bookings/sdui/dialog/TripsCancelActivityAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/sdui/dialog/TripsDeleteTripAction;", "deleteTrip", "(Lcom/expedia/bookings/sdui/dialog/TripsDeleteTripAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/sdui/dialog/TripsOpenMoveTripItemDrawerAction;", "openMoveTripItemDrawer", "(Lcom/expedia/bookings/sdui/dialog/TripsOpenMoveTripItemDrawerAction;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "result", "handleCancelResult", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resultMessage", "handleToastMessage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "dismissAndHandleAction", "(Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showLoading", "()V", TypeaheadConstants.RESPONSE_FORMAT, "setDialogJson", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/sdui/factory/TripsModalDialogFactory;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionProducer;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandler;", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "Law3/e0;", "", "Lj23/d;", "_items", "Law3/e0;", "Law3/s0;", "items", "Law3/s0;", "getItems", "()Law3/s0;", "Law3/d0;", "_closeDialog", "Law3/d0;", "Law3/i0;", "closeDialog", "Law3/i0;", "getCloseDialog", "()Law3/i0;", "", "_isLoaderVisible", "isLoaderVisible", "_closeDialogAndDisplayToast", "closeDialogAndDisplaySnackbar", "getCloseDialogAndDisplaySnackbar", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsDialogFragmentViewModelImpl extends TripsDialogFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Unit> _closeDialog;

    @NotNull
    private final InterfaceC5595d0<String> _closeDialogAndDisplayToast;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isLoaderVisible;

    @NotNull
    private final InterfaceC5597e0<List<AbstractC36062d<?>>> _items;

    @NotNull
    private final TripsDialogButtonActionProducer actionProducer;

    @NotNull
    private final InterfaceC5605i0<Unit> closeDialog;

    @NotNull
    private final InterfaceC5605i0<String> closeDialogAndDisplaySnackbar;

    @NotNull
    private final InterfaceC5625s0<Boolean> isLoaderVisible;

    @NotNull
    private final InterfaceC5625s0<List<AbstractC36062d<?>>> items;

    @NotNull
    private final TripsModalDialogFactory modalDialogFactory;

    @NotNull
    private final EGNetworkStatusProvider networkStatusProvider;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    @NotNull
    private final TripsDialogActionHandler tripsDialogActionHandler;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final SDUITripsViewRepo tripsRepo;

    /* compiled from: TripsDialogFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1", m123675f = "TripsDialogFragmentViewModel.kt", m123676l = {67}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1 */
    public static final class C122831 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C122831(Continuation<? super C122831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsDialogFragmentViewModelImpl.this.new C122831(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<TripsDialogButtonAction> action = TripsDialogFragmentViewModelImpl.this.actionProducer.getAction();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(TripsDialogFragmentViewModelImpl.this);
                this.label = 1;
                if (action.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C122831) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: TripsDialogFragmentViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ TripsDialogFragmentViewModelImpl this$0;

            public AnonymousClass1(TripsDialogFragmentViewModelImpl tripsDialogFragmentViewModelImpl) {
                this.this$0 = tripsDialogFragmentViewModelImpl;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
            
                if (r4.emit(r5, r0) == r1) goto L50;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
            
                if (r4.this$0.cancelCar((com.expedia.bookings.sdui.dialog.TripsCancelCarAction) r5, r0) == r1) goto L50;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
            
                if (r4.this$0.cancelInsurance((com.expedia.bookings.sdui.dialog.TripsCancelInsuranceAction) r5, r0) == r1) goto L50;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
            
                if (r4.this$0.cancelActivity((com.expedia.bookings.sdui.dialog.TripsCancelActivityAction) r5, r0) == r1) goto L50;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
            
                if (r4.this$0.deleteTrip((com.expedia.bookings.sdui.dialog.TripsDeleteTripAction) r5, r0) == r1) goto L50;
             */
            /* JADX WARN: Code restructure failed: missing block: B:49:0x00b6, code lost:
            
                if (r4.dismissAndHandleAction(r5, r0) == r1) goto L50;
             */
            /* JADX WARN: Code restructure failed: missing block: B:50:0x00b8, code lost:
            
                return r1;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.expedia.bookings.sdui.dialog.TripsDialogButtonAction r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1$1$emit$1 r0 = (com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1$1$emit$1 r0 = new com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$1$1$emit$1
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L30;
                        case 1: goto L2b;
                        case 2: goto L2b;
                        case 3: goto L2b;
                        case 4: goto L2b;
                        case 5: goto L2b;
                        case 6: goto L2b;
                        default: goto L23;
                    }
                L23:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2b:
                    kotlin.ResultKt.m122984b(r6)
                    goto Lb9
                L30:
                    kotlin.ResultKt.m122984b(r6)
                    boolean r6 = r5 instanceof com.expedia.bookings.sdui.dialog.TripsCloseDialogAction
                    if (r6 == 0) goto L4a
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r4 = r4.this$0
                    aw3.d0 r4 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$get_closeDialog$p(r4)
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto Lb9
                    goto Lb8
                L4a:
                    boolean r6 = r5 instanceof com.expedia.bookings.sdui.dialog.TripsCancelCarAction
                    if (r6 == 0) goto L5c
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r4 = r4.this$0
                    com.expedia.bookings.sdui.dialog.TripsCancelCarAction r5 = (com.expedia.bookings.sdui.dialog.TripsCancelCarAction) r5
                    r6 = 2
                    r0.label = r6
                    java.lang.Object r4 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$cancelCar(r4, r5, r0)
                    if (r4 != r1) goto Lb9
                    goto Lb8
                L5c:
                    boolean r6 = r5 instanceof com.expedia.bookings.sdui.dialog.TripsCancelInsuranceAction
                    if (r6 == 0) goto L6e
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r4 = r4.this$0
                    com.expedia.bookings.sdui.dialog.TripsCancelInsuranceAction r5 = (com.expedia.bookings.sdui.dialog.TripsCancelInsuranceAction) r5
                    r6 = 3
                    r0.label = r6
                    java.lang.Object r4 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$cancelInsurance(r4, r5, r0)
                    if (r4 != r1) goto Lb9
                    goto Lb8
                L6e:
                    boolean r6 = r5 instanceof com.expedia.bookings.sdui.dialog.TripsCancelActivityAction
                    if (r6 == 0) goto L80
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r4 = r4.this$0
                    com.expedia.bookings.sdui.dialog.TripsCancelActivityAction r5 = (com.expedia.bookings.sdui.dialog.TripsCancelActivityAction) r5
                    r6 = 4
                    r0.label = r6
                    java.lang.Object r4 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$cancelActivity(r4, r5, r0)
                    if (r4 != r1) goto Lb9
                    goto Lb8
                L80:
                    boolean r6 = r5 instanceof com.expedia.bookings.sdui.dialog.TripsDeleteTripAction
                    if (r6 == 0) goto L92
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r4 = r4.this$0
                    com.expedia.bookings.sdui.dialog.TripsDeleteTripAction r5 = (com.expedia.bookings.sdui.dialog.TripsDeleteTripAction) r5
                    r6 = 5
                    r0.label = r6
                    java.lang.Object r4 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$deleteTrip(r4, r5, r0)
                    if (r4 != r1) goto Lb9
                    goto Lb8
                L92:
                    boolean r6 = r5 instanceof com.expedia.bookings.sdui.dialog.TripsOpenMoveTripItemDrawerAction
                    if (r6 == 0) goto L9e
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r4 = r4.this$0
                    com.expedia.bookings.sdui.dialog.TripsOpenMoveTripItemDrawerAction r5 = (com.expedia.bookings.sdui.dialog.TripsOpenMoveTripItemDrawerAction) r5
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$openMoveTripItemDrawer(r4, r5)
                    goto Lb9
                L9e:
                    boolean r6 = r5 instanceof com.expedia.bookings.sdui.dialog.TripsCancellationAction
                    if (r6 != 0) goto Lad
                    boolean r6 = r5 instanceof com.expedia.bookings.sdui.dialog.UnsaveTripItemAction
                    if (r6 == 0) goto La7
                    goto Lad
                La7:
                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                    r4.<init>()
                    throw r4
                Lad:
                    com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r4 = r4.this$0
                    r6 = 6
                    r0.label = r6
                    java.lang.Object r4 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$dismissAndHandleAction(r4, r5, r0)
                    if (r4 != r1) goto Lb9
                Lb8:
                    return r1
                Lb9:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    com.expedia.bookings.extensions.MiscExtensionsKt.getExhaustive(r4)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.C122831.AnonymousClass1.emit(com.expedia.bookings.sdui.dialog.TripsDialogButtonAction, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((TripsDialogButtonAction) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* compiled from: TripsDialogFragmentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$cancelActivity$2 */
    public /* synthetic */ class C122842 implements InterfaceC5606j, FunctionAdapter {
        public C122842() {
        }

        public final Object emit(EGResult<? extends SDUIToast> eGResult, Continuation<? super Unit> continuation) {
            Object objHandleCancelResult = TripsDialogFragmentViewModelImpl.this.handleCancelResult(eGResult, continuation);
            return objHandleCancelResult == C23268a.m68194g() ? objHandleCancelResult : Unit.f159932a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, TripsDialogFragmentViewModelImpl.this, TripsDialogFragmentViewModelImpl.class, "handleCancelResult", "handleCancelResult(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((EGResult<? extends SDUIToast>) obj, (Continuation<? super Unit>) continuation);
        }
    }

    /* compiled from: TripsDialogFragmentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$cancelCar$2 */
    public /* synthetic */ class C122852 implements InterfaceC5606j, FunctionAdapter {
        public C122852() {
        }

        public final Object emit(EGResult<? extends SDUIToast> eGResult, Continuation<? super Unit> continuation) {
            Object objHandleCancelResult = TripsDialogFragmentViewModelImpl.this.handleCancelResult(eGResult, continuation);
            return objHandleCancelResult == C23268a.m68194g() ? objHandleCancelResult : Unit.f159932a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, TripsDialogFragmentViewModelImpl.this, TripsDialogFragmentViewModelImpl.class, "handleCancelResult", "handleCancelResult(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((EGResult<? extends SDUIToast>) obj, (Continuation<? super Unit>) continuation);
        }
    }

    /* compiled from: TripsDialogFragmentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$cancelInsurance$2 */
    public /* synthetic */ class C122862 implements InterfaceC5606j, FunctionAdapter {
        public C122862() {
        }

        public final Object emit(EGResult<? extends SDUIToast> eGResult, Continuation<? super Unit> continuation) {
            Object objHandleCancelResult = TripsDialogFragmentViewModelImpl.this.handleCancelResult(eGResult, continuation);
            return objHandleCancelResult == C23268a.m68194g() ? objHandleCancelResult : Unit.f159932a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, TripsDialogFragmentViewModelImpl.this, TripsDialogFragmentViewModelImpl.class, "handleCancelResult", "handleCancelResult(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((EGResult<? extends SDUIToast>) obj, (Continuation<? super Unit>) continuation);
        }
    }

    /* compiled from: TripsDialogFragmentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl", m123675f = "TripsDialogFragmentViewModel.kt", m123676l = {129}, m123677m = "handleCancelResult")
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$handleCancelResult$1 */
    public static final class C122881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C122881(Continuation<? super C122881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsDialogFragmentViewModelImpl.this.handleCancelResult(null, this);
        }
    }

    public TripsDialogFragmentViewModelImpl(@NotNull TripsModalDialogFactory modalDialogFactory, @NotNull TripsDialogButtonActionProducer actionProducer, @NotNull SDUITripsViewRepo tripsRepo, @NotNull StringSource stringSource, @NotNull EGNetworkStatusProvider networkStatusProvider, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TripsDialogActionHandler tripsDialogActionHandler, @NotNull TripsActionFactory tripsActionFactory) {
        Intrinsics.checkNotNullParameter(modalDialogFactory, "modalDialogFactory");
        Intrinsics.checkNotNullParameter(actionProducer, "actionProducer");
        Intrinsics.checkNotNullParameter(tripsRepo, "tripsRepo");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(networkStatusProvider, "networkStatusProvider");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tripsDialogActionHandler, "tripsDialogActionHandler");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        this.modalDialogFactory = modalDialogFactory;
        this.actionProducer = actionProducer;
        this.tripsRepo = tripsRepo;
        this.stringSource = stringSource;
        this.networkStatusProvider = networkStatusProvider;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tripsDialogActionHandler = tripsDialogActionHandler;
        this.tripsActionFactory = tripsActionFactory;
        InterfaceC5597e0<List<AbstractC36062d<?>>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._items = interfaceC5597e0M25784a;
        this.items = interfaceC5597e0M25784a;
        InterfaceC5595d0<Unit> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._closeDialog = interfaceC5595d0M25715b;
        this.closeDialog = interfaceC5595d0M25715b;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(Boolean.FALSE);
        this._isLoaderVisible = interfaceC5597e0M25784a2;
        this.isLoaderVisible = interfaceC5597e0M25784a2;
        InterfaceC5595d0<String> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this._closeDialogAndDisplayToast = interfaceC5595d0M25715b2;
        this.closeDialogAndDisplaySnackbar = interfaceC5595d0M25715b2;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C122831(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cancelActivity(TripsCancelActivityAction tripsCancelActivityAction, Continuation<? super Unit> continuation) {
        Object objCollect = this.tripsRepo.cancelActivity(tripsCancelActivityAction.getItem().getViewId(), tripsCancelActivityAction.getItem().getItemId(), tripsCancelActivityAction.getOrderLineNumbers(), tripsCancelActivityAction.getOrderNumber()).collect(new C122842(), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cancelCar(TripsCancelCarAction tripsCancelCarAction, Continuation<? super Unit> continuation) {
        Object objCollect = this.tripsRepo.cancelCar(tripsCancelCarAction.getItem().getViewId(), tripsCancelCarAction.getItem().getItemId(), tripsCancelCarAction.getOrderLineNumbers()).collect(new C122852(), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cancelInsurance(TripsCancelInsuranceAction tripsCancelInsuranceAction, Continuation<? super Unit> continuation) {
        Object objCollect = this.tripsRepo.cancelInsurance(tripsCancelInsuranceAction.getItem().getViewId(), tripsCancelInsuranceAction.getItem().getItemId(), tripsCancelInsuranceAction.getOrderLineNumber()).collect(new C122862(), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object deleteTrip(TripsDeleteTripAction tripsDeleteTripAction, Continuation<? super Unit> continuation) {
        Object objCollect = this.tripsRepo.deleteTrip(tripsDeleteTripAction.getOverview().getTripViewId()).collect(new C122872(), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dismissAndHandleAction(TripsDialogButtonAction tripsDialogButtonAction, Continuation<? super Unit> continuation) {
        this.tripsDialogActionHandler.handleDismiss(tripsDialogButtonAction);
        InterfaceC5595d0<Unit> interfaceC5595d0 = this._closeDialog;
        Unit unit = Unit.f159932a;
        Object objEmit = interfaceC5595d0.emit(unit, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleCancelResult(com.expedia.bookings.platformfeatures.result.EGResult<? extends com.expedia.bookings.data.sdui.SDUIToast> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.C122881
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$handleCancelResult$1 r0 = (com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.C122881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$handleCancelResult$1 r0 = new com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$handleCancelResult$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L62
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            boolean r6 = r5 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Loading
            if (r6 == 0) goto L3c
            r4.showLoading()
            goto L62
        L3c:
            boolean r6 = r5 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
            if (r6 != 0) goto L4b
            boolean r6 = r5 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
            if (r6 == 0) goto L45
            goto L4b
        L45:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L4b:
            java.lang.Object r5 = r5.getData()
            com.expedia.bookings.data.sdui.SDUIToast r5 = (com.expedia.bookings.data.sdui.SDUIToast) r5
            if (r5 == 0) goto L58
            java.lang.String r5 = r5.getPrimary()
            goto L59
        L58:
            r5 = 0
        L59:
            r0.label = r3
            java.lang.Object r4 = r4.handleToastMessage(r5, r0)
            if (r4 != r1) goto L62
            return r1
        L62:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            com.expedia.bookings.extensions.MiscExtensionsKt.getExhaustive(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.handleCancelResult(com.expedia.bookings.platformfeatures.result.EGResult, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleToastMessage(String str, Continuation<? super Unit> continuation) {
        if (str == null || StringsKt.m130339n0(str)) {
            str = !this.networkStatusProvider.isOnline().getValue().booleanValue() ? this.stringSource.fetch(C9867R.string.sdui_snackbar_error_offline) : this.stringSource.fetch(C9867R.string.error_title_default_sdui);
        }
        Object objEmit = this._closeDialogAndDisplayToast.emit(str, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openMoveTripItemDrawer(TripsOpenMoveTripItemDrawerAction action) {
        SDUITripItem item = action.getItem();
        this.tripsNavigationEventProducer.navigate(new TripsAction.OpenMoveTripItemDrawerAction(item.getViewId(), item.getItemId(), item.getFilter(), item.getTripEntity()));
    }

    private final void showLoading() {
        this._isLoaderVisible.setValue(Boolean.TRUE);
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<Unit> getCloseDialog() {
        return this.closeDialog;
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<String> getCloseDialogAndDisplaySnackbar() {
        return this.closeDialogAndDisplaySnackbar;
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModel
    @NotNull
    public InterfaceC5625s0<List<AbstractC36062d<?>>> getItems() {
        return this.items;
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> isLoaderVisible() {
        return this.isLoaderVisible;
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModel
    public void setDialogJson(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        SDUITripsModalDialog sDUITripsModalDialog = (SDUITripsModalDialog) companion.mo175548b(SDUITripsModalDialog.INSTANCE.serializer(), json);
        this._items.setValue(this.modalDialogFactory.create(sDUITripsModalDialog));
        List<SDUITripsDialogButton> buttons = sDUITripsModalDialog.getButtons();
        this._isLoaderVisible.setValue(Boolean.valueOf(buttons == null || buttons.isEmpty()));
    }

    /* compiled from: TripsDialogFragmentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$deleteTrip$2 */
    public static final class C122872<T> implements InterfaceC5606j {
        public C122872() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.data.sdui.trips.SDUITripsView> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$deleteTrip$2$emit$1
                if (r0 == 0) goto L13
                r0 = r8
                com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$deleteTrip$2$emit$1 r0 = (com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$deleteTrip$2$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$deleteTrip$2$emit$1 r0 = new com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$deleteTrip$2$emit$1
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3a
                if (r2 != r3) goto L32
                java.lang.Object r6 = r0.L$1
                r7 = r6
                com.expedia.bookings.platformfeatures.result.EGResult r7 = (com.expedia.bookings.platformfeatures.result.EGResult) r7
                java.lang.Object r6 = r0.L$0
                com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl$deleteTrip$2 r6 = (com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.C122872) r6
                kotlin.ResultKt.m122984b(r8)
                goto L9b
            L32:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3a:
                kotlin.ResultKt.m122984b(r8)
                com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r8 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.this
                boolean r2 = r7 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                r4 = 0
                if (r2 == 0) goto L5d
                r2 = r7
                com.expedia.bookings.platformfeatures.result.EGResult$Error r2 = (com.expedia.bookings.platformfeatures.result.EGResult.Error) r2
                java.lang.Object r5 = r2.getData()
                com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = (com.expedia.bookings.data.sdui.trips.SDUITripsView) r5
                if (r5 == 0) goto L53
                com.expedia.bookings.data.sdui.SDUIToast r4 = r5.getToast()
            L53:
                java.lang.Throwable r2 = r2.getThrowable()
                com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                r5.<init>(r4, r2)
                goto L8e
            L5d:
                boolean r2 = r7 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Loading
                if (r2 == 0) goto L76
                r2 = r7
                com.expedia.bookings.platformfeatures.result.EGResult$Loading r2 = (com.expedia.bookings.platformfeatures.result.EGResult.Loading) r2
                java.lang.Object r2 = r2.getData()
                com.expedia.bookings.data.sdui.trips.SDUITripsView r2 = (com.expedia.bookings.data.sdui.trips.SDUITripsView) r2
                if (r2 == 0) goto L70
                com.expedia.bookings.data.sdui.SDUIToast r4 = r2.getToast()
            L70:
                com.expedia.bookings.platformfeatures.result.EGResult$Loading r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
                r5.<init>(r4)
                goto L8e
            L76:
                boolean r2 = r7 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                if (r2 == 0) goto Lbd
                r2 = r7
                com.expedia.bookings.platformfeatures.result.EGResult$Success r2 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r2
                java.lang.Object r2 = r2.getData()
                com.expedia.bookings.data.sdui.trips.SDUITripsView r2 = (com.expedia.bookings.data.sdui.trips.SDUITripsView) r2
                if (r2 == 0) goto L89
                com.expedia.bookings.data.sdui.SDUIToast r4 = r2.getToast()
            L89:
                com.expedia.bookings.platformfeatures.result.EGResult$Success r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                r5.<init>(r4)
            L8e:
                r0.L$0 = r6
                r0.L$1 = r7
                r0.label = r3
                java.lang.Object r8 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$handleCancelResult(r8, r5, r0)
                if (r8 != r1) goto L9b
                return r1
            L9b:
                boolean r8 = r7 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                if (r8 == 0) goto Lba
                com.expedia.bookings.platformfeatures.result.EGResult$Success r7 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r7
                java.lang.Object r7 = r7.getData()
                com.expedia.bookings.data.sdui.trips.SDUITripsView r7 = (com.expedia.bookings.data.sdui.trips.SDUITripsView) r7
                com.expedia.bookings.data.sdui.trips.SDUITripsResponseStatus r7 = r7.getStatus()
                com.expedia.bookings.data.sdui.trips.SDUITripsResponseStatus r8 = com.expedia.bookings.data.sdui.trips.SDUITripsResponseStatus.SUCCESS
                if (r7 != r8) goto Lba
                com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl r6 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.this
                com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer r6 = com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.access$getTripsNavigationEventProducer$p(r6)
                com.expedia.bookings.androidcommon.navigation.TripsAction$ReturnToTripsHomeScreenAction r7 = com.expedia.bookings.androidcommon.navigation.TripsAction.ReturnToTripsHomeScreenAction.INSTANCE
                r6.navigate(r7)
            Lba:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            Lbd:
                kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                r6.<init>()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.dialog.TripsDialogFragmentViewModelImpl.C122872.emit(com.expedia.bookings.platformfeatures.result.EGResult, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((EGResult<SDUITripsView>) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
