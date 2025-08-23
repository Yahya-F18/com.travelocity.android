package ig2;

import android.text.Spanned;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.uh1;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p369k3.C38633b;
import p607t1.C71327f;
import qr1.C62959d;
import qr1.C62963h;
import sy.PropertyContent;
import sy.PropertyContentItemMarkup;
import sy.PropertyContentSectionHeader;
import sy.PropertyUnit;
import wg2.AbstractC79450a;
import wg2.C79456g;

/* compiled from: RoomAmenities.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsy/mp$r;", "data", "", "hideHeader", "", "d", "(Landroidx/compose/ui/Modifier;Lsy/mp$r;ZLandroidx/compose/runtime/a;II)V", "", "header", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lsy/mp$d;", "amenityContent", "iconTestTag", "h", "(Lsy/mp$d;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.a8 */
/* loaded from: classes19.dex */
public final class C34230a8 {
    /* renamed from: d */
    public static final void m101955d(Modifier modifier, final PropertyUnit.RoomAmenities roomAmenities, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        List<PropertyUnit.BodySubSection> listM220957a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1504714610);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(roomAmenities) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1504714610, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.RoomAmenities (RoomAmenities.kt:31)");
            }
            if (roomAmenities != null && (listM220957a = roomAmenities.m220957a()) != null && (!listM220957a.isEmpty())) {
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(775530594);
                if (!z14) {
                    PropertyUnit.Header1 header = roomAmenities.getHeader();
                    m101957f(header != null ? header.getText() : null, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i19 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48136D5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i19)), companion.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                interfaceC3048aMo12172C.mo12271u(-1110867861);
                for (PropertyUnit.BodySubSection bodySubSection : roomAmenities.m220957a()) {
                    interfaceC3048aMo12172C.mo12271u(-1110862981);
                    List<PropertyUnit.Content> listM220925a = bodySubSection.m220925a();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(listM220925a, 10));
                    Iterator<T> it = listM220925a.iterator();
                    int i24 = 0;
                    while (it.hasNext()) {
                        m101959h((PropertyUnit.Content) it.next(), "iconTest" + i24, interfaceC3048aMo12172C, 0);
                        arrayList.add(Integer.valueOf(i24));
                        i24++;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.x7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34230a8.m101956e(modifier2, roomAmenities, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m101956e(Modifier modifier, PropertyUnit.RoomAmenities roomAmenities, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101955d(modifier, roomAmenities, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m101957f(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1032829843);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1032829843, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.RoomAmenitiesHeader (RoomAmenities.kt:55)");
            }
            if (str == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(null, new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.z7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34230a8.m101958g(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m101958g(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101957f(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static final void m101959h(@NotNull final PropertyUnit.Content amenityContent, @NotNull String iconTestTag, InterfaceC3048a interfaceC3048a, final int i14) {
        String str;
        InterfaceC3048a interfaceC3048a2;
        final String str2;
        PropertyContentSectionHeader propertyContentSectionHeader;
        PropertyContentSectionHeader propertyContentSectionHeader2;
        PropertyContentSectionHeader.Icon icon;
        Intrinsics.checkNotNullParameter(amenityContent, "amenityContent");
        Intrinsics.checkNotNullParameter(iconTestTag, "iconTestTag");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-816389032);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(amenityContent) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(iconTestTag) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = iconTestTag;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-816389032, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.RoomAmenityContent (RoomAmenities.kt:68)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            PropertyContent.Header header = amenityContent.getPropertyContent().getHeader();
            Icon icon2 = (header == null || (propertyContentSectionHeader2 = header.getPropertyContentSectionHeader()) == null || (icon = propertyContentSectionHeader2.getIcon()) == null) ? null : icon.getIcon();
            interfaceC3048aMo12172C.mo12271u(945883171);
            if (icon2 == null) {
                str2 = iconTestTag;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                str = null;
            } else {
                Modifier modifierM7352o = C1998d1.m7352o(c2038p1.mo7513c(companion2, companion.m12809l()), 0.0f, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__three, interfaceC3048aMo12172C, 0), 0.0f, 11, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                str = null;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C62963h.m195963d(null, C62963h.m195969j(icon2, uh1.SMALL, null, 2, null), null, null, iconTestTag, null, interfaceC3048a2, (C62959d.f251130g << 3) | ((i15 << 9) & 57344), 45);
                str2 = iconTestTag;
                interfaceC3048a2.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a2, 0)), companion.m12808k(), interfaceC3048a2, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            PropertyContent.Header header2 = amenityContent.getPropertyContent().getHeader();
            String text = (header2 == null || (propertyContentSectionHeader = header2.getPropertyContentSectionHeader()) == null) ? str : propertyContentSectionHeader.getText();
            interfaceC3048a2.mo12271u(1865161968);
            if (text != null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18400a1.m45685a(null, new EGDSTypographyAttributes(text, null, true, null, null, 0, 58, null), AbstractC52077e.h.f208223b, interfaceC3048a3, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
                interfaceC3048a2 = interfaceC3048a3;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1865174267);
            Iterator<T> it = amenityContent.getPropertyContent().m222021d().iterator();
            while (it.hasNext()) {
                PropertyContentItemMarkup propertyContentItemMarkup = ((PropertyContent.Item) it.next()).getPropertyContentItemMarkup();
                PropertyContentItemMarkup.Content content = propertyContentItemMarkup != null ? propertyContentItemMarkup.getContent() : str;
                interfaceC3048a2.mo12271u(1865176578);
                if (content != 0) {
                    interfaceC3048a2.mo12271u(-708583593);
                    Spanned spannedM115537a = C38633b.m115537a(content.getText(), 63);
                    Intrinsics.checkNotNullExpressionValue(spannedM115537a, "fromHtml(...)");
                    List<String> listSplit$default = StringsKt.split$default(spannedM115537a, new String[]{"\n"}, false, 0, 6, null);
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(listSplit$default, 10));
                    for (String str3 : listSplit$default) {
                        interfaceC3048a2.mo12271u(-708582224);
                        if (!StringsKt.m130339n0(str3)) {
                            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                            C79456g.m250578c(null, new EGDSTypographyAttributes(str3, null, true, null, null, 0, 58, null), AbstractC79450a.a.f327665a, null, interfaceC3048a4, (EGDSTypographyAttributes.f58720g << 3) | 3456, 1);
                            interfaceC3048a2 = interfaceC3048a4;
                        }
                        interfaceC3048a2.mo12262r();
                        arrayList.add(Unit.f159932a);
                    }
                    interfaceC3048a2.mo12262r();
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.y7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34230a8.m101960i(amenityContent, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m101960i(PropertyUnit.Content content, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101959h(content, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
