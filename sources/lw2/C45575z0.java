package lw2;

import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p90.TripsItemStrikethroughPriceDialog;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: ItemStrikethroughPriceDialog.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lp90/g0;", "dialog", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "onDismissDialog", "d", "(Lp90/g0;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "j", "(Lp90/g0;)Ljava/lang/String;", "closeButtonPrimary", "Lke/l;", "i", "(Lp90/g0;)Lke/l;", "closeButtonAnalytics", "Lke/n;", "k", "(Lp90/g0;)Lke/n;", "impressionAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw2.z0 */
/* loaded from: classes2.dex */
public final class C45575z0 {

    /* compiled from: ItemStrikethroughPriceDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.price.ItemStrikethroughPriceDialogKt$StrikeThroughPriceDialog$1$1", m123675f = "ItemStrikethroughPriceDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lw2.z0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f183018d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f183019e;

        /* renamed from: f */
        public final /* synthetic */ TripsItemStrikethroughPriceDialog f183020f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, TripsItemStrikethroughPriceDialog tripsItemStrikethroughPriceDialog, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f183019e = interfaceC74590v;
            this.f183020f = tripsItemStrikethroughPriceDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f183019e, this.f183020f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f183018d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v.a.m234672f(this.f183019e, C45575z0.m143537k(this.f183020f).getReferrerId(), C45575z0.m143537k(this.f183020f).getLinkName(), C45575z0.m143537k(this.f183020f).getEvent(), null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0188  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143530d(@org.jetbrains.annotations.NotNull final p90.TripsItemStrikethroughPriceDialog r17, tz2.InterfaceC74590v r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lw2.C45575z0.m143530d(p90.g0, tz2.v, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m143531e(Function0 function0, InterfaceC74590v interfaceC74590v, TripsItemStrikethroughPriceDialog tripsItemStrikethroughPriceDialog) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, m143535i(tripsItemStrikethroughPriceDialog));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m143532f(Function0 function0, InterfaceC74590v interfaceC74590v, TripsItemStrikethroughPriceDialog tripsItemStrikethroughPriceDialog) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, m143535i(tripsItemStrikethroughPriceDialog));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m143533g(TripsItemStrikethroughPriceDialog tripsItemStrikethroughPriceDialog, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143530d(tripsItemStrikethroughPriceDialog, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final ClientSideAnalytics m143535i(TripsItemStrikethroughPriceDialog tripsItemStrikethroughPriceDialog) {
        return tripsItemStrikethroughPriceDialog.getDialog().getTripsUIDialog().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: j */
    public static final String m143536j(TripsItemStrikethroughPriceDialog tripsItemStrikethroughPriceDialog) {
        return tripsItemStrikethroughPriceDialog.getCloseButton().getTripsUITertiaryButton().getTripsUIButton().getPrimary();
    }

    /* renamed from: k */
    public static final ClientSideImpressionEventAnalytics m143537k(TripsItemStrikethroughPriceDialog tripsItemStrikethroughPriceDialog) {
        return tripsItemStrikethroughPriceDialog.getDialog().getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics();
    }
}
