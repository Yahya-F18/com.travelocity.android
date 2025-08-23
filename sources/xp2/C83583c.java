package xp2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gb3.C29275d;
import gb3.C29279h;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import uo2.C76118a;

/* compiled from: SearchFormToolbar.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"", "title", "Lkotlin/Function0;", "", "onNavigationItemClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lnd3/t;", "iconType", "iconContentDescription", "d", "(Ljava/lang/String;Lnd3/t;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xp2.c */
/* loaded from: classes2.dex */
public final class C83583c {
    /* renamed from: c */
    public static final void m263444c(@NotNull String title, @NotNull Function0<Unit> onNavigationItemClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        final String str;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onNavigationItemClick, "onNavigationItemClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1092924171);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNavigationItemClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = title;
            function0 = onNavigationItemClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1092924171, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.toolbar.SearchFormToolbar (SearchFormToolbar.kt:28)");
            }
            if (C76118a.m238294g(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(672371718);
                C29279h.m87161b(new AbstractC54976y.a(C76118a.m238292e(interfaceC3048aMo12172C, 0)), EnumC54971t.f217475e, onNavigationItemClick, C3519q2.m15206a(Modifier.INSTANCE, "SearchFormEGDSTeamToolbar"), title, null, null, true, PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, null, null, null, null, interfaceC3048aMo12172C, 113249328 | AbstractC54976y.a.f217507d | ((i15 << 3) & 896) | ((i15 << 12) & 57344), 0, 7776);
                interfaceC3048aMo12172C.mo12262r();
                str = title;
                function0 = onNavigationItemClick;
            } else {
                interfaceC3048aMo12172C.mo12271u(672850420);
                function0 = onNavigationItemClick;
                str = title;
                C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217496e, new EGDSToolBarNavigationItem(EnumC54971t.f217475e, null, true, PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, onNavigationItemClick, 2, null), new EGDSToolBarTitleItem(title, null, null, 6, null), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "SearchFormToolbar"), null, interfaceC3048aMo12172C, 48, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xp2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83583c.m263446e(str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263445d(@org.jetbrains.annotations.NotNull final java.lang.String r17, nd3.EnumC54971t r18, java.lang.String r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xp2.C83583c.m263445d(java.lang.String, nd3.t, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m263446e(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263444c(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m263447f(String str, EnumC54971t enumC54971t, String str2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263445d(str, enumC54971t, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
