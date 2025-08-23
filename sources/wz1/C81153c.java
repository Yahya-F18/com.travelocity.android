package wz1;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsParagraph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jo.BundleAndSaveSheetContentFragment;
import jo.DiscoveryButtonActionFragment;
import jo.DiscoveryPrimaryButtonFragment;
import jo.DiscoveryText;
import jo.DiscoveryUILinkActionFragment;
import jo.GenericDismissibleDiscoverButtonFragment;
import jo.GenericDismissibleDiscoveryDetailedContent;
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
import p307i2.C33519j;
import qq1.C62940u;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: BundleAndSaveBottomSheetContent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ljo/ca;", "content", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljo/ca;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wz1.c */
/* loaded from: classes19.dex */
public final class C81153c {
    /* renamed from: c */
    public static final void m256574c(@NotNull final GenericDismissibleDiscoveryDetailedContent content, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        ArrayList<EgdsParagraph> arrayList;
        BundleAndSaveSheetContentFragment.Button button;
        GenericDismissibleDiscoverButtonFragment genericDismissibleDiscoverButtonFragment;
        List<BundleAndSaveSheetContentFragment.Secondary> listM111777c;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(612619666);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(612619666, i15, -1, "com.eg.shareduicomponents.discovery.attach.BundleAndSaveBottomSheetContent (BundleAndSaveBottomSheetContent.kt:26)");
            }
            float f14 = 0.0f;
            boolean z14 = true;
            DiscoveryPrimaryButtonFragment discoveryPrimaryButtonFragment = null;
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "Bundle and Save Bottom Sheet"), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            BundleAndSaveSheetContentFragment bundleAndSaveSheetContentFragment = content.getSheetContent().getBundleAndSaveSheetContentFragment();
            if (bundleAndSaveSheetContentFragment == null || (listM111777c = bundleAndSaveSheetContentFragment.m111777c()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator<T> it = listM111777c.iterator();
                while (it.hasNext()) {
                    DiscoveryText.OnEGDSParagraph onEGDSParagraph = ((BundleAndSaveSheetContentFragment.Secondary) it.next()).getDiscoveryText().getOnEGDSParagraph();
                    EgdsParagraph egdsParagraph = onEGDSParagraph != null ? onEGDSParagraph.getEgdsParagraph() : null;
                    if (egdsParagraph != null) {
                        arrayList.add(egdsParagraph);
                    }
                }
            }
            interfaceC3048aMo12172C.mo12271u(-1443221844);
            if (arrayList != null) {
                for (EgdsParagraph egdsParagraph2 : arrayList) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C62940u.m195924b(C3519q2.m15206a(C1998d1.m7352o(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 2, null), "Bundle and Save Bottom Sheet Secondaries"), null, false, null, null, C33519j.INSTANCE.m99528d(), egdsParagraph2, interfaceC3048a2, 0, 30);
                    f14 = f14;
                    z14 = z14;
                    discoveryPrimaryButtonFragment = discoveryPrimaryButtonFragment;
                    i15 = i15;
                    bundleAndSaveSheetContentFragment = bundleAndSaveSheetContentFragment;
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
            }
            BundleAndSaveSheetContentFragment bundleAndSaveSheetContentFragment2 = bundleAndSaveSheetContentFragment;
            int i17 = i15;
            float f15 = f14;
            DiscoveryPrimaryButtonFragment discoveryPrimaryButtonFragment2 = discoveryPrimaryButtonFragment;
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            boolean z15 = z14;
            interfaceC3048a3.mo12262r();
            final DiscoveryPrimaryButtonFragment discoveryPrimaryButtonFragment3 = (bundleAndSaveSheetContentFragment2 == null || (button = bundleAndSaveSheetContentFragment2.getButton()) == null || (genericDismissibleDiscoverButtonFragment = button.getGenericDismissibleDiscoverButtonFragment()) == null) ? discoveryPrimaryButtonFragment2 : genericDismissibleDiscoverButtonFragment.getDiscoveryPrimaryButtonFragment();
            String primary = discoveryPrimaryButtonFragment3 != null ? discoveryPrimaryButtonFragment3.getPrimary() : discoveryPrimaryButtonFragment2;
            if (primary == null) {
                primary = "";
            }
            interfaceC3048a3.mo12271u(-1443196699);
            if (primary.length() > 0) {
                Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "Bundle and Save Bottom Sheet Action"), f15, z15 ? 1 : 0, discoveryPrimaryButtonFragment2);
                C18518c c18518c2 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c2.m48120B5(interfaceC3048a3, i18), 0.0f, c18518c2.m48120B5(interfaceC3048a3, i18), c18518c2.m48120B5(interfaceC3048a3, i18), 2, null);
                String str = primary;
                AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                interfaceC3048a3.mo12271u(-1443178712);
                boolean zMo12203Q = interfaceC3048a3.mo12203Q(discoveryPrimaryButtonFragment3) | ((i17 & 112) == 32 ? z15 ? 1 : 0 : false);
                Object objMo12199O = interfaceC3048a3.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: wz1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81153c.m256575d(discoveryPrimaryButtonFragment3, interaction);
                        }
                    };
                    interfaceC3048a3.mo12187I(objMo12199O);
                }
                interfaceC3048a3.mo12262r();
                interfaceC3048aMo12172C = interfaceC3048a3;
                EGDSButtonKt.m45618g(primary2, (Function0) objMo12199O, modifierM7352o, null, str, null, false, false, false, null, interfaceC3048aMo12172C, 1572870, 936);
            } else {
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81153c.m256576e(content, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m256575d(DiscoveryPrimaryButtonFragment discoveryPrimaryButtonFragment, Function1 function1) {
        DiscoveryPrimaryButtonFragment.Action action;
        DiscoveryButtonActionFragment discoveryButtonActionFragment;
        DiscoveryUILinkActionFragment discoveryUILinkActionFragment;
        if (discoveryPrimaryButtonFragment != null && (action = discoveryPrimaryButtonFragment.getAction()) != null && (discoveryButtonActionFragment = action.getDiscoveryButtonActionFragment()) != null && (discoveryUILinkActionFragment = discoveryButtonActionFragment.getDiscoveryUILinkActionFragment()) != null) {
            function1.invoke(new AbstractC7318s.a(discoveryUILinkActionFragment));
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m256576e(GenericDismissibleDiscoveryDetailedContent genericDismissibleDiscoveryDetailedContent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256574c(genericDismissibleDiscoveryDetailedContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
