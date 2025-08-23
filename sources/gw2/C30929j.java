package gw2;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import p662v4.C77246a;
import rb0.LinkEmailCardButton;
import rb0.ManageExternalItemsEntryPointLinkEmailAction;
import sb3.AbstractC68185j;
import t50.CardButton;
import t50.TripsUISheetToolbar;

/* compiled from: ConnectMailboxSheet.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aK\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a?\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u000ej\u0002`\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001aE\u0010\u0018\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u000ej\u0002`\u0011H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a?\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u000ej\u0002`\u0011H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010\"\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\"\u0010#*.\u0010$\"\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u000e2\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u000e¨\u0006%"}, m122960d2 = {"Lrb0/q0;", "content", "Landroidx/compose/material/f2;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "Lke/l;", "onCloseClick", "k", "(Lrb0/q0;Landroidx/compose/material/f2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function2;", "Lrb0/s$c;", "Lrb0/s$b;", "Lcom/eg/shareduicomponents/trips/tripItems/external/ConnectMailBox;", "connectMailBox", "t", "(Lrb0/q0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "Lrb0/q0$b;", OTUXParamsKeys.OT_UX_BUTTONS, "i", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "emailButton", "onClick", "o", "(Lrb0/q0$b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "resource", "Lt50/a;", "button", "r", "(Ljava/lang/Integer;Lt50/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "ConnectMailBox", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw2.j */
/* loaded from: classes2.dex */
public final class C30929j {

    /* compiled from: ConnectMailboxSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gw2.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsEntryPointLinkEmailAction f115678d;

        /* renamed from: e */
        public final /* synthetic */ C30935l f115679e;

        /* compiled from: ConnectMailboxSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.j$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89735a extends FunctionReferenceImpl implements Function2<LinkEmailCardButton.Primer, LinkEmailCardButton.ErrorToast, Unit> {
            public C89735a(Object obj) {
                super(2, obj, C30935l.class, "connect", "connect(Lcom/bex/graphqlmodels/trips/tripitems/external/fragment/LinkEmailCardButton$Primer;Lcom/bex/graphqlmodels/trips/tripitems/external/fragment/LinkEmailCardButton$ErrorToast;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(LinkEmailCardButton.Primer primer, LinkEmailCardButton.ErrorToast errorToast) {
                m92188r(primer, errorToast);
                return Unit.f159932a;
            }

            /* renamed from: r */
            public final void m92188r(LinkEmailCardButton.Primer p04, LinkEmailCardButton.ErrorToast p14) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                Intrinsics.checkNotNullParameter(p14, "p1");
                ((C30935l) this.receiver).m92194d(p04, p14);
            }
        }

        public a(ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailAction, C30935l c30935l) {
            this.f115678d = manageExternalItemsEntryPointLinkEmailAction;
            this.f115679e = c30935l;
        }

        /* renamed from: a */
        public final void m92187a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(466091609, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.ConnectMailboxSheet.<anonymous> (ConnectMailboxSheet.kt:89)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
            ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailAction = this.f115678d;
            C30935l c30935l = this.f115679e;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7561E);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-1526429099);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c30935l);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89735a(c30935l);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30929j.m92183t(manageExternalItemsEntryPointLinkEmailAction, null, (Function2) ((KFunction) objMo12199O), interfaceC3048a, 0, 2);
            interfaceC3048a.mo12271u(-1526427396);
            if (((Boolean) C77246a.m242495c(c30935l.m92195f(), null, null, null, interfaceC3048a, 0, 7).getValue()).booleanValue()) {
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C1998d1.m7352o(C3519q2.m15206a(c2024l.mo7508d(companion, companion2.m12799b()), "loading-spinner"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null), null, interfaceC3048a, AbstractC68185j.c.f272778j, 4);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92187a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConnectMailboxSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f115680d;

        /* renamed from: e */
        public final /* synthetic */ CardButton f115681e;

        public b(Integer num, CardButton cardButton) {
            this.f115680d = num;
            this.f115681e = cardButton;
        }

        /* renamed from: a */
        public final void m92189a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1510581671, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.MailboxButton.<anonymous> (ConnectMailboxSheet.kt:189)");
            }
            C30929j.m92181r(this.f115680d, this.f115681e, null, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92189a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m92172i(final List<ManageExternalItemsEntryPointLinkEmailAction.EmailButton> list, Modifier modifier, final Function2<? super LinkEmailCardButton.Primer, ? super LinkEmailCardButton.ErrorToast, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1362062667);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1362062667, i16, -1, "com.eg.shareduicomponents.trips.tripItems.external.ButtonSection (ConnectMailboxSheet.kt:162)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1400327182);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                m92178o((ManageExternalItemsEntryPointLinkEmailAction.EmailButton) it.next(), null, function2, interfaceC3048aMo12172C, i16 & 896, 2);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30929j.m92173j(list, modifier2, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m92173j(List list, Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92172i(list, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f6  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92174k(@org.jetbrains.annotations.NotNull final rb0.ManageExternalItemsEntryPointLinkEmailAction r32, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2738f2 r33, androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30929j.m92174k(rb0.q0, androidx.compose.material.f2, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m92176m(Function1 function1, TripsUISheetToolbar tripsUISheetToolbar, Function0 function0) {
        function1.invoke(tripsUISheetToolbar.getCloseAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m92177n(ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailAction, C2738f2 c2738f2, Modifier modifier, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92174k(manageExternalItemsEntryPointLinkEmailAction, c2738f2, modifier, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92178o(rb0.ManageExternalItemsEntryPointLinkEmailAction.EmailButton r26, androidx.compose.p019ui.Modifier r27, final kotlin.jvm.functions.Function2<? super rb0.LinkEmailCardButton.Primer, ? super rb0.LinkEmailCardButton.ErrorToast, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30929j.m92178o(rb0.q0$b, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m92179p(LinkEmailCardButton linkEmailCardButton, Function2 function2) {
        function2.invoke(linkEmailCardButton.getPrimer(), linkEmailCardButton.getErrorToast());
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m92180q(ManageExternalItemsEntryPointLinkEmailAction.EmailButton emailButton, Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92178o(emailButton, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92181r(final java.lang.Integer r22, t50.CardButton r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30929j.m92181r(java.lang.Integer, t50.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m92182s(Integer num, CardButton cardButton, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92181r(num, cardButton, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0195 A[LOOP:0: B:63:0x018f->B:65:0x0195, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0212 A[LOOP:1: B:67:0x020c->B:69:0x0212, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92183t(final rb0.ManageExternalItemsEntryPointLinkEmailAction r25, androidx.compose.p019ui.Modifier r26, final kotlin.jvm.functions.Function2<? super rb0.LinkEmailCardButton.Primer, ? super rb0.LinkEmailCardButton.ErrorToast, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30929j.m92183t(rb0.q0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m92184u(ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailAction, Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92183t(manageExternalItemsEntryPointLinkEmailAction, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Context m92175l(Context context) {
        return context;
    }
}
