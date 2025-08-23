package rw1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.profile.settings.SettingsBaseActionHandlerImpl;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88657f1;
import kotlin.C88704w;
import kotlin.C88710z;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import rw1.InterfaceC66098b0;
import rz2.C66903q;
import tm.UniversalProfileAccountManagementMessagingCard;
import tm.UniversalProfileAccountManagementSettings;
import tm.UniversalProfileDialog;
import tm.UniversalProfileHeading;
import tm.UniversalProfileRedirectAction;
import tm.UniversalProfileStandardLink;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: ManagementSettings.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ltm/d0;", "managementSettings", "Lrw1/c0;", "handler", "Landroidx/compose/ui/Modifier;", "modifier", "", Defaults.ABLY_VERSION_PARAM, "(Ltm/d0;Lrw1/c0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ltm/dd;", "link", "Lkotlin/Function1;", "", "onClick", "t", "(Ltm/dd;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltm/d0$a;", "dialog", "l", "(Ltm/dd;Ltm/d0$a;Lrw1/c0;Landroidx/compose/runtime/a;I)V", "", "Ltm/d0$f;", UrlParamsAndKeys.optionsParam, "z", "(Ljava/util/List;Lrw1/c0;Landroidx/compose/runtime/a;I)V", "", "showDialog", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw1.u */
/* loaded from: classes18.dex */
public final class C66135u {
    /* renamed from: A */
    public static final Unit m207375A(InterfaceC66100c0 interfaceC66100c0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC66100c0.handle(new InterfaceC66098b0.Redirect(it));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m207376B(List list, InterfaceC66100c0 interfaceC66100c0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207402z(list, interfaceC66100c0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m207388l(@NotNull final UniversalProfileStandardLink link, @NotNull final UniversalProfileAccountManagementSettings.ClearRecentSearchDialog dialog, @NotNull final InterfaceC66100c0 handler, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        final UniversalProfileDialog universalProfileDialog;
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(handler, "handler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1879605045);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(link) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dialog) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(handler) : interfaceC3048aMo12172C.mo12203Q(handler) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1879605045, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.ClearSearchHistoryOption (ManagementSettings.kt:108)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(1281044413);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: rw1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C66135u.m207389m();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final UniversalProfileDialog universalProfileDialog2 = dialog.getUniversalProfileDialog();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "MANAGEMENT_CLEAR_LINK");
            interfaceC3048aMo12172C.mo12271u(1281053221);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: rw1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66135u.m207392p(interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m207396t(link, modifierM15206a, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i15 & 14) | 48);
            if (m207390n(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(1281059083);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(universalProfileDialog2) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: rw1.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C66135u.m207393q(universalProfileDialog2, tracking, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1281067629);
                boolean zMo12203Q2 = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(handler))) | interfaceC3048aMo12172C.mo12203Q(universalProfileDialog2) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    final String str = SettingsBaseActionHandlerImpl.ClEAR_SEARCH_AND_SAVED_DATA;
                    i16 = 0;
                    universalProfileDialog = universalProfileDialog2;
                    Function0 function02 = new Function0() { // from class: rw1.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C66135u.m207394r(universalProfileDialog, tracking, handler, str, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function02);
                    objMo12199O4 = function02;
                } else {
                    i16 = 0;
                    universalProfileDialog = universalProfileDialog2;
                }
                interfaceC3048aMo12172C.mo12262r();
                C88704w.m278664b(universalProfileDialog, function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, i16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66135u.m207395s(link, dialog, handler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final InterfaceC53449i1 m207389m() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: n */
    public static final boolean m207390n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m207391o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final Unit m207392p(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m207391o(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m207393q(UniversalProfileDialog universalProfileDialog, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        C88643b.m278525a(C66144y0.m207421a(universalProfileDialog.getCancelButton().getUniversalProfileButton()), interfaceC74590v);
        m207391o(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m207394r(UniversalProfileDialog universalProfileDialog, InterfaceC74590v interfaceC74590v, InterfaceC66100c0 interfaceC66100c0, String str, InterfaceC53449i1 interfaceC53449i1) {
        C88643b.m278525a(C66144y0.m207421a(universalProfileDialog.getConfirmButton().getUniversalProfileButton()), interfaceC74590v);
        interfaceC66100c0.handle(new InterfaceC66098b0.Redirect(str));
        m207391o(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m207395s(UniversalProfileStandardLink universalProfileStandardLink, UniversalProfileAccountManagementSettings.ClearRecentSearchDialog clearRecentSearchDialog, InterfaceC66100c0 interfaceC66100c0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m207388l(universalProfileStandardLink, clearRecentSearchDialog, interfaceC66100c0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m207396t(final UniversalProfileStandardLink universalProfileStandardLink, final Modifier modifier, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-7904826);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(universalProfileStandardLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-7904826, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.LinkAndDescription (ManagementSettings.kt:90)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C88710z.m278675c(universalProfileStandardLink, modifier, function1, interfaceC3048aMo12172C, i15 & 1022, 0);
            String subtext = universalProfileStandardLink.getSubtext();
            interfaceC3048aMo12172C.mo12271u(-1826610265);
            if (subtext != null) {
                C18465v0.m46468a(subtext, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66135u.m207397u(universalProfileStandardLink, modifier, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m207397u(UniversalProfileStandardLink universalProfileStandardLink, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207396t(universalProfileStandardLink, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m207398v(@NotNull final UniversalProfileAccountManagementSettings managementSettings, @NotNull final InterfaceC66100c0 handler, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        UniversalProfileAccountManagementSettings.ClearSearchAndSavedData clearSearchAndSavedData;
        Intrinsics.checkNotNullParameter(managementSettings, "managementSettings");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(986016152);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(managementSettings) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(handler) : interfaceC3048aMo12172C.mo12203Q(handler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(986016152, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.ManagementSettings (ManagementSettings.kt:34)");
            }
            boolean z14 = false;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            UniversalProfileHeading universalProfileHeading = managementSettings.getHeading().getUniversalProfileHeading();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C88657f1.m278549i(universalProfileHeading, C3519q2.m15206a(companion2, "MANAGEMENT_HEADING"), null, null, null, interfaceC3048aMo12172C, 48, 28);
            List<UniversalProfileAccountManagementSettings.Option> listM231032d = managementSettings.m231032d();
            interfaceC3048aMo12172C.mo12271u(-948326806);
            if (!listM231032d.isEmpty()) {
                m207402z(listM231032d, handler, interfaceC3048aMo12172C, i15 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            UniversalProfileAccountManagementSettings.CopyDUAID copyDUAID = managementSettings.getCopyDUAID();
            UniversalProfileStandardLink universalProfileStandardLink = copyDUAID != null ? copyDUAID.getUniversalProfileStandardLink() : null;
            interfaceC3048aMo12172C.mo12271u(-948320502);
            if (universalProfileStandardLink != null) {
                Modifier modifierM15206a = C3519q2.m15206a(companion2, "MANAGEMENT_COPY_DUAID_LINK");
                interfaceC3048aMo12172C.mo12271u(-948314388);
                boolean z15 = (i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler));
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: rw1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C66135u.m207399w(handler, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m207396t(universalProfileStandardLink, modifierM15206a, (Function1) objMo12199O, interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            UniversalProfileAccountManagementSettings.SearchHistory searchHistory = managementSettings.getSearchHistory();
            UniversalProfileStandardLink universalProfileStandardLink2 = (searchHistory == null || (clearSearchAndSavedData = searchHistory.getClearSearchAndSavedData()) == null) ? null : clearSearchAndSavedData.getUniversalProfileStandardLink();
            UniversalProfileAccountManagementSettings.ClearRecentSearchDialog clearRecentSearchDialog = searchHistory != null ? searchHistory.getClearRecentSearchDialog() : null;
            interfaceC3048aMo12172C.mo12271u(-948301000);
            if (universalProfileStandardLink2 != null && clearRecentSearchDialog != null) {
                m207388l(universalProfileStandardLink2, clearRecentSearchDialog, handler, interfaceC3048aMo12172C, (i15 << 3) & 896);
            }
            interfaceC3048aMo12172C.mo12262r();
            UniversalProfileAccountManagementSettings.DeleteAccount deleteAccount = managementSettings.getDeleteAccount();
            UniversalProfileStandardLink universalProfileStandardLink3 = deleteAccount != null ? deleteAccount.getUniversalProfileStandardLink() : null;
            interfaceC3048aMo12172C.mo12271u(-948289280);
            if (universalProfileStandardLink3 != null) {
                Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "MANAGEMENT_DELETE_LINK");
                interfaceC3048aMo12172C.mo12271u(-948283476);
                if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler))) {
                    z14 = true;
                }
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: rw1.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C66135u.m207400x(handler, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m207396t(universalProfileStandardLink3, modifierM15206a2, (Function1) objMo12199O2, interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66135u.m207401y(managementSettings, handler, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m207399w(InterfaceC66100c0 interfaceC66100c0, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        interfaceC66100c0.handle(new InterfaceC66098b0.Redirect(url));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m207400x(InterfaceC66100c0 interfaceC66100c0, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        interfaceC66100c0.handle(new InterfaceC66098b0.Redirect(url));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m207401y(UniversalProfileAccountManagementSettings universalProfileAccountManagementSettings, InterfaceC66100c0 interfaceC66100c0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m207398v(universalProfileAccountManagementSettings, interfaceC66100c0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m207402z(final List<UniversalProfileAccountManagementSettings.Option> list, final InterfaceC66100c0 interfaceC66100c0, InterfaceC3048a interfaceC3048a, final int i14) {
        String string;
        UniversalProfileRedirectAction universalProfileRedirectAction;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-127455146);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC66100c0) : interfaceC3048aMo12172C.mo12203Q(interfaceC66100c0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-127455146, i15, -1, "com.eg.shareduicomponents.customerprofile.settings.ManagementSettingsOptions (ManagementSettings.kt:146)");
            }
            Modifier modifierM7555a = C2042r0.m7555a(Modifier.INSTANCE, EnumC2048t0.Min);
            boolean z14 = false;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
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
            int i16 = i15;
            C2044s c2044s = C2044s.f10280a;
            List<UniversalProfileAccountManagementSettings.Option> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            for (UniversalProfileAccountManagementSettings.Option option : list2) {
                UniversalProfileAccountManagementMessagingCard universalProfileAccountManagementMessagingCard = option.getUniversalProfileAccountManagementMessagingCard();
                UniversalProfileAccountManagementMessagingCard.Action action = universalProfileAccountManagementMessagingCard.getAction();
                if (action == null || (universalProfileRedirectAction = action.getUniversalProfileRedirectAction()) == null || (string = universalProfileRedirectAction.getLink()) == null) {
                    string = universalProfileAccountManagementMessagingCard.getType().toString();
                }
                String str = string;
                UniversalProfileAccountManagementMessagingCard.Action action2 = option.getUniversalProfileAccountManagementMessagingCard().getAction();
                arrayList.add(new CardData(str, universalProfileAccountManagementMessagingCard.getCard().getProfileStandardMessagingCard(), action2 != null ? action2.getUniversalProfileRedirectAction() : null, false, null, 24, null));
            }
            interfaceC3048aMo12172C.mo12271u(-2084069802);
            if ((i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC66100c0))) {
                z14 = true;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: rw1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66135u.m207375A(interfaceC66100c0, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C66140w0.m207410c(c2044s, arrayList, "MANAGEMENT_CARD", (Function1) objMo12199O, interfaceC3048aMo12172C, 390);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66135u.m207376B(list, interfaceC66100c0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
