package hb2;

import ab2.C0428a;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.trips.C9483R;
import db2.C21554k;
import du3.C23268a;
import gb3.C29275d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.InterfaceC39110s0;
import kb2.TripsComposableDrawerVM;
import kb2.TripsToolbarVM;
import kb2.TripsViewHeaderVM;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p607t1.C71327f;
import p607t1.C71330i;
import p723x0.C81225c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vv2.C78448h;
import xv3.InterfaceC84103o0;
import za2.ClientSideImpressionAnalytics;
import zz2.C89025f;
import zz2.C89027h;

/* compiled from: TripsComposableDrawer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0017²\u0006\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lkb2/q0;", "state", "Lkotlin/Function0;", "", "onCloseDrawer", "r", "(Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "viewModel", "onDismiss", "y", "(Lkb2/q0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "data", "onNavigationItemClick", "p", "(Lkb2/q0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "n", "(Lkb2/q0;Landroidx/compose/runtime/a;I)V", "k", "", "loadingStartMillis", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.r0 */
/* loaded from: classes19.dex */
public final class C31769r0 {

    /* compiled from: TripsComposableDrawer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.composables.TripsComposableDrawerKt$TripsComposableDrawer$1$2$1", m123675f = "TripsComposableDrawer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hb2.r0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f119378d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Long> f119379e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Long> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f119379e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f119379e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f119378d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C31769r0.m94335v(this.f119379e, Boxing.m123673e(System.currentTimeMillis()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsComposableDrawer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.composables.TripsComposableDrawerKt$TripsComposableDrawerContent$2$1$1", m123675f = "TripsComposableDrawer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hb2.r0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f119380d;

        /* renamed from: e */
        public final /* synthetic */ TripsComposableDrawerVM f119381e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f119382f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TripsComposableDrawerVM tripsComposableDrawerVM, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f119381e = tripsComposableDrawerVM;
            this.f119382f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f119381e, this.f119382f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f119380d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideImpressionAnalytics impressionAnalytics = this.f119381e.getImpressionAnalytics();
            if (impressionAnalytics != null) {
                C0428a.m1235a(this.f119382f, impressionAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m94312A(TripsComposableDrawerVM tripsComposableDrawerVM, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m94338y(tripsComposableDrawerVM, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m94324k(final TripsComposableDrawerVM tripsComposableDrawerVM, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1115813474);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsComposableDrawerVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1115813474, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.ComposableElements (TripsComposableDrawer.kt:181)");
            }
            List<InterfaceC39110s0> listM116807a = tripsComposableDrawerVM.m116807a();
            if (listM116807a == null || listM116807a.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.h0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C31769r0.m94325l(tripsComposableDrawerVM, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "tripsViewHeaderComposableElements"), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-836798324);
            List<InterfaceC39110s0> listM116807a2 = tripsComposableDrawerVM.m116807a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM116807a2, 10));
            Iterator<T> it = listM116807a2.iterator();
            while (it.hasNext()) {
                C21554k.f74443a.m63307g((InterfaceC39110s0) it.next(), interfaceC3048aMo12172C, 48);
                arrayList.add(Unit.f159932a);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hb2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31769r0.m94326m(tripsComposableDrawerVM, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m94325l(TripsComposableDrawerVM tripsComposableDrawerVM, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94324k(tripsComposableDrawerVM, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m94326m(TripsComposableDrawerVM tripsComposableDrawerVM, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94324k(tripsComposableDrawerVM, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m94327n(final TripsComposableDrawerVM tripsComposableDrawerVM, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1834809111);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsComposableDrawerVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1834809111, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.Content (TripsComposableDrawer.kt:160)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7352o(C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "tripsComposableDrawerContent"), C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, 2, null), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TripsViewHeaderVM header = tripsComposableDrawerVM.getHeader();
            C31776t.m94354o(header != null ? header.getPrimary() : null, null, interfaceC3048aMo12172C, 0, 2);
            TripsViewHeaderVM header2 = tripsComposableDrawerVM.getHeader();
            C31776t.m94357r(header2 != null ? header2.m116749b() : null, null, interfaceC3048aMo12172C, 0, 2);
            m94324k(tripsComposableDrawerVM, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31769r0.m94328o(tripsComposableDrawerVM, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m94328o(TripsComposableDrawerVM tripsComposableDrawerVM, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m94327n(tripsComposableDrawerVM, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m94329p(final TripsComposableDrawerVM tripsComposableDrawerVM, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1762448941);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsComposableDrawerVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1762448941, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.Header (TripsComposableDrawer.kt:146)");
            }
            TripsViewHeaderVM header = tripsComposableDrawerVM.getHeader();
            TripsToolbarVM toolbar = header != null ? header.getToolbar() : null;
            if (toolbar != null) {
                C31725h3.m94196e(toolbar, function0, interfaceC3048aMo12172C, i15 & 112, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31769r0.m94330q(tripsComposableDrawerVM, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m94330q(TripsComposableDrawerVM tripsComposableDrawerVM, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94329p(tripsComposableDrawerVM, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m94331r(Modifier modifier, @NotNull final AbstractC76863d<TripsComposableDrawerVM> state, @NotNull final Function0<Unit> onCloseDrawer, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCloseDrawer, "onCloseDrawer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-861529721);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCloseDrawer) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-861529721, i18, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsComposableDrawer (TripsComposableDrawer.kt:54)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C2043r1.m7569d(C2043r1.m7573h(modifier3, 0.0f, 1, null), 0.0f, 1, null), C71323b.m223039a(C18515R.color.dialog__full_screen__default__background_color, interfaceC3048aMo12172C, 0), null, 2, null), "tripsComposableDrawer");
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-423943594);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function0() { // from class: hb2.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31769r0.m94333t();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            if (state instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-257251533);
                AbstractC76863d.Success success = (AbstractC76863d.Success) state;
                TripsComposableDrawerVM tripsComposableDrawerVM = (TripsComposableDrawerVM) success.mo240752a();
                interfaceC3048aMo12172C.mo12271u(-423938987);
                boolean z14 = (i18 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hb2.k0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31769r0.m94336w(onCloseDrawer);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m94338y(tripsComposableDrawerVM, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
                C89025f.m279691n("LegacyTripsPlanningQuery", null, C41077t.m123597q(C41077t.m123597q(C89027h.m279694a(m94334u(interfaceC53449i1)), C78448h.m246334a()), C41076s.m123584f(TuplesKt.m122991a("Cached", String.valueOf(success.getCached())))), interfaceC3048aMo12172C, 6, 2);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                m94335v(interfaceC53449i1, null);
                interfaceC3048a2.mo12262r();
            } else if (state instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-256724099);
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-423922575);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O3 == companion3.m12453a()) {
                    objMo12199O3 = new a(interfaceC53449i1, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
                C89025f.m279689l("LegacyTripsPlanningQuery", null, C78448h.m246334a(), interfaceC3048aMo12172C, 6, 2);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18422e0.m45865a(c2024l.mo7508d(Modifier.INSTANCE, companion.m12802e()), null, true, null, interfaceC3048a2, 384, 10);
                interfaceC3048a2.mo12262r();
            } else {
                if (!(state instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-423940223);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-256215141);
                EnumC54975x enumC54975x = EnumC54975x.f217497f;
                EnumC54971t enumC54971t = EnumC54971t.f217476f;
                interfaceC3048aMo12172C.mo12271u(-423897139);
                boolean z15 = (i18 & 896) == 256;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O4 == companion3.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: hb2.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31769r0.m94337x(onCloseDrawer);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, null, (Function0) objMo12199O4, 14, null), null, C41063f.m123527n(), 4, null), null, null, interfaceC3048aMo12172C, 0, 6);
                C18465v0.m46468a(C71330i.m223057b(C9483R.string.error_message, interfaceC3048aMo12172C, 0), new AbstractC52073a.e(null, null, 0, null, 15, null), C3519q2.m15206a(c2024l.mo7508d(Modifier.INSTANCE, companion.m12802e()), "error message"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C89025f.m279684g("LegacyTripsPlanningQuery", (AbstractC76863d.Error) state, null, C41077t.m123597q(C89027h.m279694a(m94334u(interfaceC53449i1)), C78448h.m246334a()), interfaceC3048a2, (AbstractC76863d.Error.f311897j << 3) | 6, 4);
                m94335v(interfaceC53449i1, null);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31769r0.m94332s(modifier3, state, onCloseDrawer, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m94332s(Modifier modifier, AbstractC76863d abstractC76863d, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m94331r(modifier, abstractC76863d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final InterfaceC53449i1 m94333t() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: u */
    public static final Long m94334u(InterfaceC53449i1<Long> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: v */
    public static final void m94335v(InterfaceC53449i1<Long> interfaceC53449i1, Long l14) {
        interfaceC53449i1.setValue(l14);
    }

    /* renamed from: w */
    public static final Unit m94336w(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m94337x(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m94338y(final TripsComposableDrawerVM tripsComposableDrawerVM, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-873283021);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsComposableDrawerVM) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-397889572);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hb2.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31769r0.m94339z();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-873283021, i16, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsComposableDrawerContent (TripsComposableDrawer.kt:123)");
            }
            if (tripsComposableDrawerVM != null) {
                InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                Boolean bool = Boolean.TRUE;
                interfaceC3048aMo12172C.mo12271u(-876799546);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsComposableDrawerVM) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(tripsComposableDrawerVM, tracking, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                m94329p(tripsComposableDrawerVM, function0, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
                m94327n(tripsComposableDrawerVM, interfaceC3048aMo12172C, i16 & 14);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31769r0.m94312A(tripsComposableDrawerVM, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m94339z() {
        return Unit.f159932a;
    }
}
