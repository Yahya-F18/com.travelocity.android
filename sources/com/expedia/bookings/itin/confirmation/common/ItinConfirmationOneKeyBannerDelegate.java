package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5629u0;
import com.egcomponents.C9494R;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyBannerDelegate;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import hz2.C33416e;
import kotlin.C53493s2;
import kotlin.Function0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mj2.C52337m;
import mj2.OneKeyMessagingCardAction;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p607t1.C71327f;
import p658v0.C76975c;
import sb3.EnumC68178c;
import uz2.AbstractC76863d;

/* compiled from: ItinConfirmationOneKeyBannerDelegate.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\n*\u00020\n2\b\b\u0003\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationOneKeyBannerDelegate;", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "viewType", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "layoutInflater", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deepLinkHandler", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "Landroidx/compose/ui/Modifier;", "", "top", "storefrontPadding", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/View;", "createView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "view", "", "item", "", "bindView", "(Landroid/view/View;Ljava/lang/Object;)V", "getViewType", "()I", "", "isItemForView", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationOneKeyBannerDelegate implements IViewAdapterDelegate {
    public static final int $stable = 8;
    private ComposeView composeView;

    @NotNull
    private final DeepLinkActionHandler deepLinkHandler;

    @NotNull
    private final EGLayoutInflater layoutInflater;

    @NotNull
    private final ItinConfirmationRecyclerViewItemType viewType;

    public ItinConfirmationOneKeyBannerDelegate(@NotNull ItinConfirmationRecyclerViewItemType viewType, @NotNull EGLayoutInflater layoutInflater, @NotNull DeepLinkActionHandler deepLinkHandler) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(deepLinkHandler, "deepLinkHandler");
        this.viewType = viewType;
        this.layoutInflater = layoutInflater;
        this.deepLinkHandler = deepLinkHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Modifier storefrontPadding(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(-239585975);
        if ((i16 & 1) != 0) {
            i14 = C18515R.dimen.spacing__6x;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-239585975, i15, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyBannerDelegate.storefrontPadding (ItinConfirmationOneKeyBannerDelegate.kt:81)");
        }
        Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(modifier, 0.0f, 1, null), 0.0f, C71327f.m223050a(i14, interfaceC3048a, (i15 >> 3) & 14), 0.0f, 0.0f, 13, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7352o;
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    public void bindView(@NotNull final View view, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        ComposeView composeView = (ComposeView) view;
        this.composeView = composeView;
        final AndroidOneKeyLoyaltyBannerQuery.Data data = (AndroidOneKeyLoyaltyBannerQuery.Data) item;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(-1671458373, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyBannerDelegate.bindView.1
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
                        C3049b.m12472S(-1671458373, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyBannerDelegate.bindView.<anonymous> (ItinConfirmationOneKeyBannerDelegate.kt:45)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final ItinConfirmationOneKeyBannerDelegate itinConfirmationOneKeyBannerDelegate = ItinConfirmationOneKeyBannerDelegate.this;
                    final AndroidOneKeyLoyaltyBannerQuery.Data data2 = data;
                    final View view2 = view;
                    c33416e.m99020b(C76975c.m241308e(1467170659, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyBannerDelegate.bindView.1.1

                        /* compiled from: ItinConfirmationOneKeyBannerDelegate.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyBannerDelegate$bindView$1$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C893951 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ AndroidOneKeyLoyaltyBannerQuery.Data $okBannerViewModel;
                            final /* synthetic */ View $view;
                            final /* synthetic */ ItinConfirmationOneKeyBannerDelegate this$0;

                            public C893951(ItinConfirmationOneKeyBannerDelegate itinConfirmationOneKeyBannerDelegate, AndroidOneKeyLoyaltyBannerQuery.Data data, View view) {
                                this.this$0 = itinConfirmationOneKeyBannerDelegate;
                                this.$okBannerViewModel = data;
                                this.$view = view;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(ItinConfirmationOneKeyBannerDelegate itinConfirmationOneKeyBannerDelegate, View view, String str) {
                                DeepLinkActionHandler deepLinkActionHandler = itinConfirmationOneKeyBannerDelegate.deepLinkHandler;
                                Context context = ((ComposeView) view).getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(deepLinkActionHandler, str, context, false, 4, null);
                                return Unit.f159932a;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(ItinConfirmationOneKeyBannerDelegate itinConfirmationOneKeyBannerDelegate, View view, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                DeepLinkActionHandler deepLinkActionHandler = itinConfirmationOneKeyBannerDelegate.deepLinkHandler;
                                Context context = ((ComposeView) view).getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(deepLinkActionHandler, it, context, false, 4, null);
                                return Unit.f159932a;
                            }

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
                                    C3049b.m12472S(-575085618, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyBannerDelegate.bindView.<anonymous>.<anonymous>.<anonymous> (ItinConfirmationOneKeyBannerDelegate.kt:47)");
                                }
                                Modifier modifierM7352o = C1998d1.m7352o(this.this$0.storefrontPadding(Modifier.INSTANCE, C18515R.dimen.spacing__3x, interfaceC3048a, 6, 0), 0.0f, 0.0f, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048a, 0), 7, null);
                                EnumC68178c enumC68178c = EnumC68178c.f272728e;
                                InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(C5629u0.m25784a(new AbstractC76863d.Success(this.$okBannerViewModel, false, null, null, C41077t.m123590j(), 14, null)), null, interfaceC3048a, 0, 1);
                                interfaceC3048a.mo12271u(-11120836);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$view);
                                final ItinConfirmationOneKeyBannerDelegate itinConfirmationOneKeyBannerDelegate = this.this$0;
                                final View view = this.$view;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.n
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ItinConfirmationOneKeyBannerDelegate.C114111.AnonymousClass1.C893951.invoke$lambda$1$lambda$0(itinConfirmationOneKeyBannerDelegate, view, (String) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                Function1 function1 = (Function1) objMo12199O;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-11115556);
                                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$view);
                                final ItinConfirmationOneKeyBannerDelegate itinConfirmationOneKeyBannerDelegate2 = this.this$0;
                                final View view2 = this.$view;
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.o
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ItinConfirmationOneKeyBannerDelegate.C114111.AnonymousClass1.C893951.invoke$lambda$3$lambda$2(itinConfirmationOneKeyBannerDelegate2, view2, (String) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                interfaceC3048a.mo12262r();
                                C52337m.m164595c(modifierM7352o, interfaceC53426d3M167615b, enumC68178c, null, new OneKeyMessagingCardAction(function1, (Function1) objMo12199O2), null, interfaceC3048a, (OneKeyMessagingCardAction.f209596c << 12) | 384, 40);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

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
                                C3049b.m12472S(1467170659, i15, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationOneKeyBannerDelegate.bindView.<anonymous>.<anonymous> (ItinConfirmationOneKeyBannerDelegate.kt:46)");
                            }
                            Function0.m31514c(C76975c.m241308e(-575085618, true, new C893951(itinConfirmationOneKeyBannerDelegate, data2, view2), interfaceC3048a2, 54), interfaceC3048a2, 6);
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
        View viewInflate = this.layoutInflater.inflate(C9494R.layout.compose_view_container, parent, false);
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
        return item instanceof AndroidOneKeyLoyaltyBannerQuery.Data;
    }
}
