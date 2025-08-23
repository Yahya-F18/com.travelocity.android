package hi1;

import ad3.EGDSRadioButtonAttributes;
import android.content.Context;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsButton;
import ge.EgdsFullScreenDialog;
import ge.EgdsHeading;
import ge.EgdsRadioGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ActivityOfferFilterInput;
import md0.ActivitySelectedValueInput;
import md0.ActivityTicketInput;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityFakeInputDialogTrigger;
import p707wk.Offers;
import pc3.EnumC59867a;
import qr1.C62959d;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import sb3.EnumC68191p;
import sb3.IconData;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: LXOfferSelectorCard.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a?\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0000\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010 \u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u0003¢\u0006\u0004\b \u0010!\u001a!\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b$\u0010%¨\u0006)²\u0006\u000e\u0010'\u001a\u00020&8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lwk/cb$z;", "selections", "Lkotlin/Function1;", "Lmd0/z2;", "", "onUpdate", "r", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwk/cb$a0;", "ticketStepInput", "Lmd0/c5;", "H", "(Ljava/util/List;)Ljava/util/List;", "Lwk/cb$t;", "radioDialog", "Lkotlin/Function0;", "onDismiss", "Lmd0/u4;", "m", "(Lwk/cb$t;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwk/cb$u;", "dialog", "p", "(Lwk/cb$u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", PillElement.JSON_PROPERTY_LABEL, "Ln0/i1;", "selected", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "onClick", "D", "(Ljava/lang/String;Ln0/i1;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "F", "(Lqr1/d;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "showTravelerDialog", "showRadioDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hi1.n0 */
/* loaded from: classes18.dex */
public final class C32144n0 {
    /* renamed from: A */
    public static final void m95172A(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public static final void m95173B(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: C */
    public static final Unit m95174C(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95197r(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m95175D(final String str, InterfaceC53449i1<String> interfaceC53449i1, final Integer num, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1<String> interfaceC53449i12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1606200034);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC53449i12 = interfaceC53449i1;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1606200034, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.SelectorViewWithActionElement (LXOfferSelectorCard.kt:238)");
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
            C75356c.m236281d(str, null, EnumC68191p.f272825m, interfaceC53449i12.getValue(), null, null, null, num != null ? new IconData(num.intValue(), "", null, 4, null) : null, null, false, false, false, 0, null, null, null, function0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (IconData.f272847d << 21), (i15 << 9) & 3670016, 196466);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC53449i1<String> interfaceC53449i13 = interfaceC53449i12;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32144n0.m95176E(str, interfaceC53449i13, num, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m95176E(String str, InterfaceC53449i1 interfaceC53449i1, Integer num, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95175D(str, interfaceC53449i1, num, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m95177F(final C62959d c62959d, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-876023141);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c62959d) : interfaceC3048aMo12172C.mo12203Q(c62959d) ? 4 : 2) | i14;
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
                C3049b.m12472S(-876023141, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.SelectorViewWithReadOnlyElement (LXOfferSelectorCard.kt:257)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(-1173131218);
            if (c62959d != null) {
                C18470y.m46500a(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), c62959d.getToken()), EnumC59867a.f237975f, null, null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048aMo12172C, 48, 12);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32144n0.m95178G(c62959d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m95178G(C62959d c62959d, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95177F(c62959d, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final List<ActivityTicketInput> m95179H(List<Offers.TicketsStepInput> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Offers.TicketsStepInput ticketsStepInput : list) {
                String key = ticketsStepInput.getEgdsStepInput().getEgdsStepInputFields().getKey();
                if (key == null) {
                    key = "";
                }
                arrayList.add(new ActivityTicketInput(key, ticketsStepInput.getEgdsStepInput().getEgdsStepInputFields().getValue()));
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public static final void m95192m(final Offers.OnActivityRadioGroupDialog onActivityRadioGroupDialog, final Function0<Unit> function0, final Function1<? super ActivitySelectedValueInput, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsHeading egdsHeading;
        ActivityFakeInputDialogTrigger.Analytics analytics;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2040484359);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onActivityRadioGroupDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2040484359, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.OpenFullScreenDialog (LXOfferSelectorCard.kt:164)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ActivityFakeInputDialogTrigger activityFakeInputDialogTrigger = onActivityRadioGroupDialog.getTrigger().getActivityFakeInputDialogTrigger();
            C68042r.m213549l(tracking, (activityFakeInputDialogTrigger == null || (analytics = activityFakeInputDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            final List<EgdsRadioGroup.Option> listM88369e = onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().m88369e();
            String title = onActivityRadioGroupDialog.getDialog().getEgdsFullScreenDialog().getToolbar().getEgdsDialogToolbar().getTitle();
            String groupName = onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().getGroupName();
            Offers.Heading1 heading = onActivityRadioGroupDialog.getHeading();
            String text = (heading == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
            List<EgdsRadioGroup.Option> list = listM88369e;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EgdsRadioGroup.Option option = (EgdsRadioGroup.Option) it.next();
                arrayList.add(new EGDSRadioButtonAttributes(option.getEgdsRadioButton().getLabel(), option.getEgdsRadioButton().getLabelSuffix(), option.getEgdsRadioButton().getDescription(), !option.getEgdsRadioButton().getDisabled()));
                it = it;
            }
            Iterator<EgdsRadioGroup.Option> it4 = listM88369e.iterator();
            int i16 = 0;
            while (true) {
                if (!it4.hasNext()) {
                    i16 = -1;
                    break;
                } else if (Intrinsics.m123810e(it4.next().getEgdsRadioButton().getValue(), onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().getSelected())) {
                    break;
                } else {
                    i16++;
                }
            }
            RadioGroupData radioGroupData = new RadioGroupData(groupName, text, arrayList, i16);
            EgdsButton egdsButton = onActivityRadioGroupDialog.getDoneButton().getEgdsButton();
            EgdsFullScreenDialog.CloseAnalytics closeAnalytics = onActivityRadioGroupDialog.getDialog().getEgdsFullScreenDialog().getCloseAnalytics();
            ActivityRadioGroupDialogData activityRadioGroupDialogData = new ActivityRadioGroupDialogData(title, radioGroupData, egdsButton, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
            interfaceC3048aMo12172C.mo12271u(-632779468);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(onActivityRadioGroupDialog) | interfaceC3048aMo12172C.mo12203Q(listM88369e);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hi1.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32144n0.m95193n(function1, onActivityRadioGroupDialog, listM88369e, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C32158u0.m95209d(activityRadioGroupDialogData, function0, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32144n0.m95194o(onActivityRadioGroupDialog, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m95193n(Function1 function1, Offers.OnActivityRadioGroupDialog onActivityRadioGroupDialog, List list, int i14) {
        function1.invoke(new ActivitySelectedValueInput(onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().getGroupName(), ((EgdsRadioGroup.Option) list.get(i14)).getEgdsRadioButton().getValue()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m95194o(Offers.OnActivityRadioGroupDialog onActivityRadioGroupDialog, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95192m(onActivityRadioGroupDialog, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m95195p(@NotNull final Offers.OnActivityTravelerSelectorDialog dialog, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super List<ActivityTicketInput>, Unit> onUpdate, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsHeading egdsHeading;
        ActivityFakeInputDialogTrigger.Analytics analytics;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1910046210);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUpdate) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1910046210, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.OpenTravelerSelectorDialog (LXOfferSelectorCard.kt:212)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ActivityFakeInputDialogTrigger activityFakeInputDialogTrigger = dialog.getTrigger().getActivityFakeInputDialogTrigger();
            C68042r.m213549l(tracking, (activityFakeInputDialogTrigger == null || (analytics = activityFakeInputDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            String title = dialog.getDialog().getEgdsFullScreenDialog().getToolbar().getEgdsDialogToolbar().getTitle();
            Offers.Heading heading = dialog.getHeading();
            String text = (heading == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
            List<Offers.TicketsStepInput> listM251100d = dialog.m251100d();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM251100d, 10));
            Iterator<T> it = listM251100d.iterator();
            while (it.hasNext()) {
                arrayList.add(((Offers.TicketsStepInput) it.next()).getEgdsStepInput());
            }
            TravelerStepInputData travelerStepInputData = new TravelerStepInputData(text, arrayList);
            EgdsButton egdsButton = dialog.getDoneButton().getEgdsButton();
            EgdsFullScreenDialog.CloseAnalytics closeAnalytics = dialog.getDialog().getEgdsFullScreenDialog().getCloseAnalytics();
            C32122d1.m95134g(new ActivityTravelerStepInputDialogData(title, travelerStepInputData, egdsButton, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null), onDismiss, onUpdate, interfaceC3048aMo12172C, i15 & 1008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32144n0.m95196q(dialog, onDismiss, onUpdate, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m95196q(Offers.OnActivityTravelerSelectorDialog onActivityTravelerSelectorDialog, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95195p(onActivityTravelerSelectorDialog, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03dd  */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v52, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v87, types: [T, java.util.List] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m95197r(final java.util.List<p707wk.Offers.Selection> r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super md0.ActivityOfferFilterInput, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27) {
        /*
            Method dump skipped, instructions count: 1412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hi1.C32144n0.m95197r(java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: s */
    public static final boolean m95198s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final Unit m95199t(InterfaceC53449i1 interfaceC53449i1) {
        m95172A(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [T, java.lang.Object, java.util.List] */
    /* renamed from: u */
    public static final Unit m95200u(Ref.ObjectRef objectRef, InterfaceC53449i1 interfaceC53449i1, Ref.ObjectRef objectRef2, Function1 function1, InterfaceC53449i1 interfaceC53449i12, ActivitySelectedValueInput selections) {
        Intrinsics.checkNotNullParameter(selections, "selections");
        m95172A(interfaceC53449i12, false);
        Iterable iterable = (Iterable) objectRef.f160328d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!Intrinsics.m123810e(((ActivitySelectedValueInput) obj).getId(), selections.getId())) {
                arrayList.add(obj);
            }
        }
        ?? W0 = CollectionsKt.m123320W0(arrayList, selections);
        objectRef.f160328d = W0;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        interfaceC53449i1.setValue(new ActivityOfferFilterInput(companion.m146519c(W0), companion.m146519c(objectRef2.f160328d)));
        function1.invoke(interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m95201v(InterfaceC53449i1 interfaceC53449i1) {
        m95173B(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public static final Unit m95202w(Ref.ObjectRef objectRef, InterfaceC53449i1 interfaceC53449i1, Ref.ObjectRef objectRef2, Function1 function1, InterfaceC53449i1 interfaceC53449i12, List ticketList) {
        Intrinsics.checkNotNullParameter(ticketList, "ticketList");
        m95173B(interfaceC53449i12, false);
        objectRef.f160328d = ticketList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        interfaceC53449i1.setValue(new ActivityOfferFilterInput(companion.m146519c(objectRef2.f160328d), companion.m146519c(objectRef.f160328d)));
        function1.invoke(interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m95203x(InterfaceC53449i1 interfaceC53449i1) {
        m95172A(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m95204y(InterfaceC53449i1 interfaceC53449i1) {
        m95173B(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final boolean m95205z(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }
}
