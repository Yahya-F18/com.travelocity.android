package eo2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p479oj.LoyaltyStandardLinkFragment;
import p479oj.TierProgressionContentFragment;
import p714wr.EGDSPlainTextFragment;
import p714wr.EGDSSpannableTextContentFragment;
import p714wr.EGDSSpannableTextFragment;
import p714wr.EGDSStylizedTextFragment;
import qq1.C62915c0;
import qq1.C62919e0;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import wp1.C80145a;

/* compiled from: BenefitsSections.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", "Loj/i6$d;", "content", "Lkotlin/Function1;", "", "", "onClick", "Ltz2/v;", "tracking", PhoneLaunchActivity.TAG, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "", "contentIndex", "Ll2/h;", "i", "(ILandroidx/compose/runtime/a;I)F", "Landroidx/compose/ui/Modifier;", "modifier", "Lwr/i0;", "eGDSSpannableTextContentFragment", "d", "(Landroidx/compose/ui/Modifier;Lwr/i0;Landroidx/compose/runtime/a;II)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eo2.d */
/* loaded from: classes2.dex */
public final class C25311d {
    /* renamed from: d */
    public static final void m75115d(Modifier modifier, final EGDSSpannableTextContentFragment eGDSSpannableTextContentFragment, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1301735189);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(eGDSSpannableTextContentFragment) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1301735189, i18, -1, "com.eg.shareduicomponents.rewardsactivity.BenefitsSectionContentFromExperienceManagerContent (BenefitsSections.kt:88)");
            }
            if (eGDSSpannableTextContentFragment == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                EGDSPlainTextFragment eGDSPlainTextFragment = eGDSSpannableTextContentFragment.getEGDSPlainTextFragment();
                interfaceC3048aMo12172C.mo12271u(1431910573);
                if (eGDSPlainTextFragment == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    Modifier modifier4 = modifier3;
                    C18465v0.m46468a(eGDSPlainTextFragment.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), modifier4, 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | ((i18 << 6) & 896), 56);
                    modifier3 = modifier4;
                }
                interfaceC3048a2.mo12262r();
                EGDSStylizedTextFragment eGDSStylizedTextFragment = eGDSSpannableTextContentFragment.getEGDSStylizedTextFragment();
                interfaceC3048a2.mo12271u(1431918146);
                if (eGDSStylizedTextFragment != null) {
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C62919e0.m195855b(modifier3, new EgdsStylizedText(eGDSStylizedTextFragment.getText(), eGDSStylizedTextFragment.getTheme(), eGDSStylizedTextFragment.getWeight(), null), 0, 0, 0, interfaceC3048a3, i18 & 14, 28);
                    interfaceC3048a2 = interfaceC3048a3;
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25311d.m75116e(modifier3, eGDSSpannableTextContentFragment, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m75116e(Modifier modifier, EGDSSpannableTextContentFragment eGDSSpannableTextContentFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75115d(modifier, eGDSSpannableTextContentFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m75117f(final List<TierProgressionContentFragment.ExperienceManagerContent> list, @NotNull final Function1<? super String, Unit> onClick, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1010585667);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1010585667, i16, -1, "com.eg.shareduicomponents.rewardsactivity.BenefitsSections (BenefitsSections.kt:26)");
            }
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            if (list != null) {
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                interfaceC3048aMo12172C.mo12271u(876824925);
                for (TierProgressionContentFragment.ExperienceManagerContent experienceManagerContent : list) {
                    EGDSSpannableTextFragment eGDSSpannableTextFragment = experienceManagerContent.getEGDSSpannableTextFragment();
                    List<EGDSSpannableTextFragment.Content> listM254452a = eGDSSpannableTextFragment != null ? eGDSSpannableTextFragment.m254452a() : null;
                    interfaceC3048aMo12172C.mo12271u(876827842);
                    if (listM254452a != null) {
                        int i17 = 0;
                        for (Object obj : listM254452a) {
                            int i18 = i17 + 1;
                            if (i17 < 0) {
                                C41063f.m123537x();
                            }
                            m75115d(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, m75120i(i17, interfaceC3048aMo12172C, 0), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 5, null), ((EGDSSpannableTextFragment.Content) obj).getEGDSSpannableTextContentFragment(), interfaceC3048aMo12172C, 0, 0);
                            i17 = i18;
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    final LoyaltyStandardLinkFragment loyaltyStandardLinkFragment = experienceManagerContent.getLoyaltyStandardLinkFragment();
                    interfaceC3048aMo12172C.mo12271u(876848130);
                    if (loyaltyStandardLinkFragment != null) {
                        EgdsStandardLink egdsStandardLink = loyaltyStandardLinkFragment.getLink().getEgdsStandardLink();
                        Modifier modifierM7352o2 = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                        interfaceC3048aMo12172C.mo12271u(-1115542604);
                        boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(loyaltyStandardLinkFragment) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: eo2.a
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C25311d.m75118g(onClick, loyaltyStandardLinkFragment, tracking, interfaceC74589u);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O, modifierM7352o2, 0.0f, null, interfaceC3048aMo12172C, 0, 24);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C25311d.m75119h(list, onClick, tracking, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m75118g(Function1 function1, LoyaltyStandardLinkFragment loyaltyStandardLinkFragment, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        function1.invoke(loyaltyStandardLinkFragment.getLink().getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getValue());
        LoyaltyStandardLinkFragment.Analytics analytics = loyaltyStandardLinkFragment.getAnalytics();
        if (analytics != null) {
            C80145a.f331080a.m253208a(analytics.getPayload(), interfaceC74590v, interfaceC74589u, analytics.getEventName(), analytics.getEventVersion(), new C80145a.ClientProvidedAttributes(new C80145a.EventAttributes("Account", "Tier Benefits"), new C80145a.ExperienceAttributes("User Account", "User Account Rewards Activity")));
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m75119h(List list, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75117f(list, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final float m75120i(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(-817634338);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-817634338, i15, -1, "com.eg.shareduicomponents.rewardsactivity.getTopPadding (BenefitsSections.kt:80)");
        }
        float fM48112A5 = i14 == 0 ? C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b) : C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48112A5;
    }
}
