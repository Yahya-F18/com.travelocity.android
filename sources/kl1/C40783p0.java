package kl1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md0.um0;
import qq1.C62931l;
import qq1.C62940u;
import re.BookingServicingItemsBreakdownCardFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;
import zk1.C87953g;

/* compiled from: BookingServicingItemsBreakdownCard.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lre/m8;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lre/m8;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kl1.p0 */
/* loaded from: classes18.dex */
public final class C40783p0 {

    /* compiled from: BookingServicingItemsBreakdownCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingItemsBreakdownCardKt$BookingServicingItemsBreakdownCard$1$1", m123675f = "BookingServicingItemsBreakdownCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kl1.p0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f158621d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingItemsBreakdownCardFragment f158622e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f158623f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f158622e = bookingServicingItemsBreakdownCardFragment;
            this.f158623f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f158622e, this.f158623f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f158621d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingItemsBreakdownCardFragment.ItemsBreakdownAnalytic> listM201600c = this.f158622e.m201600c();
            if (listM201600c != null) {
                InterfaceC74590v interfaceC74590v = this.f158623f;
                Iterator<T> it = listM201600c.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((BookingServicingItemsBreakdownCardFragment.ItemsBreakdownAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingItemsBreakdownCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl1.p0$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingItemsBreakdownCardFragment f158624d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f158625e;

        public b(BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragment, Modifier modifier) {
            this.f158624d = bookingServicingItemsBreakdownCardFragment;
            this.f158625e = modifier;
        }

        /* renamed from: a */
        public final void m122423a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(209343495, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingItemsBreakdownCard.<anonymous> (BookingServicingItemsBreakdownCard.kt:39)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(C3519q2.m15206a(companion, "BookingServicingItemsBreakdownCard"), it);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048a, i16));
            BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragment = this.f158624d;
            Modifier modifier = this.f158625e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C62931l.m195906b(null, new EgdsHeading(bookingServicingItemsBreakdownCardFragment.getItemsBreakdownHeading(), um0.f202304k), null, null, 0, interfaceC3048a, 0, 29);
            C62940u.m195924b(null, null, false, null, null, 0, new EgdsParagraph(bookingServicingItemsBreakdownCardFragment.getDescription(), io0.f193082h), interfaceC3048a, 0, 63);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-1510605707);
            Iterator<T> it4 = bookingServicingItemsBreakdownCardFragment.m201599b().iterator();
            while (it4.hasNext()) {
                C87953g.m276661g(((BookingServicingItemsBreakdownCardFragment.Item) it4.next()).getBookingServicingBreakdownItemFragment(), modifier, false, interfaceC3048a2, 0, 4);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m122423a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122421b(@org.jetbrains.annotations.NotNull final re.BookingServicingItemsBreakdownCardFragment r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl1.C40783p0.m122421b(re.m8, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m122422c(BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122421b(bookingServicingItemsBreakdownCardFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
