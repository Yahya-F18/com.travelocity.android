package com.expedia.bookings.sdui;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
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
import xv3.InterfaceC84103o0;

/* compiled from: TripsWishListSnackbarViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsWishListSnackbarViewModelImpl;", "Lcom/expedia/bookings/sdui/TripsWishListSnackbarViewModel;", "Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;", "displaySnackbarMessage", "<init>", "(Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;)V", "Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;", "getDisplaySnackbarMessage", "()Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;", "Law3/d0;", "", "_displayWishlistSnackbarMessage", "Law3/d0;", "Law3/i0;", "displayWishlistSnackbarMessage", "Law3/i0;", "getDisplayWishlistSnackbarMessage", "()Law3/i0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsWishListSnackbarViewModelImpl extends TripsWishListSnackbarViewModel {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC5595d0<String> _displayWishlistSnackbarMessage;

    @NotNull
    private final SharedWishListSnackbarEmiter displaySnackbarMessage;

    @NotNull
    private final InterfaceC5605i0<String> displayWishlistSnackbarMessage;

    /* compiled from: TripsWishListSnackbarViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.TripsWishListSnackbarViewModelImpl$1", m123675f = "TripsWishListSnackbarViewModel.kt", m123676l = {25}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.TripsWishListSnackbarViewModelImpl$1 */
    public static final class C122011 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C122011(Continuation<? super C122011> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsWishListSnackbarViewModelImpl.this.new C122011(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> wishlistSnackbar = TripsWishListSnackbarViewModelImpl.this.getDisplaySnackbarMessage().getWishlistSnackbar();
                final TripsWishListSnackbarViewModelImpl tripsWishListSnackbarViewModelImpl = TripsWishListSnackbarViewModelImpl.this;
                InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.TripsWishListSnackbarViewModelImpl.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        Object objEmit = tripsWishListSnackbarViewModelImpl._displayWishlistSnackbarMessage.emit(str, continuation);
                        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (wishlistSnackbar.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C122011) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsWishListSnackbarViewModelImpl(@NotNull SharedWishListSnackbarEmiter displaySnackbarMessage) {
        Intrinsics.checkNotNullParameter(displaySnackbarMessage, "displaySnackbarMessage");
        this.displaySnackbarMessage = displaySnackbarMessage;
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._displayWishlistSnackbarMessage = interfaceC5595d0M25715b;
        this.displayWishlistSnackbarMessage = C5608k.m25676a(interfaceC5595d0M25715b);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C122011(null), 3, null);
    }

    @NotNull
    public final SharedWishListSnackbarEmiter getDisplaySnackbarMessage() {
        return this.displaySnackbarMessage;
    }

    @Override // com.expedia.bookings.sdui.TripsWishListSnackbarViewModel
    @NotNull
    public InterfaceC5605i0<String> getDisplayWishlistSnackbarMessage() {
        return this.displayWishlistSnackbarMessage;
    }
}
