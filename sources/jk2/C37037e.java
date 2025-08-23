package jk2;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import eb3.C24469a;
import ge.EgdsInlineLink;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jk2.C37037e;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hn0;
import md0.uq4;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p307i2.C33519j;
import p415lq.BaggageInformation;
import p415lq.FlightsPhraseItems;
import p658v0.C76975c;

/* compiled from: FlightBaggageInfo.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Llq/a;", "defaultBaggageInfo", "Landroidx/compose/ui/Modifier;", "modifier", "", PhoneLaunchActivity.TAG, "(Llq/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "topic", "detail", "d", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Llq/a$a;", "Lge/n7;", "k", "(Llq/a$a;)Lge/n7;", "Landroid/content/Context;", "context", "url", "j", "(Landroid/content/Context;Ljava/lang/String;)V", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jk2.e */
/* loaded from: classes2.dex */
public final class C37037e {

    /* compiled from: FlightBaggageInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jk2.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f142094d;

        /* renamed from: e */
        public final /* synthetic */ String f142095e;

        /* renamed from: f */
        public final /* synthetic */ List<BaggageInformation.Detail> f142096f;

        /* renamed from: g */
        public final /* synthetic */ List<BaggageInformation.BagFeesMoreInfo> f142097g;

        /* renamed from: h */
        public final /* synthetic */ Context f142098h;

        public a(Modifier modifier, String str, List<BaggageInformation.Detail> list, List<BaggageInformation.BagFeesMoreInfo> list2, Context context) {
            this.f142094d = modifier;
            this.f142095e = str;
            this.f142096f = list;
            this.f142097g = list2;
            this.f142098h = context;
        }

        /* renamed from: h */
        public static final Unit m110651h(Context context, AbstractC9070a action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof AbstractC9070a.a) {
                HttpURI httpURI = ((AbstractC9070a.a) action).getLink().getResource().getUri().getHttpURI();
                C37037e.m110647j(context, httpURI != null ? httpURI.getValue() : null);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m110652g(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-395628566, i14, -1, "com.eg.shareduicomponents.packages.udp.flightsProductCard.baggageInfo.FlightBaggageInfo.<anonymous> (FlightBaggageInfo.kt:51)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f142094d, "FlightsBaggageInfo");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48517z5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048a2, i15));
            String str = this.f142095e;
            List<BaggageInformation.Detail> list = this.f142096f;
            List<BaggageInformation.BagFeesMoreInfo> list2 = this.f142097g;
            final Context context = this.f142098h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99530f(), null, 10, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Object obj = null;
            C18465v0.m46468a(str, bVar, C2043r1.m7573h(companion2, 0.0f, 1, null), 0, 0, null, interfaceC3048a2, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(396949863);
            if (list != null) {
                for (BaggageInformation.Detail detail : list) {
                    C37037e.m110641d(detail.getTopic(), detail.getBaggageDetail(), interfaceC3048a2, 0);
                }
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(396956162);
            for (BaggageInformation.BagFeesMoreInfo bagFeesMoreInfo : list2) {
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, obj);
                EgdsSpannableText egdsSpannableTextM110648k = C37037e.m110648k(bagFeesMoreInfo);
                C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
                interfaceC3048a2.mo12271u(2093166615);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(context);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: jk2.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C37037e.a.m110651h(context, (AbstractC9070a) obj2);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C9098x.m35887w(egdsSpannableTextM110648k, modifierM7573h, eVarM7426g, null, null, null, (Function1) objMo12199O, interfaceC3048a, 432, 56);
                interfaceC3048a2 = interfaceC3048a;
                obj = obj;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m110652g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m110641d(@NotNull String topic, @NotNull String detail, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        final String str2;
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(detail, "detail");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-623351047);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(topic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(detail) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = topic;
            str = detail;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-623351047, i16, -1, "com.eg.shareduicomponents.packages.udp.flightsProductCard.baggageInfo.BaggageItem (FlightBaggageInfo.kt:92)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C33519j.Companion companion3 = C33519j.INSTANCE;
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, companion3.m99530f(), null, 11, null);
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            int i17 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(topic, bVar, modifierM7538e, 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | (i17 << 3), 56);
            str = detail;
            str2 = topic;
            C18465v0.m46468a(str, new AbstractC52073a.b(null, null, companion3.m99526b(), null, 11, null), InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (i17 << 3), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jk2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37037e.m110642e(str2, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m110642e(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110641d(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m110643f(@NotNull final BaggageInformation defaultBaggageInfo, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(defaultBaggageInfo, "defaultBaggageInfo");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1452258621);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(defaultBaggageInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1452258621, i15, -1, "com.eg.shareduicomponents.packages.udp.flightsProductCard.baggageInfo.FlightBaggageInfo (FlightBaggageInfo.kt:43)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String label = defaultBaggageInfo.getLabel();
            List<BaggageInformation.Detail> listM140188b = defaultBaggageInfo.m140188b();
            List<BaggageInformation.BagFeesMoreInfo> listM140187a = defaultBaggageInfo.m140187a();
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1548584491);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(1548585228);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C24469a.m72288b(eGDSColorThemeM63419a, null, false, C76975c.m241308e(-395628566, true, new a(modifier, label, listM140188b, listM140187a, context), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jk2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37037e.m110644g(defaultBaggageInfo, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m110644g(BaggageInformation baggageInformation, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110643f(baggageInformation, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m110647j(Context context, String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        C0149a.startActivity(context, new Intent("android.intent.action.VIEW", Uri.parse(str)), null);
    }

    /* renamed from: k */
    public static final EgdsSpannableText m110648k(BaggageInformation.BagFeesMoreInfo bagFeesMoreInfo) {
        EgdsSpannableText.InlineContent inlineContent;
        List listM123527n = C41063f.m123527n();
        List<BaggageInformation.Item> listM140190a = bagFeesMoreInfo.m140190a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM140190a) {
            BaggageInformation.Item item = (BaggageInformation.Item) obj;
            if (item.getFlightsPhraseItems().getOnFlightsPhraseTextNode() != null || item.getFlightsPhraseItems().getOnFlightsPhraseLinkNode() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FlightsPhraseItems flightsPhraseItems = ((BaggageInformation.Item) it.next()).getFlightsPhraseItems();
            FlightsPhraseItems.OnFlightsPhraseTextNode onFlightsPhraseTextNode = flightsPhraseItems.getOnFlightsPhraseTextNode();
            if (onFlightsPhraseTextNode != null) {
                inlineContent = new EgdsSpannableText.InlineContent("egdsPlainText", null, null, null, null, null, new EgdsStylizedText(onFlightsPhraseTextNode.getText(), null, null, "font__size__200"));
            } else {
                FlightsPhraseItems.OnFlightsPhraseLinkNode onFlightsPhraseLinkNode = flightsPhraseItems.getOnFlightsPhraseLinkNode();
                if (onFlightsPhraseLinkNode == null) {
                    throw new IllegalStateException("Unexpected null: Either textNode or linkNode should be non-null");
                }
                inlineContent = new EgdsSpannableText.InlineContent("egdsInlineLink", null, null, null, null, new EgdsInlineLink(onFlightsPhraseLinkNode.getText(), false, hn0.f192393i, new EgdsInlineLink.LinkAction("linkAction", new UiLinkAction(null, new UiLinkAction.Resource("resource", new ke.Uri("uri", onFlightsPhraseLinkNode.getLink(), new HttpURI(onFlightsPhraseLinkNode.getLink(), onFlightsPhraseLinkNode.getLink()), null, null, null)), uq4.f202407h, new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", vr0.f205000g))))), null);
            }
            arrayList2.add(inlineContent);
        }
        return new EgdsSpannableText(listM123527n, arrayList2, CollectionsKt.m123302E0(bagFeesMoreInfo.m140190a(), null, null, null, 0, null, new Function1() { // from class: jk2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C37037e.m110649l((BaggageInformation.Item) obj2);
            }
        }, 31, null));
    }

    /* renamed from: l */
    public static final CharSequence m110649l(BaggageInformation.Item it) {
        String text;
        Intrinsics.checkNotNullParameter(it, "it");
        FlightsPhraseItems.OnFlightsPhraseTextNode onFlightsPhraseTextNode = it.getFlightsPhraseItems().getOnFlightsPhraseTextNode();
        if (onFlightsPhraseTextNode != null && (text = onFlightsPhraseTextNode.getText()) != null) {
            return text;
        }
        FlightsPhraseItems.OnFlightsPhraseLinkNode onFlightsPhraseLinkNode = it.getFlightsPhraseItems().getOnFlightsPhraseLinkNode();
        return onFlightsPhraseLinkNode != null ? onFlightsPhraseLinkNode.getText() : "";
    }
}
