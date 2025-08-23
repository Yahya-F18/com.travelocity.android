package com.expedia.bookings.androidcommon.trips;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.C4095g1;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.dialog.EGDialogFragment;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AbstractTripsShareDialogFragment.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8$X¤\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trips/AbstractTripsShareDialogFragment;", "Lcom/expedia/bookings/androidcommon/dialog/EGDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/expedia/bookings/androidcommon/trips/TripsShareDialogListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setTripShareDialogListener", "(Lcom/expedia/bookings/androidcommon/trips/TripsShareDialogListener;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lxv3/b2;", "launchTripsJob", "Lxv3/b2;", "errorJob", "_listener", "Lcom/expedia/bookings/androidcommon/trips/TripsShareDialogListener;", "getListener", "()Lcom/expedia/bookings/androidcommon/trips/TripsShareDialogListener;", "Lcom/expedia/bookings/androidcommon/trips/AbstractTripsShareDialogFragmentViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/trips/AbstractTripsShareDialogFragmentViewModel;", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class AbstractTripsShareDialogFragment extends EGDialogFragment {
    public static final int $stable = 8;
    private TripsShareDialogListener _listener;
    private InterfaceC84046b2 errorJob;
    private InterfaceC84046b2 launchTripsJob;
    public C4095g1.c viewModelFactory;

    /* compiled from: AbstractTripsShareDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment$onViewCreated$1", m123675f = "AbstractTripsShareDialogFragment.kt", m123676l = {38}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment$onViewCreated$1 */
    public static final class C106251 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C106251(Continuation<? super C106251> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsShareDialogFragment.this.new C106251(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<ShareParams> launchShareIntent = AbstractTripsShareDialogFragment.this.getViewModel().getLaunchShareIntent();
                final AbstractTripsShareDialogFragment abstractTripsShareDialogFragment = AbstractTripsShareDialogFragment.this;
                InterfaceC5606j<? super ShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment.onViewCreated.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ShareParams) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ShareParams shareParams, Continuation<? super Unit> continuation) {
                        TripsShareDialogListener tripsShareDialogListener = abstractTripsShareDialogFragment.get_listener();
                        if (tripsShareDialogListener != null) {
                            tripsShareDialogListener.onTripsInviteFetched(abstractTripsShareDialogFragment.requireDialog(), shareParams);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (launchShareIntent.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C106251) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AbstractTripsShareDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment$onViewCreated$2", m123675f = "AbstractTripsShareDialogFragment.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment$onViewCreated$2 */
    public static final class C106262 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C106262(Continuation<? super C106262> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractTripsShareDialogFragment.this.new C106262(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Exception> error = AbstractTripsShareDialogFragment.this.getViewModel().getError();
                final AbstractTripsShareDialogFragment abstractTripsShareDialogFragment = AbstractTripsShareDialogFragment.this;
                InterfaceC5606j<? super Exception> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment.onViewCreated.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Exception) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Exception exc, Continuation<? super Unit> continuation) {
                        TripsShareDialogListener tripsShareDialogListener = abstractTripsShareDialogFragment.get_listener();
                        if (tripsShareDialogListener != null) {
                            tripsShareDialogListener.onTripsError(abstractTripsShareDialogFragment.requireDialog(), exc);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (error.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C106262) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getListener, reason: from getter */
    public final TripsShareDialogListener get_listener() {
        return this._listener;
    }

    @NotNull
    public abstract AbstractTripsShareDialogFragmentViewModel getViewModel();

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(C10001R.layout.eg_loading_dialog, container, false);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        InterfaceC84046b2 interfaceC84046b2 = this.launchTripsJob;
        if (interfaceC84046b2 == null) {
            Intrinsics.m123828w("launchTripsJob");
            interfaceC84046b2 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        InterfaceC84046b2 interfaceC84046b22 = this.errorJob;
        if (interfaceC84046b22 == null) {
            Intrinsics.m123828w("errorJob");
            interfaceC84046b22 = null;
        }
        InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
    }

    @Override // com.expedia.bookings.androidcommon.dialog.EGDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.launchTripsJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C106251(null), 3, null);
        InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        this.errorJob = C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C106262(null), 3, null);
    }

    public final void setTripShareDialogListener(TripsShareDialogListener listener) {
        this._listener = listener;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
