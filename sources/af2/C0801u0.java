package af2;

import af2.C0801u0;
import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.LodgingCardGuestRating;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62970o;
import s72.C68031g;
import s72.C68032h;

/* compiled from: SummarySectionGuestRatingAndFooter.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aD\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0016\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001ad\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\nH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a)\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010\t\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u000bH\u0007¢\u0006\u0004\b$\u0010%\u001a/\u0010)\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\b\b\u0002\u0010\u001c\u001a\u00020\u0017H\u0001¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010\t\u001a\u00020\u0002H\u0001¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Loy/c1$d0;", GrowthMobileProviderImpl.MESSAGE, "", "isFocusable", "", "I", "(Loy/c1$d0;ZLandroidx/compose/runtime/a;II)V", "Laf2/g;", "guestRating", "isCompactCardView", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "actionId", "onClick", "q", "(Laf2/g;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Laf2/j;", IconElement.JSON_PROPERTY_ICON, "G", "(Laf2/j;Landroidx/compose/runtime/a;I)V", "isCarouselCard", "Landroidx/compose/ui/Modifier;", "N", "(ZLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "Laf2/h;", "guestRatingSection", "modifier", "internalRowModifier", "isQuickPreview", "s", "(Laf2/h;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Laf2/i;", "part", "description", "z", "(Laf2/i;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "", "Laf2/b0;", "summarySections", "E", "(ZLjava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Laf2/f;", "footerMessage", "C", "(Laf2/f;ZLandroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: af2.u0 */
/* loaded from: classes19.dex */
public final class C0801u0 {

    /* compiled from: SummarySectionGuestRatingAndFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: af2.u0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GuestRating f3991d;

        /* renamed from: e */
        public final /* synthetic */ boolean f3992e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f3993f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(GuestRating guestRating, boolean z14, Function1<? super String, Unit> function1) {
            this.f3991d = guestRating;
            this.f3992e = z14;
            this.f3993f = function1;
        }

        /* renamed from: i */
        public static final Unit m2604i(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m2605k(Function1 function1, LodgingCardGuestRating.OnShoppingActionableIcon onShoppingActionableIcon) {
            function1.invoke(onShoppingActionableIcon.getActionId());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m2606h(InterfaceC3048a interfaceC3048a, int i14) {
            String accessibility;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(204093935, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.summarysection.GuestRating.<anonymous> (SummarySectionGuestRatingAndFooter.kt:99)");
            }
            if (!this.f3991d.m2524a().isEmpty()) {
                List<LodgingCardPhraseParts> listM2524a = this.f3991d.m2524a();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listM2524a.iterator();
                while (true) {
                    String text = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    LodgingCardPhraseParts lodgingCardPhraseParts = (LodgingCardPhraseParts) it.next();
                    LodgingCardPhrase lodgingCardPhraseText = lodgingCardPhraseParts.getLodgingCardPhraseText();
                    if (lodgingCardPhraseText == null || (accessibility = lodgingCardPhraseText.getAccessibility()) == null) {
                        LodgingCardPhrase lodgingCardPhraseText2 = lodgingCardPhraseParts.getLodgingCardPhraseText();
                        if (lodgingCardPhraseText2 != null) {
                            text = lodgingCardPhraseText2.getText();
                        }
                    } else {
                        text = accessibility;
                    }
                    if (text != null) {
                        arrayList.add(text);
                    }
                }
                String str = (String) CollectionsKt.firstOrNull(arrayList);
                if (str == null) {
                    str = "";
                }
                final String str2 = str;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                for (LodgingCardPhraseParts lodgingCardPhraseParts2 : this.f3991d.m2524a()) {
                    LodgingCardPhraseIcon lodgingCardPhraseIcon = lodgingCardPhraseParts2.getLodgingCardPhraseIcon();
                    interfaceC3048a3.mo12271u(803615643);
                    if (lodgingCardPhraseIcon != null) {
                        C0801u0.m2568G(lodgingCardPhraseIcon, interfaceC3048a3, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a3.mo12262r();
                    LodgingCardPhrase lodgingCardPhraseText3 = lodgingCardPhraseParts2.getLodgingCardPhraseText();
                    interfaceC3048a3.mo12271u(803619654);
                    if (lodgingCardPhraseText3 != null) {
                        boolean z14 = this.f3992e;
                        String accessibility2 = lodgingCardPhraseText3.getAccessibility();
                        if (accessibility2 == null) {
                            accessibility2 = lodgingCardPhraseText3.getText();
                        }
                        C0801u0.m2601z(lodgingCardPhraseText3, z14, accessibility2, interfaceC3048a3, 0, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048a3.mo12262r();
                    final LodgingCardGuestRating.OnShoppingActionableIcon lodgingCardActionableIcon = lodgingCardPhraseParts2.getLodgingCardActionableIcon();
                    interfaceC3048a3.mo12271u(803629437);
                    if (lodgingCardActionableIcon != null) {
                        final Function1<String, Unit> function1 = this.f3993f;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        interfaceC3048a3.mo12271u(659462740);
                        boolean zMo12268t = interfaceC3048a3.mo12268t(str2);
                        Object objMo12199O = interfaceC3048a3.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: af2.s0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C0801u0.a.m2604i(str2, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O);
                        }
                        interfaceC3048a3.mo12262r();
                        Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241497e(companion, true, (Function1) objMo12199O), "GuestRatingActionableIcon");
                        interfaceC3048a3.mo12271u(659472532);
                        boolean zMo12268t2 = interfaceC3048a3.mo12268t(function1) | interfaceC3048a3.mo12203Q(lodgingCardActionableIcon);
                        Object objMo12199O2 = interfaceC3048a3.mo12199O();
                        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: af2.t0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C0801u0.a.m2605k(function1, lodgingCardActionableIcon);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a3.mo12262r();
                        C62963h.m195963d(C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O2, 7, null), C62963h.m195969j(lodgingCardActionableIcon.getIcon().getIcon(), null, null, 3, null), null, null, null, null, interfaceC3048a, C62959d.f251130g << 3, 60);
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a3 = interfaceC3048a;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2606h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m2562A(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m2563B(LodgingCardPhrase lodgingCardPhrase, boolean z14, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2601z(lodgingCardPhrase, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m2564C(@NotNull final FooterMessageData footerMessage, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(footerMessage, "footerMessage");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2097441018);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(footerMessage) : interfaceC3048aMo12172C.mo12203Q(footerMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2097441018, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.summarysection.LodgingFooterMessageItemView (SummarySectionGuestRatingAndFooter.kt:319)");
            }
            C62970o mark = footerMessage.getMark();
            if (mark == null) {
                interfaceC3048aMo12172C.mo12271u(-1537160691);
                C18465v0.m46468a(footerMessage.getText(), z14 ? new AbstractC52073a.c(null, footerMessage.getStyle().getValue(), 0, null, 13, null) : new AbstractC52073a.b(null, footerMessage.getStyle().getValue(), 0, null, 13, null), FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1536708587);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C18470y.m46500a(((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getIdentifier(mark.getId(), CarConstants.KEY_DRAWABLE, ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getPackageName()), EnumC59867a.f237976g, null, mark.getContentDescription(), null, interfaceC3048aMo12172C, 48, 20);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C18465v0.m46468a(footerMessage.getText(), new AbstractC52073a.b(null, footerMessage.getStyle().getValue(), 0, null, 13, null), FocusableKt.m6657c(C1998d1.m7352o(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: af2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0801u0.m2565D(footerMessage, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m2565D(FooterMessageData footerMessageData, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2564C(footerMessageData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m2566E(final boolean z14, @NotNull final List<SummarySection> summarySections, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(summarySections, "summarySections");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2104338026);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(summarySections) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2104338026, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.summarysection.LodgingFooterMessageView (SummarySectionGuestRatingAndFooter.kt:301)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "HotelCardFooterMessagesTestTag");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-862227162);
            for (SummarySection summarySection : summarySections) {
                if (summarySection.getHighlightMessages() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1180343680);
                    C0800u.m2556j(summarySection.getHighlightMessages(), z14, interfaceC3048aMo12172C, (i16 << 3) & 112);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1180223276);
                    Iterator<T> it = summarySection.m2508e().iterator();
                    while (it.hasNext()) {
                        m2564C((FooterMessageData) it.next(), z14, interfaceC3048aMo12172C, C62970o.f251191d | ((i16 << 3) & 112));
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: af2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0801u0.m2567F(z14, summarySections, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m2567F(boolean z14, List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2566E(z14, list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m2568G(@NotNull final LodgingCardPhraseIcon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(icon, "icon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(964593033);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(964593033, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.summarysection.LodgingIcon (SummarySectionGuestRatingAndFooter.kt:135)");
            }
            if (icon.getRating() > MapConstants.DEFAULT_COORDINATE) {
                interfaceC3048aMo12172C.mo12271u(-1442116655);
                C18445n0.m46170a((float) icon.getRating(), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), Intrinsics.m123810e(icon.getIcon().getToken(), "alternate"), null, interfaceC3048aMo12172C, 0, 8);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1441891130);
                Integer numM195972m = C62963h.m195972m(icon.getIcon().getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                if (numM195972m != null) {
                    C18470y.m46503d(numM195972m.intValue(), C68031g.m213507b(icon.getIcon().getSize()), null, icon.getIcon().getDescription(), C68032h.m213511b(icon.getIcon().getTheme()).m187179b(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 0, 4);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: af2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0801u0.m2569H(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m2569H(LodgingCardPhraseIcon lodgingCardPhraseIcon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2568G(lodgingCardPhraseIcon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2570I(@org.jetbrains.annotations.NotNull final p497oy.LodgingCard.Message r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af2.C0801u0.m2570I(oy.c1$d0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m2571J(EgdsPlainText egdsPlainText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, egdsPlainText.getText());
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m2572K(EgdsGraphicText egdsGraphicText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, egdsGraphicText.getText());
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m2573L(EgdsStylizedText egdsStylizedText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, egdsStylizedText.getText());
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m2574M(LodgingCard.Message message, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2570I(message, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: N */
    public static final Modifier m2575N(boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        float fM48120B5;
        float fM48517z5;
        interfaceC3048a.mo12271u(-181452230);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-181452230, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.summarysection.srpGuestRatingRowModifier (SummarySectionGuestRatingAndFooter.kt:157)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-445975429);
            fM48120B5 = C18518c.f60317a.m48388j4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-445974152);
            fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        float f14 = fM48120B5;
        if (z14) {
            interfaceC3048a.mo12271u(-445971557);
            fM48517z5 = C18518c.f60317a.m48388j4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-445970280);
            fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, fM48517z5, 0.0f, f14, 5, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7352o;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2592q(@org.jetbrains.annotations.NotNull final af2.GuestRating r16, boolean r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            r1 = r16
            r3 = r18
            r4 = r20
            java.lang.String r0 = "guestRating"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = -1784900055(0xffffffff959c9629, float:-6.324481E-26)
            r2 = r19
            androidx.compose.runtime.a r13 = r2.mo12172C(r0)
            r2 = r21 & 1
            if (r2 == 0) goto L20
            r2 = r4 | 6
            goto L30
        L20:
            r2 = r4 & 6
            if (r2 != 0) goto L2f
            boolean r2 = r13.mo12203Q(r1)
            if (r2 == 0) goto L2c
            r2 = 4
            goto L2d
        L2c:
            r2 = 2
        L2d:
            r2 = r2 | r4
            goto L30
        L2f:
            r2 = r4
        L30:
            r5 = r21 & 2
            if (r5 == 0) goto L39
            r2 = r2 | 48
        L36:
            r6 = r17
            goto L4b
        L39:
            r6 = r4 & 48
            if (r6 != 0) goto L36
            r6 = r17
            boolean r7 = r13.mo12274v(r6)
            if (r7 == 0) goto L48
            r7 = 32
            goto L4a
        L48:
            r7 = 16
        L4a:
            r2 = r2 | r7
        L4b:
            r7 = r21 & 4
            if (r7 == 0) goto L52
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L62
        L52:
            r7 = r4 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L62
            boolean r7 = r13.mo12203Q(r3)
            if (r7 == 0) goto L5f
            r7 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r7 = 128(0x80, float:1.794E-43)
        L61:
            r2 = r2 | r7
        L62:
            r7 = r2 & 147(0x93, float:2.06E-43)
            r8 = 146(0x92, float:2.05E-43)
            if (r7 != r8) goto L74
            boolean r7 = r13.mo12229d()
            if (r7 != 0) goto L6f
            goto L74
        L6f:
            r13.mo12256p()
            r2 = r6
            goto Lb7
        L74:
            if (r5 == 0) goto L78
            r5 = 0
            goto L79
        L78:
            r5 = r6
        L79:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L85
            r6 = -1
            java.lang.String r7 = "com.eg.shareduicomponents.lodging.propertyListing.summarysection.GuestRating (SummarySectionGuestRatingAndFooter.kt:94)"
            androidx.compose.runtime.C3049b.m12472S(r0, r2, r6, r7)
        L85:
            com.expediagroup.egds.tokens.c r0 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r2 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r8 = r0.m48517z5(r13, r2)
            com.google.accompanist.flowlayout.a r9 = com.google.accompanist.flowlayout.EnumC18764a.f61125d
            af2.u0$a r0 = new af2.u0$a
            r0.<init>(r1, r5, r3)
            r2 = 54
            r6 = 204093935(0xc2a39ef, float:1.3113757E-31)
            r7 = 1
            v0.a r12 = p658v0.C76975c.m241308e(r6, r7, r0, r13, r2)
            r14 = 12607488(0xc06000, float:1.7666854E-38)
            r15 = 103(0x67, float:1.44E-43)
            r6 = r5
            r5 = 0
            r0 = r6
            r6 = 0
            r7 = 0
            r10 = 0
            r11 = 0
            com.google.accompanist.flowlayout.FlowKt.m49506c(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto Lb6
            androidx.compose.runtime.C3049b.m12471R()
        Lb6:
            r2 = r0
        Lb7:
            n0.i2 r6 = r13.mo12181F()
            if (r6 == 0) goto Lc7
            af2.i0 r0 = new af2.i0
            r5 = r21
            r0.<init>()
            r6.mo12535a(r0)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: af2.C0801u0.m2592q(af2.g, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m2593r(GuestRating guestRating, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2592q(guestRating, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0144  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2594s(@org.jetbrains.annotations.NotNull final af2.GuestRatingSection r28, androidx.compose.p019ui.Modifier r29, androidx.compose.p019ui.Modifier r30, boolean r31, boolean r32, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af2.C0801u0.m2594s(af2.h, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m2595t(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m2596u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m2597v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m2598w(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m2599x(Function1 function1, String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        function1.invoke(actionId);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m2600y(GuestRatingSection guestRatingSection, Modifier modifier, Modifier modifier2, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2594s(guestRatingSection, modifier, modifier2, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7 A[REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2601z(@org.jetbrains.annotations.NotNull final af2.LodgingCardPhrase r22, boolean r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af2.C0801u0.m2601z(af2.i, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }
}
