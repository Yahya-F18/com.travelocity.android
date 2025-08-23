package i72;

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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.AbstractC43223l;
import l72.InterfaceC43219h;
import l72.InterfaceC43220i;
import lt.ContactUsFormError;
import lt.ContactUsOption;
import md0.j40;
import md0.uh1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p358jt.ContactUsOptionSelectionQuery;
import p658v0.C76975c;
import p72.C59687k;
import qr1.C62959d;
import qr1.C62963h;
import uz2.AbstractC76863d;

/* compiled from: ContactUsOptionSelection.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aC\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001aD\u0010\u0016\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000b0\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001a\u001a%\u0010 \u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001eH\u0003¢\u0006\u0004\b \u0010!¨\u0006$²\u0006\u000e\u0010\u0014\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\"8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/f$d;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "category", CancelUrlParams.intent, "Ll72/i;", "actionHandler", "", "p", "(Ln0/d3;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ll72/i;Landroidx/compose/runtime/a;I)V", "Ljt/f$c;", "data", "Lkotlin/Function1;", "Lmd0/j40;", "Lkotlin/ParameterName;", "name", "optionType", "onSelect", "y", "(Ljt/f$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "heading", "l", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "subheading", "n", "Llt/f1;", "Lkotlin/Function0;", "onClick", "j", "(Llt/f1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "showVA", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i72.i0 */
/* loaded from: classes19.dex */
public final class C33780i0 {

    /* compiled from: ContactUsOptionSelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i72.i0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Icon f127684d;

        /* renamed from: e */
        public final /* synthetic */ Icon f127685e;

        /* renamed from: f */
        public final /* synthetic */ String f127686f;

        /* renamed from: g */
        public final /* synthetic */ String f127687g;

        public a(Icon icon, Icon icon2, String str, String str2) {
            this.f127684d = icon;
            this.f127685e = icon2;
            this.f127686f = str;
            this.f127687g = str2;
        }

        /* renamed from: a */
        public final void m100478a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(981940074, i14, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactOption.<anonymous> (ContactUsOptionSelection.kt:161)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            Icon icon = this.f127684d;
            Icon icon2 = this.f127685e;
            String str = this.f127686f;
            String str2 = this.f127687g;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            uh1 size = icon.getSize();
            if (size == null) {
                size = uh1.MEDIUM;
            }
            C62959d c62959dM195969j = C62963h.m195969j(icon, size, null, 2, null);
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
            int i15 = C62959d.f251130g;
            C62963h.m195963d(modifierM7352o, c62959dM195969j, null, null, null, null, interfaceC3048a, i15 << 3, 60);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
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
            C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 60);
            C18465v0.m46468a(str2 == null ? "" : str2, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 60);
            interfaceC3048a.mo12244l();
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
            uh1 size2 = icon2.getSize();
            if (size2 == null) {
                size2 = uh1.MEDIUM;
            }
            C62963h.m195963d(null, C62963h.m195969j(icon2, size2, null, 2, null), null, null, null, null, interfaceC3048a, i15 << 3, 61);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m100478a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m100451A(ContactUsOptionSelectionQuery.ContactUsOptionsView contactUsOptionsView, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100476y(contactUsOptionsView, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m100461j(final ContactUsOption contactUsOption, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1496158411);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contactUsOption) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1496158411, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactOption (ContactUsOptionSelection.kt:153)");
            }
            function02 = function0;
            C18429g.m45916c(C3519q2.m15206a(Modifier.INSTANCE, "Contact Us Option Selection List View"), null, false, false, false, function02, C76975c.m241308e(981940074, true, new a(contactUsOption.getLeftIcon().getIcon(), contactUsOption.getRightIcon().getIcon(), contactUsOption.getOptionLabel(), contactUsOption.getWaitTime()), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 12) & 458752) | 1572870, 30);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33780i0.m100462k(contactUsOption, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m100462k(ContactUsOption contactUsOption, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100461j(contactUsOption, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m100463l(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1264644875);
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
                C3049b.m12472S(-1264644875, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactOptionHeading (ContactUsOptionSelection.kt:130)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null);
            AbstractC52077e.f fVar = AbstractC52077e.f.f208203b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "Contact Us Option Selection Heading"), eGDSTypographyAttributes, fVar, interfaceC3048a2, (AbstractC52077e.f.f208212k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33780i0.m100464m(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m100464m(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100463l(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m100465n(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1673805219);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1673805219, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactOptionSubheading (ContactUsOptionSelection.kt:139)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null);
            str2 = str;
            AbstractC52077e.u uVar = AbstractC52077e.u.f208350b;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 5, null), "Contact Us Option Selection Subheading"), eGDSTypographyAttributes, uVar, interfaceC3048a2, (AbstractC52077e.u.f208359k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33780i0.m100466o(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m100466o(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100465n(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m100467p(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ContactUsOptionSelectionQuery.Data>> state, @NotNull final Modifier modifier, @NotNull final String category, @NotNull final String intent, @NotNull final InterfaceC43220i actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ContactUsOptionSelectionQuery.ContactUsOptions contactUsOptions;
        ContactUsOptionSelectionQuery.ContactUsOptionsView contactUsOptionsView;
        InterfaceC53449i1 interfaceC53449i1;
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1647004878);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(category) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(intent) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1647004878, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsOptionSelection (ContactUsOptionSelection.kt:53)");
            }
            interfaceC3048aMo12172C.mo12271u(995212699);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            ContactUsFormError contactUsFormError = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(j40.f193418l, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(995215139);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC76863d<ContactUsOptionSelectionQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(787046853);
                if (m100468q(interfaceC53449i12) == j40.f193414h || m100468q(interfaceC53449i12) == j40.f193417k) {
                    interfaceC3048aMo12172C.mo12271u(787129220);
                    j40 j40VarM100468q = m100468q(interfaceC53449i12);
                    interfaceC3048aMo12172C.mo12271u(995229967);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: i72.z
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C33780i0.m100474w(interfaceC53449i12);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC53449i1 = interfaceC53449i13;
                    i16 = i15;
                    i17 = 16384;
                    C33808w0.m100559b(null, category, intent, j40VarM100468q, null, null, null, false, null, null, null, modifier, (Function0) objMo12199O3, interfaceC3048aMo12172C, (i15 >> 3) & 1008, (i15 & 112) | 384, 2033);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(787458378);
                    ContactUsOptionSelectionQuery.ContactUsOptionsView contactUsOptionsView2 = ((ContactUsOptionSelectionQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getContactUsOptions().getContactUsOptionsView();
                    interfaceC3048aMo12172C.mo12271u(995239283);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: i72.a0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C33780i0.m100475x(interfaceC53449i12, interfaceC53449i13, (j40) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m100476y(contactUsOptionsView2, modifier, (Function1) objMo12199O4, interfaceC3048aMo12172C, (i15 & 112) | 384);
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = i15;
                    interfaceC53449i1 = interfaceC53449i13;
                    i17 = 16384;
                }
                if (m100472u(interfaceC53449i1)) {
                    interfaceC3048aMo12172C.mo12271u(995255123);
                    boolean z14 = (i16 & 57344) == i17 || ((i16 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(actionHandler));
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O5 == companion.m12453a()) {
                        final InterfaceC53449i1 interfaceC53449i14 = interfaceC53449i1;
                        objMo12199O5 = new Function1() { // from class: i72.b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C33780i0.m100469r(actionHandler, interfaceC53449i14, (String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C59687k.m186618b(null, null, null, null, false, null, null, null, (Function1) objMo12199O5, new AbstractC43223l.IntentMessages("AGENT_CONNECT_REQUEST"), false, interfaceC3048aMo12172C, 0, 6, SuggestionResultType.REGION);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(788552275);
                C33810y.m100563b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(995218229);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(788631387);
                ContactUsOptionSelectionQuery.Data data = (ContactUsOptionSelectionQuery.Data) ((AbstractC76863d.Error) value).mo240752a();
                if (data != null && (contactUsOptions = data.getContactUsOptions()) != null && (contactUsOptionsView = contactUsOptions.getContactUsOptionsView()) != null) {
                    contactUsFormError = contactUsOptionsView.getContactUsFormError();
                }
                if (contactUsFormError != null) {
                    C33771e.m100443b(contactUsFormError, interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33780i0.m100470s(state, modifier, category, intent, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final j40 m100468q(InterfaceC53449i1<j40> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: r */
    public static final Unit m100469r(InterfaceC43220i interfaceC43220i, InterfaceC53449i1 interfaceC53449i1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        interfaceC43220i.handle(new InterfaceC43219h.Redirect(url, null, 2, null));
        m100473v(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m100470s(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, String str, String str2, InterfaceC43220i interfaceC43220i, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100467p(interfaceC53426d3, modifier, str, str2, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m100471t(InterfaceC53449i1<j40> interfaceC53449i1, j40 j40Var) {
        interfaceC53449i1.setValue(j40Var);
    }

    /* renamed from: u */
    public static final boolean m100472u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m100473v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w */
    public static final Unit m100474w(InterfaceC53449i1 interfaceC53449i1) {
        m100471t(interfaceC53449i1, j40.f193418l);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m100475x(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, j40 option) {
        Intrinsics.checkNotNullParameter(option, "option");
        m100471t(interfaceC53449i1, option);
        if (m100468q(interfaceC53449i1) == j40.f193416j || m100468q(interfaceC53449i1) == j40.f193415i || m100468q(interfaceC53449i1) == j40.f193413g) {
            m100473v(interfaceC53449i12, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m100476y(final ContactUsOptionSelectionQuery.ContactUsOptionsView contactUsOptionsView, @NotNull final Modifier modifier, @NotNull final Function1<? super j40, Unit> onSelect, InterfaceC3048a interfaceC3048a, final int i14) {
        ContactUsOptionSelectionQuery.OnContactOptionsSheet onContactOptionsSheet;
        ContactUsOptionSelectionQuery.OnContactOptionsSheet onContactOptionsSheet2;
        ContactUsOptionSelectionQuery.OnContactOptionsSheet onContactOptionsSheet3;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1371835100);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(contactUsOptionsView) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSelect) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1371835100, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsOptionSelectionView (ContactUsOptionSelection.kt:108)");
            }
            String heading = (contactUsOptionsView == null || (onContactOptionsSheet3 = contactUsOptionsView.getOnContactOptionsSheet()) == null) ? null : onContactOptionsSheet3.getHeading();
            String subheading = (contactUsOptionsView == null || (onContactOptionsSheet2 = contactUsOptionsView.getOnContactOptionsSheet()) == null) ? null : onContactOptionsSheet2.getSubheading();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            interfaceC3048aMo12172C.mo12271u(77952313);
            if (heading != null) {
                m100463l(heading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(77955301);
            if (subheading != null) {
                m100465n(subheading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<ContactUsOptionSelectionQuery.Option> listM113860b = (contactUsOptionsView == null || (onContactOptionsSheet = contactUsOptionsView.getOnContactOptionsSheet()) == null) ? null : onContactOptionsSheet.m113860b();
            interfaceC3048aMo12172C.mo12271u(77959997);
            if (listM113860b != null) {
                for (final ContactUsOptionSelectionQuery.Option option : listM113860b) {
                    ContactUsOption contactUsOption = option.getContactUsOption();
                    interfaceC3048aMo12172C.mo12271u(519037779);
                    boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(option);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: i72.d0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C33780i0.m100477z(onSelect, option);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m100461j(contactUsOption, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33780i0.m100451A(contactUsOptionsView, modifier, onSelect, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m100477z(Function1 function1, ContactUsOptionSelectionQuery.Option option) {
        function1.invoke(option.getContactUsOption().getOption());
        return Unit.f159932a;
    }
}
