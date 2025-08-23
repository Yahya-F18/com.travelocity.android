package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expedia.destination.navigation.ScreenKt;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21643f;
import ez1.WishlistErrorDialog;
import ge.EgdsHeading;
import hz1.C33410a;
import kotlin.AbstractC27767l2;
import kotlin.C27763k2;
import kotlin.C35820h0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ma.AbstractC46506w0;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.ContextInput;
import md0.IdentityInput;
import md0.bm2;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p484on.WishlistWizardTypeaheadQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import p727x4.C81550a;
import p727x4.C81552c;
import qq1.C62931l;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import za3.C87006f;

/* compiled from: WishlistWizardScreen.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ac\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0013\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aC\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a)\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a7\u0010%\u001a\u00020\n2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "heading", "inputTitle", "buttonLabel", "clearString", "Lez1/n;", "dialogError", "Lkotlin/Function0;", "", "onDismissClick", "Lkotlin/Function1;", "onClickSaveToWishlist", "I", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lez1/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lhz1/a;", "wishListViewModel", "onClick", "q", "(Lez1/n;Lhz1/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "s", "(Lhz1/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "M", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "isEnabled", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "u", "(ZLjava/lang/String;Ljava/lang/String;Lhz1/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "D", "(Lhz1/a;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lon/a$c;", "state", "onSuccess", "B", "(Ln0/d3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "y", "(Lhz1/a;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iz1.h0 */
/* loaded from: classes18.dex */
public final class C35820h0 {

    /* compiled from: WishlistWizardScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: iz1.h0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f137077d;

        /* renamed from: e */
        public final /* synthetic */ WishlistErrorDialog f137078e;

        /* renamed from: f */
        public final /* synthetic */ C33410a f137079f;

        /* renamed from: g */
        public final /* synthetic */ String f137080g;

        /* renamed from: h */
        public final /* synthetic */ String f137081h;

        /* renamed from: i */
        public final /* synthetic */ String f137082i;

        /* renamed from: j */
        public final /* synthetic */ String f137083j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f137084k;

        /* compiled from: WishlistWizardScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: iz1.h0$a$a, reason: collision with other inner class name */
        public static final class C89820a implements Function3<WishlistWizardTypeaheadQuery.Data, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C33410a f137085d;

            /* renamed from: e */
            public final /* synthetic */ String f137086e;

            /* renamed from: f */
            public final /* synthetic */ String f137087f;

            /* renamed from: g */
            public final /* synthetic */ Modifier f137088g;

            /* renamed from: h */
            public final /* synthetic */ String f137089h;

            public C89820a(C33410a c33410a, String str, String str2, Modifier modifier, String str3) {
                this.f137085d = c33410a;
                this.f137086e = str;
                this.f137087f = str2;
                this.f137088g = modifier;
                this.f137089h = str3;
            }

            /* renamed from: a */
            public final void m107124a(WishlistWizardTypeaheadQuery.Data it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-937750414, i14, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.WishlistWizardScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WishlistWizardScreen.kt:111)");
                }
                this.f137085d.m98999v3(it);
                String str = this.f137086e;
                String str2 = this.f137087f;
                Modifier modifier = this.f137088g;
                C33410a c33410a = this.f137085d;
                String str3 = this.f137089h;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
                C35820h0.m107085M(str, str2, interfaceC3048a, 0);
                C2049t1.m7612a(C2043r1.m7574i(modifier, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                C35820h0.m107076D(c33410a, str3, modifier, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(WishlistWizardTypeaheadQuery.Data data, InterfaceC3048a interfaceC3048a, Integer num) {
                m107124a(data, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, WishlistErrorDialog wishlistErrorDialog, C33410a c33410a, String str, String str2, String str3, String str4, Function1<? super String, Unit> function1) {
            this.f137077d = modifier;
            this.f137078e = wishlistErrorDialog;
            this.f137079f = c33410a;
            this.f137080g = str;
            this.f137081h = str2;
            this.f137082i = str3;
            this.f137083j = str4;
            this.f137084k = function1;
        }

        /* renamed from: m */
        public static final Unit m107119m(C33410a c33410a) {
            c33410a.clear();
            c33410a.m98991k3().setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m107120n(C33410a c33410a) {
            c33410a.clear();
            c33410a.m98991k3().setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m107121r(C33410a c33410a, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c33410a.m98984B3(it);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final boolean m107122v(C33410a c33410a) {
            return c33410a.m99001x3().getValue().booleanValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m107123k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m107123k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1344795131, i14, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.WishlistWizardScreen.<anonymous> (WishlistWizardScreen.kt:87)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(this.f137077d, 0.0f, 1, null);
            WishlistErrorDialog wishlistErrorDialog = this.f137078e;
            final C33410a c33410a = this.f137079f;
            Modifier modifier = this.f137077d;
            String str = this.f137080g;
            String str2 = this.f137081h;
            String str3 = this.f137082i;
            String str4 = this.f137083j;
            Function1<String, Unit> function1 = this.f137084k;
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-1554630875);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c33410a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: iz1.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35820h0.a.m107119m(c33410a);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1554636539);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c33410a);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: iz1.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35820h0.a.m107120n(c33410a);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C35820h0.m107105q(wishlistErrorDialog, c33410a, function0, (Function0) objMo12199O2, interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48152F5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 8, null);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C35815f.m107070b(null, null, null, null, null, false, null, null, null, C76975c.m241308e(-937750414, true, new C89820a(c33410a, str, str2, modifier, str3), interfaceC3048a, 54), interfaceC3048a, 805306368, 511);
            C2049t1.m7612a(C2043r1.m7574i(modifier, c18518c.m48144E5(interfaceC3048a, i15)), interfaceC3048a, 0);
            AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(bm2.f188625k);
            interfaceC3048a.mo12271u(1966758269);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(c33410a);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: iz1.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35820h0.a.m107121r(c33410a, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function1 function12 = (Function1) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1966761154);
            boolean zMo12203Q4 = interfaceC3048a.mo12203Q(c33410a);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: iz1.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C35820h0.a.m107122v(c33410a));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C35811d.m107066b(null, presentM146518b, null, null, null, false, null, null, null, function12, (Function0) objMo12199O4, c33410a, interfaceC3048a, 0, 0, 509);
            interfaceC3048a.mo12244l();
            Modifier modifierMo7508d = c2024l.mo7508d(C1998d1.m7352o(modifier, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 2, null), companion.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            C35820h0.m107107s(c33410a, str4, function1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m107073A(C33410a c33410a, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m107113y(c33410a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m107074B(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<WishlistWizardTypeaheadQuery.Data>> state, @NotNull final Function3<? super WishlistWizardTypeaheadQuery.Data, ? super InterfaceC3048a, ? super Integer, Unit> onSuccess, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(549897626);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSuccess) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(549897626, i15, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.TypeaheadComponentBlock (WishlistWizardScreen.kt:283)");
            }
            AbstractC76863d<WishlistWizardTypeaheadQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(356182544);
                onSuccess.invoke(((AbstractC76863d.Success) value).mo240752a(), interfaceC3048aMo12172C, Integer.valueOf(i15 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(356269468);
                C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-1512532732);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(356401187);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35820h0.m107075C(state, onSuccess, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m107075C(InterfaceC53426d3 interfaceC53426d3, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107074B(interfaceC53426d3, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107076D(@org.jetbrains.annotations.NotNull final hz1.C33410a r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C35820h0.m107076D(hz1.a, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m107077E(C33410a c33410a) {
        c33410a.m98987E3();
        c33410a.m99002y3();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m107078F(C33410a c33410a) {
        c33410a.clear();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m107079G(C33410a c33410a) {
        c33410a.clear();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m107080H(C33410a c33410a, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m107076D(c33410a, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m107081I(Modifier modifier, @NotNull final String heading, @NotNull final String inputTitle, @NotNull final String buttonLabel, @NotNull final String clearString, @NotNull final WishlistErrorDialog dialogError, @NotNull final Function0<Unit> onDismissClick, @NotNull final Function1<? super String, Unit> onClickSaveToWishlist, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(inputTitle, "inputTitle");
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        Intrinsics.checkNotNullParameter(clearString, "clearString");
        Intrinsics.checkNotNullParameter(dialogError, "dialogError");
        Intrinsics.checkNotNullParameter(onDismissClick, "onDismissClick");
        Intrinsics.checkNotNullParameter(onClickSaveToWishlist, "onClickSaveToWishlist");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-605888299);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(heading) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(inputTitle) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(buttonLabel) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(clearString) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(dialogError) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismissClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClickSaveToWishlist) ? 8388608 : 4194304;
        }
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-605888299, i16, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.WishlistWizardScreen (WishlistWizardScreen.kt:69)");
            }
            interfaceC3048aMo12172C.mo12271u(1705823926);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: iz1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35820h0.m107082J((AbstractC78835a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(419377738);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            KClass kClassM123839c = Reflection.m123839c(C33410a.class);
            C78837c c78837c = new C78837c();
            c78837c.m247559a(Reflection.m123839c(C33410a.class), function1);
            int i18 = i16;
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(kClassM123839c, interfaceC4101i1M258235a, null, c78837c.m247560b(), interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            final C33410a c33410a = (C33410a) abstractC4086d1M258242e;
            c33410a.m98985C3(((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking());
            c33410a.m98998u3();
            m107113y(c33410a, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "wishlistWizardScreen");
            String strM223057b = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1705842391);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c33410a) | ((i18 & 3670016) == 1048576);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: iz1.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35820h0.m107083K(c33410a, onDismissClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C87006f.m273043a(modifierM15206a, null, onDismissClick, new AbstractC7990d.e("", function0, strM223057b, null, null, null, false, C76975c.m241308e(1344795131, true, new a(modifier5, dialogError, c33410a, heading, inputTitle, clearString, buttonLabel, onClickSaveToWishlist), interfaceC3048aMo12172C, 54), 56, null), false, interfaceC3048a2, ((i18 >> 12) & 896) | 24582 | (AbstractC7990d.e.f41035o << 9), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35820h0.m107084L(modifier3, heading, inputTitle, buttonLabel, clearString, dialogError, onDismissClick, onClickSaveToWishlist, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final C33410a m107082J(AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C33410a();
    }

    /* renamed from: K */
    public static final Unit m107083K(C33410a c33410a, Function0 function0) {
        c33410a.clear();
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m107084L(Modifier modifier, String str, String str2, String str3, String str4, WishlistErrorDialog wishlistErrorDialog, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m107081I(modifier, str, str2, str3, str4, wishlistErrorDialog, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m107085M(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1411145783);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1411145783, i15, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.WizardScreenHeading (WishlistWizardScreen.kt:194)");
            }
            C62931l.m195906b(null, new EgdsHeading(str, um0.f202302i), null, null, 0, interfaceC3048aMo12172C, 0, 29);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(str2, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35820h0.m107086N(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m107086N(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107085M(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m107105q(@NotNull final WishlistErrorDialog dialogError, @NotNull final C33410a wishListViewModel, @NotNull final Function0<Unit> onClick, @NotNull Function0<Unit> onDismissClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(dialogError, "dialogError");
        Intrinsics.checkNotNullParameter(wishListViewModel, "wishListViewModel");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onDismissClick, "onDismissClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2070636200);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogError) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishListViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissClick) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismissClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2070636200, i15, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.NoSearchesDialog (WishlistWizardScreen.kt:157)");
            }
            if (wishListViewModel.m98991k3().getValue().booleanValue()) {
                C18450q.m46267d(dialogError.getHeading(), dialogError.getParagraph(), EnumC46643c.f187444e, new EGDSDialogButtonAttributes[]{new EGDSDialogButtonAttributes(dialogError.getLabel(), false, onClick)}, onDismissClick, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384 | ((i15 << 3) & 57344));
                function0 = onDismissClick;
            } else {
                function0 = onDismissClick;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35820h0.m107106r(dialogError, wishListViewModel, onClick, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m107106r(WishlistErrorDialog wishlistErrorDialog, C33410a c33410a, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107105q(wishlistErrorDialog, c33410a, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m107107s(C33410a c33410a, String str, Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C33410a c33410a2;
        final String str2;
        final Function1<? super String, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1765119318);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33410a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c33410a2 = c33410a;
            str2 = str;
            function12 = function1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1765119318, i15, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.SaveToButton (WishlistWizardScreen.kt:180)");
            }
            c33410a2 = c33410a;
            str2 = str;
            function12 = function1;
            m107109u(c33410a.m99000w3().getValue().booleanValue(), c33410a.m98992o3().getValue(), str2, c33410a2, function12, interfaceC3048aMo12172C, ((i15 << 3) & 896) | ((i15 << 9) & 7168) | ((i15 << 6) & 57344));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35820h0.m107108t(c33410a2, str2, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m107108t(C33410a c33410a, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107107s(c33410a, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m107109u(final boolean z14, @NotNull final String placeId, @NotNull final String buttonLabel, @NotNull final C33410a wishListViewModel, @NotNull final Function1<? super String, Unit> onClickSaveToWishlist, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        Intrinsics.checkNotNullParameter(wishListViewModel, "wishListViewModel");
        Intrinsics.checkNotNullParameter(onClickSaveToWishlist, "onClickSaveToWishlist");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-457842832);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(placeId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(buttonLabel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishListViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickSaveToWishlist) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-457842832, i15, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.SaveToWishlistButton (WishlistWizardScreen.kt:218)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(853484972);
            boolean z15 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: iz1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35820h0.m107112x(z14, (InterfaceC3247z0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM13758a = C3244y0.m13758a(modifierM7573h, (Function1) objMo12199O);
            int i16 = i15;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, buttonLabel, false, z14, false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(853495192);
            boolean zMo12203Q = ((i16 & 57344) == 16384) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(wishListViewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: iz1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35820h0.m107110v(onClickSaveToWishlist, placeId, wishListViewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM13758a, null, interfaceC3048a2, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35820h0.m107111w(z14, placeId, buttonLabel, wishListViewModel, onClickSaveToWishlist, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m107110v(Function1 function1, String str, C33410a c33410a) {
        function1.invoke(str);
        c33410a.m98986D3();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m107111w(boolean z14, String str, String str2, C33410a c33410a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107109u(z14, str, str2, c33410a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m107112x(boolean z14, InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo13162c(z14 ? 1.0f : 0.5f);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m107113y(@NotNull final C33410a wishListViewModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        Intrinsics.checkNotNullParameter(wishListViewModel, "wishListViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1793988213);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(wishListViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1793988213, i15, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.ShowTypeaheadBlock (WishlistWizardScreen.kt:302)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            IdentityInput identityInputM146515a = contextInputM209675E.m158964h().m146515a();
            interfaceC3048aMo12172C.mo12271u(353484214);
            if (wishListViewModel.m98994q3().getValue().booleanValue()) {
                Modifier modifierM15206a = C3519q2.m15206a(companion, "wishlistWizardTypeahead");
                interfaceC3048aMo12172C.mo12271u(353489783);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(wishListViewModel);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: iz1.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35820h0.m107114z(wishListViewModel, (AbstractC27767l2) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
                if (strM146515a == null) {
                    strM146515a = "";
                }
                String duaid = identityInputM146515a != null ? identityInputM146515a.getDuaid() : null;
                C27763k2.m82710u(modifierM15206a, function1, wishListViewModel.m98995r3(strM146515a, duaid != null ? duaid : "", contextInputM209675E.getSiteId(), contextInputM209675E.getLocale()), false, false, false, interfaceC3048aMo12172C, (TypeaheadData.f102669E << 6) | 3078, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35820h0.m107073A(wishListViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m107114z(C33410a c33410a, AbstractC27767l2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC27767l2.a) {
            c33410a.m99003z3(((AbstractC27767l2.a) it).getSelectedSuggestions());
            c33410a.m98988F3();
        } else if (it instanceof AbstractC27767l2.d) {
            c33410a.m98983A3();
            c33410a.m98989G3();
        }
        return Unit.f159932a;
    }
}
