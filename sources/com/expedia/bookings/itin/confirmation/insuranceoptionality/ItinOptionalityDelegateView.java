package com.expedia.bookings.itin.confirmation.insuranceoptionality;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.C9494R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewItemType;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;

/* compiled from: ItinOptionalityDelegateView.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityDelegateView;", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "viewType", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;)V", "", "getViewType", "()I", "", "item", "", "isItemForView", "(Ljava/lang/Object;)Z", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/View;", "createView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "view", "", "bindView", "(Landroid/view/View;Ljava/lang/Object;)V", "", "error", "OptionalityComposeView", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinOptionalityDelegateView implements IViewAdapterDelegate {
    public static final int $stable = 0;

    @NotNull
    private final ItinConfirmationRecyclerViewItemType viewType;

    public ItinOptionalityDelegateView(@NotNull ItinConfirmationRecyclerViewItemType viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.viewType = viewType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionalityComposeView$lambda$1(ItinOptionalityDelegateView itinOptionalityDelegateView, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        itinOptionalityDelegateView.OptionalityComposeView(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void OptionalityComposeView(@NotNull final String error, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-685145780);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(error) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-685145780, i15, -1, "com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityDelegateView.OptionalityComposeView (ItinOptionalityDelegateView.kt:47)");
            }
            C18432h.m45947j(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), "OptionalityBannerBanner"), null, null, error, Integer.valueOf(C18515R.drawable.icon__warning), null, null, interfaceC3048aMo12172C, (i15 << 9) & 7168, 102);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.insuranceoptionality.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinOptionalityDelegateView.OptionalityComposeView$lambda$1(this.f48533d, error, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    public void bindView(@NotNull View view, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        final String errorMessage = ((ItinOptionalityViewModel) item).getErrorMessage();
        if (errorMessage != null) {
            ((ComposeView) view).setContent(C76975c.m241306c(-1353775629, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityDelegateView$bindView$1$1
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
                        C3049b.m12472S(-1353775629, i14, -1, "com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityDelegateView.bindView.<anonymous>.<anonymous> (ItinOptionalityDelegateView.kt:41)");
                    }
                    this.this$0.OptionalityComposeView(errorMessage, interfaceC3048a, 0);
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
        View viewInflate = C10637Ui.inflate(C9494R.layout.compose_view_container, parent, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ComposeView composeView = (ComposeView) viewInflate;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        return composeView;
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.RecyclerViewAdapterDelegate
    public int getViewType() {
        return this.viewType.getValue();
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.RecyclerViewAdapterDelegate
    public boolean isItemForView(@NotNull Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item instanceof ItinOptionalityViewModel;
    }
}
