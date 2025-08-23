package sh2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardBadge;
import java.util.List;
import jf2.C36589b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;
import rf2.C65381z;
import rz2.C66903q;
import s72.C68039o;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sh2.C68735f;
import sy.PropertyHighlightSection;
import sy.PropertyHighlightSectionFragment;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import zz2.C89025f;

/* compiled from: VipMessaging.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aB\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\r\u0010\f\u001a\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0005*\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017*\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsy/zj;", "data", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "learnMoreClick", "j", "(Landroidx/compose/ui/Modifier;Lsy/zj;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "m", "Lsy/zj$d;", "header", PhoneLaunchActivity.TAG, "(Lsy/zj$d;Landroidx/compose/runtime/a;I)V", "description", "h", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "u", "(Lsy/zj;)Ljava/lang/String;", "", "Lsy/zj$b;", "t", "(Lsy/zj;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sh2.f */
/* loaded from: classes19.dex */
public final class C68735f {

    /* compiled from: VipMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh2.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f275465d;

        /* renamed from: e */
        public final /* synthetic */ PropertyHighlightSectionFragment f275466e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f275467f;

        /* compiled from: VipMessaging.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sh2.f$a$a, reason: collision with other inner class name */
        public static final class C90130a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f275468d;

            /* renamed from: e */
            public final /* synthetic */ PropertyHighlightSectionFragment f275469e;

            /* renamed from: f */
            public final /* synthetic */ Function1<String, Unit> f275470f;

            /* JADX WARN: Multi-variable type inference failed */
            public C90130a(Modifier modifier, PropertyHighlightSectionFragment propertyHighlightSectionFragment, Function1<? super String, Unit> function1) {
                this.f275468d = modifier;
                this.f275469e = propertyHighlightSectionFragment;
                this.f275470f = function1;
            }

            /* renamed from: a */
            public final void m214844a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1892311562, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipMessagingCard.<anonymous>.<anonymous> (VipMessaging.kt:95)");
                }
                C68735f.m214834m(this.f275468d, this.f275469e, this.f275470f, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m214844a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, PropertyHighlightSectionFragment propertyHighlightSectionFragment, Function1<? super String, Unit> function1) {
            this.f275465d = modifier;
            this.f275466e = propertyHighlightSectionFragment;
            this.f275467f = function1;
        }

        /* renamed from: a */
        public final void m214843a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1983401412, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipMessagingCard.<anonymous> (VipMessaging.kt:88)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(-1892311562, true, new C90130a(this.f275465d, this.f275466e, this.f275467f), interfaceC3048a, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(this.f275465d, 0.0f, 1, null), null, false, 3, null), "vipMessagingCard"), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214843a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VipMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh2.f$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyHighlightSectionFragment f275471d;

        public b(PropertyHighlightSectionFragment propertyHighlightSectionFragment) {
            this.f275471d = propertyHighlightSectionFragment;
        }

        /* renamed from: a */
        public final void m214845a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1541214416, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipMessagingCardContent.<anonymous>.<anonymous> (VipMessaging.kt:120)");
            }
            PropertyHighlightSectionFragment.Header header = this.f275471d.getHeader();
            interfaceC3048a.mo12271u(-1986513959);
            if (header != null) {
                C68735f.m214827f(header, interfaceC3048a, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            String strM214842u = C68735f.m214842u(this.f275471d);
            if (strM214842u != null) {
                C68735f.m214829h(strM214842u, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214845a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VipMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh2.f$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyHighlightSectionFragment f275472d;

        public c(PropertyHighlightSectionFragment propertyHighlightSectionFragment) {
            this.f275472d = propertyHighlightSectionFragment;
        }

        /* renamed from: a */
        public final void m214846a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1405187119, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipMessagingCardContent.<anonymous>.<anonymous> (VipMessaging.kt:128)");
            }
            List listM214841t = C68735f.m214841t(this.f275472d);
            if (listM214841t != null) {
                C65381z.m204523A(C65381z.m204529G(listM214841t), 0, 0, 0, null, null, false, false, false, interfaceC3048a, 0, 510);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214846a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VipMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sh2.f$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyHighlightSectionFragment f275473d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2039q f275474e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f275475f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(PropertyHighlightSectionFragment propertyHighlightSectionFragment, InterfaceC2039q interfaceC2039q, Function1<? super String, Unit> function1) {
            this.f275473d = propertyHighlightSectionFragment;
            this.f275474e = interfaceC2039q;
            this.f275475f = function1;
        }

        /* renamed from: h */
        public static final Unit m214848h(InterfaceC74590v interfaceC74590v, PropertyHighlightSectionFragment.FooterLink footerLink, Function1 function1) {
            PropertyHighlightSectionFragment.ClientSideAnalytics clientSideAnalytics = footerLink.getLink().getClientSideAnalytics();
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics != null ? clientSideAnalytics.getClientSideAnalytics() : null);
            function1.invoke(footerLink.getLink().getUri().getValue());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m214849g(InterfaceC3048a interfaceC3048a, int i14) {
            Icon icon;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1269159822, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipMessagingCardContent.<anonymous>.<anonymous> (VipMessaging.kt:133)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
            final PropertyHighlightSectionFragment.FooterLink footerLink = this.f275473d.getFooterLink();
            if (footerLink != null) {
                InterfaceC2039q interfaceC2039q = this.f275474e;
                final Function1<String, Unit> function1 = this.f275475f;
                String value = footerLink.getValue();
                PropertyHighlightSectionFragment.Icon1 icon2 = footerLink.getIcon();
                C62959d c62959dM195969j = null;
                if (icon2 != null && (icon = icon2.getIcon()) != null) {
                    c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null);
                }
                Modifier modifierM15206a = C3519q2.m15206a(interfaceC2039q.mo7548c(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12807j()), "learnMore");
                interfaceC3048a.mo12271u(1487578788);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a.mo12203Q(footerLink) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sh2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68735f.d.m214848h(interfaceC74590vM234673a, footerLink, function1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C65381z.m204525C(value, null, c62959dM195969j, 0, modifierM15206a, null, (Function0) objMo12199O, interfaceC3048a, C62959d.f251130g << 6, 42);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214849g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m214827f(final PropertyHighlightSectionFragment.Header header, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1314354423);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(header) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1314354423, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.Header (VipMessaging.kt:158)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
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
            PropertyHighlightSection propertyHighlightSection = header.getPropertyHighlightSection();
            PropertyHighlightSection.Mark mark = propertyHighlightSection.getMark();
            interfaceC3048aMo12172C.mo12271u(-430632526);
            if (mark == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C62974s.m195993d(null, C62974s.m196001l(mark.getMark(), null, 1, null), Integer.valueOf(C18515R.color.typography__heading__text_color), false, "vipMessagingMark", null, interfaceC3048a2, (C62970o.f251191d << 3) | 27648, 33);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-430623584);
            if (propertyHighlightSection.getMark() != null && propertyHighlightSection.getEgdsStandardBadge() != null) {
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            PropertyHighlightSection.EgdsStandardBadge egdsStandardBadge = propertyHighlightSection.getEgdsStandardBadge();
            EgdsStandardBadge egdsStandardBadge2 = egdsStandardBadge != null ? egdsStandardBadge.getEgdsStandardBadge() : null;
            interfaceC3048a2.mo12271u(-430616249);
            if (egdsStandardBadge2 != null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C7810a.m32195a(new AbstractC77610d.Loyalty(C68039o.m213530j(egdsStandardBadge2.getTheme()), EnumC77608b.f316457k), C3519q2.m15206a(companion, "vipMessagingBadge"), egdsStandardBadge2.getText(), null, null, interfaceC3048a3, AbstractC77610d.Loyalty.f316501e | 48, 24);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68735f.m214828g(header, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m214828g(PropertyHighlightSectionFragment.Header header, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214827f(header, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m214829h(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(823459969);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(823459969, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.SubSectionDescription (VipMessaging.kt:186)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68735f.m214830i(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m214830i(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214829h(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m214831j(@NotNull final Modifier modifier, final PropertyHighlightSectionFragment propertyHighlightSectionFragment, @NotNull final Function1<? super String, Unit> learnMoreClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(learnMoreClick, "learnMoreClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1117969788);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertyHighlightSectionFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(learnMoreClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1117969788, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipMessagingCard (VipMessaging.kt:78)");
            }
            interfaceC3048aMo12172C.mo12271u(905770309);
            if (propertyHighlightSectionFragment == null) {
                C89025f.m279683f("VipMessaging", "Property Highlight Section data not found", null, C41076s.m123584f(TuplesKt.m122991a("LoB", "Lodging")), interfaceC3048aMo12172C, 3126, 4);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C68735f.m214832k(modifier, propertyHighlightSectionFragment, learnMoreClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12262r();
            C53482q.m167585a(C66903q.m209722U().m167645d(new C36589b((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()))), C76975c.m241308e(-1983401412, true, new a(modifier, propertyHighlightSectionFragment, learnMoreClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: sh2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68735f.m214833l(modifier, propertyHighlightSectionFragment, learnMoreClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m214832k(Modifier modifier, PropertyHighlightSectionFragment propertyHighlightSectionFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214831j(modifier, propertyHighlightSectionFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m214833l(Modifier modifier, PropertyHighlightSectionFragment propertyHighlightSectionFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214831j(modifier, propertyHighlightSectionFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m214834m(final Modifier modifier, final PropertyHighlightSectionFragment propertyHighlightSectionFragment, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(758470701);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertyHighlightSectionFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(758470701, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.vipmessaging.VipMessagingCardContent (VipMessaging.kt:111)");
            }
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            C65381z.m204555w(C76975c.m241308e(1541214416, true, new b(propertyHighlightSectionFragment), interfaceC3048aMo12172C, 54), C76975c.m241308e(1405187119, true, new c(propertyHighlightSectionFragment), interfaceC3048aMo12172C, 54), C76975c.m241308e(1269159822, true, new d(propertyHighlightSectionFragment, C2044s.f10280a, function1), interfaceC3048aMo12172C, 54), "vipMessaging", c2008g.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 3510, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sh2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68735f.m214835n(modifier, propertyHighlightSectionFragment, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m214835n(Modifier modifier, PropertyHighlightSectionFragment propertyHighlightSectionFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214834m(modifier, propertyHighlightSectionFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final List<PropertyHighlightSectionFragment.Content> m214841t(PropertyHighlightSectionFragment propertyHighlightSectionFragment) {
        List<PropertyHighlightSectionFragment.SubSection> listM222712d = propertyHighlightSectionFragment.m222712d();
        if (listM222712d.isEmpty()) {
            listM222712d = null;
        }
        if (listM222712d != null) {
            return listM222712d.get(0).m222729a();
        }
        return null;
    }

    /* renamed from: u */
    public static final String m214842u(PropertyHighlightSectionFragment propertyHighlightSectionFragment) {
        List<PropertyHighlightSectionFragment.SubSection> listM222712d = propertyHighlightSectionFragment.m222712d();
        if (listM222712d.isEmpty()) {
            listM222712d = null;
        }
        if (listM222712d != null) {
            return listM222712d.get(0).getDescription();
        }
        return null;
    }
}
