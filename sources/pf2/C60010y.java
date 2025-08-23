package pf2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.wh1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p556qy.LodgingCheaperDatesQuery;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p825zx.ShoppingInvokeFunction;
import pf2.C60010y;
import pl2.C60555x;
import qf2.C62298b;
import qf2.CheaperDatesEventData;
import ql2.C62638s;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xc3.EnumC82459c;
import xc3.EnumC82460d;
import xv3.InterfaceC84103o0;

/* compiled from: CheaperDates.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aT\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aP\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aR\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aP\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00152!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 \u001aM\u0010$\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b$\u0010%\u001a/\u0010)\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!H\u0001¢\u0006\u0004\b)\u0010*\u001aE\u0010-\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00152\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b-\u0010.\u001aG\u00103\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/2\u0006\u00102\u001a\u00020+2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b3\u00104\u001a\u0017\u00106\u001a\u00020/2\u0006\u00105\u001a\u00020/H\u0002¢\u0006\u0004\b6\u00107\u001a\u0013\u0010:\u001a\u000209*\u000208H\u0002¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010>\u001a\u00020=*\u00020<H\u0002¢\u0006\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "Luz2/d;", "Lqy/f$g;", "result", "Lkotlin/Function1;", "Lpf2/e;", "Lkotlin/ParameterName;", "name", "interaction", "", "O", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Luz2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lqy/f$b;", "cheaperDates", "A", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Lqy/f$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lzx/p;", "function", "", "Lqy/f$n;", "shoppingInvokeFunctionParams", "", "toastMessage", "Q", "(Lzx/p;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "Lqy/f$l;", "keyValueParams", "Lkotlin/Result;", "S", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "onClickInfoIcon", "onCardClick", "G", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Lqy/f$b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "title", "Lqy/f$j;", "infoTrigger", "K", "(Ljava/lang/String;Lqy/f$j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lqy/f$k;", "cardList", "x", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "total", "cardData", "s", "(Landroidx/compose/ui/Modifier;IILqy/f$k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "screenWidth", "R", "(I)I", "Lmd0/wh1;", "Lxc3/d;", "U", "(Lmd0/wh1;)Lxc3/d;", "Lmd0/uh1;", "Lxc3/c;", "T", "(Lmd0/uh1;)Lxc3/c;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pf2.y */
/* loaded from: classes19.dex */
public final class C60010y {

    /* compiled from: CheaperDates.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pf2.y$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f238573d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCheaperDatesQuery.Item f238574e;

        public a(int i14, LodgingCheaperDatesQuery.Item item) {
            this.f238573d = i14;
            this.f238574e = item;
        }

        /* renamed from: a */
        public final void m187442a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM7351n;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(88235489, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesCard.<anonymous> (CheaperDates.kt:361)");
            }
            if (this.f238573d > 1) {
                interfaceC3048a.mo12271u(1965442877);
                modifierM7351n = C1998d1.m7348k(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1965545704);
                Modifier modifierM7565I = C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                modifierM7351n = C1998d1.m7351n(modifierM7565I, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48192K5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15));
                interfaceC3048a.mo12262r();
            }
            LodgingCheaperDatesQuery.Item item = this.f238574e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7351n);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<LodgingCheaperDatesQuery.DisplayMessage> listM197183a = item.getCheaperDateSummary().m197183a();
            interfaceC3048a.mo12271u(-126372855);
            if (listM197183a != null) {
                Iterator<T> it4 = listM197183a.iterator();
                while (it4.hasNext()) {
                    C60555x.m189133v(null, ((LodgingCheaperDatesQuery.DisplayMessage) it4.next()).getPriceDisplayMessage(), null, null, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), "300", interfaceC3048a, (AbstractC52073a.d.f208128f << 12) | 196608, 13);
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m187442a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CheaperDates.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf2.y$b */
    public static final class b implements Function5<InterfaceC2021k, Integer, C42759h, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<LodgingCheaperDatesQuery.Item> f238575d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f238576e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<LodgingCheaperDatesQuery.Item> list, Function1<? super String, Unit> function1) {
            this.f238575d = list;
            this.f238576e = function1;
        }

        /* renamed from: a */
        public final void m187443a(InterfaceC2021k AdaptiveHeightScrollable, int i14, float f14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(AdaptiveHeightScrollable, "$this$AdaptiveHeightScrollable");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 1041) == 1040 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2000108352, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesCarousel.<anonymous> (CheaperDates.kt:308)");
            }
            C60010y.m187434s(null, i14, this.f238575d.size(), this.f238575d.get(i14), this.f238576e, interfaceC3048a, i15 & 112, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, C42759h c42759h, InterfaceC3048a interfaceC3048a, Integer num2) {
            m187443a(interfaceC2021k, num.intValue(), c42759h.m134769v(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CheaperDates.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesKt$CheaperDatesCarousel$3$1", m123675f = "CheaperDates.kt", m123676l = {320}, m123677m = "invokeSuspend")
    /* renamed from: pf2.y$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f238577d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f238578e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f238579f;

        /* compiled from: CheaperDates.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pf2.y$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f238580d;

            public a(InterfaceC74590v interfaceC74590v) {
                this.f238580d = interfaceC74590v;
            }

            /* renamed from: a */
            public final Object m187446a(int i14, Continuation<? super Unit> continuation) {
                if (i14 > 0) {
                    C62298b.m194097d(this.f238580d);
                }
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m187446a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LazyListState lazyListState, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f238578e = lazyListState;
            this.f238579f = interfaceC74590v;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final int m187445n(LazyListState lazyListState) {
            return lazyListState.m7713o();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f238578e, this.f238579f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f238577d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f238578e;
                InterfaceC5604i interfaceC5604iM25705r = C5608k.m25705r(C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: pf2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C60010y.c.m187445n(lazyListState));
                    }
                })), 1000L);
                a aVar = new a(this.f238579f);
                this.f238577d = 1;
                if (interfaceC5604iM25705r.collect(aVar, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf2.y$d */
    public static final class d implements Function1<C59985c0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62638s f238581d;

        public d(C62638s c62638s) {
            this.f238581d = c62638s;
        }

        /* renamed from: a */
        public final void m187447a(C59985c0 signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.f238581d.m194942a(signal.getActionId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C59985c0 c59985c0) {
            m187447a(c59985c0);
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pf2.y$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f238582d;

        /* renamed from: e */
        public /* synthetic */ Object f238583e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f238584f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f238585g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f238586h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f238587i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f238584f = interfaceC77835d;
            this.f238585g = coroutineContext;
            this.f238586h = function1;
            this.f238587i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f238584f, this.f238585g, this.f238586h, this.f238587i, continuation);
            eVar.f238583e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f238582d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f238583e;
            this.f238584f.subscribe(Reflection.m123839c(C59985c0.class), interfaceC84103o0, this.f238585g, this.f238586h, this.f238587i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheaperDates.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesKt$LodgingCheaperDates$1$1", m123675f = "CheaperDates.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pf2.y$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f238588d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f238589e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<LodgingCheaperDatesQuery.Data> f238590f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC74590v interfaceC74590v, AbstractC76863d<LodgingCheaperDatesQuery.Data> abstractC76863d, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f238589e = interfaceC74590v;
            this.f238590f = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f238589e, this.f238590f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f238588d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f238589e;
            LodgingCheaperDatesQuery.CheaperDates cheaperDates = ((LodgingCheaperDatesQuery.Data) ((AbstractC76863d.Success) this.f238590f).mo240752a()).getCheaperDates();
            C62298b.m194103j(interfaceC74590v, null, cheaperDates != null ? cheaperDates.getPresentedAnalytics() : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheaperDates.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesKt$LodgingCheaperDates$2$1", m123675f = "CheaperDates.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pf2.y$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f238591d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f238592e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<LodgingCheaperDatesQuery.Data> f238593f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC74590v interfaceC74590v, AbstractC76863d<LodgingCheaperDatesQuery.Data> abstractC76863d, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f238592e = interfaceC74590v;
            this.f238593f = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f238592e, this.f238593f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            C23268a.m68194g();
            if (this.f238591d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f238592e;
            List<EGError> listM240754c = ((AbstractC76863d.Error) this.f238593f).m240754c();
            if (listM240754c != null) {
                List<EGError> list = listM240754c;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((EGError) it.next()).getMessage());
                }
            } else {
                arrayList = null;
            }
            C62298b.m194104k(interfaceC74590v, arrayList, null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheaperDates.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf2.y$h */
    public /* synthetic */ class h {

        /* renamed from: a */
        public static final /* synthetic */ int[] f238594a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f238595b;

        static {
            int[] iArr = new int[wh1.values().length];
            try {
                iArr[wh1.positive.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wh1.negative.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wh1.emphasis.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wh1.inverse.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f238594a = iArr;
            int[] iArr2 = new int[uh1.values().length];
            try {
                iArr2[uh1.EXTRA_SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[uh1.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[uh1.UNKNOWN__.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[uh1.MEDIUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[uh1.MEDIUM_LARGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[uh1.LARGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[uh1.XLARGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            f238595b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ca  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187395A(androidx.compose.p019ui.Modifier r21, androidx.compose.foundation.layout.InterfaceC2006f1 r22, @org.jetbrains.annotations.NotNull final p556qy.LodgingCheaperDatesQuery.CheaperDates r23, kotlin.jvm.functions.Function1<? super pf2.AbstractC59988e, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pf2.C60010y.m187395A(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, qy.f$b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m187396B(InterfaceC77835d interfaceC77835d, String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        interfaceC77835d.publish(new C59985c0(actionId));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m187397C(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, LodgingCheaperDatesQuery.CheaperDates cheaperDates, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m187395A(modifier, interfaceC2006f1, cheaperDates, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m187398D(AbstractC59988e it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m187399E(LodgingCheaperDatesQuery.CheaperDates cheaperDates, Function1 function1, String str, ShoppingInvokeFunction shoppingInvokeFunction) {
        Intrinsics.checkNotNullParameter(shoppingInvokeFunction, "shoppingInvokeFunction");
        m187411Q(shoppingInvokeFunction, cheaperDates.m197189f(), function1, str);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m187400F(LodgingCheaperDatesQuery.CheaperDates cheaperDates, InterfaceC77835d interfaceC77835d) {
        String actionId;
        LodgingCheaperDatesQuery.InfoTrigger infoTrigger = cheaperDates.getInfoTrigger();
        if (infoTrigger != null && (actionId = infoTrigger.getActionId()) != null) {
            interfaceC77835d.publish(new C59985c0(actionId));
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e9  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187401G(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r23, @org.jetbrains.annotations.NotNull final p556qy.LodgingCheaperDatesQuery.CheaperDates r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pf2.C60010y.m187401G(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, qy.f$b, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m187402H(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m187403I(InterfaceC74590v interfaceC74590v, LodgingCheaperDatesQuery.CheaperDates cheaperDates) {
        List<LodgingCheaperDatesQuery.Item> listM197192a;
        LodgingCheaperDatesQuery.CheaperDatesCarouselContainer cheaperDatesCarouselContainer = cheaperDates.getCheaperDatesCarouselContainer();
        C62298b.m194105l(interfaceC74590v, (cheaperDatesCarouselContainer == null || (listM197192a = cheaperDatesCarouselContainer.m197192a()) == null) ? 0 : listM197192a.size());
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m187404J(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, LodgingCheaperDatesQuery.CheaperDates cheaperDates, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187401G(modifier, interfaceC2006f1, cheaperDates, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m187405K(@NotNull final String title, final LodgingCheaperDatesQuery.InfoTrigger infoTrigger, @NotNull final Function0<Unit> onClickInfoIcon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC82460d enumC82460dM187415U;
        EnumC82459c enumC82459cM187414T;
        LodgingCheaperDatesQuery.Icon icon;
        uh1 size;
        LodgingCheaperDatesQuery.Icon icon2;
        wh1 theme;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClickInfoIcon, "onClickInfoIcon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(838229077);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(infoTrigger) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickInfoIcon) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(838229077, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesHeading (CheaperDates.kt:246)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18465v0.m46468a(title, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, "CheaperDatesTitle"), 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | 384 | (AbstractC52073a.d.f208128f << 3), 56);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1030017748);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pf2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60010y.m187406L(infoTrigger, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "CheaperDatesInfoTrigger");
            if (infoTrigger == null || (icon2 = infoTrigger.getIcon()) == null || (theme = icon2.getTheme()) == null || (enumC82460dM187415U = m187415U(theme)) == null) {
                enumC82460dM187415U = EnumC82460d.f340391e;
            }
            EnumC82460d enumC82460d = enumC82460dM187415U;
            if (infoTrigger == null || (icon = infoTrigger.getIcon()) == null || (size = icon.getSize()) == null || (enumC82459cM187414T = m187414T(size)) == null) {
                enumC82459cM187414T = EnumC82459c.f340384e;
            }
            EnumC82459c enumC82459c = enumC82459cM187414T;
            interfaceC3048aMo12172C.mo12271u(-1030004098);
            boolean z15 = (i16 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: pf2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60010y.m187407M(onClickInfoIcon);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18435i0.m46004a(modifierM15206a, "", null, enumC82460d, enumC82459c, false, (Function0) objMo12199O2, interfaceC3048aMo12172C, 48, 36);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pf2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60010y.m187408N(title, infoTrigger, onClickInfoIcon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m187406L(LodgingCheaperDatesQuery.InfoTrigger infoTrigger, InterfaceC77038w semantics) {
        String description;
        LodgingCheaperDatesQuery.Icon icon;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (infoTrigger == null || (icon = infoTrigger.getIcon()) == null || (description = icon.getDescription()) == null) {
            description = "";
        }
        C77035t.m241632d0(semantics, description);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m187407M(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m187408N(String str, LodgingCheaperDatesQuery.InfoTrigger infoTrigger, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187405K(str, infoTrigger, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0160  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187409O(androidx.compose.p019ui.Modifier r16, androidx.compose.foundation.layout.InterfaceC2006f1 r17, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p556qy.LodgingCheaperDatesQuery.Data> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super pf2.AbstractC59988e, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pf2.C60010y.m187409O(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, uz2.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m187410P(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, AbstractC76863d abstractC76863d, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187409O(modifier, interfaceC2006f1, abstractC76863d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m187411Q(@NotNull ShoppingInvokeFunction function, List<LodgingCheaperDatesQuery.ShoppingInvokeFunctionParam> list, @NotNull Function1<? super AbstractC59988e, Unit> interaction, @NotNull String toastMessage) {
        Object next;
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((LodgingCheaperDatesQuery.ShoppingInvokeFunctionParam) next).getOnShoppingFunctionParametersContainer().getParamsId(), function.getParamsId())) {
                        break;
                    }
                }
            }
            LodgingCheaperDatesQuery.ShoppingInvokeFunctionParam shoppingInvokeFunctionParam = (LodgingCheaperDatesQuery.ShoppingInvokeFunctionParam) next;
            if (shoppingInvokeFunctionParam != null) {
                List<LodgingCheaperDatesQuery.KeyValueParam> listM197215a = shoppingInvokeFunctionParam.getOnShoppingFunctionParametersContainer().m197215a();
                if (Intrinsics.m123810e(function.getName(), "selectCheaperDates")) {
                    m187413S(listM197215a, interaction, toastMessage);
                }
            }
        }
    }

    /* renamed from: R */
    public static final int m187412R(int i14) {
        if ((2 <= i14 && i14 < 451) || ((576 <= i14 && i14 < 681) || (992 <= i14 && i14 < 1400))) {
            return 116;
        }
        if (451 <= i14 && i14 < 520) {
            return 184;
        }
        if (681 <= i14 && i14 < 781) {
            return 184;
        }
        if (520 <= i14 && i14 < 576) {
            return 260;
        }
        if (781 <= i14 && i14 < 900) {
            return 260;
        }
        if (900 <= i14 && i14 < 992) {
            return 400;
        }
        if (1400 > i14 || i14 >= 1660) {
            return 116;
        }
        return Constants.SWIPE_THRESHOLD_VELOCITY;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m187413S(java.util.List<p556qy.LodgingCheaperDatesQuery.KeyValueParam> r6, kotlin.jvm.functions.Function1<? super pf2.AbstractC59988e, kotlin.Unit> r7, java.lang.String r8) {
        /*
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "yyyy-MM-dd"
            r1 = 0
            if (r6 == 0) goto L3c
            r2 = r6
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> Lac
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Lac
        Le:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lac
            if (r3 == 0) goto L28
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> Lac
            r4 = r3
            qy.f$l r4 = (p556qy.LodgingCheaperDatesQuery.KeyValueParam) r4     // Catch: java.lang.Throwable -> Lac
            java.lang.String r4 = r4.getKey()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r5 = "checkInDate"
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)     // Catch: java.lang.Throwable -> Lac
            if (r4 == 0) goto Le
            goto L29
        L28:
            r3 = r1
        L29:
            qy.f$l r3 = (p556qy.LodgingCheaperDatesQuery.KeyValueParam) r3     // Catch: java.lang.Throwable -> Lac
            if (r3 == 0) goto L3c
            java.lang.String r2 = r3.getValue()     // Catch: java.lang.Throwable -> Lac
            if (r2 == 0) goto L3c
            java.time.format.DateTimeFormatter r3 = java.time.format.DateTimeFormatter.ofPattern(r0)     // Catch: java.lang.Throwable -> Lac
            java.time.LocalDate r2 = java.time.LocalDate.parse(r2, r3)     // Catch: java.lang.Throwable -> Lac
            goto L3d
        L3c:
            r2 = r1
        L3d:
            if (r6 == 0) goto L72
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> Lac
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> Lac
        L45:
            boolean r3 = r6.hasNext()     // Catch: java.lang.Throwable -> Lac
            if (r3 == 0) goto L5f
            java.lang.Object r3 = r6.next()     // Catch: java.lang.Throwable -> Lac
            r4 = r3
            qy.f$l r4 = (p556qy.LodgingCheaperDatesQuery.KeyValueParam) r4     // Catch: java.lang.Throwable -> Lac
            java.lang.String r4 = r4.getKey()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r5 = "checkOutDate"
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)     // Catch: java.lang.Throwable -> Lac
            if (r4 == 0) goto L45
            goto L60
        L5f:
            r3 = r1
        L60:
            qy.f$l r3 = (p556qy.LodgingCheaperDatesQuery.KeyValueParam) r3     // Catch: java.lang.Throwable -> Lac
            if (r3 == 0) goto L72
            java.lang.String r6 = r3.getValue()     // Catch: java.lang.Throwable -> Lac
            if (r6 == 0) goto L72
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.ofPattern(r0)     // Catch: java.lang.Throwable -> Lac
            java.time.LocalDate r1 = java.time.LocalDate.parse(r6, r0)     // Catch: java.lang.Throwable -> Lac
        L72:
            if (r2 == 0) goto La5
            if (r1 == 0) goto La5
            pf2.e$a r6 = new pf2.e$a     // Catch: java.lang.Throwable -> Lac
            md0.fc0 r0 = new md0.fc0     // Catch: java.lang.Throwable -> Lac
            int r3 = r2.getDayOfMonth()     // Catch: java.lang.Throwable -> Lac
            int r4 = r2.getMonthValue()     // Catch: java.lang.Throwable -> Lac
            int r2 = r2.getYear()     // Catch: java.lang.Throwable -> Lac
            r0.<init>(r3, r4, r2)     // Catch: java.lang.Throwable -> Lac
            md0.fc0 r2 = new md0.fc0     // Catch: java.lang.Throwable -> Lac
            int r3 = r1.getDayOfMonth()     // Catch: java.lang.Throwable -> Lac
            int r4 = r1.getMonthValue()     // Catch: java.lang.Throwable -> Lac
            int r1 = r1.getYear()     // Catch: java.lang.Throwable -> Lac
            r2.<init>(r3, r4, r1)     // Catch: java.lang.Throwable -> Lac
            md0.lc0 r1 = new md0.lc0     // Catch: java.lang.Throwable -> Lac
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> Lac
            r6.<init>(r1, r8)     // Catch: java.lang.Throwable -> Lac
            r7.invoke(r6)     // Catch: java.lang.Throwable -> Lac
        La5:
            kotlin.Unit r6 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r6 = kotlin.Result.m122974b(r6)     // Catch: java.lang.Throwable -> Lac
            return r6
        Lac:
            r6 = move-exception
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.m122983a(r6)
            java.lang.Object r6 = kotlin.Result.m122974b(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: pf2.C60010y.m187413S(java.util.List, kotlin.jvm.functions.Function1, java.lang.String):java.lang.Object");
    }

    /* renamed from: T */
    public static final EnumC82459c m187414T(uh1 uh1Var) {
        switch (h.f238595b[uh1Var.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return EnumC82459c.f340384e;
            case 4:
            case 5:
                return EnumC82459c.f340385f;
            case 6:
            case 7:
                return EnumC82459c.f340386g;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: U */
    public static final EnumC82460d m187415U(wh1 wh1Var) {
        int i14 = h.f238594a[wh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? EnumC82460d.f340391e : EnumC82460d.f340395i : EnumC82460d.f340392f : EnumC82460d.f340394h : EnumC82460d.f340393g;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bb  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187434s(androidx.compose.p019ui.Modifier r25, final int r26, final int r27, @org.jetbrains.annotations.NotNull final p556qy.LodgingCheaperDatesQuery.Item r28, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pf2.C60010y.m187434s(androidx.compose.ui.Modifier, int, int, qy.f$k, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m187435t(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m187436u(LodgingCheaperDatesQuery.Item item, InterfaceC74590v interfaceC74590v, int i14) {
        CheaperDatesEventData cheaperDatesEventDataM194098e = C62298b.m194098e(item.getPresentedAnalytics());
        if (cheaperDatesEventDataM194098e != null) {
            C62298b.m194094a(interfaceC74590v, i14, cheaperDatesEventDataM194098e);
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m187437v(LodgingCheaperDatesQuery.Item item, Function1 function1, InterfaceC74590v interfaceC74590v, int i14) {
        CheaperDatesEventData cheaperDatesEventDataM194099f = C62298b.m194099f(item.getSelectedAnalytics());
        if (cheaperDatesEventDataM194099f != null) {
            C62298b.m194095b(interfaceC74590v, i14, cheaperDatesEventDataM194099f);
        }
        function1.invoke(item.getActionId());
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m187438w(Modifier modifier, int i14, int i15, LodgingCheaperDatesQuery.Item item, Function1 function1, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m187434s(modifier, i14, i15, item, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187439x(androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r27, @org.jetbrains.annotations.NotNull final java.util.List<p556qy.LodgingCheaperDatesQuery.Item> r28, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pf2.C60010y.m187439x(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m187440y(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m187441z(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187439x(modifier, interfaceC2006f1, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
