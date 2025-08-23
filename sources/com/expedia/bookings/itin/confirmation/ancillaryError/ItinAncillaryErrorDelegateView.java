package com.expedia.bookings.itin.confirmation.ancillaryError;

import android.view.View;
import android.view.ViewGroup;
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
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.C9494R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewItemType;
import com.expedia.bookings.itin.tripstore.data.AncillaryBookingError;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.Iterator;
import java.util.List;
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
import p607t1.C71327f;
import p658v0.C76975c;

/* compiled from: ItinAncillaryErrorDelegateView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/ancillaryError/ItinAncillaryErrorDelegateView;", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "viewType", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;)V", "", "getViewType", "()I", "", "item", "", "isItemForView", "(Ljava/lang/Object;)Z", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/View;", "createView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "view", "", "bindView", "(Landroid/view/View;Ljava/lang/Object;)V", "", "Lcom/expedia/bookings/itin/tripstore/data/AncillaryBookingError;", "error", "AncillaryComposeView", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinAncillaryErrorDelegateView implements IViewAdapterDelegate {
    public static final int $stable = 0;

    @NotNull
    private final ItinConfirmationRecyclerViewItemType viewType;

    public ItinAncillaryErrorDelegateView(@NotNull ItinConfirmationRecyclerViewItemType viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.viewType = viewType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryComposeView$lambda$2(ItinAncillaryErrorDelegateView itinAncillaryErrorDelegateView, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        itinAncillaryErrorDelegateView.AncillaryComposeView(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void AncillaryComposeView(@NotNull final List<AncillaryBookingError> error, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(623271395);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(error) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(623271395, i15, -1, "com.expedia.bookings.itin.confirmation.ancillaryError.ItinAncillaryErrorDelegateView.AncillaryComposeView (ItinAncillaryErrorDelegateView.kt:52)");
            }
            float fM223050a = C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0);
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, fM223050a, 0.0f, fM223050a, 5, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(1453285487);
            Iterator<T> it = error.iterator();
            while (it.hasNext()) {
                String message = ((AncillaryBookingError) it.next()).getMessage();
                int i16 = C18515R.drawable.icon__warning;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18432h.m45947j(companion2.then(C3519q2.m15206a(companion2, "AncillaryNotificationBanner")), null, null, message, Integer.valueOf(i16), null, null, interfaceC3048aMo12172C, 0, 102);
                C2049t1.m7612a(C2043r1.m7587v(companion2, fM223050a), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.ancillaryError.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinAncillaryErrorDelegateView.AncillaryComposeView$lambda$2(this.f48474d, error, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    public void bindView(@NotNull View view, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        final List<AncillaryBookingError> listBindAncillaryErrorViewList = ((ItinAncillaryErrorViewModel) item).bindAncillaryErrorViewList();
        List<AncillaryBookingError> list = listBindAncillaryErrorViewList;
        if (list == null || list.isEmpty()) {
            return;
        }
        ((ComposeView) view).setContent(C76975c.m241306c(1955941053, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.ancillaryError.ItinAncillaryErrorDelegateView.bindView.1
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
                    C3049b.m12472S(1955941053, i14, -1, "com.expedia.bookings.itin.confirmation.ancillaryError.ItinAncillaryErrorDelegateView.bindView.<anonymous> (ItinAncillaryErrorDelegateView.kt:46)");
                }
                ItinAncillaryErrorDelegateView.this.AncillaryComposeView(listBindAncillaryErrorViewList, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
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
        return item instanceof ItinAncillaryErrorViewModel;
    }
}
