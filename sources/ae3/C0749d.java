package ae3;

import androidx.compose.foundation.ScrollState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamTabsIconAndText.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0013\u001a\u00020\n*\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lae3/d;", "", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lxv3/o0;", "coroutineScope", "<init>", "(Landroidx/compose/foundation/ScrollState;Lxv3/o0;)V", "Ll2/d;", "density", "", "edgeOffset", "", "Lae3/b;", "tabPositions", "selectedTab", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;ILjava/util/List;I)V", "b", "(Lae3/b;Ll2/d;ILjava/util/List;)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/ScrollState;", "Lxv3/o0;", "Ljava/lang/Integer;", "prevSelectedTab", "landing-optimization_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ae3.d */
/* loaded from: classes8.dex */
public final class C0749d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ScrollState scrollState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: c, reason: from kotlin metadata */
    public Integer prevSelectedTab;

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.landing_optimization.composables.ScrollableTabData$onLaidOut$1$1", m123675f = "EGDSTeamTabsIconAndText.kt", m123676l = {578}, m123677m = "invokeSuspend")
    /* renamed from: ae3.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f3799d;

        /* renamed from: f */
        public final /* synthetic */ int f3801f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3801f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C0749d.this.new a(this.f3801f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f3799d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ScrollState scrollState = C0749d.this.scrollState;
                int i15 = this.f3801f;
                InterfaceC76910i<Float> interfaceC76910i = C0748c.f3658a;
                this.f3799d = 1;
                if (scrollState.m6675f(i15, interfaceC76910i, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C0749d(@NotNull ScrollState scrollState, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.scrollState = scrollState;
        this.coroutineScope = coroutineScope;
    }

    /* renamed from: b */
    public final int m2455b(CustomTabPosition customTabPosition, InterfaceC42755d interfaceC42755d, int i14, List<CustomTabPosition> list) {
        int iMo6757S0 = interfaceC42755d.mo6757S0(((CustomTabPosition) CollectionsKt.m123304G0(list)).m2417b()) + i14;
        int iM6677i = iMo6757S0 - this.scrollState.m6677i();
        return C41123b.m123979q(interfaceC42755d.mo6757S0(customTabPosition.getLeft()) - ((iM6677i / 2) - (interfaceC42755d.mo6757S0(customTabPosition.getWidth()) / 2)), 0, C41123b.m123969g(iMo6757S0 - iM6677i, 0));
    }

    /* renamed from: c */
    public final void m2456c(@NotNull InterfaceC42755d density, int edgeOffset, @NotNull List<CustomTabPosition> tabPositions, int selectedTab) {
        int iM2455b;
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
        Integer num = this.prevSelectedTab;
        if (num != null && num.intValue() == selectedTab) {
            return;
        }
        this.prevSelectedTab = Integer.valueOf(selectedTab);
        CustomTabPosition customTabPosition = (CustomTabPosition) CollectionsKt.m123365x0(tabPositions, selectedTab);
        if (customTabPosition == null || this.scrollState.m6678j() == (iM2455b = m2455b(customTabPosition, density, edgeOffset, tabPositions))) {
            return;
        }
        C84086k.m264625d(this.coroutineScope, null, null, new a(iM2455b, null), 3, null);
    }
}
