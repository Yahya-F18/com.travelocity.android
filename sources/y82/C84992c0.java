package y82;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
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
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechEGDSDialogFooter;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: InsurtechEGDSDialogFooter.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a<\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/b2;", "insurtechEGDSDialogFooter", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "removeClicked", "", "onButtonClicked", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lku/b2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "typename", "Lxb3/k;", "g", "(Ljava/lang/String;)Lxb3/k;", "Lku/b2$a;", "items", PhoneLaunchActivity.TAG, "(Lku/b2$a;)Ljava/lang/Boolean;", "h", "(Lku/b2$a;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.c0 */
/* loaded from: classes19.dex */
public final class C84992c0 {
    /* renamed from: c */
    public static final void m267283c(@NotNull final InsurtechEGDSDialogFooter insurtechEGDSDialogFooter, @NotNull final Function1<? super Boolean, Unit> onButtonClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(insurtechEGDSDialogFooter, "insurtechEGDSDialogFooter");
        Intrinsics.checkNotNullParameter(onButtonClicked, "onButtonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-412790758);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(insurtechEGDSDialogFooter) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onButtonClicked) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-412790758, i16, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechEGDSDialogFooter (InsurtechEGDSDialogFooter.kt:24)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InsurtechEGDSDialogFooter");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(424496759);
            if (!insurtechEGDSDialogFooter.m131729a().isEmpty()) {
                for (final InsurtechEGDSDialogFooter.Button button : insurtechEGDSDialogFooter.m131729a()) {
                    Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null);
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(m267287g(button.get__typename()), null, m267288h(button, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
                    interfaceC3048aMo12172C.mo12271u(424510667);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(button) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 112) == 32);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: y82.a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C84992c0.m267284d(button, onButtonClicked, tracking);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7538e, null, interfaceC3048aMo12172C, 0, 8);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84992c0.m267285e(insurtechEGDSDialogFooter, onButtonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m267284d(InsurtechEGDSDialogFooter.Button button, Function1 function1, InterfaceC74590v interfaceC74590v) {
        UITertiaryButton uITertiaryButton;
        UITertiaryButton.Analytics analytics;
        UiPrimaryButton.Analytics1 analytics2;
        if (Intrinsics.m123810e(button.get__typename(), ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)) {
            UiPrimaryButton uiPrimaryButton = button.getUiPrimaryButton();
            if (uiPrimaryButton != null && (analytics2 = uiPrimaryButton.getAnalytics()) != null) {
                C68042r.m213549l(interfaceC74590v, analytics2.getClientSideAnalytics());
            }
        } else if (Intrinsics.m123810e(button.get__typename(), ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE) && (uITertiaryButton = button.getUITertiaryButton()) != null && (analytics = uITertiaryButton.getAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, analytics.getClientSideAnalytics());
        }
        function1.invoke(m267286f(button));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m267285e(InsurtechEGDSDialogFooter insurtechEGDSDialogFooter, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267283c(insurtechEGDSDialogFooter, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Boolean m267286f(InsurtechEGDSDialogFooter.Button button) {
        String str = button.get__typename();
        if (Intrinsics.m123810e(str, ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)) {
            return Boolean.TRUE;
        }
        if (Intrinsics.m123810e(str, ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)) {
            return Boolean.FALSE;
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC82441k m267287g(@NotNull String typename) {
        Intrinsics.checkNotNullParameter(typename, "typename");
        return Intrinsics.m123810e(typename, ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE) ? new AbstractC82441k.Primary(EnumC82438h.f340253g) : Intrinsics.m123810e(typename, ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE) ? new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null) : new AbstractC82441k.Primary(EnumC82438h.f340253g);
    }

    /* renamed from: h */
    public static final String m267288h(InsurtechEGDSDialogFooter.Button button, InterfaceC3048a interfaceC3048a, int i14) {
        UITertiaryButton uITertiaryButton;
        interfaceC3048a.mo12271u(377858246);
        if (C3049b.m12463J()) {
            C3049b.m12472S(377858246, i14, -1, "com.eg.shareduicomponents.insurtech.attach.getInsurtechFooterLabel (InsurtechEGDSDialogFooter.kt:81)");
        }
        String str = button.get__typename();
        String primary = null;
        if (Intrinsics.m123810e(str, ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)) {
            UiPrimaryButton uiPrimaryButton = button.getUiPrimaryButton();
            if (uiPrimaryButton != null) {
                primary = uiPrimaryButton.getPrimary();
            }
        } else if (Intrinsics.m123810e(str, ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE) && (uITertiaryButton = button.getUITertiaryButton()) != null) {
            primary = uITertiaryButton.getPrimary();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return primary;
    }
}
