package sh2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ig2.C34459u5;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vr0;
import md0.wn3;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p497oy.Badge;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import sy.PropertyContent;
import sy.PropertyContentItemText;
import sy.PropertyContentLodgingLinkMessage;
import sy.PropertyContentSectionGroup;
import sy.PropertyContentText;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77611e;
import vb3.EnumC77614h;
import wc3.AbstractC79166b;
import za2.C86982b;

/* compiled from: VipPerksMessaging.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u001ag\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u000428\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0093\u0001\u0010\u001b\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u001128\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001ai\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u00042:\b\u0002\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010$\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00132\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010*\u001a\u00020)*\u00020&2\b\b\u0002\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b.\u0010/\u001a!\u00101\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u00100\u001a\u00020\u0007H\u0003¢\u0006\u0004\b1\u00102\u001a)\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u00100\u001a\u00020\u0007H\u0003¢\u0006\u0004\b4\u00105\u001aS\u00108\u001a\u00020\r2\b\u00107\u001a\u0004\u0018\u00010628\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0003¢\u0006\u0004\b8\u00109\u001a\u0015\u0010:\u001a\u0004\u0018\u00010,*\u00020 H\u0001¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010<\u001a\u00020\u0004*\u00020 H\u0001¢\u0006\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsy/hh;", "data", "", "showBorder", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "url", "Lke/l;", "analytics", "", "learnMoreClick", "I", "(Landroidx/compose/ui/Modifier;Lsy/hh;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lsy/hh$p;", "header", "", "sections", "footer", "", "phoneColumns", "tabletColumns", "isTablet", "isBorderVisible", "J", "(Lsy/hh$p;Ljava/util/List;Lsy/hh$p;Lkotlin/jvm/functions/Function2;IIZZLandroidx/compose/runtime/a;II)V", "section", "O", "(Landroidx/compose/ui/Modifier;Lsy/hh$p;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lsy/te$d;", "badges", "Landroidx/compose/ui/graphics/Color;", "dividerColor", "y", "(Ljava/util/List;JLandroidx/compose/runtime/a;I)V", "Lmd0/wn3;", "Lvb3/b;", "size", "Lvb3/d;", "W", "(Lmd0/wn3;Lvb3/b;)Lvb3/d;", "Loy/s;", "badge", Defaults.ABLY_VERSION_PARAM, "(Loy/s;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "s", "(Loy/s;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "showDots", "F", "(ZLoy/s;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lsy/ig;", "link", "B", "(Lsy/ig;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "U", "(Lsy/te$d;)Loy/s;", "V", "(Lsy/te$d;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sh2.z */
/* loaded from: classes19.dex */
public final class C68755z {

    /* compiled from: VipPerksMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh2.z$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup.Section f275547d;

        /* renamed from: e */
        public final /* synthetic */ List<PropertyContentSectionGroup.Section> f275548e;

        /* renamed from: f */
        public final /* synthetic */ PropertyContentSectionGroup.Section f275549f;

        /* renamed from: g */
        public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f275550g;

        /* renamed from: h */
        public final /* synthetic */ boolean f275551h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(PropertyContentSectionGroup.Section section, List<PropertyContentSectionGroup.Section> list, PropertyContentSectionGroup.Section section2, Function2<? super String, ? super ClientSideAnalytics, Unit> function2, boolean z14) {
            this.f275547d = section;
            this.f275548e = list;
            this.f275549f = section2;
            this.f275550g = function2;
            this.f275551h = z14;
        }

        /* renamed from: a */
        public final void m214899a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(620791792, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipPerksMessaging.<anonymous> (VipPerksMessaging.kt:100)");
            }
            C68755z.m214859J(this.f275547d, this.f275548e, this.f275549f, this.f275550g, 0, 0, false, this.f275551h, interfaceC3048a, 0, 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214899a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VipPerksMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh2.z$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup.Section f275552d;

        /* renamed from: e */
        public final /* synthetic */ boolean f275553e;

        public b(PropertyContentSectionGroup.Section section, boolean z14) {
            this.f275552d = section;
            this.f275553e = z14;
        }

        /* renamed from: a */
        public final void m214900a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1002548983, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipPerksMessaging.<anonymous> (VipPerksMessaging.kt:128)");
            }
            C68755z.m214864O(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null), this.f275552d, this.f275553e, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214900a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VipPerksMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sh2.z$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PropertyContentSectionGroup.Section> f275554d;

        /* renamed from: e */
        public final /* synthetic */ int f275555e;

        /* renamed from: f */
        public final /* synthetic */ boolean f275556f;

        public c(List<PropertyContentSectionGroup.Section> list, int i14, boolean z14) {
            this.f275554d = list;
            this.f275555e = i14;
            this.f275556f = z14;
        }

        /* renamed from: a */
        public final void m214901a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1581139946, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipPerksMessaging.<anonymous> (VipPerksMessaging.kt:135)");
            }
            List<PropertyContentSectionGroup.Section> list = this.f275554d;
            int i15 = this.f275555e;
            List<List> listZ1 = CollectionsKt.m123370z1(list, i15, i15, false, 4, null);
            int i16 = this.f275555e;
            boolean z14 = this.f275556f;
            for (List<PropertyContentSectionGroup.Section> list2 : listZ1) {
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048a2.mo12271u(1482381783);
                for (PropertyContentSectionGroup.Section section : list2) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f / i16, false, 2, null);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7538e);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    C68755z.m214864O(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48136D5(interfaceC3048a2, C18518c.f60318b), 7, null), section, z14, null, interfaceC3048a2, 0, 8);
                    interfaceC3048a.mo12244l();
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a2 = interfaceC3048a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214901a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VipPerksMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh2.z$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyContentSectionGroup.Section f275557d;

        /* renamed from: e */
        public final /* synthetic */ boolean f275558e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f275559f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(PropertyContentSectionGroup.Section section, boolean z14, Function2<? super String, ? super ClientSideAnalytics, Unit> function2) {
            this.f275557d = section;
            this.f275558e = z14;
            this.f275559f = function2;
        }

        /* renamed from: a */
        public final void m214902a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(130138421, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipPerksMessaging.<anonymous> (VipPerksMessaging.kt:154)");
            }
            C68755z.m214864O(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null), this.f275557d, this.f275558e, this.f275559f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214902a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VipPerksMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh2.z$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f275560a;

        static {
            int[] iArr = new int[wn3.values().length];
            try {
                iArr[wn3.f205551r.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wn3.f205556w.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wn3.f205558y.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wn3.f205557x.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[wn3.f205552s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[wn3.f205553t.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[wn3.f205555v.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[wn3.f205554u.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f275560a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m214850A(List list, long j14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214897y(list, j14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m214851B(final PropertyContentLodgingLinkMessage propertyContentLodgingLinkMessage, final Function2<? super String, ? super ClientSideAnalytics, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1041746679);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyContentLodgingLinkMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1041746679, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.LinkElement (VipPerksMessaging.kt:342)");
            }
            if (propertyContentLodgingLinkMessage == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.j
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C68755z.m214852C(propertyContentLodgingLinkMessage, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean zM29131a = C6738a.m29131a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            PropertyContentLodgingLinkMessage.Icon icon2 = propertyContentLodgingLinkMessage.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(1776182459);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j cVar = (propertyContentLodgingLinkMessage.getIcon() == null || numM195972m == null) ? new AbstractC72106j.c(propertyContentLodgingLinkMessage.getValue(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null) : new AbstractC72106j.d(propertyContentLodgingLinkMessage.getValue(), EnumC72105i.f289076g, false, false, numM195972m.intValue(), null, 44, null);
            if (zM29131a) {
                interfaceC3048aMo12172C.mo12271u(-772388455);
                fM48461s5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-772322983);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, fM48461s5, 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(1776205790);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(propertyContentLodgingLinkMessage) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sh2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68755z.m214853D(function2, propertyContentLodgingLinkMessage);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM7352o, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.f289082j, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: sh2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68755z.m214854E(propertyContentLodgingLinkMessage, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m214852C(PropertyContentLodgingLinkMessage propertyContentLodgingLinkMessage, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214851B(propertyContentLodgingLinkMessage, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m214853D(Function2 function2, PropertyContentLodgingLinkMessage propertyContentLodgingLinkMessage) {
        String value = propertyContentLodgingLinkMessage.getLink().getUri().getValue();
        PropertyContentLodgingLinkMessage.ClientSideAnalytics clientSideAnalytics = propertyContentLodgingLinkMessage.getLink().getClientSideAnalytics();
        function2.invoke(value, clientSideAnalytics != null ? clientSideAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m214854E(PropertyContentLodgingLinkMessage propertyContentLodgingLinkMessage, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214851B(propertyContentLodgingLinkMessage, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m214855F(final boolean z14, final Badge badge, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-379035425);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(badge) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-379035425, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.TextElement (VipPerksMessaging.kt:315)");
            }
            if (str.length() == 0 || badge != null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.y
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C68755z.m214856G(z14, badge, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C42759h.m134762p(12));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1006485709);
            if (z14) {
                C18465v0.m46468a("•", new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 6, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1006492694);
            if (!StringsKt.m130339n0(str)) {
                C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: sh2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68755z.m214857H(z14, badge, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m214856G(boolean z14, Badge badge, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214855F(z14, badge, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m214857H(boolean z14, Badge badge, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214855F(z14, badge, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214858I(androidx.compose.p019ui.Modifier r22, final sy.PropertyContentSectionGroup r23, boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sh2.C68755z.m214858I(androidx.compose.ui.Modifier, sy.hh, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214859J(final sy.PropertyContentSectionGroup.Section r19, final java.util.List<sy.PropertyContentSectionGroup.Section> r20, final sy.PropertyContentSectionGroup.Section r21, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r22, int r23, int r24, boolean r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sh2.C68755z.m214859J(sy.hh$p, java.util.List, sy.hh$p, kotlin.jvm.functions.Function2, int, int, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final Unit m214860K(Modifier modifier, PropertyContentSectionGroup propertyContentSectionGroup, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214858I(modifier, propertyContentSectionGroup, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m214861L(ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, InterfaceC74590v interfaceC74590v) {
        if (clientSideImpressionEventAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, C86982b.m272981b(clientSideImpressionEventAnalytics, vr0.f205001h));
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m214862M(Modifier modifier, PropertyContentSectionGroup propertyContentSectionGroup, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214858I(modifier, propertyContentSectionGroup, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m214863N(PropertyContentSectionGroup.Section section, List list, PropertyContentSectionGroup.Section section2, Function2 function2, int i14, int i15, boolean z14, boolean z15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m214859J(section, list, section2, function2, i14, i15, z14, z15, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e6  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214864O(androidx.compose.p019ui.Modifier r24, final sy.PropertyContentSectionGroup.Section r25, boolean r26, kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sh2.C68755z.m214864O(androidx.compose.ui.Modifier, sy.hh$p, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m214865P(String str, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m214866Q(Modifier modifier, PropertyContentSectionGroup.Section section, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214864O(modifier, section, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m214867R(Modifier modifier, PropertyContentSectionGroup.Section section, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214864O(modifier, section, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Badge m214870U(@NotNull PropertyContent.Item item) {
        PropertyContentItemText.Content content;
        PropertyContentText propertyContentText;
        PropertyContentText.Primary primary;
        PropertyContentText.Badge badge;
        Intrinsics.checkNotNullParameter(item, "<this>");
        PropertyContentItemText propertyContentItemText = item.getPropertyContentItemText();
        if (propertyContentItemText == null || (content = propertyContentItemText.getContent()) == null || (propertyContentText = content.getPropertyContentText()) == null || (primary = propertyContentText.getPrimary()) == null || (badge = primary.getBadge()) == null) {
            return null;
        }
        return badge.getBadge();
    }

    /* renamed from: V */
    public static final boolean m214871V(@NotNull PropertyContent.Item item) {
        PropertyContentItemText.Content content;
        PropertyContentText propertyContentText;
        PropertyContentText.Primary primary;
        Intrinsics.checkNotNullParameter(item, "<this>");
        PropertyContentItemText propertyContentItemText = item.getPropertyContentItemText();
        String value = (propertyContentItemText == null || (content = propertyContentItemText.getContent()) == null || (propertyContentText = content.getPropertyContentText()) == null || (primary = propertyContentText.getPrimary()) == null) ? null : primary.getValue();
        if (value != null && !StringsKt.m130339n0(value)) {
            return false;
        }
        PropertyContentLodgingLinkMessage propertyContentLodgingLinkMessage = item.getPropertyContentLodgingLinkMessage();
        String value2 = propertyContentLodgingLinkMessage != null ? propertyContentLodgingLinkMessage.getValue() : null;
        return value2 == null || StringsKt.m130339n0(value2);
    }

    /* renamed from: W */
    public static final AbstractC77610d m214872W(wn3 wn3Var, EnumC77608b enumC77608b) {
        switch (e.f275560a[wn3Var.ordinal()]) {
            case 1:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316513f, enumC77608b);
            case 2:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316514g, enumC77608b);
            case 3:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316515h, enumC77608b);
            case 4:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316516i, enumC77608b);
            case 5:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316517j, enumC77608b);
            case 6:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316518k, enumC77608b);
            case 7:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316519l, enumC77608b);
            case 8:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316520m, enumC77608b);
            default:
                return new AbstractC77610d.Program(EnumC77614h.f316537f);
        }
    }

    /* renamed from: s */
    public static final void m214891s(final Badge badge, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1746571029);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(badge) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1746571029, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.BadgeElement (VipPerksMessaging.kt:300)");
            }
            if (badge == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.o
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C68755z.m214892t(badge, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            Modifier modifierM7557A = C2043r1.m7557A(companion, C18518c.f60317a.m48501x5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7557A);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m214894v(badge, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12244l();
            C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: sh2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68755z.m214893u(badge, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m214892t(Badge badge, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214891s(badge, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m214893u(Badge badge, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214891s(badge, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m214894v(final Badge badge, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC77610d abstractC77610dM214872W;
        Icon icon;
        C62959d c62959dM195969j;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1875841885);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(badge) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1875841885, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.BadgeItem (VipPerksMessaging.kt:287)");
            }
            wn3 theme_temp = badge.getTheme_temp();
            if (theme_temp == null || (abstractC77610dM214872W = m214872W(theme_temp, EnumC77608b.f316456j)) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C68755z.m214895w(badge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Badge.Icon_temp icon_temp = badge.getIcon_temp();
            String token = (icon_temp == null || (icon = icon_temp.getIcon()) == null || (c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null)) == null) ? null : c62959dM195969j.getToken();
            interfaceC3048aMo12172C.mo12271u(-560940720);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            C7810a.m32195a(abstractC77610dM214872W, null, badge.getText(), numM195972m != null ? new AbstractC79166b.a(numM195972m.intValue(), null, null, 6, null) : null, null, interfaceC3048aMo12172C, AbstractC77610d.f316499b | (AbstractC79166b.a.f326108e << 9), 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: sh2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68755z.m214896x(badge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m214895w(Badge badge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214894v(badge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m214896x(Badge badge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214894v(badge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m214897y(final List<PropertyContent.Item> list, final long j14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-660219388);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            j15 = j14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-660219388, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.BadgeList (VipPerksMessaging.kt:229)");
            }
            if (list.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C68755z.m214898z(list, j14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C42759h.m134762p(12));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1980494280);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C34459u5.m102627c(m214870U((PropertyContent.Item) it.next()), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            j15 = j14;
            BoxKt.m7200a(C1882e.m6778d(C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C42759h.m134762p(1)), j15, null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: sh2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68755z.m214850A(list, j15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m214898z(List list, long j14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214897y(list, j14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
