package ig2;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p497oy.LodgingHeader;
import p497oy.PropertyInfoContentItems;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import qr1.C62963h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import sy.PropertyUnit;
import vq1.C78228k;

/* compiled from: PropertyRoomHighlights.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a#\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lsy/mp$s;", "roomHighlights", "", "p", "(Lsy/mp$s;Landroidx/compose/runtime/a;II)V", "l", "(Lsy/mp$s;Landroidx/compose/runtime/a;I)V", "h", "", "Loy/wc$b;", "", "t", "(Ljava/util/List;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.u6 */
/* loaded from: classes19.dex */
public final class C34460u6 {

    /* compiled from: PropertyRoomHighlights.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u6$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<String> f131136d;

        public a(List<String> list) {
            this.f131136d = list;
        }

        /* renamed from: a */
        public final void m102657a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-640460611, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.HighlightsContent.<anonymous> (PropertyRoomHighlights.kt:118)");
            }
            List<String> list = this.f131136d;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m102657a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyRoomHighlights.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u6$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyUnit.RoomHighlights f131137d;

        public b(PropertyUnit.RoomHighlights roomHighlights) {
            this.f131137d = roomHighlights;
        }

        /* renamed from: a */
        public final void m102658a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1128059990, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyRoomHighlights.<anonymous>.<anonymous> (PropertyRoomHighlights.kt:50)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            PropertyUnit.RoomHighlights roomHighlights = this.f131137d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C34460u6.m102648l(roomHighlights, interfaceC3048a, 0);
            C34460u6.m102644h(roomHighlights, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102658a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m102644h(final PropertyUnit.RoomHighlights roomHighlights, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String strE0;
        PropertyInfoContentItems propertyInfoContentItems;
        List<PropertyInfoContentItems.Item> listM184360b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-222445864);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(roomHighlights) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-222445864, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.HighlightsContent (PropertyRoomHighlights.kt:102)");
            }
            List<String> listM102656t = (roomHighlights == null || (propertyInfoContentItems = roomHighlights.getPropertyInfoContentItems()) == null || (listM184360b = propertyInfoContentItems.m184360b()) == null) ? null : m102656t(listM184360b);
            interfaceC3048aMo12172C.mo12271u(-656595686);
            if (listM102656t == null) {
                strE0 = null;
            } else {
                List<String> list = listM102656t;
                interfaceC3048aMo12172C.mo12271u(-656595097);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.q6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34460u6.m102645i((String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                strE0 = CollectionsKt.m123302E0(list, ", ", null, null, 0, null, (Function1) objMo12199O, 30, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "RoomHighlightsList");
            interfaceC3048aMo12172C.mo12271u(-656588894);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strE0);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ig2.r6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34460u6.m102646j(strE0, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O2);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48128C5 = c18518c.m48128C5(interfaceC3048aMo12172C, i16);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C1997d0.m7318a(modifierM241495c, c2008g.m7435p(fM48128C5, companion.m12808k()), c2008g.m7436q(c18518c.m48120B5(interfaceC3048aMo12172C, i16), companion.m12809l()), 0, 0, null, C76975c.m241308e(-640460611, true, new a(listM102656t), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.s6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34460u6.m102647k(roomHighlights, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final CharSequence m102645i(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* renamed from: j */
    public static final Unit m102646j(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (str != null) {
            C77035t.m241632d0(clearAndSetSemantics, str);
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m102647k(PropertyUnit.RoomHighlights roomHighlights, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102644h(roomHighlights, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m102648l(final PropertyUnit.RoomHighlights roomHighlights, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PropertyUnit.Header2 header;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1388040713);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(roomHighlights) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1388040713, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.HighlightsTitle (PropertyRoomHighlights.kt:64)");
            }
            final LodgingHeader lodgingHeader = (roomHighlights == null || (header = roomHighlights.getHeader()) == null) ? null : header.getLodgingHeader();
            if (lodgingHeader != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7565I = C2043r1.m7565I(companion, null, false, 3, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM7565I, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 7, null);
                boolean z14 = lodgingHeader.getText() != null;
                interfaceC3048aMo12172C.mo12271u(-1205148585);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingHeader);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.o6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34460u6.m102649m(lodgingHeader, (Modifier) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM245701d = C78228k.m245701d(modifierM7352o, z14, (Function1) objMo12199O);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245701d);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                LodgingHeader.Icon icon = lodgingHeader.getIcon();
                Icon icon2 = icon != null ? icon.getIcon() : null;
                interfaceC3048aMo12172C.mo12271u(143921282);
                if (icon2 != null) {
                    C62963h.m195963d(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), "RoomHighlightsIcon"), C62963h.m195969j(icon2, uh1.SMALL, null, 2, null), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
                String text = lodgingHeader.getText();
                interfaceC3048aMo12172C.mo12271u(143932527);
                if (text != null) {
                    C18465v0.m46468a(text, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion, "RoomHighlightsHeader"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.p6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34460u6.m102651o(roomHighlights, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Modifier m102649m(final LodgingHeader lodgingHeader, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C77028m.m241495c(conditional, new Function1() { // from class: ig2.t6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C34460u6.m102650n(lodgingHeader, (InterfaceC77038w) obj);
            }
        });
    }

    /* renamed from: n */
    public static final Unit m102650n(LodgingHeader lodgingHeader, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, String.valueOf(lodgingHeader.getText()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m102651o(PropertyUnit.RoomHighlights roomHighlights, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102648l(roomHighlights, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m102652p(PropertyUnit.RoomHighlights roomHighlights, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final PropertyUnit.RoomHighlights roomHighlights2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(933206249);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            roomHighlights2 = roomHighlights;
        } else if ((i14 & 6) == 0) {
            roomHighlights2 = roomHighlights;
            i16 = (interfaceC3048aMo12172C.mo12203Q(roomHighlights2) ? 4 : 2) | i14;
        } else {
            roomHighlights2 = roomHighlights;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            PropertyUnit.RoomHighlights roomHighlights3 = i17 != 0 ? null : roomHighlights2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(933206249, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyRoomHighlights (PropertyRoomHighlights.kt:36)");
            }
            if (roomHighlights3 != null) {
                interfaceC3048aMo12172C.mo12271u(120866979);
                if (!roomHighlights3.getPropertyInfoContentItems().m184360b().isEmpty()) {
                    C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241308e(-1128059990, true, new b(roomHighlights3), interfaceC3048aMo12172C, 54)), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "RoomHighlights"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            roomHighlights2 = roomHighlights3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.n6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34460u6.m102653q(roomHighlights2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m102653q(PropertyUnit.RoomHighlights roomHighlights, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102652p(roomHighlights, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final List<String> m102656t(List<PropertyInfoContentItems.Item> list) {
        if (list == null) {
            return null;
        }
        List<PropertyInfoContentItems.Item> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((PropertyInfoContentItems.Item) it.next()).getPropertyInfoContentItem().getText());
        }
        return arrayList;
    }
}
