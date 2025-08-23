package dm1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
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
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import hm1.C32389a;
import iz2.InterfaceC35841c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ml1.C52517s;
import p396l2.C42759h;
import p607t1.C71330i;
import re.BookingServicingClientActionFragment;
import re.BookingServicingErrorFragment;
import re.BookingServicingFlightSearchFragment;
import re.BookingServicingProductSearchFragment;
import re.BookingServicingSearchResponseFragment;
import re.BookingServicingSearchSuccessFragment;
import sb3.AbstractC68185j;
import tz2.InterfaceC74590v;

/* compiled from: BookingServicingSearchQuery.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001ak\u0010\u0010\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcj/s$c;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "forceRefresh", "Lkotlin/Function1;", "Lre/g3;", "", "onAction", "Lre/jc;", "onQuerySuccess", "Ldm1/d;", "content", "g", "(Ln0/d3;Landroidx/compose/ui/Modifier;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ldm1/d;Landroidx/compose/runtime/a;II)V", "n", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "data", "l", "(Lre/jc;Landroidx/compose/ui/Modifier;Ldm1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dm1.k */
/* loaded from: classes18.dex */
public final class C22445k {

    /* compiled from: BookingServicingSearchQuery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dm1.k$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, InterfaceC35841c.class, "invoke", "invoke()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35841c) this.receiver).invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65584g(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p061cj.BookingServicingSearchAndroidQuery.Data>> r16, androidx.compose.p019ui.Modifier r17, iz2.InterfaceC35841c r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super re.BookingServicingSearchResponseFragment, kotlin.Unit> r20, dm1.BookingServicingSearchQueryContent r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dm1.C22445k.m65584g(n0.d3, androidx.compose.ui.Modifier, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, dm1.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m65585h(BookingServicingSearchResponseFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m65586i(Function1 function1, InterfaceC74590v interfaceC74590v, final InterfaceC35841c interfaceC35841c, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C32389a.m95908b(action, new Function0() { // from class: dm1.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22445k.m65587j(interfaceC35841c);
            }
        }, function1, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m65587j(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m65588k(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, BookingServicingSearchQueryContent bookingServicingSearchQueryContent, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65584g(interfaceC53426d3, modifier, interfaceC35841c, function1, function12, bookingServicingSearchQueryContent, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m65589l(final BookingServicingSearchResponseFragment bookingServicingSearchResponseFragment, Modifier modifier, final BookingServicingSearchQueryContent bookingServicingSearchQueryContent, final Function1<? super BookingServicingClientActionFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        BookingServicingProductSearchFragment bookingServicingProductSearchFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1285150113);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(bookingServicingSearchResponseFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(bookingServicingSearchQueryContent) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1285150113, i16, -1, "com.eg.shareduicomponents.bookingservicing.search.views.BookingServicingSearchResponseView (BookingServicingSearchQuery.kt:89)");
            }
            BookingServicingSearchResponseFragment.Response response = bookingServicingSearchResponseFragment.getResponse();
            BookingServicingSearchSuccessFragment bookingServicingSearchSuccessFragment = response != null ? response.getBookingServicingSearchSuccessFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1277814020);
            if (bookingServicingSearchSuccessFragment != null) {
                BookingServicingSearchSuccessFragment.ProductSearch productSearch = bookingServicingSearchSuccessFragment.getProductSearch();
                BookingServicingFlightSearchFragment bookingServicingFlightSearchFragment = (productSearch == null || (bookingServicingProductSearchFragment = productSearch.getBookingServicingProductSearchFragment()) == null) ? null : bookingServicingProductSearchFragment.getBookingServicingFlightSearchFragment();
                interfaceC3048aMo12172C.mo12271u(-1277809748);
                if (bookingServicingFlightSearchFragment != null) {
                    C22436b.m65573b(bookingServicingFlightSearchFragment, Modifier.INSTANCE, bookingServicingSearchQueryContent.m65577a(), interfaceC3048aMo12172C, 48, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingSearchResponseFragment.Response response2 = bookingServicingSearchResponseFragment.getResponse();
            BookingServicingErrorFragment bookingServicingErrorFragment = response2 != null ? response2.getBookingServicingErrorFragment() : null;
            if (bookingServicingErrorFragment == null) {
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                C52517s.m165028c(bookingServicingErrorFragment, function1, modifier2, interfaceC3048aMo12172C, ((i16 >> 6) & 112) | ((i16 << 3) & 896), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dm1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22445k.m65590m(bookingServicingSearchResponseFragment, modifier3, bookingServicingSearchQueryContent, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m65590m(BookingServicingSearchResponseFragment bookingServicingSearchResponseFragment, Modifier modifier, BookingServicingSearchQueryContent bookingServicingSearchQueryContent, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65589l(bookingServicingSearchResponseFragment, modifier, bookingServicingSearchQueryContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m65591n(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-19216800);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-19216800, i15, -1, "com.eg.shareduicomponents.bookingservicing.search.views.LoadingView (BookingServicingSearchQuery.kt:68)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, C42759h.m134762p(c18518c.m48509y5(interfaceC3048aMo12172C, i16) + c18518c.m48128C5(interfaceC3048aMo12172C, i16)), 0.0f, 0.0f, 13, null), "BookingServicingSearchQueryLoading");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C18422e0.m45866b(AbstractC68185j.c.f272777i, null, C71330i.m223057b(C18376R.string.loading_content_description, interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dm1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22445k.m65592o(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m65592o(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65591n(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
