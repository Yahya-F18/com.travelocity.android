package q62;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import as.FlightsExperienceActionButtonFragment;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l62.OneClickFareUpgradeDataHelper;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.ShoppingContextInput;
import md0.f81;
import mr.FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsSelectionActionFragment;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: RefundabilityAsAnAddOnViewModel.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010 \u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b \u0010!R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010,R\u001e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010,R\"\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000202\u0018\u000101008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001f\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000202\u0018\u000101068F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, m122960d2 = {"Lq62/c;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Luz2/n;", "sharedUIRepo", "Lmd0/u40;", "contextInput", "Lma/w0;", "Lmd0/db3;", "shoppingContextInput", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lkotlin/Function0;", "", "shouldLoadRAAO", "", "C3", "(Luz2/n;Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lkotlin/jvm/functions/Function0;)V", "isFirstLaunch", "z3", "(Z)V", "Las/x0;", "flightsActionButton", "Lmd0/c81;", "selectedOfferToken", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll62/w;", "dataHelper", "D3", "(Las/x0;Lmd0/c81;ILl62/w;)V", "d", "Luz2/n;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Z", "g", "Lkotlin/jvm/functions/Function0;", "shouldForceRefreshRAAO", "h", "Lma/w0;", FlightsConstants.SHOPPING_CONTEXT, "i", "j", "Law3/e0;", "Luz2/d;", "Lmr/a$b;", "k", "Law3/e0;", "_oneClickRefundabilityFareUpgradeLoaded", "Law3/s0;", "B3", "()Law3/s0;", "oneClickRefundabilityFareUpgradeLoaded", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q62.c */
/* loaded from: classes19.dex */
public final class C62053c extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC76873n sharedUIRepo;

    /* renamed from: e, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean shouldLoadRAAO;

    /* renamed from: h, reason: from kotlin metadata */
    public AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: i, reason: from kotlin metadata */
    public AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: j, reason: from kotlin metadata */
    public AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function0<Boolean> shouldForceRefreshRAAO = new Function0() { // from class: q62.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C62053c.m193416E3());
        }
    };

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery.Data>> _oneClickRefundabilityFareUpgradeLoaded = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));

    /* compiled from: RefundabilityAsAnAddOnViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.refundability.RefundabilityAsAnAddOnViewModel$callOneClickRefundabilityFareUpgradeLoaded$1", m123675f = "RefundabilityAsAnAddOnViewModel.kt", m123676l = {75, 83, 83}, m123677m = "invokeSuspend")
    /* renamed from: q62.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f246802d;

        /* renamed from: e */
        public int f246803e;

        /* renamed from: g */
        public final /* synthetic */ boolean f246805g;

        /* compiled from: RefundabilityAsAnAddOnViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: q62.c$a$a, reason: collision with other inner class name */
        public static final class C90057a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C62053c f246806d;

            public C90057a(C62053c c62053c) {
                this.f246806d = c62053c;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f246806d._oneClickRefundabilityFareUpgradeLoaded.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f246805g = z14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final boolean m193433n() {
            return false;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C62053c.this.new a(this.f246805g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:54:0x013f, code lost:
        
            if (((aw3.InterfaceC5604i) r0).collect(r1, r25) != r10) goto L56;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instructions count: 325
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: q62.C62053c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A3 */
    public static /* synthetic */ void m193415A3(C62053c c62053c, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c62053c.m193431z3(z14);
    }

    /* renamed from: E3 */
    public static final boolean m193416E3() {
        return false;
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC5625s0<AbstractC76863d<FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery.Data>> m193428B3() {
        return this._oneClickRefundabilityFareUpgradeLoaded;
    }

    /* renamed from: C3 */
    public final void m193429C3(@NotNull InterfaceC76873n sharedUIRepo, @NotNull ContextInput contextInput, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContextInput, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull Function0<Boolean> shouldLoadRAAO) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(shoppingContextInput, "shoppingContextInput");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(shouldLoadRAAO, "shouldLoadRAAO");
        this.sharedUIRepo = sharedUIRepo;
        this.shoppingContext = shoppingContextInput;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.contextInput = contextInput;
        this.shouldForceRefreshRAAO = shouldLoadRAAO;
    }

    /* renamed from: D3 */
    public final void m193430D3(FlightsExperienceActionButtonFragment flightsActionButton, FlightsOneClickFareLastSelectedTokensInput selectedOfferToken, int index, OneClickFareUpgradeDataHelper dataHelper) {
        ArrayList arrayList;
        FlightsDetailCriteriaInput flightsDetailCriteriaInputM162037b;
        C24064h actionHandler;
        List<FlightsSelectionActionFragment.AnalyticsList> listM141147a;
        if (flightsActionButton != null) {
            FlightsSelectionActionFragment flightsSelectionActionFragment = flightsActionButton.getClientAction().getFlightsSelectionActionFragment();
            FlightsSelectionActionFragment flightsSelectionActionFragment2 = flightsActionButton.getClientAction().getFlightsSelectionActionFragment();
            if (flightsSelectionActionFragment2 == null || (listM141147a = flightsSelectionActionFragment2.m141147a()) == null) {
                arrayList = null;
            } else {
                List<FlightsSelectionActionFragment.AnalyticsList> list = listM141147a;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((FlightsSelectionActionFragment.AnalyticsList) it.next()).getUisPrimeClientSideAnalytics());
                }
                arrayList = arrayList2;
            }
            if (dataHelper != null && (actionHandler = dataHelper.getActionHandler()) != null) {
                actionHandler.mo70884b(new AbstractC24049c.FlightsSelectionAction(new FlightsActionAnalytics(null, null, arrayList, 3, null), flightsSelectionActionFragment, selectedOfferToken, Integer.valueOf(index), f81.f190919h));
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w0 = this.flightsDetailCriteria;
            if (abstractC46506w0 == null) {
                Intrinsics.m123828w("flightsDetailCriteria");
                abstractC46506w0 = null;
            }
            FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a = abstractC46506w0.m146515a();
            if (flightsDetailCriteriaInputM146515a != null) {
                flightsDetailCriteriaInputM162037b = FlightsDetailCriteriaInput.m162037b(flightsDetailCriteriaInputM146515a, null, null, null, null, null, null, null, companion.m146519c(selectedOfferToken), null, companion.m146519c(flightsSelectionActionFragment != null ? flightsSelectionActionFragment.getValue() : null), 383, null);
            } else {
                flightsDetailCriteriaInputM162037b = null;
            }
            this.flightsDetailCriteria = companion.m146519c(flightsDetailCriteriaInputM162037b);
            this.shouldLoadRAAO = true;
            m193415A3(this, false, 1, null);
        }
    }

    /* renamed from: z3 */
    public final void m193431z3(boolean isFirstLaunch) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(isFirstLaunch, null), 3, null);
    }
}
