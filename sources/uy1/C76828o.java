package uy1;

import android.content.Context;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import db3.C21570a;
import db3.C21571b;
import db3.C21575f;
import ge.EgdsHeading;
import ke.ClientSideAnalytics;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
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
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qq1.C62931l;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uy1.C76828o;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: DestinationHero.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a;\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\r\u001a;\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Luy1/e;", "destinationHeroData", "Lkotlin/Function1;", "", "", "onTravelGuideClick", "j", "(Luy1/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ln0/f1;", "imageHeight", "Ltz2/v;", "tracking", "p", "(Ln0/f1;Ltz2/v;Lkotlin/jvm/functions/Function1;Luy1/e;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "n", "(Landroidx/compose/ui/Modifier;Ltz2/v;Lkotlin/jvm/functions/Function1;Luy1/e;Landroidx/compose/runtime/a;I)V", IconElement.JSON_PROPERTY_ICON, "iconContentDescription", "s", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", NotificationMessage.NOTIF_KEY_SUB_TITLE, "title", "w", "superTitle", "u", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uy1.o */
/* loaded from: classes18.dex */
public final class C76828o {

    /* compiled from: DestinationHero.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uy1.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53434f1 f311722d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f311723e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f311724f;

        /* renamed from: g */
        public final /* synthetic */ DestinationHeroData f311725g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53434f1 interfaceC53434f1, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1, DestinationHeroData destinationHeroData) {
            this.f311722d = interfaceC53434f1;
            this.f311723e = interfaceC74590v;
            this.f311724f = function1;
            this.f311725g = destinationHeroData;
        }

        /* renamed from: a */
        public final void m240655a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-978726453, i14, -1, "com.eg.shareduicomponents.destination.hero.DestinationHero.<anonymous>.<anonymous> (DestinationHero.kt:87)");
            }
            C76828o.m240644p(this.f311722d, this.f311723e, this.f311724f, this.f311725g, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m240655a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationHero.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uy1.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f311726d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f311727e;

        /* renamed from: f */
        public final /* synthetic */ DestinationHeroData f311728f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f311729g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, Function1<? super String, Unit> function1, DestinationHeroData destinationHeroData, InterfaceC74590v interfaceC74590v) {
            this.f311726d = modifier;
            this.f311727e = function1;
            this.f311728f = destinationHeroData;
            this.f311729g = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m240657h(Function1 function1, DestinationHeroData destinationHeroData, InterfaceC74590v interfaceC74590v) {
            function1.invoke(destinationHeroData.getTravelGuideUrl());
            C68042r.m213549l(interfaceC74590v, destinationHeroData.getClickAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m240658g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(808353037, i14, -1, "com.eg.shareduicomponents.destination.hero.DestinationHeroBottomContent.<anonymous> (DestinationHero.kt:165)");
            }
            Modifier modifier = this.f311726d;
            final Function1<String, Unit> function1 = this.f311727e;
            final DestinationHeroData destinationHeroData = this.f311728f;
            final InterfaceC74590v interfaceC74590v = this.f311729g;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion3, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C76828o.m240651w(destinationHeroData.getSubtitle(), destinationHeroData.getTitle(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierMo7513c = c2038p1.mo7513c(companion3, companion.m12806i());
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(C1882e.m6778d(BorderKt.m6643e(modifierMo7513c, C1962k.m7183a(c18518c.m48469t5(interfaceC3048a, i15), C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b)), C2329e.m8720d(c18518c.m48493w5(interfaceC3048a, i15))), Color.INSTANCE.m13137g(), null, 2, null), c18518c.m48120B5(interfaceC3048a, i15));
            interfaceC3048a.mo12271u(-311230864);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(destinationHeroData) | interfaceC3048a.mo12203Q(interfaceC74590v);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uy1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76828o.b.m240657h(function1, destinationHeroData, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(modifierM7348k, false, null, null, (Function0) objMo12199O, 7, null), "DestinationHeroIcon");
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a, 6);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            C76828o.m240647s(destinationHeroData.getIcon(), destinationHeroData.getIconContentDescription(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m240658g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationHero.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uy1.o$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f311730d;

        /* renamed from: e */
        public final /* synthetic */ String f311731e;

        public c(Modifier modifier, String str) {
            this.f311730d = modifier;
            this.f311731e = str;
        }

        /* renamed from: a */
        public final void m240659a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-993061994, i14, -1, "com.eg.shareduicomponents.destination.hero.DestinationHeroTopContent.<anonymous> (DestinationHero.kt:241)");
            }
            C62931l.m195906b(this.f311730d, new EgdsHeading(this.f311731e, um0.f202303j), null, null, 0, interfaceC3048a, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m240659a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m240638j(@NotNull final DestinationHeroData destinationHeroData, @NotNull final Function1<? super String, Unit> onTravelGuideClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(destinationHeroData, "destinationHeroData");
        Intrinsics.checkNotNullParameter(onTravelGuideClick, "onTravelGuideClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1401248543);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(destinationHeroData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTravelGuideClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1401248543, i15, -1, "com.eg.shareduicomponents.destination.hero.DestinationHero (DestinationHero.kt:63)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1313101291);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1313099531);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7563G = C2043r1.m7563G(companion2, null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(modifierM7563G, C42759h.m134762p(c18518c.m48404l4(interfaceC3048aMo12172C, i16) + c18518c.m48215N4(interfaceC3048aMo12172C, i16)));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-1628151572);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: uy1.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76828o.m240639k(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion2, (Function1) objMo12199O3);
            ClientSideAnalytics impressionAnalytics = destinationHeroData.getImpressionAnalytics();
            String referrerId = impressionAnalytics != null ? impressionAnalytics.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str = referrerId;
            ComposableSize composableSize = new ComposableSize(interfaceC53434f1.getIntValue(), interfaceC53434f12.getIntValue());
            interfaceC3048aMo12172C.mo12271u(-1628140598);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationHeroData);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: uy1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76828o.m240640l(tracking, destinationHeroData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(destinationHeroData.getBackgroundImage(), false, null, false, 14, null), C3519q2.m15206a(C78233p.m245735z(modifierM14150a, str, composableSize, false, false, false, null, (Function0) objMo12199O4, 60, null), "DestinationHeroImage"), destinationHeroData.getContentDescription(), new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247572i, null, null, 0, false, null, null, null, C76975c.m241308e(-978726453, true, new a(interfaceC53434f1, tracking, onTravelGuideClick, destinationHeroData), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24576, 384, 4064);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76828o.m240641m(destinationHeroData, onTravelGuideClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m240639k(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53434f1.setIntValue(C42769r.m134845f(it.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134846g(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m240640l(InterfaceC74590v interfaceC74590v, DestinationHeroData destinationHeroData) {
        C68042r.m213549l(interfaceC74590v, destinationHeroData.getImpressionAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m240641m(DestinationHeroData destinationHeroData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240638j(destinationHeroData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m240642n(final Modifier modifier, final InterfaceC74590v interfaceC74590v, final Function1<? super String, Unit> function1, final DestinationHeroData destinationHeroData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1567432871);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(destinationHeroData) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1567432871, i15, -1, "com.eg.shareduicomponents.destination.hero.DestinationHeroBottomContent (DestinationHero.kt:163)");
            }
            C21575f.m63405d(C21571b.m63344a(interfaceC3048aMo12172C, 0), C76975c.m241308e(808353037, true, new b(modifier, function1, destinationHeroData, interfaceC74590v), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76828o.m240643o(modifier, interfaceC74590v, function1, destinationHeroData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m240643o(Modifier modifier, InterfaceC74590v interfaceC74590v, Function1 function1, DestinationHeroData destinationHeroData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240642n(modifier, interfaceC74590v, function1, destinationHeroData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m240644p(final InterfaceC53434f1 interfaceC53434f1, final InterfaceC74590v interfaceC74590v, final Function1<? super String, Unit> function1, final DestinationHeroData destinationHeroData, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC53434f1 interfaceC53434f12;
        int i15;
        DestinationHeroData destinationHeroData2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1973584635);
        if ((i14 & 6) == 0) {
            interfaceC53434f12 = interfaceC53434f1;
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53434f12) ? 4 : 2) | i14;
        } else {
            interfaceC53434f12 = interfaceC53434f1;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            destinationHeroData2 = destinationHeroData;
            i15 |= interfaceC3048aMo12172C.mo12203Q(destinationHeroData2) ? 2048 : 1024;
        } else {
            destinationHeroData2 = destinationHeroData;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1973584635, i15, -1, "com.eg.shareduicomponents.destination.hero.DestinationHeroContent (DestinationHero.kt:104)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7574i = C2043r1.m7574i(companion, C20502s.m59796c(interfaceC53434f12.getIntValue(), null, interfaceC3048aMo12172C, 0, 1));
            AbstractC3154b0.Companion companion2 = AbstractC3154b0.INSTANCE;
            Color.Companion companion3 = Color.INSTANCE;
            Modifier modifierM6776b = C1882e.m6776b(modifierM7574i, AbstractC3154b0.Companion.m13221m(companion2, C41063f.m123530q(Color.m13116j(companion3.m13137g()), Color.m13116j(companion3.m13137g()), Color.m13116j(companion3.m13131a())), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion4.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6776b);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7571f, c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48501x5(interfaceC3048aMo12172C, i16), c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48501x5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion4.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            Modifier modifierM15206a = C3519q2.m15206a(companion, "DestinationHeroSuperTitle");
            interfaceC3048aMo12172C.mo12271u(319521286);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: uy1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76828o.m240645q((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m240649u(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), destinationHeroData2.getSuperTitle(), interfaceC3048aMo12172C, 0);
            m240642n(C2043r1.m7573h(c2024l.mo7508d(companion, companion4.m12799b()), 0.0f, 1, null), interfaceC74590v, function1, destinationHeroData2, interfaceC3048aMo12172C, i15 & 8176);
            interfaceC3048aMo12172C.mo12244l();
            BoxKt.m7200a(C2043r1.m7573h(C1998d1.m7352o(C1882e.m6778d(C3080h.m12843a(c2024l.mo7508d(companion, companion4.m12799b()), C2329e.m8722f(c18518c.m48152F5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null)), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76828o.m240646r(interfaceC53434f1, interfaceC74590v, function1, destinationHeroData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m240645q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m240646r(InterfaceC53434f1 interfaceC53434f1, InterfaceC74590v interfaceC74590v, Function1 function1, DestinationHeroData destinationHeroData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240644p(interfaceC53434f1, interfaceC74590v, function1, destinationHeroData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m240647s(final String str, String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(348724517);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(348724517, i15, -1, "com.eg.shareduicomponents.destination.hero.DestinationHeroIcon (DestinationHero.kt:206)");
            }
            str3 = str2;
            C18470y.m46503d(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), str), EnumC59867a.f237976g, null, str3, C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76828o.m240648t(str, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m240648t(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240647s(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m240649u(final Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1023114038);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1023114038, i15, -1, "com.eg.shareduicomponents.destination.hero.DestinationHeroTopContent (DestinationHero.kt:239)");
            }
            C21575f.m63405d(C21570a.m63343a(interfaceC3048aMo12172C, 0), C76975c.m241308e(-993061994, true, new c(modifier, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76828o.m240650v(modifier, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m240650v(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240649u(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m240651w(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2072677929);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2072677929, i15, -1, "com.eg.shareduicomponents.destination.hero.DestinationTitleAndSubtitle (DestinationHero.kt:219)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, "DestinationHeroSubtitle"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.b.f208126f << 3), 56);
            C62931l.m195906b(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "DestinationHeroTitle"), new EgdsHeading(str2, um0.f202303j), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76828o.m240652x(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m240652x(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240651w(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
