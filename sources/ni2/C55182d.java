package ni2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.o12;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import sy.LodgingDialogTriggerMessage;
import xc3.EnumC82459c;
import xc3.EnumC82460d;

/* compiled from: LodgingDialogTriggerMessage.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lsy/y5;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "moreInfoClickListener", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/y5;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lmd0/o12;", "Lxc3/d;", PhoneLaunchActivity.TAG, "(Lmd0/o12;)Lxc3/d;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ni2.d */
/* loaded from: classes18.dex */
public final class C55182d {

    /* compiled from: LodgingDialogTriggerMessage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni2.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f218454a;

        static {
            int[] iArr = new int[o12.values().length];
            try {
                iArr[o12.f196745g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o12.f196747i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f218454a = iArr;
        }
    }

    /* renamed from: c */
    public static final void m171746c(@NotNull final LodgingDialogTriggerMessage data, @NotNull final Modifier modifier, @NotNull final Function0<Unit> moreInfoClickListener, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(moreInfoClickListener, "moreInfoClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1926332244);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(moreInfoClickListener) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1926332244, i15, -1, "com.eg.shareduicomponents.messages.LodgingDialogTriggerMessage (LodgingDialogTriggerMessage.kt:21)");
            }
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
            String value = data.getValue();
            EnumC82460d enumC82460dM171749f = m171749f(data.getTheme());
            EnumC82459c enumC82459c = EnumC82459c.f340385f;
            boolean z14 = data.getTheme() == o12.f196748j;
            interfaceC3048aMo12172C.mo12271u(1087228927);
            boolean z15 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ni2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55182d.m171747d(moreInfoClickListener);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18435i0.m46004a(modifier, value, null, enumC82460dM171749f, enumC82459c, z14, (Function0) objMo12199O, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 24576, 4);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            String secondaryValue = data.getSecondaryValue();
            interfaceC3048aMo12172C.mo12271u(1087231654);
            if (secondaryValue != null) {
                C18400a1.m45685a(FocusableKt.m6657c(companion, false, null, 3, null), new EGDSTypographyAttributes(secondaryValue, null, true, null, null, 0, 58, null), AbstractC52077e.q.f208310b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.q.f208319k << 6), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ni2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55182d.m171748e(data, modifier, moreInfoClickListener, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m171747d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m171748e(LodgingDialogTriggerMessage lodgingDialogTriggerMessage, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171746c(lodgingDialogTriggerMessage, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final EnumC82460d m171749f(o12 o12Var) {
        int i14 = o12Var == null ? -1 : a.f218454a[o12Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC82460d.f340391e : EnumC82460d.f340393g : EnumC82460d.f340394h;
    }
}
