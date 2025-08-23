package ig2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import gd3.EGDSIconSpotlightAttributes;
import ig2.C34387o;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jf2.C36589b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSCardContent;
import sy.LodgingCategorizedUnit;
import sy.PropertyInfoItem;
import sy.PropertyUnitCategorization;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wg2.AbstractC79450a;

/* compiled from: AllRoomsInclude.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a!\u0010\f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lsy/np$s;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "g", "(Lsy/np$s;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "e", "", "textToDisplay", "Lmd3/e;", "style", "i", "(Ljava/lang/String;Lmd3/e;Landroidx/compose/runtime/a;I)V", "", "Lsy/i4$c;", "o", "(Lsy/np$s;)Ljava/util/List;", "Lsy/np$h;", "Lsy/fl$b;", "q", "(Lsy/np$h;)Lsy/fl$b;", "Lsy/fl$a;", "p", "(Lsy/np$h;)Lsy/fl$a;", "Lsy/np$p;", "", "n", "(Lsy/np$p;)Ljava/util/Map;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.o */
/* loaded from: classes19.dex */
public final class C34387o {

    /* compiled from: AllRoomsInclude.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyUnitCategorization.IncludedPerks f130735d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f130736e;

        /* compiled from: AllRoomsInclude.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ig2.o$a$a, reason: collision with other inner class name */
        public static final class C89799a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PropertyUnitCategorization.IncludedPerks f130737d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f130738e;

            public C89799a(PropertyUnitCategorization.IncludedPerks includedPerks, InterfaceC74590v interfaceC74590v) {
                this.f130737d = includedPerks;
                this.f130738e = interfaceC74590v;
            }

            /* renamed from: h */
            public static final Unit m102300h(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m102301g(InterfaceC3048a interfaceC3048a, int i14) {
                Icon icon;
                Icon icon2;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(783941876, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AllRoomsInclude.<anonymous>.<anonymous> (AllRoomsInclude.kt:66)");
                }
                PropertyUnitCategorization.IconAnalytics iconAnalytics = this.f130737d.getIconAnalytics();
                if (iconAnalytics != null) {
                    InterfaceC74590v.a.m234672f(this.f130738e, iconAnalytics.getReferrerId(), iconAnalytics.getLinkName(), null, C34387o.m102294n(iconAnalytics), 4, null);
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048a.mo12271u(-710900615);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34387o.a.C89799a.m102300h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, true, (Function1) objMo12199O);
                PropertyUnitCategorization.IncludedPerks includedPerks = this.f130737d;
                C2008g c2008g = C2008g.f10113a;
                C2008g.e eVarM7426g = c2008g.m7426g();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241497e);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                PropertyUnitCategorization.Icon1 icon3 = includedPerks.getIcon();
                String token = (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getToken();
                interfaceC3048a.mo12271u(-716513021);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-716510566);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    PropertyUnitCategorization.Icon1 icon4 = includedPerks.getIcon();
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, false, null, C34457u3.m102462X2((icon4 == null || (icon = icon4.getIcon()) == null) ? null : icon.getSpotLight()), 6, null), C1998d1.m7352o(companion, C71327f.m223050a(C18515R.dimen.spacing__half, interfaceC3048a, 0), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a, 0), 0.0f, 10, null), interfaceC3048a, 0, 0);
                }
                interfaceC3048a.mo12262r();
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                PropertyUnitCategorization.Header header = includedPerks.getHeader();
                C34387o.m102289i(header != null ? header.getText() : null, AbstractC52077e.h.f208223b, interfaceC3048a, AbstractC52077e.h.f208232k << 3);
                C2049t1.m7612a(C2043r1.m7574i(companion, C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a, 0)), interfaceC3048a, 0);
                C34299g5.m102101l(C34387o.m102295o(includedPerks), C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a, 0), AbstractC79450a.a.f327665a, null, interfaceC3048a, 384, 8);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m102301g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(PropertyUnitCategorization.IncludedPerks includedPerks, InterfaceC74590v interfaceC74590v) {
            this.f130735d = includedPerks;
            this.f130736e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m102298a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2091882194, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AllRoomsInclude.<anonymous> (AllRoomsInclude.kt:61)");
            }
            C18436j.m46011a(new EGDSCardContent(true, null, C76975c.m241308e(783941876, true, new C89799a(this.f130735d, this.f130736e), interfaceC3048a, 54), 2, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048a, EGDSCardContent.f272734d | 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102298a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AllRoomsInclude.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyUnitCategorization.IncludedPerks f130739d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f130740e;

        public b(PropertyUnitCategorization.IncludedPerks includedPerks, Modifier modifier) {
            this.f130739d = includedPerks;
            this.f130740e = modifier;
        }

        /* renamed from: a */
        public final void m102302a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(249412772, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AllRoomsIncludeContainer.<anonymous> (AllRoomsInclude.kt:43)");
            }
            C34387o.m102285e(this.f130739d, this.f130740e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102302a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102285e(final sy.PropertyUnitCategorization.IncludedPerks r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34387o.m102285e(sy.np$s, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m102286f(PropertyUnitCategorization.IncludedPerks includedPerks, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102285e(includedPerks, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m102287g(final PropertyUnitCategorization.IncludedPerks includedPerks, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1064269852);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(includedPerks) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1064269852, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AllRoomsIncludeContainer (AllRoomsInclude.kt:39)");
            }
            C53482q.m167585a(C66903q.m209722U().m167645d(new C36589b((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()))), C76975c.m241308e(249412772, true, new b(includedPerks, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34387o.m102288h(includedPerks, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m102288h(PropertyUnitCategorization.IncludedPerks includedPerks, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102287g(includedPerks, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m102289i(final String str, @NotNull AbstractC52077e style, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC52077e abstractC52077e;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-479282674);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(style) : interfaceC3048aMo12172C.mo12203Q(style) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC52077e = style;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-479282674, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.AllRoomsIncludeHeader (AllRoomsInclude.kt:118)");
            }
            if (str == null) {
                abstractC52077e = style;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier modifierM6657c = FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null);
                interfaceC3048aMo12172C.mo12271u(2044919559);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34387o.m102290j((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                abstractC52077e = style;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(C77028m.m241497e(modifierM6657c, true, (Function1) objMo12199O), new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null), abstractC52077e, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f208154a << 6) | ((i16 << 3) & 896), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34387o.m102291k(str, abstractC52077e, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m102290j(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m102291k(String str, AbstractC52077e abstractC52077e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102289i(str, abstractC52077e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Map<String, String> m102294n(PropertyUnitCategorization.IconAnalytics iconAnalytics) {
        List<PropertyUnitCategorization.UisPrimeMessage> listM221184c = iconAnalytics.m221184c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listM221184c, 10)), 16));
        for (PropertyUnitCategorization.UisPrimeMessage uisPrimeMessage : listM221184c) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }

    /* renamed from: o */
    public static final List<LodgingCategorizedUnit.Feature> m102295o(PropertyUnitCategorization.IncludedPerks includedPerks) {
        List<PropertyUnitCategorization.Item> listM221201d;
        if (includedPerks == null || (listM221201d = includedPerks.m221201d()) == null) {
            return C41063f.m123527n();
        }
        List<PropertyUnitCategorization.Item> list = listM221201d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (PropertyUnitCategorization.Item item : list) {
            String text = item.getText();
            PropertyUnitCategorization.Graphic graphic = item.getGraphic();
            PropertyInfoItem.Graphic graphicM102296p = null;
            PropertyInfoItem.Icon iconM102297q = graphic != null ? m102297q(graphic) : null;
            PropertyUnitCategorization.Graphic graphic2 = item.getGraphic();
            if (graphic2 != null) {
                graphicM102296p = m102296p(graphic2);
            }
            arrayList.add(new LodgingCategorizedUnit.Feature("", new PropertyInfoItem(text, null, iconM102297q, graphicM102296p, null, null)));
        }
        return arrayList;
    }

    /* renamed from: p */
    public static final PropertyInfoItem.Graphic m102296p(PropertyUnitCategorization.Graphic graphic) {
        return new PropertyInfoItem.Graphic(graphic.get__typename(), graphic.getIcon(), graphic.getMark());
    }

    /* renamed from: q */
    public static final PropertyInfoItem.Icon m102297q(PropertyUnitCategorization.Graphic graphic) {
        Icon icon = graphic.getIcon();
        if (icon != null) {
            return new PropertyInfoItem.Icon(graphic.get__typename(), icon);
        }
        return null;
    }
}
