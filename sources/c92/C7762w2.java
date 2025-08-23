package c92;

import ad3.EGDSRadioButtonAttributes;
import android.annotation.SuppressLint;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18443m0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechBenefitDialogHeading;
import p390ku.InsurtechDialog;
import p390ku.InsurtechDialogHeading;
import p390ku.InsurtechResidencyDialogContent;
import p390ku.InsurtechResidencyRadioGroup;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import p92.C59781c;
import qq1.C62931l;
import rz2.C66903q;
import s72.C68042r;
import t92.C71932b;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: InsurtechResidencyDialog.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lku/h1;", "data", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "Lkotlin/Function1;", "", "", "onRadiobuttonClicked", "g", "(Lku/h1;Lp92/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lku/l6;", "insurtechResidencyDialogContent", "Ltz2/v;", "tracking", "i", "(Lku/l6;Lp92/c;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lku/q0;", "insurtechBenefitDialogHeading", "e", "(Lku/q0;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.w2 */
/* loaded from: classes19.dex */
public final class C7762w2 {
    /* renamed from: e */
    public static final void m32140e(final InsurtechBenefitDialogHeading insurtechBenefitDialogHeading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-291946374);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechBenefitDialogHeading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-291946374, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechBenefitDialogHeading (InsurtechResidencyDialog.kt:127)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 7, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            InsurtechBenefitDialogHeading.Graphic graphic = insurtechBenefitDialogHeading.getGraphic();
            interfaceC3048aMo12172C.mo12271u(-406010620);
            if (graphic != null) {
                C71932b.m224511b(graphic.getInsurtechUIGraphic(), C2043r1.m7587v(companion, c18518c.m48444q4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.t2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7762w2.m32141f(insurtechBenefitDialogHeading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m32141f(InsurtechBenefitDialogHeading insurtechBenefitDialogHeading, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32140e(insurtechBenefitDialogHeading, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m32142g(@NotNull final InsurtechDialog data, C59781c c59781c, @NotNull final Function1<? super Integer, Unit> onRadiobuttonClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v;
        int i16;
        InsurtechDialogHeading insurtechDialogHeading;
        final C59781c c59781c2 = c59781c;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onRadiobuttonClicked, "onRadiobuttonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-610608786);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59781c2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRadiobuttonClicked) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-610608786, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechResidencyDialog (InsurtechResidencyDialog.kt:39)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "Checkout Residency Dialog");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            InsurtechDialog.DialogHeading dialogHeading = data.getDialogHeading();
            InsurtechBenefitDialogHeading insurtechBenefitDialogHeading = (dialogHeading == null || (insurtechDialogHeading = dialogHeading.getInsurtechDialogHeading()) == null) ? null : insurtechDialogHeading.getInsurtechBenefitDialogHeading();
            interfaceC3048aMo12172C.mo12271u(254687996);
            if (insurtechBenefitDialogHeading != null) {
                m32140e(insurtechBenefitDialogHeading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            InsurtechResidencyDialogContent insurtechResidencyDialogContent = data.getDialogContent().getInsurtechResidencyDialogContent();
            interfaceC3048aMo12172C.mo12271u(532898367);
            if (insurtechResidencyDialogContent != null) {
                String header = insurtechResidencyDialogContent.getHeader();
                interfaceC3048aMo12172C.mo12271u(532898923);
                if (header == null) {
                    interfaceC74590v = tracking;
                    i16 = i15;
                } else {
                    interfaceC74590v = tracking;
                    i16 = i15;
                    C62931l.m195906b(null, new EgdsHeading(header, um0.f202306m), null, null, 0, interfaceC3048aMo12172C, 0, 29);
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(532906289);
                if (insurtechResidencyDialogContent.getResidency().getInsurtechResidencyRadioGroup().m132749a().isEmpty()) {
                    c59781c2 = c59781c;
                } else {
                    c59781c2 = c59781c;
                    m32144i(insurtechResidencyDialogContent, c59781c2, interfaceC74590v, onRadiobuttonClicked, interfaceC3048aMo12172C, (i16 & 112) | ((i16 << 3) & 7168));
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.s2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7762w2.m32143h(data, c59781c2, onRadiobuttonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m32143h(InsurtechDialog insurtechDialog, C59781c c59781c, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32142g(insurtechDialog, c59781c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: i */
    public static final void m32144i(final InsurtechResidencyDialogContent insurtechResidencyDialogContent, final C59781c c59781c, final InterfaceC74590v interfaceC74590v, final Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC74590v interfaceC74590v2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1470434080);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(insurtechResidencyDialogContent) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59781c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 256 : 128;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1470434080, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ResidencyRadioButton (InsurtechResidencyDialog.kt:72)");
            }
            ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            for (InsurtechResidencyRadioGroup.Option option : insurtechResidencyDialogContent.getResidency().getInsurtechResidencyRadioGroup().m132749a()) {
                arrayList2.add(option.getInsurtechBasicRadioButton().getAction().getInsurtechActionFragment());
                arrayList.add(new EGDSRadioButtonAttributes(option.getInsurtechBasicRadioButton().getItem().getEgdsRadioButton().getLabel(), (String) null, option.getInsurtechBasicRadioButton().getItem().getEgdsRadioButton().getDescription(), !option.getInsurtechBasicRadioButton().getItem().getEgdsRadioButton().getDisabled(), 2, (DefaultConstructorMarker) null));
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.f160326d = -1;
            if (c59781c != null && !arrayList2.isEmpty() && c59781c.getActionData() != null) {
                intRef.f160326d = CollectionsKt.m123369z0(arrayList2, c59781c.getActionData());
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48132D1(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            final InterfaceC74590v interfaceC74590v3 = interfaceC74590v2;
            C18443m0.m46090d(arrayList, companion, new Function1() { // from class: c92.u2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C7762w2.m32145j(intRef, c59781c, function1, arrayList2, interfaceC74590v3, ((Integer) obj).intValue());
                }
            }, null, C53473n2.m167575a(intRef.f160326d), interfaceC3048aMo12172C, 48, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String disclaimer = insurtechResidencyDialogContent.getDisclaimer();
            if (disclaimer != null) {
                C18465v0.m46468a(disclaimer, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.v2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7762w2.m32146k(insurtechResidencyDialogContent, c59781c, interfaceC74590v, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m32145j(Ref.IntRef intRef, C59781c c59781c, Function1 function1, List list, InterfaceC74590v interfaceC74590v, int i14) {
        UpfunnelInsurtechSetResidencyAction.Analytics analytics;
        if (i14 != intRef.f160326d) {
            if (c59781c != null) {
                c59781c.m186899q3().mo25601h(list.get(i14));
                c59781c.m186889E3((InsurtechActionFragment) list.get(i14));
                c59781c.m186895K3(true);
                UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction = ((InsurtechActionFragment) list.get(i14)).getUpfunnelInsurtechSetResidencyAction();
                if (upfunnelInsurtechSetResidencyAction != null && (analytics = upfunnelInsurtechSetResidencyAction.getAnalytics()) != null) {
                    C68042r.m213549l(interfaceC74590v, analytics.getClientSideAnalytics());
                }
            }
            function1.invoke(Integer.valueOf(i14));
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m32146k(InsurtechResidencyDialogContent insurtechResidencyDialogContent, C59781c c59781c, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32144i(insurtechResidencyDialogContent, c59781c, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
