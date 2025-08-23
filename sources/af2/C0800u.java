package af2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import ke.HttpURI;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.HighlightGraphicMark;
import p497oy.HighlightMessageSpannableListItem;
import p497oy.HighlightMessageSpannableText;
import p497oy.LodgingCardProductSummarySection;
import p607t1.C71326e;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import re.EgdsStylizedTextFragment;

/* compiled from: LodgingHighlightMessageList.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$j;", "highlightMessages", "", "isCompactCardView", "", "j", "(Loy/m5$j;ZLandroidx/compose/runtime/a;I)V", "Loy/i0$a;", "data", PhoneLaunchActivity.TAG, "(Loy/i0$a;Landroidx/compose/runtime/a;I)V", "Loy/m0;", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "l", "(Loy/m0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/g$e;ZLandroidx/compose/runtime/a;II)V", "Laf2/m;", "footerHighlightMessage", "h", "(Laf2/m;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: af2.u */
/* loaded from: classes19.dex */
public final class C0800u {

    /* compiled from: LodgingHighlightMessageList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af2.u$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ HighlightMessageSpannableText f3989d;

        /* renamed from: e */
        public final /* synthetic */ boolean f3990e;

        public a(HighlightMessageSpannableText highlightMessageSpannableText, boolean z14) {
            this.f3989d = highlightMessageSpannableText;
            this.f3990e = z14;
        }

        /* renamed from: a */
        public final void m2561a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1503902320, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.summarysection.LodgingHighlightedMessageRow.<anonymous> (LodgingHighlightMessageList.kt:118)");
            }
            C0800u.m2554h(C0802v.m2607a(this.f3989d), null, this.f3990e, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m2561a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m2552f(final HighlightMessageSpannableListItem.Graphic graphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        HighlightGraphicMark.Url url;
        HttpURI httpURI;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1623336466);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1623336466, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.summarysection.LodgingHighlightMark (LodgingHighlightMessageList.kt:74)");
            }
            HighlightGraphicMark highlightGraphicMark = graphic != null ? graphic.getHighlightGraphicMark() : null;
            String id4 = highlightGraphicMark != null ? highlightGraphicMark.getId() : null;
            interfaceC3048aMo12172C.mo12271u(-583274639);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            String description = highlightGraphicMark != null ? highlightGraphicMark.getDescription() : null;
            if (description == null) {
                description = "";
            }
            if (numM195972m != null) {
                interfaceC3048aMo12172C.mo12271u(-901541269);
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), EnumC59867a.f237976g, C3519q2.m15206a(Modifier.INSTANCE, "LodgingHighlightMarkIcon"), description, null, interfaceC3048aMo12172C, 432, 16);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                String str = description;
                interfaceC3048aMo12172C.mo12271u(-901287162);
                String value = (highlightGraphicMark == null || (url = highlightGraphicMark.getUrl()) == null || (httpURI = url.getHttpURI()) == null) ? null : httpURI.getValue();
                if (value == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    AbstractC62206h.Remote remote = new AbstractC62206h.Remote(value, false, null, false, 14, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18399a0.m45666b(remote, C3519q2.m15206a(Modifier.INSTANCE, "LodgingHighlightMarkImage"), str, new AbstractC62205g.SizeValue(c18518c.m48314a2(interfaceC3048aMo12172C, i16), c18518c.m48314a2(interfaceC3048aMo12172C, i16), null), EnumC62199a.f247572i, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24624, 0, 8160);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: af2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0800u.m2553g(graphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m2553g(HighlightMessageSpannableListItem.Graphic graphic, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2552f(graphic, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2554h(@org.jetbrains.annotations.NotNull final af2.LodgingHighlightMessageData r22, androidx.compose.p019ui.Modifier r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af2.C0800u.m2554h(af2.m, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m2555i(LodgingHighlightMessageData lodgingHighlightMessageData, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2554h(lodgingHighlightMessageData, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m2556j(@NotNull final LodgingCardProductSummarySection.HighlightMessages highlightMessages, boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15 = z14;
        Intrinsics.checkNotNullParameter(highlightMessages, "highlightMessages");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1034797603);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(highlightMessages) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1034797603, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.summarysection.LodgingHighlightMessagesList (LodgingHighlightMessageList.kt:36)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean z16 = false;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(-1363177846);
            Iterator<T> it = highlightMessages.getOnEGDSSpannableList().m183744a().iterator();
            while (it.hasNext()) {
                HighlightMessageSpannableListItem highlightMessageSpannableListItem = ((LodgingCardProductSummarySection.Item) it.next()).getHighlightMessageSpannableListItem();
                if (highlightMessageSpannableListItem.getGraphic() == null) {
                    interfaceC3048aMo12172C.mo12271u(-1176007911);
                    m2558l(highlightMessageSpannableListItem.getText().getHighlightMessageSpannableText(), FocusableKt.m6657c(Modifier.INSTANCE, z16, null, 3, null), null, z15, interfaceC3048aMo12172C, 48 | ((i16 << 6) & 7168), 4);
                    interfaceC3048aMo12172C.mo12262r();
                    z15 = z14;
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1175720014);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
                    C2008g c2008g = C2008g.f10113a;
                    C2008g.m mVarM7427h = c2008g.m7427h();
                    InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(mVarM7427h, companion4.m12808k(), interfaceC3048aMo12172C, z16 ? 1 : 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, z16 ? 1 : 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                    InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion5.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion4.m12806i(), interfaceC3048aMo12172C, 48);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                    Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion5.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    z16 = false;
                    m2552f(highlightMessageSpannableListItem.getGraphic(), interfaceC3048aMo12172C, 0);
                    z15 = z14;
                    m2558l(highlightMessageSpannableListItem.getText().getHighlightMessageSpannableText(), FocusableKt.m6657c(C1998d1.m7352o(companion3, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null), false, null, 3, null), null, z15, interfaceC3048aMo12172C, (i16 << 6) & 7168, 4);
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: af2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0800u.m2557k(highlightMessages, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m2557k(LodgingCardProductSummarySection.HighlightMessages highlightMessages, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2556j(highlightMessages, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2558l(@org.jetbrains.annotations.NotNull final p497oy.HighlightMessageSpannableText r16, androidx.compose.p019ui.Modifier r17, androidx.compose.foundation.layout.C2008g.e r18, boolean r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af2.C0800u.m2558l(oy.m0, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.g$e, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m2559m(HighlightMessageSpannableText highlightMessageSpannableText, Modifier modifier, C2008g.e eVar, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2558l(highlightMessageSpannableText, modifier, eVar, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m2560n(HighlightMessageSpannableText highlightMessageSpannableText, InterfaceC77038w clearAndSetSemantics) {
        HighlightMessageSpannableText.OnEGDSStylizedText onEGDSStylizedText;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        HighlightMessageSpannableText.InlineContent inlineContent = (HighlightMessageSpannableText.InlineContent) CollectionsKt.firstOrNull(highlightMessageSpannableText.m183689a());
        if (inlineContent != null && (onEGDSStylizedText = inlineContent.getOnEGDSStylizedText()) != null && (egdsStylizedTextFragment = onEGDSStylizedText.getEgdsStylizedTextFragment()) != null) {
            String accessibility = egdsStylizedTextFragment.getAccessibility();
            if (accessibility == null) {
                accessibility = egdsStylizedTextFragment.getText();
            }
            C77035t.m241632d0(clearAndSetSemantics, accessibility);
        }
        return Unit.f159932a;
    }
}
