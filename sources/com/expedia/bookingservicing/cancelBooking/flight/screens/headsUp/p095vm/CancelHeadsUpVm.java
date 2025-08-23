package com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.p095vm;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookingservicing.cancelBooking.flight.CancelExtensionsKt;
import com.expedia.bookingservicing.cancelBooking.flight.data.BookingServicingTripData;
import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.tracking.CancelHeadsUpTracking;
import com.expedia.bookingservicing.cancelBooking.flight.utils.UrlUtilsKt;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.common.action.BookingServicingAnalytics;
import com.expedia.bookingservicing.common.util.ExtensionsKt;
import du3.C23268a;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BookingServicingCancelCriteriaInput;
import md0.BookingServicingCancelFlightInput;
import md0.EnumC51553xo;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingClientActionFragment;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CancelHeadsUpVm.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R/\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/vm/CancelHeadsUpVm;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "actionFactory", "Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/tracking/CancelHeadsUpTracking;", "tracking", "<init>", "(Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/tracking/CancelHeadsUpTracking;)V", "Lre/g3;", "action", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "handleAction", "(Lre/g3;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "url", "Lmd0/so;", "queryInput", "", "createCriteriaInput", "(Ljava/lang/String;Lmd0/so;)V", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/tracking/CancelHeadsUpTracking;", "getTracking", "()Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/tracking/CancelHeadsUpTracking;", "<set-?>", "criteriaInput$delegate", "Ln0/i1;", "getCriteriaInput", "()Lmd0/so;", "setCriteriaInput", "(Lmd0/so;)V", "criteriaInput", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CancelHeadsUpVm extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final BookingServicingActionFactory actionFactory;

    /* renamed from: criteriaInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 criteriaInput;

    @NotNull
    private final CancelHeadsUpTracking tracking;

    /* compiled from: CancelHeadsUpVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.vm.CancelHeadsUpVm$createCriteriaInput$1", m123675f = "CancelHeadsUpVm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.vm.CancelHeadsUpVm$createCriteriaInput$1 */
    public static final class C130191 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ BookingServicingCancelCriteriaInput $queryInput;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C130191(BookingServicingCancelCriteriaInput c50527so, String str, Continuation<? super C130191> continuation) {
            super(2, continuation);
            this.$queryInput = c50527so;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CancelHeadsUpVm.this.new C130191(this.$queryInput, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CancelHeadsUpVm cancelHeadsUpVm = CancelHeadsUpVm.this;
            BookingServicingCancelCriteriaInput c50527so = this.$queryInput;
            if (c50527so == null) {
                String str = this.$url;
                if (str != null) {
                    BookingServicingTripData paramsFromHeadsUpUrl = UrlUtilsKt.getParamsFromHeadsUpUrl(str);
                    AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
                    String airRecordLocator = paramsFromHeadsUpUrl.getAirRecordLocator();
                    if (airRecordLocator == null) {
                        airRecordLocator = "";
                    }
                    AbstractC46506w0.Present cVarM146518b = bVar.m146518b(airRecordLocator);
                    String cancelType = paramsFromHeadsUpUrl.getCancelType();
                    if (cancelType == null) {
                        cancelType = "";
                    }
                    EnumC51553xo bookingServicingCancelType = CancelExtensionsKt.toBookingServicingCancelType(cancelType);
                    String tripId = paramsFromHeadsUpUrl.getTripId();
                    c50527so = new BookingServicingCancelCriteriaInput(new BookingServicingCancelFlightInput(cVarM146518b, bookingServicingCancelType, null, tripId == null ? "" : tripId, bVar.m146519c(paramsFromHeadsUpUrl.getTripItemId()), bVar.m146519c(paramsFromHeadsUpUrl.getTripViewId()), null, 68, null));
                } else {
                    c50527so = null;
                }
            }
            cancelHeadsUpVm.setCriteriaInput(c50527so);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C130191) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CancelHeadsUpVm(@NotNull BookingServicingActionFactory actionFactory, @NotNull CancelHeadsUpTracking tracking) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.actionFactory = actionFactory;
        this.tracking = tracking;
        this.criteriaInput = C53513x2.m167685f(null, null, 2, null);
    }

    public static /* synthetic */ void createCriteriaInput$default(CancelHeadsUpVm cancelHeadsUpVm, String str, BookingServicingCancelCriteriaInput c50527so, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c50527so = null;
        }
        cancelHeadsUpVm.createCriteriaInput(str, c50527so);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCriteriaInput(BookingServicingCancelCriteriaInput c50527so) {
        this.criteriaInput.setValue(c50527so);
    }

    public final void createCriteriaInput(String url, BookingServicingCancelCriteriaInput queryInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C130191(queryInput, url, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BookingServicingCancelCriteriaInput getCriteriaInput() {
        return (BookingServicingCancelCriteriaInput) this.criteriaInput.getValue();
    }

    @NotNull
    public final CancelHeadsUpTracking getTracking() {
        return this.tracking;
    }

    @NotNull
    public final BookingServicingAction handleAction(@NotNull BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BookingServicingAction bookingServicingActionCreateAction = this.actionFactory.createAction(action);
        List<BookingServicingAnalytics> analytics = bookingServicingActionCreateAction.getAnalytics();
        if (analytics != null) {
            for (BookingServicingAnalytics bookingServicingAnalytics : analytics) {
                InterfaceC74590v.a.m234672f(this.tracking.getTracking(), bookingServicingAnalytics.getReferrerId(), bookingServicingAnalytics.getLinkName(), ExtensionsKt.toEventType(bookingServicingAnalytics.getEventType()), null, 8, null);
            }
        }
        return bookingServicingActionCreateAction;
    }
}
