package ao2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p326iw.OffersRecommendationsModuleQuery;

/* compiled from: PersonalizedOffersRecommendationContainer.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\u000b\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "heading", "", "Liw/a$c;", "offers", "", "showStarIconInCards", "Lkotlin/Function1;", "Lao2/p;", "", "interaction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "title", "Landroidx/compose/ui/Modifier;", "modifier", "e", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "recommendations_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ao2.z0 */
/* loaded from: classes2.dex */
public final class C5018z0 {
    /* renamed from: c */
    public static final void m23755c(final String str, @NotNull final List<OffersRecommendationsModuleQuery.Offer> offers, final boolean z14, @NotNull final Function1<? super AbstractC4997p, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super AbstractC4997p, Unit> interaction = function1;
        Intrinsics.checkNotNullParameter(offers, "offers");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2093543065);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(offers) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        int i17 = i16;
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2093543065, i17, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.PersonalizedOffersRecommendationContainer (PersonalizedOffersRecommendationContainer.kt:25)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7560D(modifierM7573h, companion2.m12806i(), true), "PersonalizedOffersRecommendationContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-2087331287);
            if (str == null || str.length() == 0) {
                i15 = 0;
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                float fM48144E5 = c18518c.m48144E5(interfaceC3048aMo12172C, i18);
                float fM48144E52 = c18518c.m48144E5(interfaceC3048aMo12172C, i18);
                float fM48144E53 = c18518c.m48144E5(interfaceC3048aMo12172C, i18);
                i15 = 0;
                m23757e(str, C3519q2.m15206a(C1998d1.m7352o(companion, fM48144E5, fM48144E52, fM48144E53, 0.0f, 8, null), "PersonalizedOffersRecommendationTitle"), interfaceC3048aMo12172C, i17 & 14, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2087316253);
            int i19 = i15;
            for (Object obj : offers) {
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                OffersRecommendationsModuleQuery.Offer offer = (OffersRecommendationsModuleQuery.Offer) obj;
                interfaceC3048aMo12172C.mo12271u(-2087315082);
                if ((i19 == 0 && (str == null || str.length() == 0)) || i19 != 0) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, i15);
                }
                interfaceC3048aMo12172C.mo12262r();
                C4995o.m23646t(offer.getOffersRecommendationCarousel(), z14, interaction, interfaceC3048aMo12172C, (i17 >> 3) & 1008, 0);
                interaction = function1;
                i15 = i15;
                i19 = i24;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C5018z0.m23756d(str, offers, z14, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m23756d(String str, List list, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23755c(str, list, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m23757e(final java.lang.String r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = 1273175250(0x4be31cd2, float:2.97681E7)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r10 & 2
            if (r3 == 0) goto L2f
            r2 = r2 | 48
        L2c:
            r4 = r19
            goto L41
        L2f:
            r4 = r9 & 48
            if (r4 != 0) goto L2c
            r4 = r19
            boolean r5 = r6.mo12268t(r4)
            if (r5 == 0) goto L3e
            r5 = 32
            goto L40
        L3e:
            r5 = 16
        L40:
            r2 = r2 | r5
        L41:
            r5 = r2 & 19
            r7 = 18
            if (r5 != r7) goto L53
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r2 = r4
            goto L94
        L53:
            if (r3 == 0) goto L58
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L59
        L58:
            r3 = r4
        L59:
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto L65
            r4 = -1
            java.lang.String r5 = "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.PersonalizedOffersRecommendationTitle (PersonalizedOffersRecommendationContainer.kt:62)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r4, r5)
        L65:
            md3.a$e r11 = new md3.a$e
            md3.d r12 = md3.EnumC52076d.f208149f
            md3.c r13 = md3.EnumC52075c.f208135f
            r16 = 12
            r17 = 0
            r14 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = r2 & 14
            int r4 = md3.AbstractC52073a.e.f208129f
            int r4 = r4 << 3
            r1 = r1 | r4
            int r2 = r2 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r7 = r1 | r2
            r8 = 56
            r2 = r3
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L94
            androidx.compose.runtime.C3049b.m12471R()
        L94:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto La2
            ao2.y0 r3 = new ao2.y0
            r3.<init>()
            r1.mo12535a(r3)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ao2.C5018z0.m23757e(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m23758f(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23757e(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
