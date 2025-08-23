package com.expedia.bookings.androidcommon.mojo.adapters.icon;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.utils.MojoUtilsKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import pc3.EnumC59868b;
import pc3.EnumC59869c;

/* compiled from: MJIconView.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/IconElement;", "model", "", "MJIconView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/IconElement;Landroidx/compose/runtime/a;I)V", "", "size", "Lpc3/a;", "getIconSize", "(Ljava/lang/String;)Lpc3/a;", "Lpc3/b;", "getEGDSIconSpotlightTheme", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/IconElement;)Lpc3/b;", "Lpc3/c;", "getEGDSIconTheme", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/IconElement;)Lpc3/c;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJIconViewKt {
    public static final void MJIconView(@NotNull final IconElement model, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1900381828);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(model) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1900381828, i15, -1, "com.expedia.bookings.androidcommon.mojo.adapters.icon.MJIconView (MJIconView.kt:26)");
            }
            String icon = model.getIcon();
            if (icon == null) {
                icon = "";
            }
            Integer numResolveIconToken = MojoUtilsKt.resolveIconToken(icon, interfaceC3048aMo12172C, 0);
            if (numResolveIconToken == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.icon.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MJIconViewKt.MJIconView$lambda$0(model, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final int iIntValue = numResolveIconToken.intValue();
            interfaceC3048aMo12172C.mo12271u(1383550054);
            if (model.getSpotlightTheme() != null) {
                String description = model.getDescription();
                C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, false, (description == null && (description = model.getIcon()) == null) ? "" : description, getEGDSIconSpotlightTheme(model), 2, null), null, interfaceC3048aMo12172C, 0, 2);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.icon.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MJIconViewKt.MJIconView$lambda$1(model, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1383560778);
            if (model.getSpotlightColor() != null) {
                long jResolveColorToken = MojoUtilsKt.resolveColorToken(model.getSpotlightColor(), interfaceC3048aMo12172C, 0);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C2774l3.m10993a(C2043r1.m7580o(Modifier.INSTANCE, c18518c.m48338d2(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48322b2(interfaceC3048aMo12172C, i16)), jResolveColorToken, 0L, null, 0.0f, C76975c.m241308e(169680054, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.icon.MJIconViewKt.MJIconView.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                        if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(169680054, i17, -1, "com.expedia.bookings.androidcommon.mojo.adapters.icon.MJIconView.<anonymous> (MJIconView.kt:46)");
                        }
                        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048a2, 0);
                        String color = model.getColor();
                        interfaceC3048a2.mo12271u(-1323415591);
                        Color colorM13116j = color == null ? null : Color.m13116j(MojoUtilsKt.resolveColorToken(model.getColor(), interfaceC3048a2, 0));
                        interfaceC3048a2.mo12262r();
                        interfaceC3048a2.mo12271u(-1323415942);
                        long jM47128P3 = colorM13116j == null ? C18516a.f60310a.m47128P3(interfaceC3048a2, C18516a.f60311b) : colorM13116j.getValue();
                        interfaceC3048a2.mo12262r();
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C18518c c18518c2 = C18518c.f60317a;
                        int i18 = C18518c.f60318b;
                        Modifier modifierM7580o = C2043r1.m7580o(C1998d1.m7348k(companion, c18518c2.m48346e2(interfaceC3048a2, i18)), c18518c2.m48330c2(interfaceC3048a2, i18));
                        String description2 = model.getDescription();
                        if (description2 == null && (description2 = model.getIcon()) == null) {
                            description2 = "";
                        }
                        C2801r1.m11139a(abstractC31158cM223049c, description2, modifierM7580o, jM47128P3, interfaceC3048a2, 0, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 56);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F3 != null) {
                    interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.icon.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MJIconViewKt.MJIconView$lambda$2(model, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1383586087);
            if (model.getColor() != null) {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                String color = model.getColor();
                interfaceC3048aMo12172C.mo12271u(1383589882);
                Color colorM13116j = color != null ? Color.m13116j(MojoUtilsKt.resolveColorToken(model.getColor(), interfaceC3048aMo12172C, 0)) : null;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1383589527);
                long jM47128P3 = colorM13116j == null ? C18516a.f60310a.m47128P3(interfaceC3048aMo12172C, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM7587v = C2043r1.m7587v(Modifier.INSTANCE, MojoUtilsKt.resolveSizeToken(model.getSize(), interfaceC3048aMo12172C, 0));
                String description2 = model.getDescription();
                if (description2 == null && (description2 = model.getIcon()) == null) {
                    description2 = "";
                }
                C2801r1.m11139a(abstractC31158cM223049c, description2, modifierM7587v, jM47128P3, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F4 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F4 != null) {
                    interfaceC53450i2Mo12181F4.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.icon.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MJIconViewKt.MJIconView$lambda$4(model, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC31158c abstractC31158cM223049c2 = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
            EnumC59867a iconSize = getIconSize(model.getSize());
            String description3 = model.getDescription();
            C18470y.m46501b(abstractC31158cM223049c2, iconSize, null, (description3 == null && (description3 = model.getIcon()) == null) ? "" : description3, getEGDSIconTheme(model), interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F5 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F5 != null) {
            interfaceC53450i2Mo12181F5.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.icon.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJIconViewKt.MJIconView$lambda$5(model, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJIconView$lambda$0(IconElement iconElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJIconView(iconElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJIconView$lambda$1(IconElement iconElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJIconView(iconElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJIconView$lambda$2(IconElement iconElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJIconView(iconElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJIconView$lambda$4(IconElement iconElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJIconView(iconElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJIconView$lambda$5(IconElement iconElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJIconView(iconElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final EnumC59868b getEGDSIconSpotlightTheme(IconElement iconElement) {
        String spotlightTheme = iconElement.getSpotlightTheme();
        if (spotlightTheme != null) {
            int iHashCode = spotlightTheme.hashCode();
            if (iHashCode != 3237038) {
                if (iHashCode != 747805177) {
                    if (iHashCode == 1124446108 && spotlightTheme.equals("warning")) {
                        return EnumC59868b.f237986h;
                    }
                } else if (spotlightTheme.equals("positive")) {
                    return EnumC59868b.f237985g;
                }
            } else if (spotlightTheme.equals("info")) {
                return EnumC59868b.f237984f;
            }
        }
        return EnumC59868b.f237987i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private static final EnumC59869c getEGDSIconTheme(IconElement iconElement) {
        String theme = iconElement.getTheme();
        if (theme != null) {
            switch (theme.hashCode()) {
                case -817598092:
                    if (theme.equals("secondary")) {
                        return EnumC59869c.f237998i;
                    }
                    break;
                case 747805177:
                    if (theme.equals("positive")) {
                        return EnumC59869c.f237995f;
                    }
                    break;
                case 921111605:
                    if (theme.equals("negative")) {
                        return EnumC59869c.f237996g;
                    }
                    break;
                case 1189352828:
                    if (theme.equals("emphasis")) {
                        return EnumC59869c.f237994e;
                    }
                    break;
                case 1959910192:
                    if (theme.equals("inverse")) {
                        return EnumC59869c.f237997h;
                    }
                    break;
            }
        }
        return EnumC59869c.f237993d;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private static final EnumC59867a getIconSize(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2108019678:
                    if (str.equals("sizing__4x")) {
                        return EnumC59867a.f237975f;
                    }
                    break;
                case -2108019554:
                    if (str.equals("sizing__8x")) {
                        return EnumC59867a.f237978i;
                    }
                    break;
                case -924105511:
                    if (str.equals("sizing__12x")) {
                        return EnumC59867a.f237979j;
                    }
                    break;
                case 388294325:
                    if (str.equals("sizing__4x__half")) {
                        return EnumC59867a.f237976g;
                    }
                    break;
            }
        }
        return EnumC59867a.f237977h;
    }
}
