package com.expedia.cars.components;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.components.DealBadgeKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Locale;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C7404o;
import kotlin.C7412s;
import kotlin.FontWeight;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.wn3;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71323b;
import p607t1.C71327f;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: DealBadge.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u0016\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lmd0/wn3;", "theme", "", "traversalIndex", "", "DealBadge", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lmd0/wn3;FLandroidx/compose/runtime/a;II)V", "id", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/h;", "size", "description", "iconTestTag", "Icon-L_a4UPI", "(Ljava/lang/String;JLl2/h;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Icon", "Landroid/content/Context;", "context", "", "getIconId", "(Landroid/content/Context;Ljava/lang/String;)I", "Lcom/expedia/cars/components/BadgeColors;", "badgeColor", "(Lmd0/wn3;Landroidx/compose/runtime/a;I)Lcom/expedia/cars/components/BadgeColors;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DealBadgeKt {

    /* compiled from: DealBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.DealBadgeKt$DealBadge$1 */
    public static final class C132191 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ BadgeColors $badgeColor;
        final /* synthetic */ Icon $icon;
        final /* synthetic */ String $text;
        final /* synthetic */ float $traversalIndex;

        public C132191(Icon icon, float f14, BadgeColors badgeColors, String str) {
            this.$icon = icon;
            this.$traversalIndex = f14;
            this.$badgeColor = badgeColors;
            this.$text = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(float f14, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, f14);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(float f14, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, f14);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM7350m;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1065310734, i14, -1, "com.expedia.cars.components.DealBadge.<anonymous> (DealBadge.kt:57)");
            }
            if (this.$icon != null) {
                interfaceC3048a.mo12271u(-695279894);
                modifierM7350m = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.badge__spacing_inner_horiz, interfaceC3048a, 0), 0.0f, 2, null), CarsTestingTags.icon);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-695069311);
                modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.badge__spacing_inner_horiz, interfaceC3048a, 0), 0.0f, 2, null);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12271u(-299509678);
            boolean zMo12277w = interfaceC3048a.mo12277w(this.$traversalIndex);
            final float f14 = this.$traversalIndex;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.w5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DealBadgeKt.C132191.invoke$lambda$1$lambda$0(f14, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7350m, true, (Function1) objMo12199O);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Icon icon = this.$icon;
            BadgeColors badgeColors = this.$badgeColor;
            final float f15 = this.$traversalIndex;
            String str = this.$text;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-706693387);
            if (icon != null) {
                DealBadgeKt.m279954IconL_a4UPI(icon.getId(), badgeColors.m279948getTextColor0d7_KjU(), null, "", CarsTestingTags.icon, interfaceC3048a, 27648, 4);
            }
            interfaceC3048a.mo12262r();
            long jM279948getTextColor0d7_KjU = badgeColors.m279948getTextColor0d7_KjU();
            FontWeight fontWeight = new FontWeight(C71327f.m223052c(C18515R.integer.badge__large__font_weight, interfaceC3048a, 0));
            long jM134875e = C42774w.m134875e(C18518c.f60317a.m48431p(interfaceC3048a, C18518c.f60318b));
            AbstractC7402n abstractC7402nM31131a = C7404o.m31131a(C7412s.m31148b(C18515R.font.regular, null, 0, 0, 14, null));
            int iM99530f = C33519j.INSTANCE.m99530f();
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.badge__text__spacing_inner_left, interfaceC3048a, 0), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048a.mo12271u(-706664935);
            boolean zMo12277w2 = interfaceC3048a.mo12277w(f15);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12277w2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.x5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DealBadgeKt.C132191.invoke$lambda$5$lambda$4$lambda$3(f15, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C2711a4.m10603b(str, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null), jM279948getTextColor0d7_KjU, jM134875e, null, fontWeight, abstractC7402nM31131a, 0L, null, C33519j.m99518h(iM99530f), 0L, 0, false, 1, 0, null, null, interfaceC3048a, 0, 3072, 122256);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: DealBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[wn3.values().length];
            try {
                iArr[wn3.f205542i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wn3.f205543j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wn3.f205544k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wn3.f205545l.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[wn3.f205547n.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[wn3.f205556w.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[wn3.f205557x.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[wn3.f205554u.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[wn3.f205558y.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[wn3.f205559z.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[wn3.f205525B.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[wn3.f205526C.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[wn3.f205528E.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[wn3.f205530G.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[wn3.f205532I.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[wn3.f205533J.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[wn3.f205534K.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DealBadge(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, com.bex.graphqlmodels.egds.fragment.Icon r21, @org.jetbrains.annotations.NotNull final md0.wn3 r22, float r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.DealBadgeKt.DealBadge(androidx.compose.ui.Modifier, java.lang.String, com.bex.graphqlmodels.egds.fragment.Icon, md0.wn3, float, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DealBadge$lambda$0(Modifier modifier, String str, Icon icon, wn3 wn3Var, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        DealBadge(modifier, str, icon, wn3Var, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: Icon-L_a4UPI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279954IconL_a4UPI(@org.jetbrains.annotations.NotNull final java.lang.String r14, final long r15, p396l2.C42759h r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, java.lang.String r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.DealBadgeKt.m279954IconL_a4UPI(java.lang.String, long, l2.h, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Icon_L_a4UPI$lambda$2$lambda$1(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Icon_L_a4UPI$lambda$3(String str, long j14, C42759h c42759h, String str2, String str3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279954IconL_a4UPI(str, j14, c42759h, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final BadgeColors badgeColor(wn3 wn3Var, InterfaceC3048a interfaceC3048a, int i14) {
        BadgeColors badgeColors;
        interfaceC3048a.mo12271u(1506364649);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1506364649, i14, -1, "com.expedia.cars.components.badgeColor (DealBadge.kt:136)");
        }
        BadgeColors badgeColors2 = new BadgeColors(C71323b.m223039a(C18515R.color.badge__deal__generic__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__deal__generic__background_color, interfaceC3048a, 0), null);
        switch (wn3Var != null ? WhenMappings.$EnumSwitchMapping$0[wn3Var.ordinal()] : -1) {
            case 1:
                interfaceC3048a.mo12271u(1053509779);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__deal__add_on__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__deal__add_on__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 2:
                interfaceC3048a.mo12271u(1053519285);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__deal__bundled__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__deal__bundled__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 3:
                interfaceC3048a.mo12271u(1053528257);
                interfaceC3048a.mo12262r();
                break;
            case 4:
                interfaceC3048a.mo12271u(1053531219);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__deal__member__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__deal__member__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 5:
                interfaceC3048a.mo12271u(1053540825);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__family_friendly__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__family_friendly__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 6:
                interfaceC3048a.mo12271u(1053550687);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__loyalty__high_tier__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__loyalty__high_tier__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 7:
            case 8:
                interfaceC3048a.mo12271u(-1699310259);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__loyalty__low_tier__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__loyalty__low_tier__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 9:
                interfaceC3048a.mo12271u(1053572995);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__loyalty__middle_tier__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__loyalty__middle_tier__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 10:
                interfaceC3048a.mo12271u(1053582995);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__notification__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__notification__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 11:
                interfaceC3048a.mo12271u(1053592261);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__saved__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__saved__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 12:
                interfaceC3048a.mo12271u(1053601229);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__sponsored__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__sponsored__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 13:
                interfaceC3048a.mo12271u(1053610377);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__success__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__success__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 14:
                interfaceC3048a.mo12271u(1053619639);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__supplier_promo__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__supplier_promo__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 15:
                interfaceC3048a.mo12271u(1053629063);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__viewed__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__viewed__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 16:
                interfaceC3048a.mo12271u(1053637889);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__vip__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__vip__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            case 17:
                interfaceC3048a.mo12271u(1053646767);
                badgeColors = new BadgeColors(C71323b.m223039a(C18515R.color.badge__vip_access__text_color, interfaceC3048a, 0), C71323b.m223039a(C18515R.color.badge__vip_access__background_color, interfaceC3048a, 0), null);
                interfaceC3048a.mo12262r();
                badgeColors2 = badgeColors;
                break;
            default:
                interfaceC3048a.mo12271u(1053654241);
                interfaceC3048a.mo12262r();
                break;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return badgeColors2;
    }

    public static final int getIconId(@NotNull Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return C18515R.drawable.icon__info;
        }
        Resources resources = context.getResources();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int identifier = resources.getIdentifier("icon__" + lowerCase, CarConstants.KEY_DRAWABLE, context.getPackageName());
        return identifier != 0 ? identifier : C18515R.drawable.icon__info;
    }
}
