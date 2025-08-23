package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.C9494R;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.trips.common.navigation.NavigatorImpl;
import com.expedia.trips.common.navigation.TripsNavigator;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import gt2.C30648c;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import uz2.EnumC76865f;
import wt2.C80871f;
import wz2.EnumC81214a;

/* compiled from: ItinConfirmationTripsAttachSavingsDelegate.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u0011*\u00020\u00112\b\b\u0003\u0010\u0012\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationTripsAttachSavingsDelegate;", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "viewType", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "layoutInflater", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "tripsNavigator", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;Lcom/expedia/trips/common/navigation/TripsNavigator;)V", "", "resId", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/View;", "createView", "(ILandroid/view/ViewGroup;)Landroid/view/View;", "Landroidx/compose/ui/Modifier;", "top", "storefrontPadding", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "getViewType", "()I", "", "item", "", "isItemForView", "(Ljava/lang/Object;)Z", "(Landroid/view/ViewGroup;)Landroid/view/View;", "view", "", "bindView", "(Landroid/view/View;Ljava/lang/Object;)V", "Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsInput;", "tripsAttachSavingsInput", "SetUpContent", "(Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsInput;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinConfirmationTripsAttachSavingsDelegate implements IViewAdapterDelegate {
    public static final int $stable = 8;
    private ComposeView composeView;

    @NotNull
    private final EGLayoutInflater layoutInflater;

    @NotNull
    private final TripsNavigator tripsNavigator;

    @NotNull
    private final ItinConfirmationRecyclerViewItemType viewType;

    public ItinConfirmationTripsAttachSavingsDelegate(@NotNull ItinConfirmationRecyclerViewItemType viewType, @NotNull EGLayoutInflater layoutInflater, @NotNull TripsNavigator tripsNavigator) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(tripsNavigator, "tripsNavigator");
        this.viewType = viewType;
        this.layoutInflater = layoutInflater;
        this.tripsNavigator = tripsNavigator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetUpContent$lambda$0(ItinConfirmationTripsAttachSavingsDelegate itinConfirmationTripsAttachSavingsDelegate, TripsAttachSavingsInput tripsAttachSavingsInput, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        itinConfirmationTripsAttachSavingsDelegate.SetUpContent(tripsAttachSavingsInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Modifier storefrontPadding(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(-1875989561);
        if ((i16 & 1) != 0) {
            i14 = C18515R.dimen.spacing__6x;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1875989561, i15, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.storefrontPadding (ItinConfirmationTripsAttachSavingsDelegate.kt:90)");
        }
        Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(modifier, 0.0f, 1, null), 0.0f, C71327f.m223050a(i14, interfaceC3048a, (i15 >> 3) & 14), 0.0f, 0.0f, 13, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7352o;
    }

    public final void SetUpContent(@NotNull final TripsAttachSavingsInput tripsAttachSavingsInput, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsAttachSavingsInput, "tripsAttachSavingsInput");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(103994709);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsAttachSavingsInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(103994709, i15, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.SetUpContent (ItinConfirmationTripsAttachSavingsDelegate.kt:59)");
            }
            final NavigatorImpl navigatorImpl = new NavigatorImpl(this.tripsNavigator, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), false);
            Function0.m31514c(C76975c.m241308e(-1809273206, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.SetUpContent.1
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
                        C3049b.m12472S(-1809273206, i16, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.SetUpContent.<anonymous> (ItinConfirmationTripsAttachSavingsDelegate.kt:66)");
                    }
                    NavigatorImpl navigatorImpl2 = navigatorImpl;
                    final TripsAttachSavingsInput tripsAttachSavingsInput2 = tripsAttachSavingsInput;
                    final ItinConfirmationTripsAttachSavingsDelegate itinConfirmationTripsAttachSavingsDelegate = this;
                    C80871f.m255873d(navigatorImpl2, C76975c.m241308e(815737881, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.SetUpContent.1.1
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
                                C3049b.m12472S(815737881, i17, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.SetUpContent.<anonymous>.<anonymous> (ItinConfirmationTripsAttachSavingsDelegate.kt:67)");
                            }
                            EnumC76865f enumC76865f = tripsAttachSavingsInput2.isCacheTripsSavingsResponse() ? EnumC76865f.f311914f : EnumC76865f.f311913e;
                            String tripID = tripsAttachSavingsInput2.getTripID();
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            C30648c.m91488b(null, tripID, companion.m146518b(tripsAttachSavingsInput2.getOrderID()), companion.m146518b(tripsAttachSavingsInput2.getLob()), companion.m146518b(tripsAttachSavingsInput2.getVariant()), EnumC81214a.f335355e, enumC76865f, null, false, null, null, null, itinConfirmationTripsAttachSavingsDelegate.storefrontPadding(Modifier.INSTANCE, 0, interfaceC3048a3, 6, 1), interfaceC3048a3, 196608, 0, 3969);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 48);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.common.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinConfirmationTripsAttachSavingsDelegate.SetUpContent$lambda$0(this.f48528d, tripsAttachSavingsInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    public void bindView(@NotNull View view, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        ComposeView composeView = (ComposeView) view;
        this.composeView = composeView;
        final TripsAttachSavingsInput tripsAttachSavingsInput = (TripsAttachSavingsInput) item;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(-989532871, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.bindView.1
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
                        C3049b.m12472S(-989532871, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.bindView.<anonymous> (ItinConfirmationTripsAttachSavingsDelegate.kt:53)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final ItinConfirmationTripsAttachSavingsDelegate itinConfirmationTripsAttachSavingsDelegate = ItinConfirmationTripsAttachSavingsDelegate.this;
                    final TripsAttachSavingsInput tripsAttachSavingsInput2 = tripsAttachSavingsInput;
                    c33416e.m99020b(C76975c.m241308e(-1929814303, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.bindView.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                            if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1929814303, i15, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationTripsAttachSavingsDelegate.bindView.<anonymous>.<anonymous> (ItinConfirmationTripsAttachSavingsDelegate.kt:53)");
                            }
                            itinConfirmationTripsAttachSavingsDelegate.SetUpContent(tripsAttachSavingsInput2, interfaceC3048a2, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    @NotNull
    public View createView(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCreateView = createView(C9494R.layout.compose_view_container, parent);
        Intrinsics.m123813h(viewCreateView, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ComposeView composeView = (ComposeView) viewCreateView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        return composeView;
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.RecyclerViewAdapterDelegate
    public int getViewType() {
        return this.viewType.getValue();
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.RecyclerViewAdapterDelegate
    public boolean isItemForView(@NotNull Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item instanceof TripsAttachSavingsInput;
    }

    private final View createView(int resId, ViewGroup parent) {
        return this.layoutInflater.inflate(resId, parent, false);
    }
}
