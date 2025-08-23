package sy2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.shareduicomponents.virtualAgent.C9484R;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import vx2.C78532p0;
import vx2.ErrorOverlayData;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import za3.C87006f;

/* compiled from: VacErrorOverlay.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", IconElement.JSON_PROPERTY_ICON, "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onDismiss", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "m", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "i", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "errorTitle", "errorDescription", "k", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "isOffline", "Lvx2/v;", "o", "(ZLandroidx/compose/runtime/a;I)Lvx2/v;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sy2.j */
/* loaded from: classes2.dex */
public final class C71231j {

    /* compiled from: VacErrorOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy2.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f285406d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f285407e;

        public a(String str, Function0<Unit> function0) {
            this.f285406d = str;
            this.f285407e = function0;
        }

        /* renamed from: a */
        public final void m222866a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2111599434, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.errorview.VacErrorOverlay.<anonymous> (VacErrorOverlay.kt:54)");
            }
            C71231j.m222863m(null, this.f285406d, this.f285407e, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m222866a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy2.j$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f285408d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3673l0 c3673l0) {
            super(1);
            this.f285408d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f285408d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sy2.j$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f285409d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f285410e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f285411f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f285412g;

        /* renamed from: h */
        public final /* synthetic */ String f285413h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Function0 function02, String str) {
            super(2);
            this.f285410e = constraintLayoutScope;
            this.f285411f = function0;
            this.f285412g = function02;
            this.f285413h = str;
            this.f285409d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f285410e.getHelpersHashCode();
            this.f285410e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f285410e;
            interfaceC3048a.mo12271u(700683686);
            C3662g c3662gM15583a = constraintLayoutScope.m15582q().m15583a();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__close, null, 2, null), null, false, false, false, "Close Chat", 60, null);
            Function0 function0 = this.f285412g;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7348k = C1998d1.m7348k(companion, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12271u(1685185859);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = d.f285414d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, constraintLayoutScope.m15580o(modifierM7348k, c3662gM15583a, (Function1) objMo12199O), null, interfaceC3048a, 0, 8);
            C71231j.m222859i(this.f285413h, companion, interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            if (this.f285410e.getHelpersHashCode() != helpersHashCode) {
                this.f285411f.invoke();
            }
        }
    }

    /* compiled from: VacErrorOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy2.j$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final d f285414d = new d();

        /* renamed from: a */
        public final void m222867a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m222867a(c3660f);
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m222856f(@NotNull final String icon, Modifier modifier, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1041819276);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(icon) ? 4 : 2) | i14;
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1041819276, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.errorview.VacErrorOverlay (VacErrorOverlay.kt:49)");
            }
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(2111599434, true, new a(icon, onDismiss), interfaceC3048aMo12172C, 54));
            interfaceC3048aMo12172C.mo12271u(293516379);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sy2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71231j.m222857g(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier3 = modifier;
            C87006f.m273043a(modifier3, null, (Function0) objMo12199O, cVar, true, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 24576 | (AbstractC7990d.c.f41033d << 9), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sy2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71231j.m222858h(icon, modifier2, onDismiss, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m222857g(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m222858h(String str, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m222856f(str, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m222859i(@org.jetbrains.annotations.NotNull final java.lang.String r29, androidx.compose.p019ui.Modifier r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sy2.C71231j.m222859i(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m222860j(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m222859i(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m222861k(String str, String str2, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final String str3;
        final String str4;
        final Modifier modifier2 = modifier;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1036257596);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            str4 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1036257596, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.errorview.VacErrorOverlayText (VacErrorOverlay.kt:145)");
            }
            C33519j.Companion companion = C33519j.INSTANCE;
            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, companion.m99525a(), null, 10, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(str, eVar, C1998d1.m7352o(modifier2, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 5, null), 0, 0, null, interfaceC3048a2, (i16 & 14) | (AbstractC52073a.e.f208129f << 3), 56);
            str3 = str;
            str4 = str2;
            C18465v0.m46468a(str4, new AbstractC52073a.c(null, null, companion.m99525a(), null, 11, null), modifier, 0, 0, null, interfaceC3048a2, ((i16 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3) | (i16 & 896), 56);
            modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sy2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71231j.m222862l(str3, str4, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m222862l(String str, String str2, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m222861k(str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m222863m(Modifier modifier, @NotNull final String icon, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1856697718);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(icon) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1856697718, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.errorview.VacFullScreenErrorView (VacErrorOverlay.kt:75)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(modifier, 0.0f, 1, null), "VacFullScreenErrorView");
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM15206a, false, new b(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new c(constraintLayoutScope, 0, pairM15574j.m122968b(), onDismiss, icon)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sy2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71231j.m222864n(modifier2, icon, onDismiss, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m222864n(Modifier modifier, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m222863m(modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final ErrorOverlayData m222865o(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Pair pairM122991a;
        interfaceC3048a.mo12271u(2095026769);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2095026769, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.errorview.getDefaultErrorData (VacErrorOverlay.kt:168)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1665882628);
            interfaceC3048a.mo12271u(885023669);
            C78532p0 c78532p0 = C78532p0.f321752a;
            String string = StringsKt.m130352t1(c78532p0.m246590o()).toString();
            if (string.length() == 0) {
                string = C71330i.m223057b(C9484R.string.banner_title, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            String string2 = StringsKt.m130352t1(c78532p0.m246576a()).toString();
            if (string2.length() == 0) {
                string2 = C71330i.m223057b(C9484R.string.banner_description, interfaceC3048a, 0);
            }
            pairM122991a = TuplesKt.m122991a(string, string2);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1666145818);
            interfaceC3048a.mo12271u(885032604);
            C78532p0 c78532p02 = C78532p0.f321752a;
            String string3 = StringsKt.m130352t1(c78532p02.m246598w()).toString();
            if (string3.length() == 0) {
                string3 = C71330i.m223057b(C9484R.string.error_overlay_title, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            String string4 = StringsKt.m130352t1(c78532p02.m246582g() + "\n" + c78532p02.m246583h()).toString();
            if (string4.length() == 0) {
                string4 = C71330i.m223057b(C9484R.string.error_chat_line1, interfaceC3048a, 0) + "\n" + C71330i.m223057b(C9484R.string.error_chat_line2, interfaceC3048a, 0);
            }
            pairM122991a = TuplesKt.m122991a(string3, string4);
            interfaceC3048a.mo12262r();
        }
        ErrorOverlayData errorOverlayData = new ErrorOverlayData((String) pairM122991a.m122967a(), (String) pairM122991a.m122968b());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return errorOverlayData;
    }
}
