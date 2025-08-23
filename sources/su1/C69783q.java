package su1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p658v0.C76975c;
import qq1.C62931l;
import re.CreditCardSheetContent;
import za3.C87004d;

/* compiled from: BottomSheetScreen.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a[\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsu1/t;", "sheetState", "", "toolbarTitle", "Lkotlin/Function0;", "", "onSheetClose", "onToolbarBackClick", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f1;", "content", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lsu1/t;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lre/iq;", "d", "(Lre/iq;Landroidx/compose/runtime/a;I)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.q */
/* loaded from: classes18.dex */
public final class C69783q {

    /* compiled from: BottomSheetScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: su1.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BottomSheetState f279541d;

        public a(BottomSheetState bottomSheetState) {
            this.f279541d = bottomSheetState;
        }

        /* renamed from: a */
        public final void m217870a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-279120851, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.BottomSheetScreen.<anonymous> (BottomSheetScreen.kt:47)");
            }
            C69783q.m217864d(this.f279541d.m217874a(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217870a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BottomSheetScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: su1.q$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f279542d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f279543e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f279544f;

        /* compiled from: BottomSheetScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: su1.q$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f279545d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f279546e;

            public a(String str, Function0<Unit> function0) {
                this.f279545d = str;
                this.f279546e = function0;
            }

            /* renamed from: a */
            public final void m217872a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-282632150, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.BottomSheetScreen.<anonymous>.<anonymous> (BottomSheetScreen.kt:53)");
                }
                C69759i.m217826b(null, null, this.f279545d, this.f279546e, interfaceC3048a, 0, 3);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m217872a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: BottomSheetScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: su1.q$b$b, reason: collision with other inner class name */
        public static final class C90137b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f279547d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90137b(Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                this.f279547d = function3;
            }

            /* renamed from: a */
            public final void m217873a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1129990813, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.BottomSheetScreen.<anonymous>.<anonymous> (BottomSheetScreen.kt:59)");
                }
                this.f279547d.invoke(paddingValues, interfaceC3048a, Integer.valueOf(i14 & 14));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m217873a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Function0<Unit> function0, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f279542d = str;
            this.f279543e = function0;
            this.f279544f = function3;
        }

        /* renamed from: a */
        public final void m217871a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(237423397, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.BottomSheetScreen.<anonymous> (BottomSheetScreen.kt:51)");
            }
            C2821u2.m11207a(null, null, C76975c.m241308e(-282632150, true, new a(this.f279542d, this.f279543e), interfaceC3048a, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1129990813, true, new C90137b(this.f279544f), interfaceC3048a, 54), interfaceC3048a, 384, 12582912, 131067);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217871a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m217864d(final CreditCardSheetContent creditCardSheetContent, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(71340534);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(creditCardSheetContent) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(71340534, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.BottomSheetContent (BottomSheetScreen.kt:68)");
            }
            if (creditCardSheetContent != null) {
                String title = creditCardSheetContent.getTitle();
                Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "formBottomSheetContent"), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                interfaceC3048aMo12172C.mo12271u(1421354708);
                if (title != null && !StringsKt.m130339n0(title)) {
                    C62931l.m195906b(null, new EgdsHeading(creditCardSheetContent.getTitle(), um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 29);
                }
                interfaceC3048aMo12172C.mo12262r();
                List<CreditCardSheetContent.Content> listM200950a = creditCardSheetContent.m200950a();
                interfaceC3048aMo12172C.mo12271u(1421361518);
                if (listM200950a != null) {
                    for (CreditCardSheetContent.Content content : listM200950a) {
                        C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
                        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                        if (interfaceC3048aMo12172C.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048aMo12172C.mo12250n();
                        if (interfaceC3048aMo12172C.getInserting()) {
                            interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                        } else {
                            interfaceC3048aMo12172C.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                        C2044s c2044s2 = C2044s.f10280a;
                        interfaceC3048aMo12172C.mo12271u(2049799088);
                        String title2 = content.getTitle();
                        if (title2 != null && !StringsKt.m130339n0(title2)) {
                            C62931l.m195906b(null, new EgdsHeading(content.getTitle(), um0.f202306m), null, null, 0, interfaceC3048aMo12172C, 0, 29);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(2049806133);
                        String paragraph = content.getParagraph();
                        if (paragraph != null && !StringsKt.m130339n0(paragraph)) {
                            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                            C18465v0.m46468a(content.getParagraph(), new AbstractC52073a.c(null, EnumC52075c.f208143n, 0, null, 13, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                            interfaceC3048aMo12172C = interfaceC3048a2;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12244l();
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69783q.m217865e(creditCardSheetContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m217865e(CreditCardSheetContent creditCardSheetContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217864d(creditCardSheetContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m217866f(Modifier modifier, @NotNull final BottomSheetState sheetState, final String str, @NotNull final Function0<Unit> onSheetClose, @NotNull final Function0<Unit> onToolbarBackClick, @NotNull final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(sheetState, "sheetState");
        Intrinsics.checkNotNullParameter(onSheetClose, "onSheetClose");
        Intrinsics.checkNotNullParameter(onToolbarBackClick, "onToolbarBackClick");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(440130711);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(sheetState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSheetClose) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onToolbarBackClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(440130711, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.BottomSheetScreen (BottomSheetScreen.kt:33)");
            }
            boolean z14 = sheetState.m217878e() || sheetState.m217877d();
            interfaceC3048aMo12172C.mo12271u(1615639570);
            boolean z15 = (i16 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: su1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69783q.m217867g(onSheetClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(z14, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 0);
            modifier2 = modifier3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C87004d.m273024e(new AbstractC7990d.b(onSheetClose, null, false, C76975c.m241308e(-279120851, true, new a(sheetState), interfaceC3048aMo12172C, 54), 6, null), C3519q2.m15206a(modifier3, "formBottomSheet"), sheetState.getState(), true, false, false, C76975c.m241308e(237423397, true, new b(str, onToolbarBackClick, content), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1797120 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier4 = modifier2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69783q.m217868h(modifier4, sheetState, str, onSheetClose, onToolbarBackClick, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m217867g(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m217868h(Modifier modifier, BottomSheetState bottomSheetState, String str, Function0 function0, Function0 function02, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217866f(modifier, bottomSheetState, str, function0, function02, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
