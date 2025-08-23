package fl1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kl1.AbstractC40785q0;
import kl1.BookingServicingCardProperties;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightSearchCriteriaInput;
import re.BookingServicingChangeLodgingSuccessFragment;
import re.BookingServicingClientActionFragment;
import re.BookingServicingShoppingActionTriggerFragment;
import re.BookingServicingShoppingJoinListContainerFragment;
import re.BookingServicingShoppingOverlayContainerFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingChangeLodgingSuccess.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001ac\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lre/c2;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lre/g3;", "", "callToActionOnClick", "Lkl1/o;", "properties", "Lkl1/q0;", "onDatesAndTravelersButtonAction", "Lkotlin/Function0;", "onOverlayDismissed", "h", "(Lre/c2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkl1/o;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "activeOverlayContentId", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fl1.y */
/* loaded from: classes18.dex */
public final class C27500y {

    /* compiled from: BookingServicingChangeLodgingSuccess.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.BookingServicingChangeLodgingSuccessKt$BookingServicingChangeLodgingSuccess$3$1", m123675f = "BookingServicingChangeLodgingSuccess.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fl1.y$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101156d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f101157e;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingChangeLodgingSuccessFragment f101158f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, BookingServicingChangeLodgingSuccessFragment bookingServicingChangeLodgingSuccessFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f101157e = interfaceC74590v;
            this.f101158f = bookingServicingChangeLodgingSuccessFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f101157e, this.f101158f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101156d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f101157e;
            BookingServicingChangeLodgingSuccessFragment.SuccessDisplayAnalytics successDisplayAnalytics = this.f101158f.getSuccessDisplayAnalytics();
            C68042r.m213549l(interfaceC74590v, successDisplayAnalytics != null ? successDisplayAnalytics.getClientSideAnalytics() : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingChangeLodgingSuccess.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.BookingServicingChangeLodgingSuccessKt$BookingServicingChangeLodgingSuccess$4$3$1", m123675f = "BookingServicingChangeLodgingSuccess.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fl1.y$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101159d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingChangeLodgingSuccessFragment f101160e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f101161f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f101162g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BookingServicingChangeLodgingSuccessFragment bookingServicingChangeLodgingSuccessFragment, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f101160e = bookingServicingChangeLodgingSuccessFragment;
            this.f101161f = interfaceC74590v;
            this.f101162g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f101160e, this.f101161f, this.f101162g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookingServicingShoppingJoinListContainerFragment.Action action;
            Object next;
            BookingServicingShoppingOverlayContainerFragment bookingServicingShoppingOverlayContainerFragment;
            BookingServicingShoppingJoinListContainerFragment bookingServicingShoppingJoinListContainerFragment;
            List<BookingServicingShoppingJoinListContainerFragment.Action> listM199880a;
            Object next2;
            BookingServicingShoppingActionTriggerFragment bookingServicingShoppingActionTriggerFragment;
            C23268a.m68194g();
            if (this.f101159d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            BookingServicingChangeLodgingSuccessFragment.OverlayTrigger overlayTrigger = this.f101160e.getOverlayTrigger();
            String contentId = null;
            String actionId = (overlayTrigger == null || (bookingServicingShoppingActionTriggerFragment = overlayTrigger.getBookingServicingShoppingActionTriggerFragment()) == null) ? null : bookingServicingShoppingActionTriggerFragment.getActionId();
            BookingServicingChangeLodgingSuccessFragment.ShoppingJoinListContainer shoppingJoinListContainer = this.f101160e.getShoppingJoinListContainer();
            if (shoppingJoinListContainer == null || (bookingServicingShoppingJoinListContainerFragment = shoppingJoinListContainer.getBookingServicingShoppingJoinListContainerFragment()) == null || (listM199880a = bookingServicingShoppingJoinListContainerFragment.m199880a()) == null) {
                action = null;
            } else {
                Iterator<T> it = listM199880a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    if (Intrinsics.m123810e(((BookingServicingShoppingJoinListContainerFragment.Action) next2).getActionId(), actionId)) {
                        break;
                    }
                }
                action = (BookingServicingShoppingJoinListContainerFragment.Action) next2;
            }
            if (action != null && action.getOnShoppingNavigateToOverlay() != null) {
                InterfaceC74590v interfaceC74590v = this.f101161f;
                BookingServicingChangeLodgingSuccessFragment bookingServicingChangeLodgingSuccessFragment = this.f101160e;
                InterfaceC53449i1<String> interfaceC53449i1 = this.f101162g;
                C68042r.m213549l(interfaceC74590v, action.getAnalytics().getClientSideAnalytics());
                List<BookingServicingShoppingJoinListContainerFragment.Overlay> listM199881b = bookingServicingChangeLodgingSuccessFragment.getShoppingJoinListContainer().getBookingServicingShoppingJoinListContainerFragment().m199881b();
                if (listM199881b != null) {
                    Iterator<T> it4 = listM199881b.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                        if (Intrinsics.m123810e(((BookingServicingShoppingJoinListContainerFragment.Overlay) next).getBookingServicingShoppingOverlayContainerFragment().getOverlayId(), action.getOnShoppingNavigateToOverlay().getOverlayId())) {
                            break;
                        }
                    }
                    BookingServicingShoppingJoinListContainerFragment.Overlay overlay = (BookingServicingShoppingJoinListContainerFragment.Overlay) next;
                    if (overlay != null && (bookingServicingShoppingOverlayContainerFragment = overlay.getBookingServicingShoppingOverlayContainerFragment()) != null) {
                        contentId = bookingServicingShoppingOverlayContainerFragment.getContentId();
                    }
                }
                C27500y.m81825m(interfaceC53449i1, contentId);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0131  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81820h(@org.jetbrains.annotations.NotNull final re.BookingServicingChangeLodgingSuccessFragment r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kl1.BookingServicingCardProperties r25, kotlin.jvm.functions.Function1<? super kl1.AbstractC40785q0, kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 1099
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.C27500y.m81820h(re.c2, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kl1.o, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m81821i(AbstractC40785q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m81822j(List list, boolean z14) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m81823k(FlightSearchCriteriaInput flightSearchCriteriaInput) {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final String m81824l(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final void m81825m(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: n */
    public static final Unit m81826n(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m81827o(InterfaceC53449i1 interfaceC53449i1, BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m81825m(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m81828p(BookingServicingChangeLodgingSuccessFragment bookingServicingChangeLodgingSuccessFragment, Modifier modifier, Function1 function1, BookingServicingCardProperties bookingServicingCardProperties, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81820h(bookingServicingChangeLodgingSuccessFragment, modifier, function1, bookingServicingCardProperties, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m81829q() {
        return Unit.f159932a;
    }
}
