package rf2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import dh2.C21851e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p497oy.Highlight;
import p497oy.PropertyInfoContentItem;
import p497oy.PropertyInfoContentItems;
import p607t1.C71327f;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import sy.PropertyHighlightSectionFragment;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import xc3.EnumC82459c;
import za2.C86982b;

/* compiled from: LodgingPropertyItemsSection.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00050\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0013\u0010\b\u001a\u00020\u0002*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0002*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aK\u0010\u0015\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001am\u0010)\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001d2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020%H\u0001¢\u0006\u0004\b)\u0010*\u001a=\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d2\b\b\u0002\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010-\u001a9\u00100\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010.\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0006\u0010/\u001a\u00020%H\u0001¢\u0006\u0004\b0\u00101\u001a\u001f\u00102\u001a\u00020\r2\u0006\u0010/\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0002H\u0003¢\u0006\u0004\b2\u00103\u001a\u001f\u00104\u001a\u00020\r2\u0006\u0010/\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0002H\u0003¢\u0006\u0004\b4\u00103\u001aY\u0010>\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u00107\u001a\u0002062\b\u00109\u001a\u0004\u0018\u0001082\b\b\u0003\u0010:\u001a\u00020\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010<\u001a\u00020;2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"", "Loy/wc$b;", "Lrf2/m;", "I", "(Ljava/util/List;)Ljava/util/List;", "Lsy/zj$b;", "G", "Loy/oc;", "H", "(Loy/oc;)Lrf2/m;", "J", "(Lsy/zj$b;)Lrf2/m;", "Lkotlin/Function0;", "", "header", "items", "link", "", "testTag", "Landroidx/compose/foundation/layout/g$f;", "verticalArrangement", "w", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroidx/compose/foundation/layout/g$f;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd3/e;", "headerStyle", "y", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd3/e;Landroidx/compose/runtime/a;II)V", "", "phoneColumns", "tabletColumns", "maxItems", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Landroidx/compose/foundation/layout/g$e;", "horizontalAlignment", "", "isTablet", "isItemArrangementTopDown", "isDialogContent", "A", "(Ljava/util/List;IIILandroidx/compose/ui/c$c;Landroidx/compose/foundation/layout/g$e;ZZZLandroidx/compose/runtime/a;II)V", LayoutGridElement.JSON_PROPERTY_COLUMNS, "F", "(Ljava/util/List;IIZ)Ljava/util/List;", "item", "isDialogContentAmenities", "o", "(Landroidx/compose/ui/c$c;Landroidx/compose/foundation/layout/g$e;Lrf2/m;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "m", "(ZLrf2/m;Landroidx/compose/runtime/a;I)V", "r", "linkText", "Ltc3/i;", "linkSize", "Lqr1/d;", "linkIcon", "fallbackTrailingIcon", "Ltc3/c;", "accessibilityRole", "onLinkClick", "C", "(Ljava/lang/String;Ltc3/i;Lqr1/d;ILandroidx/compose/ui/Modifier;Ltc3/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rf2.z */
/* loaded from: classes19.dex */
public final class C65381z {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0100  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204523A(@org.jetbrains.annotations.NotNull final java.util.List<rf2.LodgingPropertyItem> r27, int r28, int r29, int r30, androidx.compose.p019ui.InterfaceC3070c.c r31, androidx.compose.foundation.layout.C2008g.e r32, boolean r33, boolean r34, boolean r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rf2.C65381z.m204523A(java.util.List, int, int, int, androidx.compose.ui.c$c, androidx.compose.foundation.layout.g$e, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m204524B(List list, int i14, int i15, int i16, InterfaceC3070c.c cVar, C2008g.e eVar, boolean z14, boolean z15, boolean z16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m204523A(list, i14, i15, i16, cVar, eVar, z14, z15, z16, interfaceC3048a, C53512x1.m167679a(i17 | 1), i18);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010d  */
    @android.annotation.SuppressLint({"ModifierParameter"})
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204525C(final java.lang.String r17, tc3.EnumC72105i r18, final qr1.C62959d r19, int r20, androidx.compose.p019ui.Modifier r21, tc3.EnumC72099c r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rf2.C65381z.m204525C(java.lang.String, tc3.i, qr1.d, int, androidx.compose.ui.Modifier, tc3.c, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m204526D(String str, EnumC72105i enumC72105i, C62959d c62959d, int i14, Modifier modifier, EnumC72099c enumC72099c, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m204525C(str, enumC72105i, c62959d, i14, modifier, enumC72099c, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m204527E(String str, EnumC72105i enumC72105i, C62959d c62959d, int i14, Modifier modifier, EnumC72099c enumC72099c, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m204525C(str, enumC72105i, c62959d, i14, modifier, enumC72099c, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final List<LodgingPropertyItem> m204528F(List<LodgingPropertyItem> list, int i14, int i15, boolean z14) {
        int iMin = Math.min(i14, list.size());
        if (!z14) {
            return list.subList(0, iMin);
        }
        int iCeil = (int) Math.ceil(iMin / (i15 * 1.0d));
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < iCeil; i16++) {
            IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(i16, iMin), iCeil);
            int first = intProgressionM123964B.getFirst();
            int last = intProgressionM123964B.getLast();
            int step = intProgressionM123964B.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    arrayList.add(list.get(first));
                    if (first != last) {
                        first += step;
                    }
                }
            }
        }
        return CollectionsKt.m123352q1(arrayList);
    }

    @NotNull
    /* renamed from: G */
    public static final List<LodgingPropertyItem> m204529G(@NotNull List<PropertyHighlightSectionFragment.Content> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<PropertyHighlightSectionFragment.Content> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m204532J((PropertyHighlightSectionFragment.Content) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: H */
    public static final LodgingPropertyItem m204530H(@NotNull PropertyInfoContentItem propertyInfoContentItem) {
        Icon icon;
        Intrinsics.checkNotNullParameter(propertyInfoContentItem, "<this>");
        String text = propertyInfoContentItem.getText();
        PropertyInfoContentItem.Icon icon2 = propertyInfoContentItem.getIcon();
        C62959d c62959dM195969j = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 1, null);
        String state = propertyInfoContentItem.getState();
        PropertyInfoContentItem.Highlights highlights = propertyInfoContentItem.getHighlights();
        return new LodgingPropertyItem(text, c62959dM195969j, state, highlights != null ? highlights.getHighlight() : null);
    }

    @NotNull
    /* renamed from: I */
    public static final List<LodgingPropertyItem> m204531I(@NotNull List<PropertyInfoContentItems.Item> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<PropertyInfoContentItems.Item> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m204530H(((PropertyInfoContentItems.Item) it.next()).getPropertyInfoContentItem()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: J */
    public static final LodgingPropertyItem m204532J(@NotNull PropertyHighlightSectionFragment.Content content) {
        Icon icon;
        Intrinsics.checkNotNullParameter(content, "<this>");
        String value = content.getValue();
        PropertyHighlightSectionFragment.Icon icon2 = content.getIcon();
        C62959d c62959dM195969j = null;
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null);
        }
        return new LodgingPropertyItem(value, c62959dM195969j, null, null, 12, null);
    }

    /* renamed from: m */
    public static final void m204545m(final boolean z14, final LodgingPropertyItem lodgingPropertyItem, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-524876245);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingPropertyItem) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-524876245, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.common.PropertyItemIcon (LodgingPropertyItemsSection.kt:358)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7587v = C2043r1.m7587v(companion, c18518c.m48330c2(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7587v);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (lodgingPropertyItem.getIconData() != null) {
                interfaceC3048aMo12172C.mo12271u(611485830);
                C62963h.m195963d(null, lodgingPropertyItem.getIconData(), null, null, "itemIcon", null, interfaceC3048aMo12172C, (C62959d.f251130g << 3) | 24576, 45);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(611575854);
                if (z14) {
                    BoxKt.m7200a(C3519q2.m15206a(C1882e.m6778d(C3080h.m12843a(C2043r1.m7587v(companion, c18518c.m48388j4(interfaceC3048aMo12172C, i16)), C2329e.m8723g()), C18516a.f60310a.m47128P3(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), "itemDot"), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rf2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65381z.m204546n(z14, lodgingPropertyItem, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m204546n(boolean z14, LodgingPropertyItem lodgingPropertyItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204545m(z14, lodgingPropertyItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204547o(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.InterfaceC3070c.c r14, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.C2008g.e r15, @org.jetbrains.annotations.NotNull final rf2.LodgingPropertyItem r16, androidx.compose.p019ui.Modifier r17, final boolean r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rf2.C65381z.m204547o(androidx.compose.ui.c$c, androidx.compose.foundation.layout.g$e, rf2.m, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m204548p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m204549q(InterfaceC3070c.c cVar, C2008g.e eVar, LodgingPropertyItem lodgingPropertyItem, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204547o(cVar, eVar, lodgingPropertyItem, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m204550r(final boolean z14, final LodgingPropertyItem lodgingPropertyItem, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        float f14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1345155551);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingPropertyItem) ? 32 : 16;
        }
        int i17 = i15;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1345155551, i17, -1, "com.eg.shareduicomponents.lodging.propertydetails.common.PropertyItemText (LodgingPropertyItemsSection.kt:383)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Unit unit = null;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1129564192);
                C18465v0.m46468a(lodgingPropertyItem.getText(), new AbstractC52073a.d(null, null, 0, null, 15, null), C1998d1.m7350m(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.sizing__1x__half, interfaceC3048aMo12172C, 0), 0.0f, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1129297189);
                final Highlight highlight = lodgingPropertyItem.getHighlight();
                interfaceC3048aMo12172C.mo12271u(656308262);
                if (highlight == null) {
                    f14 = 0.0f;
                    i16 = 0;
                } else {
                    interfaceC3048aMo12172C.mo12271u(-881423546);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion.m12453a()) {
                        objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48111A4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                    String text = lodgingPropertyItem.getText();
                    interfaceC3048aMo12172C.mo12271u(-881416329);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(highlight) | interfaceC3048aMo12172C.mo12203Q(tracking);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: rf2.v
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C65381z.m204551s(highlight, tracking);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM245677h = C78226i.m245677h(modifierM7352o, text, false, false, (Function0) objMo12199O2, 6, null);
                    int iM99530f = C33519j.INSTANCE.m99530f();
                    String text2 = lodgingPropertyItem.getText();
                    EnumC82459c enumC82459c = EnumC82459c.f340385f;
                    C33519j c33519jM99518h = C33519j.m99518h(iM99530f);
                    interfaceC3048aMo12172C.mo12271u(-881399003);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(highlight);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: rf2.w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C65381z.m204552t(interfaceC53449i1, tracking, highlight);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = 0;
                    f14 = 0.0f;
                    C18435i0.m46004a(modifierM245677h, text2, c33519jM99518h, null, enumC82459c, false, (Function0) objMo12199O3, interfaceC3048aMo12172C, 24576, 40);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12271u(656340058);
                    if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                        interfaceC3048aMo12172C.mo12271u(-881387851);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O4 == companion.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: rf2.x
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C65381z.m204553u(interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C21851e.m64161b(lodgingPropertyItem, (Function0) objMo12199O4, interfaceC3048aMo12172C, ((i17 >> 3) & 14) | 48);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                if (unit == null) {
                    C18465v0.m46468a(lodgingPropertyItem.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7350m(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.sizing__1x__half, interfaceC3048aMo12172C, i16), f14, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rf2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65381z.m204554v(z14, lodgingPropertyItem, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m204551s(Highlight highlight, InterfaceC74590v interfaceC74590v) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        Highlight.ImpressionAnalytics impressionAnalytics = highlight.getImpressionAnalytics();
        C68042r.m213549l(interfaceC74590v, (impressionAnalytics == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) ? null : C86982b.m272981b(clientSideImpressionEventAnalytics, vr0.f205001h));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m204552t(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, Highlight highlight) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        Highlight.ClickAnalytics clickAnalytics = highlight.getClickAnalytics();
        C68042r.m213549l(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m204553u(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m204554v(boolean z14, LodgingPropertyItem lodgingPropertyItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204550r(z14, lodgingPropertyItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019d  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204555w(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r15, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r16, @org.jetbrains.annotations.NotNull final java.lang.String r17, androidx.compose.foundation.layout.C2008g.f r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rf2.C65381z.m204555w(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, java.lang.String, androidx.compose.foundation.layout.g$f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m204556x(Function2 function2, Function2 function22, Function2 function23, String str, C2008g.f fVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204555w(function2, function22, function23, str, fVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ed  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204557y(androidx.compose.p019ui.Modifier r18, final java.lang.String r19, md3.AbstractC52077e r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rf2.C65381z.m204557y(androidx.compose.ui.Modifier, java.lang.String, md3.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m204558z(Modifier modifier, String str, AbstractC52077e abstractC52077e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204557y(modifier, str, abstractC52077e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
