package ig2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import sy.HighlightedAttributesSection;
import tz2.InterfaceC74590v;
import vq1.C78233p;

/* compiled from: RoomDifferentiators.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "roomId", "Lsy/l3;", "highlightedAttributesSection", "", "maxItemsPerRow", "Landroidx/compose/ui/Modifier;", "modifier", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lsy/l3;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.g8 */
/* loaded from: classes19.dex */
public final class C34302g8 {

    /* compiled from: RoomDifferentiators.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.g8$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<HighlightedAttributesSection.Attribute> f130389d;

        /* renamed from: e */
        public final /* synthetic */ int f130390e;

        public a(List<HighlightedAttributesSection.Attribute> list, int i14) {
            this.f130389d = list;
            this.f130390e = i14;
        }

        /* renamed from: a */
        public final void m102128a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1097482681, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.RoomDifferentiators.<anonymous>.<anonymous> (RoomDifferentiators.kt:66)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048a, i15));
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48128C5(interfaceC3048a, i15));
            List<HighlightedAttributesSection.Attribute> list = this.f130389d;
            int i16 = this.f130390e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-1905344395);
            for (HighlightedAttributesSection.Attribute attribute : CollectionsKt.m123336i1(list, i16)) {
                C34421r0.m102330i(attribute.getHighlightedAttribute(), C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), "HighlightedAttributesSectionItemContainer"), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m102128a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102122f(@org.jetbrains.annotations.NotNull final java.lang.String r24, final sy.HighlightedAttributesSection r25, final int r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34302g8.m102122f(java.lang.String, sy.l3, int, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m102123g(String str, HighlightedAttributesSection highlightedAttributesSection, int i14, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m102122f(str, highlightedAttributesSection, i14, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Modifier m102124h(String str, final InterfaceC74590v interfaceC74590v, final HighlightedAttributesSection highlightedAttributesSection, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78233p.m245735z(Modifier.INSTANCE, "RoomDifferentiators." + str, null, false, false, false, null, new Function0() { // from class: ig2.f8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C34302g8.m102125i(interfaceC74590v, highlightedAttributesSection);
            }
        }, 62, null);
    }

    /* renamed from: i */
    public static final Unit m102125i(InterfaceC74590v interfaceC74590v, HighlightedAttributesSection highlightedAttributesSection) {
        HighlightedAttributesSection.ImpressionAnalytics impressionAnalytics = highlightedAttributesSection.getImpressionAnalytics();
        C68042r.m213549l(interfaceC74590v, impressionAnalytics != null ? impressionAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m102126j(HighlightedAttributesSection highlightedAttributesSection, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = highlightedAttributesSection.getAccessibilityLabel();
        if (accessibilityLabel != null && !StringsKt.m130339n0(accessibilityLabel)) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m102127k(String str, HighlightedAttributesSection highlightedAttributesSection, int i14, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m102122f(str, highlightedAttributesSection, i14, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
