package dq1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18515R;
import dq1.AbstractC22961g;
import eq1.C25451z;
import java.util.Locale;
import kf3.EnumC40412a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90405f;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import xb3.AbstractC82436f;
import z20.AdTransparencyButton;
import z20.AdTransparencyTrigger;

/* compiled from: DsaAdButton.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lz20/d;", "adTransparencyTrigger", "", "e", "(Landroidx/compose/ui/Modifier;Lz20/d;Landroidx/compose/runtime/a;II)V", "Lkf3/a;", "j", "(Lz20/d;)Lkf3/a;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dq1.l */
/* loaded from: classes18.dex */
public final class C22966l {
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* renamed from: e */
    public static final void m67289e(Modifier modifier, @NotNull final AdTransparencyTrigger adTransparencyTrigger, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String id4;
        final Ref.ObjectRef objectRef;
        Icon icon;
        final Modifier modifier3;
        AdTransparencyTrigger.AdTransparencyOverlaySkeleton adTransparencyOverlaySkeleton;
        Intrinsics.checkNotNullParameter(adTransparencyTrigger, "adTransparencyTrigger");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1990349222);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(adTransparencyTrigger) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1990349222, i16, -1, "com.eg.shareduicomponents.common.composable.adBadge.DsaAdButton (DsaAdButton.kt:18)");
            }
            AdTransparencyTrigger.AdTransparencyButton adTransparencyButton = adTransparencyTrigger.getAdTransparencyButton();
            AdTransparencyButton adTransparencyButton2 = adTransparencyButton != null ? adTransparencyButton.getAdTransparencyButton() : null;
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(144068244);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dq1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22966l.m67290f();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            objectRef2.f160328d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            boolean disabled = adTransparencyButton2 != null ? adTransparencyButton2.getDisabled() : false;
            String primary = adTransparencyButton2 != null ? adTransparencyButton2.getPrimary() : null;
            interfaceC3048aMo12172C.mo12271u(144072775);
            if (primary == null) {
                objectRef = objectRef2;
            } else {
                Function0 function0 = new Function0() { // from class: dq1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22966l.m67291g(objectRef2);
                    }
                };
                Modifier modifierM15206a = C3519q2.m15206a(modifier4, "DSA Button");
                int i18 = C18515R.drawable.icon__info;
                AdTransparencyButton.Icon icon2 = adTransparencyButton2.getIcon();
                if (icon2 == null || (icon = icon2.getIcon()) == null || (id4 = icon.getId()) == null) {
                    id4 = "info";
                }
                objectRef = objectRef2;
                C90405f.m80421n(function0, modifierM15206a, new AbstractC82436f.Trailing(i18, id4), primary, false, !disabled, null, m67294j(adTransparencyTrigger), interfaceC3048aMo12172C, 0, 80);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (!((Boolean) ((InterfaceC53449i1) objectRef.f160328d).getValue()).booleanValue() || (adTransparencyOverlaySkeleton = adTransparencyTrigger.getAdTransparencyOverlaySkeleton()) == null) {
                modifier3 = modifier4;
            } else {
                String adTransparencyId = adTransparencyTrigger.getAdTransparencyId();
                Function1 function1 = new Function1() { // from class: dq1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22966l.m67292h(objectRef, (AbstractC22961g) obj);
                    }
                };
                modifier3 = modifier4;
                C25451z.m75450b(null, adTransparencyId, null, null, null, false, null, null, null, adTransparencyOverlaySkeleton, function1, interfaceC3048aMo12172C, 0, 0, 509);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dq1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22966l.m67293i(modifier3, adTransparencyTrigger, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final InterfaceC53449i1 m67290f() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: g */
    public static final Unit m67291g(Ref.ObjectRef objectRef) {
        ((InterfaceC53449i1) objectRef.f160328d).setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m67292h(Ref.ObjectRef objectRef, AbstractC22961g interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC22961g.OnDismiss) {
            ((InterfaceC53449i1) objectRef.f160328d).setValue(Boolean.FALSE);
        } else {
            ((InterfaceC53449i1) objectRef.f160328d).setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m67293i(Modifier modifier, AdTransparencyTrigger adTransparencyTrigger, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67289e(modifier, adTransparencyTrigger, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final EnumC40412a m67294j(AdTransparencyTrigger adTransparencyTrigger) {
        AdTransparencyButton adTransparencyButton;
        AdTransparencyTrigger.AdTransparencyButton adTransparencyButton2 = adTransparencyTrigger.getAdTransparencyButton();
        String lowerCase = null;
        String size = (adTransparencyButton2 == null || (adTransparencyButton = adTransparencyButton2.getAdTransparencyButton()) == null) ? null : adTransparencyButton.getSize();
        if (size != null) {
            lowerCase = size.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return Intrinsics.m123810e(lowerCase, "large") ? EnumC40412a.f157233o : EnumC40412a.f157232n;
    }
}
