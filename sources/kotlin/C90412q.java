package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.InterfaceC2265p0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2811s2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21574e;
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
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import pc3.EnumC59867a;

/* compiled from: ConversationErrorTopBar.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a1\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lkotlin/Function0;", "", "onClose", "Landroidx/compose/ui/Modifier;", "modifier", "", "isFullTakeOver", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hs1.q, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90412q {
    /* renamed from: d */
    public static final void m97708d(@NotNull final Function0<Unit> onClose, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-381288104);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(onClose) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-381288104, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.ConversationErrorTopBar (ConversationErrorTopBar.kt:25)");
            }
            m97710f(onClose, modifier, z14, interfaceC3048aMo12172C, i16 & 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90412q.m97709e(onClose, modifier2, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m97709e(Function0 function0, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97708d(function0, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m97710f(@NotNull final Function0<Unit> onClose, @NotNull final Modifier modifier, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(589173161);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onClose) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(589173161, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.ConversationErrorTopBarContent (ConversationErrorTopBar.kt:39)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(modifier, 0.0f, 1, null), C21574e.f74567a.m63399a(interfaceC3048aMo12172C, C21574e.f74568b).m11277c(), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            int i16 = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? C18515R.color.neutral__white : C18515R.color.brand__5;
            int i17 = z14 ? C18515R.drawable.icon__close : C18515R.drawable.icon__arrow_back;
            if (z14) {
                i16 = C18515R.color.light_1__secondary;
            }
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(988438373);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC2265p0 interfaceC2265p0M11179f = C2811s2.m11179f(false, C18518c.f60317a.m48295X4(interfaceC3048aMo12172C, C18518c.f60318b), 0L, 4, null);
            interfaceC3048aMo12172C.mo12271u(988445330);
            boolean z15 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function0() { // from class: hs1.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90412q.m97711g(onClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46500a(i17, enumC59867a, C3519q2.m15206a(C2258n.m8469b(companion2, interfaceC0016l, interfaceC2265p0M11179f, false, null, null, (Function0) objMo12199O2, 28, null), "NavigationCloseIcon"), null, Integer.valueOf(i16), interfaceC3048aMo12172C, 48, 8);
            C18452r.m46347a(C2043r1.m7573h(companion2, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90412q.m97712h(onClose, modifier, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m97711g(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m97712h(Function0 function0, Modifier modifier, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97710f(function0, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
