package fo2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p479oj.LoyaltyRewardsActivityExpandoPeekFragment;
import p479oj.LoyaltyRewardsActivityItems;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: RewardsActivityShowMoreOrLessButton.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Loj/v0;", "loyaltyRewardsActivityItems", "", "isRewardsListExpanded", "Lkotlin/Function0;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loj/v0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fo2.u */
/* loaded from: classes2.dex */
public final class C27700u {
    /* renamed from: c */
    public static final void m82545c(@NotNull final LoyaltyRewardsActivityItems loyaltyRewardsActivityItems, final boolean z14, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String collapsedLabel;
        String str;
        Intrinsics.checkNotNullParameter(loyaltyRewardsActivityItems, "loyaltyRewardsActivityItems");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1547444050);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsActivityItems) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1547444050, i15, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardsActivityShowMoreOrLessButton (RewardsActivityShowMoreOrLessButton.kt:19)");
            }
            LoyaltyRewardsActivityItems.ShowMorePeek showMorePeek = loyaltyRewardsActivityItems.getShowMorePeek();
            LoyaltyRewardsActivityExpandoPeekFragment loyaltyRewardsActivityExpandoPeekFragment = showMorePeek != null ? showMorePeek.getLoyaltyRewardsActivityExpandoPeekFragment() : null;
            if (z14) {
                if (loyaltyRewardsActivityExpandoPeekFragment != null) {
                    collapsedLabel = loyaltyRewardsActivityExpandoPeekFragment.getExpandedLabel();
                    str = collapsedLabel;
                }
                str = null;
            } else {
                if (loyaltyRewardsActivityExpandoPeekFragment != null) {
                    collapsedLabel = loyaltyRewardsActivityExpandoPeekFragment.getCollapsedLabel();
                    str = collapsedLabel;
                }
                str = null;
            }
            if (str != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "rewardsActivityShowMoreButton");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null), null, str, false, false, false, null, 122, null);
                interfaceC3048aMo12172C.mo12271u(-2067609691);
                boolean z15 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: fo2.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27700u.m82546d(onClick);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 12);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27700u.m82547e(loyaltyRewardsActivityItems, z14, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m82546d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m82547e(LoyaltyRewardsActivityItems loyaltyRewardsActivityItems, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82545c(loyaltyRewardsActivityItems, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
