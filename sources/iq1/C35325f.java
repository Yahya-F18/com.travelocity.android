package iq1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import java.util.Locale;
import ke.Mark;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;

/* compiled from: EGDSStandardBadge.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0004*\u00020\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/r7;", "data", "Lvb3/b;", "sizeOverride", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lge/r7;Lvb3/b;Landroidx/compose/runtime/a;II)V", "Lwc3/b;", "h", "(Lge/r7;Landroidx/compose/runtime/a;I)Lwc3/b;", "Lvb3/i;", "g", "(Lge/r7;)Lvb3/i;", PhoneLaunchActivity.TAG, "(Lge/r7;)Lvb3/b;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iq1.f */
/* loaded from: classes18.dex */
public final class C35325f {
    /* renamed from: c */
    public static final void m105605c(Modifier modifier, @NotNull final EgdsStandardBadge data, EnumC77608b enumC77608b, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final EnumC77608b enumC77608b2;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1293315667);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC77608b) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            enumC77608b2 = enumC77608b;
        } else {
            final Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            final EnumC77608b enumC77608b3 = i18 != 0 ? null : enumC77608b;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1293315667, i16, -1, "com.eg.shareduicomponents.common.composable.egds.badge.EGDSStandardBadge (EGDSStandardBadge.kt:27)");
            }
            if (data.getText() == null && data.getGraphic() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq1.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35325f.m105606d(modifier3, data, enumC77608b3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier4 = modifier3;
            EnumC77608b enumC77608b4 = enumC77608b3;
            C7810a.m32195a(new AbstractC77610d.Standard(m105609g(data), enumC77608b4 == null ? m105608f(data) : enumC77608b4), C3519q2.m15206a(modifier4, "EGDSStandardBadge"), data.getText(), m105610h(data, interfaceC3048aMo12172C, (i16 >> 3) & 14), data.getAccessibility(), interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | (AbstractC79166b.f326105c << 9), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            enumC77608b2 = enumC77608b4;
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: iq1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35325f.m105607e(modifier2, data, enumC77608b2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m105606d(Modifier modifier, EgdsStandardBadge egdsStandardBadge, EnumC77608b enumC77608b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105605c(modifier, egdsStandardBadge, enumC77608b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m105607e(Modifier modifier, EgdsStandardBadge egdsStandardBadge, EnumC77608b enumC77608b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105605c(modifier, egdsStandardBadge, enumC77608b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final EnumC77608b m105608f(@NotNull EgdsStandardBadge egdsStandardBadge) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(egdsStandardBadge, "<this>");
        String size = egdsStandardBadge.getSize();
        if (size != null) {
            lowerCase = size.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return Intrinsics.m123810e(lowerCase, "small") ? EnumC77608b.f316456j : Intrinsics.m123810e(lowerCase, "large") ? EnumC77608b.f316457k : EnumC77608b.f316457k;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: g */
    public static final EnumC77615i m105609g(@NotNull EgdsStandardBadge egdsStandardBadge) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(egdsStandardBadge, "<this>");
        String theme = egdsStandardBadge.getTheme();
        if (theme != null) {
            lowerCase = theme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1753782501:
                    if (lowerCase.equals("deal-member")) {
                        return EnumC77615i.f316548i;
                    }
                    break;
                case -290659282:
                    if (lowerCase.equals("featured")) {
                        return EnumC77615i.f316547h;
                    }
                    break;
                case 3237038:
                    if (lowerCase.equals("info")) {
                        return EnumC77615i.f316546g;
                    }
                    break;
                case 93997959:
                    if (lowerCase.equals("brand")) {
                        return EnumC77615i.f316548i;
                    }
                    break;
                case 438287734:
                    if (lowerCase.equals("deal-generic")) {
                        return EnumC77615i.f316550k;
                    }
                    break;
                case 747805177:
                    if (lowerCase.equals("positive")) {
                        return EnumC77615i.f316550k;
                    }
                    break;
                case 1124446108:
                    if (lowerCase.equals("warning")) {
                        return EnumC77615i.f316549j;
                    }
                    break;
                case 1189352828:
                    if (lowerCase.equals("emphasis")) {
                        return EnumC77615i.f316545f;
                    }
                    break;
                case 1312628413:
                    if (lowerCase.equals("standard")) {
                        return EnumC77615i.f316544e;
                    }
                    break;
            }
        }
        return EnumC77615i.f316544e;
    }

    /* renamed from: h */
    public static final AbstractC79166b m105610h(@NotNull EgdsStandardBadge egdsStandardBadge, InterfaceC3048a interfaceC3048a, int i14) {
        EgdsStandardBadge.OnIcon onIcon;
        Icon icon;
        EgdsStandardBadge.OnIcon onIcon2;
        Icon icon2;
        EgdsStandardBadge.OnMark onMark;
        Mark mark;
        EgdsStandardBadge.OnMark onMark2;
        Mark mark2;
        Intrinsics.checkNotNullParameter(egdsStandardBadge, "<this>");
        interfaceC3048a.mo12271u(783541560);
        if (C3049b.m12463J()) {
            C3049b.m12472S(783541560, i14, -1, "com.eg.shareduicomponents.common.composable.egds.badge.getGraphicResource (EGDSStandardBadge.kt:48)");
        }
        EgdsStandardBadge.Graphic graphic = egdsStandardBadge.getGraphic();
        AbstractC79166b aVar = null;
        description = null;
        description = null;
        String description = null;
        aVar = null;
        description = null;
        description = null;
        String description2 = null;
        aVar = null;
        if ((graphic != null ? graphic.getOnMark() : null) != null) {
            interfaceC3048a.mo12271u(1048050116);
            EgdsStandardBadge.Graphic graphic2 = egdsStandardBadge.getGraphic();
            String token = (graphic2 == null || (onMark2 = graphic2.getOnMark()) == null || (mark2 = onMark2.getMark()) == null) ? null : mark2.getToken();
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, CarConstants.KEY_MARK, interfaceC3048a, 48, 0);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                EgdsStandardBadge.Graphic graphic3 = egdsStandardBadge.getGraphic();
                if (graphic3 != null && (onMark = graphic3.getOnMark()) != null && (mark = onMark.getMark()) != null) {
                    description = mark.getDescription();
                }
                aVar = new AbstractC79166b.b(iIntValue, description);
            }
            interfaceC3048a.mo12262r();
        } else {
            EgdsStandardBadge.Graphic graphic4 = egdsStandardBadge.getGraphic();
            if ((graphic4 != null ? graphic4.getOnIcon() : null) != null) {
                interfaceC3048a.mo12271u(1048358287);
                EgdsStandardBadge.Graphic graphic5 = egdsStandardBadge.getGraphic();
                String token2 = (graphic5 == null || (onIcon2 = graphic5.getOnIcon()) == null || (icon2 = onIcon2.getIcon()) == null) ? null : icon2.getToken();
                Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048a, 0, 1);
                if (numM195972m2 != null) {
                    int iIntValue2 = numM195972m2.intValue();
                    EgdsStandardBadge.Graphic graphic6 = egdsStandardBadge.getGraphic();
                    if (graphic6 != null && (onIcon = graphic6.getOnIcon()) != null && (icon = onIcon.getIcon()) != null) {
                        description2 = icon.getDescription();
                    }
                    aVar = new AbstractC79166b.a(iIntValue2, null, description2, 2, null);
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1048619524);
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
