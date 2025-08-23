package io2;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21584o;
import iz2.InterfaceC35841c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import re.SduiInlineNotification;
import re.SduiNotificationIcon;
import s72.C68031g;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import uz2.AbstractC76863d;

/* compiled from: RewardsInlineNotification.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aT\u0010\u000e\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aB\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u0007H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Luz2/d;", "Lwb/c1$b;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "refreshDataAction", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "onLinkClick", "t", "(Luz2/d;Landroidx/compose/ui/Modifier;Liz2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/kc0;", "data", "i", "(Lre/kc0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lre/kc0$r;", "title", "q", "(Lre/kc0$r;Landroidx/compose/runtime/a;I)V", "Lre/kc0$e;", "body", "k", "(Lre/kc0$e;Landroidx/compose/runtime/a;I)V", "Lre/kc0$l;", "link", "n", "(Lre/kc0$l;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: io2.l1 */
/* loaded from: classes2.dex */
public final class C35222l1 {

    /* compiled from: RewardsInlineNotification.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: io2.l1$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SduiInlineNotification f134378d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f134379e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SduiInlineNotification sduiInlineNotification, Function1<? super String, Unit> function1) {
            this.f134378d = sduiInlineNotification;
            this.f134379e = function1;
        }

        /* renamed from: a */
        public final void m105371a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1170538822, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.GenericNotification.<anonymous> (RewardsInlineNotification.kt:103)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, it);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            SduiInlineNotification sduiInlineNotification = this.f134378d;
            Function1<String, Unit> function1 = this.f134379e;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            SduiInlineNotification.Icon1 icon = sduiInlineNotification.getIcon();
            SduiNotificationIcon sduiNotificationIcon = icon != null ? icon.getSduiNotificationIcon() : null;
            interfaceC3048a.mo12271u(-247630372);
            if (sduiNotificationIcon != null) {
                Integer numM195972m = C62963h.m195972m(sduiNotificationIcon.getId(), "icon__", interfaceC3048a, 48, 0);
                interfaceC3048a.mo12271u(-247627379);
                long onOverlay = C2654u.m10476a(interfaceC3048a, 0) ? C21584o.m63419a(interfaceC3048a, 0).getOnOverlay() : Color.INSTANCE.m13138h();
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-247623721);
                if (numM195972m != null) {
                    C18470y.m46503d(numM195972m.intValue(), C68031g.m213507b(sduiNotificationIcon.getSize()), C3519q2.m15206a(companion, "RewardsGenericNotificationIcon"), sduiNotificationIcon.getDescription(), onOverlay, interfaceC3048a, 384, 0);
                    C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion2.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            SduiInlineNotification.Title title = sduiInlineNotification.getTitle();
            interfaceC3048a.mo12271u(-2128552410);
            if (title != null) {
                C35222l1.m105363q(title, interfaceC3048a, SduiInlineNotification.Title.f257973c);
            }
            interfaceC3048a.mo12262r();
            List<SduiInlineNotification.Body> listM201215b = sduiInlineNotification.m201215b();
            SduiInlineNotification.Body body = listM201215b != null ? (SduiInlineNotification.Body) CollectionsKt.firstOrNull(listM201215b) : null;
            interfaceC3048a.mo12271u(-2128548699);
            if (body != null) {
                C35222l1.m105357k(body, interfaceC3048a, SduiInlineNotification.Body.f257941c);
            }
            interfaceC3048a.mo12262r();
            List<SduiInlineNotification.Link> listM201220g = sduiInlineNotification.m201220g();
            SduiInlineNotification.Link link = listM201220g != null ? (SduiInlineNotification.Link) CollectionsKt.firstOrNull(listM201220g) : null;
            interfaceC3048a.mo12271u(-2128544974);
            if (link != null) {
                C35222l1.m105360n(link, function1, interfaceC3048a, SduiInlineNotification.Link.f257957g);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m105371a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m105355i(@NotNull final SduiInlineNotification data, @NotNull final Modifier modifier, @NotNull final Function1<? super String, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1440686024);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1440686024, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.GenericNotification (RewardsInlineNotification.kt:94)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(true, C2043r1.m7573h(C3519q2.m15206a(modifier, "RewardsGenericNotificationCard"), 0.0f, 1, null), null, EnumC68177b.f272713e, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(1170538822, true, new a(data, onLinkClick), interfaceC3048aMo12172C, 54), interfaceC3048a2, 27654, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35222l1.m105356j(data, modifier, onLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m105356j(SduiInlineNotification sduiInlineNotification, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105355i(sduiInlineNotification, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m105357k(final SduiInlineNotification.Body body, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-939859065);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(body) : interfaceC3048aMo12172C.mo12203Q(body) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-939859065, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.GenericNotificationBody (RewardsInlineNotification.kt:154)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "RewardsGenericNotificationBody");
            interfaceC3048aMo12172C.mo12271u(-1203635936);
            boolean z14 = (i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(body));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: io2.j1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35222l1.m105358l(body, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(body.getSduiNotificationPhrase().getCompleteText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35222l1.m105359m(body, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m105358l(SduiInlineNotification.Body body, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, body.getSduiNotificationPhrase().getCompleteText());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m105359m(SduiInlineNotification.Body body, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105357k(body, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m105360n(final SduiInlineNotification.Link link, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1772705318);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(link) : interfaceC3048aMo12172C.mo12203Q(link) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1772705318, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.GenericNotificationLink (RewardsInlineNotification.kt:166)");
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(link.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "RewardsGenericNotificationLink");
            interfaceC3048aMo12172C.mo12271u(-922581671);
            boolean z14 = false;
            boolean z15 = (i15 & 112) == 32;
            if ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(link))) {
                z14 = true;
            }
            boolean z16 = z15 | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: io2.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35222l1.m105362p(function1, link);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35222l1.m105361o(link, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m105361o(SduiInlineNotification.Link link, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105360n(link, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m105362p(Function1 function1, SduiInlineNotification.Link link) {
        SduiInlineNotification.Uri1 uri = link.getUri();
        String value = uri != null ? uri.getValue() : null;
        if (value == null) {
            value = "";
        }
        function1.invoke(value);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m105363q(final SduiInlineNotification.Title title, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1626533031);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(title) : interfaceC3048aMo12172C.mo12203Q(title) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1626533031, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.GenericNotificationTitle (RewardsInlineNotification.kt:141)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "RewardsGenericNotificationTitle");
            interfaceC3048aMo12172C.mo12271u(-26494283);
            boolean z14 = (i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(title));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: io2.h1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35222l1.m105364r(title, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(title.getSduiNotificationPhrase().getCompleteText(), new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35222l1.m105365s(title, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m105364r(SduiInlineNotification.Title title, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, title.getSduiNotificationPhrase().getCompleteText());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m105365s(SduiInlineNotification.Title title, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105363q(title, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105366t(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p699wb.SduiInlineNotificationQuery.Data> r12, androidx.compose.p019ui.Modifier r13, iz2.InterfaceC35841c r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io2.C35222l1.m105366t(uz2.d, androidx.compose.ui.Modifier, iz2.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m105367u(AbstractC76863d abstractC76863d, Modifier modifier, InterfaceC35841c interfaceC35841c, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105366t(abstractC76863d, modifier, interfaceC35841c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
