package com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.p092vm;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.tracking.AcceptHeadsUpTracking;
import com.expedia.bookingservicing.cancelBooking.flight.data.BookingServicingTripData;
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
import md0.BookingServicingAcceptFlightInput;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingClientActionFragment;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AcceptHeadsUpVm.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R/\u0010\u001e\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookingservicing/acceptChanges/flight/screens/headsUp/vm/AcceptHeadsUpVm;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "actionFactory", "Lcom/expedia/bookingservicing/acceptChanges/flight/screens/headsUp/tracking/AcceptHeadsUpTracking;", "tracking", "<init>", "(Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;Lcom/expedia/bookingservicing/acceptChanges/flight/screens/headsUp/tracking/AcceptHeadsUpTracking;)V", "Lre/g3;", "action", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "handleAction", "(Lre/g3;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "url", "", "createCriteriaInput", "(Ljava/lang/String;)V", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "Lcom/expedia/bookingservicing/acceptChanges/flight/screens/headsUp/tracking/AcceptHeadsUpTracking;", "getTracking", "()Lcom/expedia/bookingservicing/acceptChanges/flight/screens/headsUp/tracking/AcceptHeadsUpTracking;", "Lmd0/bo;", "<set-?>", "criteriaInput$delegate", "Ln0/i1;", "getCriteriaInput", "()Lmd0/bo;", "setCriteriaInput", "(Lmd0/bo;)V", "criteriaInput", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class AcceptHeadsUpVm extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final BookingServicingActionFactory actionFactory;

    /* renamed from: criteriaInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 criteriaInput;

    @NotNull
    private final AcceptHeadsUpTracking tracking;

    /* compiled from: AcceptHeadsUpVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.vm.AcceptHeadsUpVm$createCriteriaInput$1", m123675f = "AcceptHeadsUpVm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.vm.AcceptHeadsUpVm$createCriteriaInput$1 */
    public static final class C129951 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C129951(String str, Continuation<? super C129951> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AcceptHeadsUpVm.this.new C129951(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookingServicingAcceptFlightInput c47008bo;
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AcceptHeadsUpVm acceptHeadsUpVm = AcceptHeadsUpVm.this;
            String str = this.$url;
            if (str != null) {
                BookingServicingTripData paramsFromHeadsUpUrl = UrlUtilsKt.getParamsFromHeadsUpUrl(str);
                String airRecordLocator = paramsFromHeadsUpUrl.getAirRecordLocator();
                String str2 = airRecordLocator == null ? "" : airRecordLocator;
                AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
                AbstractC46506w0 abstractC46506w0M146519c = bVar.m146519c(paramsFromHeadsUpUrl.getObid());
                String tripId = paramsFromHeadsUpUrl.getTripId();
                c47008bo = new BookingServicingAcceptFlightInput(str2, abstractC46506w0M146519c, tripId == null ? "" : tripId, bVar.m146519c(paramsFromHeadsUpUrl.getTripItemId()), bVar.m146519c(paramsFromHeadsUpUrl.getTripViewId()));
            } else {
                c47008bo = null;
            }
            acceptHeadsUpVm.setCriteriaInput(c47008bo);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C129951) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AcceptHeadsUpVm(@NotNull BookingServicingActionFactory actionFactory, @NotNull AcceptHeadsUpTracking tracking) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.actionFactory = actionFactory;
        this.tracking = tracking;
        this.criteriaInput = C53513x2.m167685f(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCriteriaInput(BookingServicingAcceptFlightInput c47008bo) {
        this.criteriaInput.setValue(c47008bo);
    }

    public final void createCriteriaInput(String url) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C129951(url, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BookingServicingAcceptFlightInput getCriteriaInput() {
        return (BookingServicingAcceptFlightInput) this.criteriaInput.getValue();
    }

    @NotNull
    public final AcceptHeadsUpTracking getTracking() {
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
