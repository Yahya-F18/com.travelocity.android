package fl1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC51582xt;
import ml1.C52458c;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingClientActionFragment;
import re.BookingServicingOverlayContentContainerFragment;
import re.BookingServicingPlainOverlayContentFragment;
import re.BookingServicingToolbarFragment;
import re.BookingServicingToolbarNavigationFragment;
import rl1.C65685l;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: BookingServicingOverlayContentContainer.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0013\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00152\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lre/o9;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "Lre/g3;", "onAction", "", "isAppShellEnabled", PhoneLaunchActivity.TAG, "(Lre/o9;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "content", "Ltz2/v;", "tracking", "Lre/pe;", "toolbar", "j", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ltz2/v;Lre/pe;Landroidx/compose/runtime/a;II)V", "Lre/t9;", "h", "(Lre/t9;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmd0/xt;", "navigationType", "Lnd3/t;", "n", "(Lmd0/xt;)Lnd3/t;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fl1.a1 */
/* loaded from: classes18.dex */
public final class C27449a1 {

    /* compiled from: BookingServicingOverlayContentContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fl1.a1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingOverlayContentContainerFragment f101000d;

        /* renamed from: e */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f101001e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(BookingServicingOverlayContentContainerFragment bookingServicingOverlayContentContainerFragment, Function1<? super BookingServicingClientActionFragment, Unit> function1) {
            this.f101000d = bookingServicingOverlayContentContainerFragment;
            this.f101001e = function1;
        }

        /* renamed from: a */
        public final void m81711a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1082615974, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.BookingServicingOverlayContentContainer.<anonymous> (BookingServicingOverlayContentContainer.kt:38)");
            }
            C27449a1.m81704h(this.f101000d.getContent().getBookingServicingOverlayContentFragment().getBookingServicingPlainOverlayContentFragment(), this.f101001e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m81711a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingOverlayContentContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fl1.a1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingOverlayContentContainerFragment f101002d;

        /* renamed from: e */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f101003e;

        /* renamed from: f */
        public final /* synthetic */ boolean f101004f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(BookingServicingOverlayContentContainerFragment bookingServicingOverlayContentContainerFragment, Function1<? super BookingServicingClientActionFragment, Unit> function1, boolean z14) {
            this.f101002d = bookingServicingOverlayContentContainerFragment;
            this.f101003e = function1;
            this.f101004f = z14;
        }

        /* renamed from: a */
        public final void m81712a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(904469841, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.BookingServicingOverlayContentContainer.<anonymous> (BookingServicingOverlayContentContainer.kt:52)");
            }
            C65685l.m205864d(this.f101002d.getContent().getBookingServicingOverlayContentFragment().getBookingServicingHeadsUpOverlayContentFragment().getContent().getBookingServicingHeadsUpSuccessFragment(), Modifier.INSTANCE, this.f101003e, this.f101004f, interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m81712a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingOverlayContentContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fl1.a1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f101005d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f101005d = function2;
        }

        /* renamed from: a */
        public final void m81713a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1248201681, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.OverlayFullSheet.<anonymous> (BookingServicingOverlayContentContainer.kt:98)");
            }
            this.f101005d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m81713a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingOverlayContentContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fl1.a1$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101006a;

        static {
            int[] iArr = new int[EnumC51582xt.values().length];
            try {
                iArr[EnumC51582xt.f206322g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC51582xt.f206323h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC51582xt.f206324i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC51582xt.f206326k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC51582xt.f206325j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f101006a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81702f(@org.jetbrains.annotations.NotNull final re.BookingServicingOverlayContentContainerFragment r13, androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r15, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r16, boolean r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.C27449a1.m81702f(re.o9, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m81703g(BookingServicingOverlayContentContainerFragment bookingServicingOverlayContentContainerFragment, Modifier modifier, Function0 function0, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81702f(bookingServicingOverlayContentContainerFragment, modifier, function0, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m81704h(@NotNull final BookingServicingPlainOverlayContentFragment data, @NotNull Function1<? super BookingServicingClientActionFragment, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function1<? super BookingServicingClientActionFragment, Unit> function1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1739409478);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = onAction;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1739409478, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.BookingServicingPlainOverlayContent (BookingServicingOverlayContentContainer.kt:110)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "BookingServicingPlainOverlayContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(1844313411);
            Iterator<T> it = data.m203017b().iterator();
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C9098x.m35887w(((BookingServicingPlainOverlayContentFragment.Text) it.next()).getEgdsSpannableText(), C3519q2.m15206a(Modifier.INSTANCE, "PlainOverlaySpannableText"), null, null, null, null, null, interfaceC3048a3, 48, 124);
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            List<BookingServicingPlainOverlayContentFragment.Button> listM203016a = data.m203016a();
            interfaceC3048a2.mo12271u(1844320077);
            if (listM203016a == null) {
                function1 = onAction;
            } else {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                interfaceC3048a2.mo12271u(1844323012);
                Iterator<T> it4 = listM203016a.iterator();
                while (it4.hasNext()) {
                    C52458c.m164903c(null, ((BookingServicingPlainOverlayContentFragment.Button) it4.next()).getBookingServicingButtonFragment(), null, onAction, interfaceC3048a2, (i15 << 6) & 7168, 5);
                }
                function1 = onAction;
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fl1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27449a1.m81705i(data, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m81705i(BookingServicingPlainOverlayContentFragment bookingServicingPlainOverlayContentFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81704h(bookingServicingPlainOverlayContentFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81706j(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.p019ui.Modifier r27, tz2.InterfaceC74590v r28, re.BookingServicingToolbarFragment r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.C27449a1.m81706j(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, tz2.v, re.pe, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m81707k(Function0 function0, BookingServicingToolbarFragment bookingServicingToolbarFragment, InterfaceC74590v interfaceC74590v) {
        BookingServicingToolbarFragment.Navigation navigation;
        BookingServicingToolbarNavigationFragment bookingServicingToolbarNavigationFragment;
        BookingServicingToolbarNavigationFragment.Action action;
        BookingServicingClientActionFragment bookingServicingClientActionFragment;
        List<BookingServicingClientActionFragment.AnalyticsList> listM200379b;
        function0.invoke();
        if (bookingServicingToolbarFragment != null && (navigation = bookingServicingToolbarFragment.getNavigation()) != null && (bookingServicingToolbarNavigationFragment = navigation.getBookingServicingToolbarNavigationFragment()) != null && (action = bookingServicingToolbarNavigationFragment.getAction()) != null && (bookingServicingClientActionFragment = action.getBookingServicingClientActionFragment()) != null && (listM200379b = bookingServicingClientActionFragment.m200379b()) != null) {
            Iterator<T> it = listM200379b.iterator();
            while (it.hasNext()) {
                C68042r.m213549l(interfaceC74590v, ((BookingServicingClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m81708l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m81709m(Function2 function2, Function0 function0, Modifier modifier, InterfaceC74590v interfaceC74590v, BookingServicingToolbarFragment bookingServicingToolbarFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81706j(function2, function0, modifier, interfaceC74590v, bookingServicingToolbarFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final EnumC54971t m81710n(EnumC51582xt enumC51582xt) {
        int i14 = enumC51582xt == null ? -1 : d.f101006a[enumC51582xt.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? EnumC54971t.f217475e : EnumC54971t.f217478h : EnumC54971t.f217477g : EnumC54971t.f217476f : EnumC54971t.f217475e : EnumC54971t.f217475e;
    }
}
