package nd2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.LodgingFeaturedElementsData;
import cd2.LodgingFeaturedMessageData;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62959d;
import qr1.C62963h;
import sq1.C69559g;
import sq1.FeaturedBadgeData;

/* compiled from: LodgingFeaturedMessageView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "Lcd2/n;", "featuredMessageSection", "", "isFocusable", "", "k", "(Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "Lcd2/m;", "featuredElementsSection", "i", "featuredMessageData", "g", "(Lcd2/n;ZLandroidx/compose/runtime/a;I)V", "Lsq1/a;", "featuredBadgeData", "e", "(Lsq1/a;ZLandroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nd2.f */
/* loaded from: classes19.dex */
public final class C54946f {

    /* compiled from: LodgingFeaturedMessageView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nd2.f$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<LodgingFeaturedElementsData> f217366d;

        /* renamed from: e */
        public final /* synthetic */ boolean f217367e;

        public a(List<LodgingFeaturedElementsData> list, boolean z14) {
            this.f217366d = list;
            this.f217367e = z14;
        }

        /* renamed from: a */
        public final void m171010a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            LodgingFeaturedMessageData featuredMessage;
            Unit unit;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1683269715, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.featuredmessage.LodgingFeaturedElementsView.<anonymous> (LodgingFeaturedMessageView.kt:72)");
            }
            List<LodgingFeaturedElementsData> list = this.f217366d;
            boolean z14 = this.f217367e;
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                LodgingFeaturedElementsData lodgingFeaturedElementsData = (LodgingFeaturedElementsData) obj;
                interfaceC3048a.mo12271u(-48204998);
                Unit unit2 = null;
                if (i15 >= 1) {
                    LodgingFeaturedMessageData featuredMessage2 = lodgingFeaturedElementsData.getFeaturedMessage();
                    interfaceC3048a.mo12271u(-2130782837);
                    if (featuredMessage2 == null) {
                        unit = null;
                    } else {
                        C18465v0.m46468a(" · ", new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99530f(), null, 11, null), C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 390, 56);
                        unit = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                    if (unit == null) {
                        C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048a, 0);
                    }
                }
                interfaceC3048a.mo12262r();
                FeaturedBadgeData featuredBadge = lodgingFeaturedElementsData.getFeaturedBadge();
                interfaceC3048a.mo12271u(-48190962);
                if (featuredBadge != null) {
                    C54946f.m171000e(featuredBadge, z14, interfaceC3048a, FeaturedBadgeData.f278783d);
                    unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-48191531);
                if (unit2 == null && (featuredMessage = lodgingFeaturedElementsData.getFeaturedMessage()) != null) {
                    C54946f.m171002g(featuredMessage, z14, interfaceC3048a, C62959d.f251130g);
                }
                interfaceC3048a.mo12262r();
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m171010a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m171000e(final FeaturedBadgeData featuredBadgeData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-230166925);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(featuredBadgeData) : interfaceC3048aMo12172C.mo12203Q(featuredBadgeData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-230166925, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.featuredmessage.FeaturedBadgeContent (LodgingFeaturedMessageView.kt:121)");
            }
            C69559g.m217241e(featuredBadgeData, C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, z14, null, 2, null), "Featured badge"), interfaceC3048aMo12172C, (i15 & 14) | FeaturedBadgeData.f278783d, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nd2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C54946f.m171001f(featuredBadgeData, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m171001f(FeaturedBadgeData featuredBadgeData, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171000e(featuredBadgeData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m171002g(final LodgingFeaturedMessageData lodgingFeaturedMessageData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(495966315);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(lodgingFeaturedMessageData) : interfaceC3048aMo12172C.mo12203Q(lodgingFeaturedMessageData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(495966315, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.featuredmessage.FeaturedMessageContent (LodgingFeaturedMessageView.kt:96)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "Featured messages");
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C62959d icon = lodgingFeaturedMessageData.getIcon();
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-275202957);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-275202034);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                EnumC59867a enumC59867a = EnumC59867a.f237974e;
                Modifier modifierM7352o = C1998d1.m7352o(c2038p1.mo7513c(companion, companion2.m12806i()), 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                String contentDescription = lodgingFeaturedMessageData.getIcon().getContentDescription();
                if (contentDescription == null) {
                    contentDescription = "";
                }
                C18470y.m46500a(iIntValue, enumC59867a, modifierM7352o, contentDescription, Integer.valueOf(C18515R.color.fill_emphasis), interfaceC3048aMo12172C, 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(lodgingFeaturedMessageData.getText(), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99530f(), null, 11, null), FocusableKt.m6657c(companion, z14, null, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nd2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C54946f.m171003h(lodgingFeaturedMessageData, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m171003h(LodgingFeaturedMessageData lodgingFeaturedMessageData, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171002g(lodgingFeaturedMessageData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m171004i(@NotNull final List<LodgingFeaturedElementsData> featuredElementsSection, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(featuredElementsSection, "featuredElementsSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1756824984);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(featuredElementsSection) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1756824984, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.featuredmessage.LodgingFeaturedElementsView (LodgingFeaturedMessageView.kt:68)");
            }
            C1997d0.m7318a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Featured elements"), null, null, 0, 0, null, C76975c.m241308e(1683269715, true, new a(featuredElementsSection, z14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nd2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C54946f.m171005j(featuredElementsSection, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m171005j(List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171004i(list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [a0.l, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171006k(@org.jetbrains.annotations.NotNull final java.util.List<cd2.LodgingFeaturedMessageData> r29, boolean r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nd2.C54946f.m171006k(java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m171007l(List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171006k(list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
