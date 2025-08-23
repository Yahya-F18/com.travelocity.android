package com.expedia.bookings.sdui.loader;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import du3.C23268a;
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
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: TripsLoaderDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/loader/TripsLoaderDialogFragmentViewModelImpl;", "Lcom/expedia/bookings/sdui/loader/TripsLoaderDialogFragmentViewModel;", "Lcom/expedia/bookings/sdui/loader/TripsLoaderDialogDismissObserver;", "dismissCallBack", "<init>", "(Lcom/expedia/bookings/sdui/loader/TripsLoaderDialogDismissObserver;)V", "Law3/d0;", "", "_closeDialog", "Law3/d0;", "Law3/i0;", "closeDialog", "Law3/i0;", "getCloseDialog", "()Law3/i0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsLoaderDialogFragmentViewModelImpl extends TripsLoaderDialogFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Unit> _closeDialog;

    @NotNull
    private final InterfaceC5605i0<Unit> closeDialog;

    public TripsLoaderDialogFragmentViewModelImpl(@NotNull TripsLoaderDialogDismissObserver dismissCallBack) {
        Intrinsics.checkNotNullParameter(dismissCallBack, "dismissCallBack");
        InterfaceC5595d0<Unit> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._closeDialog = interfaceC5595d0M25715b;
        this.closeDialog = interfaceC5595d0M25715b;
        dismissCallBack.watch().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.sdui.loader.TripsLoaderDialogFragmentViewModelImpl.1

            /* compiled from: TripsLoaderDialogFragmentViewModel.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.bookings.sdui.loader.TripsLoaderDialogFragmentViewModelImpl$1$1", m123675f = "TripsLoaderDialogFragmentViewModel.kt", m123676l = {24}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.bookings.sdui.loader.TripsLoaderDialogFragmentViewModelImpl$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ TripsLoaderDialogFragmentViewModelImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TripsLoaderDialogFragmentViewModelImpl tripsLoaderDialogFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = tripsLoaderDialogFragmentViewModelImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5595d0 interfaceC5595d0 = this.this$0._closeDialog;
                        Unit unit = Unit.f159932a;
                        this.label = 1;
                        if (interfaceC5595d0.emit(unit, this) == objM68194g) {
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
                    return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                C84086k.m264625d(C4089e1.m18680a(TripsLoaderDialogFragmentViewModelImpl.this), null, null, new AnonymousClass1(TripsLoaderDialogFragmentViewModelImpl.this, null), 3, null);
            }
        });
    }

    @Override // com.expedia.bookings.sdui.loader.TripsLoaderDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<Unit> getCloseDialog() {
        return this.closeDialog;
    }
}
