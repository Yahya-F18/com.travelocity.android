package kotlin;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.InterfaceC2265p0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.material.C2811s2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import pc3.EnumC59867a;
import qr1.C62963h;
import qs1.AbstractC62997f;
import qs1.GroupChatActionIconModel;
import qs1.InterfaceC63011t;

/* compiled from: ConversationGroupChatTopBar.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u001aC\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0014\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lqs1/f$a;", "model", "Lkotlin/Function1;", "Lqs1/t;", "", "onActionClick", "Lkotlin/Function0;", "onBackClick", "Landroidx/compose/ui/Modifier;", "modifier", PhoneLaunchActivity.TAG, "(Lqs1/f$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "groupName", "participants", "l", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lqs1/s;", "actions", "i", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "type", "", "n", "(Lqs1/t;)I", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hs1.w */
/* loaded from: classes18.dex */
public final class C32933w {
    /* JADX WARN: Removed duplicated region for block: B:100:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0232  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97718f(@org.jetbrains.annotations.NotNull final qs1.AbstractC62997f.a r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super qs1.InterfaceC63011t, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.p019ui.Modifier r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32933w.m97718f(qs1.f$a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m97719g(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m97720h(AbstractC62997f.a aVar, Function1 function1, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97718f(aVar, function1, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m97721i(final List<GroupChatActionIconModel> list, final Function1<? super InterfaceC63011t, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2087019374);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        int i16 = 32;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i17 = i15;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2087019374, i17, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.GroupChatActions (ConversationGroupChatTopBar.kt:131)");
            }
            int size = list.size();
            int i18 = 0;
            while (i18 < size) {
                final GroupChatActionIconModel groupChatActionIconModel = list.get(i18);
                int iM195970k = C62963h.m195970k(groupChatActionIconModel.getIconId(), null, m97726n(groupChatActionIconModel.getType()), interfaceC3048aMo12172C, 0, 1);
                EnumC59867a enumC59867a = EnumC59867a.f237977h;
                int i19 = C18515R.color.light_1__secondary;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC0016l interfaceC0016lM16a = C0015k.m16a();
                C18518c c18518c = C18518c.f60317a;
                int i24 = C18518c.f60318b;
                InterfaceC2265p0 interfaceC2265p0M11179f = C2811s2.m11179f(false, c18518c.m48295X4(interfaceC3048aMo12172C, i24), 0L, 4, null);
                interfaceC3048aMo12172C.mo12271u(-675905677);
                boolean zMo12203Q = ((i17 & 112) == i16) | interfaceC3048aMo12172C.mo12203Q(groupChatActionIconModel);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hs1.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32933w.m97722j(function1, groupChatActionIconModel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8469b(companion, interfaceC0016lM16a, interfaceC2265p0M11179f, false, null, null, (Function0) objMo12199O, 28, null), "ConversationGroupChatAddIcon");
                if (i18 > 0) {
                    interfaceC3048aMo12172C.mo12271u(-675900873);
                    fM48461s5 = c18518c.m48136D5(interfaceC3048aMo12172C, i24);
                } else {
                    interfaceC3048aMo12172C.mo12271u(-675900041);
                    fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i24);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18470y.m46500a(iM195970k, enumC59867a, C1998d1.m7352o(modifierM15206a, fM48461s5, 0.0f, 0.0f, 0.0f, 14, null), null, Integer.valueOf(i19), interfaceC3048a2, 48, 8);
                interfaceC3048aMo12172C = interfaceC3048a2;
                i18++;
                i16 = 32;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32933w.m97723k(list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m97722j(Function1 function1, GroupChatActionIconModel groupChatActionIconModel) {
        function1.invoke(groupChatActionIconModel.getType());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m97723k(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97721i(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97724l(final java.lang.String r35, final java.lang.String r36, androidx.compose.p019ui.Modifier r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32933w.m97724l(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m97725m(String str, String str2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97724l(str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final int m97726n(InterfaceC63011t interfaceC63011t) {
        if (interfaceC63011t instanceof InterfaceC63011t.CreateTripInvite) {
            return C18515R.drawable.icon__person_add;
        }
        if (interfaceC63011t instanceof InterfaceC63011t.TripBoardNavigation) {
            return C18515R.drawable.icon__work;
        }
        return -1;
    }
}
