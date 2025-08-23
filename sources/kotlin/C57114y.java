package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C57114y;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.InterfaceC43220i;
import lt.BookingActionFragment;
import lt.BookingDetailFragment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p358jt.HelpCenterBookingViewQuery;
import p658v0.C76975c;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: HelpCenterTripBookingBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001aA\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001aG\u0010\u0011\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014²\u0006\u0010\u0010\u0013\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ljt/i$f;", "tripBookingData", "Ll72/i;", "actionHandler", "Lkotlin/Function0;", "Ln0/i1;", "", "isVAEnabled", "", "onDismiss", "g", "(Ljt/i$f;Ll72/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lo72/a;", "k", "(Ljt/i$f;)Ljava/util/List;", "buttonData", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ll72/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "showVirtualAgent", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.y */
/* loaded from: classes19.dex */
public final class C57114y {

    /* compiled from: HelpCenterTripBookingBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o72.y$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f226346d;

        /* renamed from: e */
        public final /* synthetic */ List<BookingActionInfo> f226347e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<BookingActionInfo> f226348f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC43220i f226349g;

        /* renamed from: h */
        public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226350h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<Unit> function0, List<BookingActionInfo> list, InterfaceC53449i1<BookingActionInfo> interfaceC53449i1, InterfaceC43220i interfaceC43220i, Function0<? extends InterfaceC53449i1<Boolean>> function02) {
            this.f226346d = function0;
            this.f226347e = list;
            this.f226348f = interfaceC53449i1;
            this.f226349g = interfaceC43220i;
            this.f226350h = function02;
        }

        /* renamed from: k */
        public static final Unit m178017k(BookingActionInfo bookingActionInfo, InterfaceC53449i1 interfaceC53449i1) {
            C57114y.m178007e(interfaceC53449i1, bookingActionInfo);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m178018m() {
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m178019n(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m178020i(InterfaceC3048a interfaceC3048a, int i14) throws JsonSyntaxException {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(911489264, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.BookingActionDialog.<anonymous> (HelpCenterTripBookingBottomSheet.kt:81)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            Color.Companion companion2 = Color.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(modifierM7571f, companion2.m13137g(), null, 2, null);
            interfaceC3048a2.mo12271u(87347921);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(87351001);
            boolean zMo12268t = interfaceC3048a2.mo12268t(this.f226346d);
            final Function0<Unit> function0 = this.f226346d;
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function0() { // from class: o72.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57114y.a.m178019n(function0);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM8469b = C2258n.m8469b(modifierM6778d, interfaceC0016l, null, false, null, null, (Function0) objMo12199O2, 28, null);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c interfaceC3070cM12799b = companion4.m12799b();
            List<BookingActionInfo> list = this.f226347e;
            final InterfaceC53449i1<BookingActionInfo> interfaceC53449i1 = this.f226348f;
            InterfaceC43220i interfaceC43220i = this.f226349g;
            Function0<InterfaceC53449i1<Boolean>> function02 = this.f226350h;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12799b, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM8469b);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3070c.b bVarM12808k = companion4.m12808k();
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(companion, null, false, 3, null), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM6778d2 = C1882e.m6778d(C3080h.m12843a(modifierM7573h, C2329e.m8722f(c18518c.m48215N4(interfaceC3048a2, i15), c18518c.m48215N4(interfaceC3048a2, i15), 0.0f, 0.0f, 12, null)), companion2.m13139i(), null, 2, null);
            interfaceC3048a2.mo12271u(-879075216);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = C0015k.m16a();
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            InterfaceC0016l interfaceC0016l2 = (InterfaceC0016l) objMo12199O3;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-879071893);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new Function0() { // from class: o72.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57114y.a.m178018m();
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7350m = C1998d1.m7350m(C2258n.m8469b(modifierM6778d2, interfaceC0016l2, null, false, null, null, (Function0) objMo12199O4, 28, null), 0.0f, c18518c.m48215N4(interfaceC3048a2, i15), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12808k, interfaceC3048a2, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(1313352025);
            for (final BookingActionInfo bookingActionInfo : list) {
                Modifier.Companion companion6 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7349l = C1998d1.m7349l(companion6, c18518c2.m48215N4(interfaceC3048a2, i16), c18518c2.m48516z4(interfaceC3048a2, i16));
                Function0<InterfaceC53449i1<Boolean>> function03 = function02;
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null);
                String name = bookingActionInfo.getName();
                interfaceC3048a2.mo12271u(-1865137528);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(bookingActionInfo);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: o72.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57114y.a.m178017k(bookingActionInfo, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O5, modifierM7349l, null, name, null, false, false, false, null, interfaceC3048a, 6, 1000);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC43220i = interfaceC43220i;
                function02 = function03;
            }
            Function0<InterfaceC53449i1<Boolean>> function04 = function02;
            InterfaceC43220i interfaceC43220i2 = interfaceC43220i;
            interfaceC3048a2.mo12262r();
            BookingActionInfo bookingActionInfoM178006d = C57114y.m178006d(interfaceC53449i1);
            interfaceC3048a2.mo12271u(1313368757);
            if (bookingActionInfoM178006d != null) {
                C57083n1.m177958c(bookingActionInfoM178006d.getPayload(), bookingActionInfoM178006d.getVaText(), interfaceC43220i2, function04, interfaceC3048a2, 0, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws JsonSyntaxException {
            m178020i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m178005c(final List<BookingActionInfo> list, final InterfaceC43220i interfaceC43220i, final Function0<Unit> function0, final Function0<? extends InterfaceC53449i1<Boolean>> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<? extends InterfaceC53449i1<Boolean>> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(309815271);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC43220i) : interfaceC3048aMo12172C.mo12203Q(interfaceC43220i) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function03 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 2048 : 1024;
        } else {
            function03 = function02;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(309815271, i16, -1, "com.eg.shareduicomponents.helpcenter.tripview.BookingActionDialog (HelpCenterTripBookingBottomSheet.kt:70)");
            }
            interfaceC3048aMo12172C.mo12271u(-1797120608);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AndroidDialog_androidKt.m15483a(function0, new C3632f(true, true, false), C76975c.m241308e(911489264, true, new a(function0, list, (InterfaceC53449i1) objMo12199O, interfaceC43220i, function03), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57114y.m178008f(list, interfaceC43220i, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final BookingActionInfo m178006d(InterfaceC53449i1<BookingActionInfo> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: e */
    public static final void m178007e(InterfaceC53449i1<BookingActionInfo> interfaceC53449i1, BookingActionInfo bookingActionInfo) {
        interfaceC53449i1.setValue(bookingActionInfo);
    }

    /* renamed from: f */
    public static final Unit m178008f(List list, InterfaceC43220i interfaceC43220i, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178005c(list, interfaceC43220i, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m178009g(@NotNull final HelpCenterBookingViewQuery.TripBooking tripBookingData, @NotNull InterfaceC43220i actionHandler, @NotNull Function0<? extends InterfaceC53449i1<Boolean>> isVAEnabled, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        final Function0<? extends InterfaceC53449i1<Boolean>> function02;
        final InterfaceC43220i interfaceC43220i;
        Intrinsics.checkNotNullParameter(tripBookingData, "tripBookingData");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(isVAEnabled, "isVAEnabled");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-14463782);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripBookingData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isVAEnabled) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
            function02 = isVAEnabled;
            interfaceC43220i = actionHandler;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-14463782, i15, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingBottomSheet (HelpCenterTripBookingBottomSheet.kt:37)");
            }
            List<BookingActionInfo> listM178013k = m178013k(tripBookingData);
            if (listM178013k.isEmpty()) {
                function0 = onDismiss;
                function02 = isVAEnabled;
                interfaceC43220i = actionHandler;
            } else {
                m178005c(listM178013k, actionHandler, onDismiss, isVAEnabled, interfaceC3048aMo12172C, (i15 & 112) | ((i15 >> 3) & 896) | ((i15 << 3) & 7168));
                interfaceC43220i = actionHandler;
                function0 = onDismiss;
                function02 = isVAEnabled;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57114y.m178010h(tripBookingData, interfaceC43220i, function02, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m178010h(HelpCenterBookingViewQuery.TripBooking tripBooking, InterfaceC43220i interfaceC43220i, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178009g(tripBooking, interfaceC43220i, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final List<BookingActionInfo> m178013k(HelpCenterBookingViewQuery.TripBooking tripBooking) {
        List<BookingDetailFragment.BookingAction> listM142782a;
        List<BookingDetailFragment.BookingAction> listM0;
        BookingActionFragment.Name name;
        BookingDetailFragment bookingDetailFragment = tripBooking.getBookingDetailFragment();
        ArrayList arrayList = null;
        if (bookingDetailFragment != null && (listM142782a = bookingDetailFragment.m142782a()) != null && (listM0 = CollectionsKt.m123343m0(listM142782a, 2)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (BookingDetailFragment.BookingAction bookingAction : listM0) {
                BookingActionFragment bookingActionFragment = bookingAction.getBookingActionFragment();
                String primary = (bookingActionFragment == null || (name = bookingActionFragment.getName()) == null) ? null : name.getPrimary();
                BookingActionFragment bookingActionFragment2 = bookingAction.getBookingActionFragment();
                String payload = bookingActionFragment2 != null ? bookingActionFragment2.getPayload() : null;
                BookingActionFragment bookingActionFragment3 = bookingAction.getBookingActionFragment();
                BookingActionInfo bookingActionInfo = (primary == null || payload == null) ? null : new BookingActionInfo(primary, payload, bookingActionFragment3 != null ? bookingActionFragment3.getVaText() : null);
                if (bookingActionInfo != null) {
                    arrayList2.add(bookingActionInfo);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }
}
