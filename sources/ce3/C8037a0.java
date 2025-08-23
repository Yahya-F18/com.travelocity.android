package ce3;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge3.EnumC29778b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71323b;
import p607t1.C71326e;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import vb3.EnumC77608b;
import wc3.AbstractC79166b;

/* compiled from: EGDSTeamUtilityStandardBadge.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\u001aE\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0012\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0017\u001a\u00020\t*\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a9\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010!\u001a\u00020\u000e*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lge3/b;", "type", "Landroidx/compose/ui/Modifier;", "modifier", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lwc3/b;", "graphicResource", "contentDesc", "", "e", "(Lge3/b;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lwc3/b;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ll2/v;", "labelLineHeight", "Ll2/h;", "iconSizing", "Ll2/d;", "density", "l", "(Landroidx/compose/ui/Modifier;JFLl2/d;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/o1;", "Lvb3/b;", "badgeSize", "j", "(Landroidx/compose/foundation/layout/o1;Lge3/b;Ljava/lang/String;Lvb3/b;Landroidx/compose/runtime/a;I)V", "badgeType", "", OTUXParamsKeys.OT_UX_ICON_COLOR, "h", "(Landroidx/compose/ui/Modifier;Lwc3/b;Lge3/b;ILjava/lang/String;Landroidx/compose/runtime/a;I)V", "", "n", "(Landroidx/compose/runtime/a;I)F", "m", "(JLl2/d;)F", "lodging_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ce3.a0 */
/* loaded from: classes8.dex */
public final class C8037a0 {

    /* compiled from: EGDSTeamUtilityStandardBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ce3.a0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41340a;

        static {
            int[] iArr = new int[EnumC77608b.values().length];
            try {
                iArr[EnumC77608b.f316457k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77608b.f316456j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f41340a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f3  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m33082e(@org.jetbrains.annotations.NotNull final ge3.EnumC29778b r30, androidx.compose.p019ui.Modifier r31, java.lang.String r32, wc3.AbstractC79166b r33, java.lang.String r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ce3.C8037a0.m33082e(ge3.b, androidx.compose.ui.Modifier, java.lang.String, wc3.b, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m33083f(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str != null) {
            C77035t.m241632d0(semantics, str);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m33084g(EnumC29778b enumC29778b, Modifier modifier, String str, AbstractC79166b abstractC79166b, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33082e(enumC29778b, modifier, str, abstractC79166b, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m33085h(final Modifier modifier, final AbstractC79166b abstractC79166b, EnumC29778b enumC29778b, final int i14, final String str, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        EnumC29778b enumC29778b2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-184899934);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC79166b) : interfaceC3048aMo12172C.mo12203Q(abstractC79166b) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            enumC29778b2 = enumC29778b;
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC29778b2) ? 256 : 128;
        } else {
            enumC29778b2 = enumC29778b;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-184899934, i16, -1, "com.expediagroup.egds.components.lodging.composables.IconOnlyBadge (EGDSTeamUtilityStandardBadge.kt:149)");
            }
            float fM33091n = m33091n(interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM6777c = C1882e.m6777c(C3519q2.m15206a(C2043r1.m7580o(modifier, C42759h.m134762p(c18518c.m48439q(interfaceC3048aMo12172C, i17) * fM33091n)), "standardIconOnlyBadge"), C71323b.m223039a(enumC29778b2.getTheme().getBackgroundColor(), interfaceC3048aMo12172C, 0), C2329e.m8720d(C42759h.m134762p(c18518c.m48415n(interfaceC3048aMo12172C, i17) * fM33091n)));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6777c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(abstractC79166b.getResource(), interfaceC3048aMo12172C, 0);
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7580o(Modifier.INSTANCE, C42759h.m134762p(c18518c.m48447r(interfaceC3048aMo12172C, i17) * fM33091n)), C71323b.m223039a(enumC29778b2.getTheme().getBackgroundColor(), interfaceC3048aMo12172C, 0), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(2011190244);
            long jM13138h = abstractC79166b instanceof AbstractC79166b.b ? Color.INSTANCE.m13138h() : C71323b.m223039a(i14, interfaceC3048aMo12172C, (i16 >> 9) & 14);
            interfaceC3048aMo12172C.mo12262r();
            C2801r1.m11139a(abstractC31158cM223049c, str, modifierM6778d, jM13138h, interfaceC3048aMo12172C, (i16 >> 9) & 112, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final EnumC29778b enumC29778b3 = enumC29778b2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ce3.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8037a0.m33086i(modifier, abstractC79166b, enumC29778b3, i14, str, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m33086i(Modifier modifier, AbstractC79166b abstractC79166b, EnumC29778b enumC29778b, int i14, String str, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33085h(modifier, abstractC79166b, enumC29778b, i14, str, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m33087j(final InterfaceC2035o1 interfaceC2035o1, final EnumC29778b enumC29778b, final String str, final EnumC77608b enumC77608b, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC29778b enumC29778b2;
        String str2;
        EnumC77608b enumC77608b2;
        TextStyle textStyleM32277c;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2108471314);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            enumC29778b2 = enumC29778b;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC29778b2) ? 32 : 16;
        } else {
            enumC29778b2 = enumC29778b;
        }
        if ((i14 & 384) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i14 & 3072) == 0) {
            enumC77608b2 = enumC77608b;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC77608b2) ? 2048 : 1024;
        } else {
            enumC77608b2 = enumC77608b;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2108471314, i15, -1, "com.expediagroup.egds.components.lodging.composables.StandardBadgeText (EGDSTeamUtilityStandardBadge.kt:127)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(interfaceC2035o1.mo7513c(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12806i()), "standardBadgeText");
            int i16 = a.f41340a[enumC77608b2.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(-1487465504);
                textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228496g(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048aMo12172C.mo12271u(-1487468008);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1487462624);
                textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228500i(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str2, modifierM15206a, C71323b.m223039a(enumC29778b2.getTheme().getTextColor(), interfaceC3048aMo12172C, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a2, (i15 >> 6) & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ce3.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8037a0.m33088k(interfaceC2035o1, enumC29778b, str, enumC77608b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m33088k(InterfaceC2035o1 interfaceC2035o1, EnumC29778b enumC29778b, String str, EnumC77608b enumC77608b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33087j(interfaceC2035o1, enumC29778b, str, enumC77608b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Modifier m33089l(Modifier modifier, long j14, float f14, InterfaceC42755d interfaceC42755d) {
        return C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(m33090m(j14, interfaceC42755d) - C42759h.m134762p(f14 / 2.0f)), 1, null);
    }

    /* renamed from: m */
    public static final float m33090m(long j14, InterfaceC42755d interfaceC42755d) {
        return interfaceC42755d.mo6766x(interfaceC42755d.mo6758X0(j14) / 2.0f);
    }

    /* renamed from: n */
    public static final float m33091n(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-35664175);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-35664175, i14, -1, "com.expediagroup.egds.components.lodging.composables.getSystemFontScale (EGDSTeamUtilityStandardBadge.kt:177)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }
}
