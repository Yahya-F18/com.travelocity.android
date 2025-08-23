package com.expedia.flights.results.recyclerView.viewHolders;

import android.view.ViewGroup;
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
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90394k1;
import androidx.view.InterfaceC4101i1;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import hz2.C33416e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.InsurTechComponentPlacementContextInput;
import md0.InsurTechComponentPlacementInput;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import p813zj.InsurtechPrimingCardListing;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import z92.C86964k;

/* compiled from: FlightsResultsInsurtechPrimingCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsInsurtechPrimingCardViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "<init>", "(Landroidx/compose/ui/platform/ComposeView;Landroid/view/ViewGroup;)V", "", "data", "", "bind", "(Ljava/lang/Object;)V", "Lzj/j1$b;", "placementContext", "InsurtechPrimingCardView", "(Lzj/j1$b;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/platform/ComposeView;", "Landroid/view/ViewGroup;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultsInsurtechPrimingCardViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final ComposeView composeView;

    @NotNull
    private final ViewGroup parent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsInsurtechPrimingCardViewHolder(@NotNull ComposeView composeView, @NotNull ViewGroup parent) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.composeView = composeView;
        this.parent = parent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InsurtechPrimingCardView$lambda$0(FlightsResultsInsurtechPrimingCardViewHolder flightsResultsInsurtechPrimingCardViewHolder, InsurtechPrimingCardListing.PlacementContext placementContext, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsResultsInsurtechPrimingCardViewHolder.InsurtechPrimingCardView(placementContext, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void InsurtechPrimingCardView(@NotNull final InsurtechPrimingCardListing.PlacementContext placementContext, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(placementContext, "placementContext");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-928440594);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(placementContext) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-928440594, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsInsurtechPrimingCardViewHolder.InsurtechPrimingCardView (FlightsResultsInsurtechPrimingCardViewHolder.kt:39)");
            }
            Function0.m31514c(C76975c.m241308e(2096623139, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsInsurtechPrimingCardViewHolder.InsurtechPrimingCardView.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(2096623139, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsInsurtechPrimingCardViewHolder.InsurtechPrimingCardView.<anonymous> (FlightsResultsInsurtechPrimingCardViewHolder.kt:41)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final InsurtechPrimingCardListing.PlacementContext placementContext2 = placementContext;
                    c33416e.m99020b(C76975c.m241308e(328867707, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsInsurtechPrimingCardViewHolder.InsurtechPrimingCardView.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(328867707, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsInsurtechPrimingCardViewHolder.InsurtechPrimingCardView.<anonymous>.<anonymous> (FlightsResultsInsurtechPrimingCardViewHolder.kt:42)");
                            }
                            float fM223050a = C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048a3, 0);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, fM223050a, 0.0f, fM223050a, fM223050a, 2, null), "FlightsResultsInsurtechPrimingCardViewHolder");
                            InsurtechPrimingCardListing.PlacementContext placementContext3 = placementContext2;
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a3, 0);
                            int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM15206a);
                            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                            if (interfaceC3048a3.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a3.mo12250n();
                            if (interfaceC3048a3.getInserting()) {
                                interfaceC3048a3.mo12213V(function0M14357a);
                            } else {
                                interfaceC3048a3.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                            C2044s c2044s = C2044s.f10280a;
                            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                            xx1 lob = placementContext3.getLob();
                            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
                            C86964k.m272944b(null, new InsurTechComponentPlacementInput(new InsurTechComponentPlacementContextInput(lob, companion3.m146518b(placementContext3.getPackageType()), placementContext3.getPath(), companion3.m146518b(placementContext3.getPlacement())), null, null, 6, null), EnumC81214a.f335355e, EnumC76865f.f311914f, null, false, null, null, null, modifierM7573h, interfaceC3048a3, 805309824, 497);
                            interfaceC3048a3.mo12244l();
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsResultsInsurtechPrimingCardViewHolder.InsurtechPrimingCardView$lambda$0(this.f52214d, placementContext, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull final Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC4101i1 interfaceC4101i1M18712a = C90394k1.m18712a(this.parent);
        if (!(data instanceof InsurtechPrimingCardListing) || interfaceC4101i1M18712a == null) {
            return;
        }
        C90394k1.m18713b(this.composeView, interfaceC4101i1M18712a);
        this.composeView.setContent(C76975c.m241306c(1007891498, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsInsurtechPrimingCardViewHolder.bind.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1007891498, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsInsurtechPrimingCardViewHolder.bind.<anonymous> (FlightsResultsInsurtechPrimingCardViewHolder.kt:33)");
                }
                FlightsResultsInsurtechPrimingCardViewHolder.this.InsurtechPrimingCardView(((InsurtechPrimingCardListing) data).getPlacement().getPlacementContext(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
