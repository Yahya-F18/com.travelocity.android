package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.egcomponents.C9494R;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationAttachBannerDelegate;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import ge.EgdsStandardLink;
import gt2.C30667v;
import hz2.C33416e;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import o30.TripsAttachSavingsQuery;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;

/* compiled from: ItinConfirmationAttachBannerDelegate.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationAttachBannerDelegate;", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "viewType", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "layoutInflater", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deepLinkHandler", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "analyticsTracking", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;)V", "Lo30/g$c;", "data", "Lke/n;", "getImpressionAnalytics", "(Lo30/g$c;)Lke/n;", "Lge/x7;", "link", "Lke/l;", "getClickEventAnalytics", "(Lge/x7;)Lke/l;", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/View;", "createView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "view", "", "item", "", "bindView", "(Landroid/view/View;Ljava/lang/Object;)V", "chkBannerViewModel", "Landroidx/compose/ui/platform/ComposeView;", "BindAttachBanner", "(Lo30/g$c;Landroidx/compose/ui/platform/ComposeView;Landroidx/compose/runtime/a;I)V", "", "getViewType", "()I", "", "isItemForView", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationAttachBannerDelegate implements IViewAdapterDelegate {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationTracking analyticsTracking;
    private ComposeView composeView;

    @NotNull
    private final DeepLinkActionHandler deepLinkHandler;

    @NotNull
    private final EGLayoutInflater layoutInflater;

    @NotNull
    private final ItinConfirmationRecyclerViewItemType viewType;

    /* compiled from: ItinConfirmationAttachBannerDelegate.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationAttachBannerDelegate$BindAttachBanner$1 */
    public static final class C114051 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ TripsAttachSavingsQuery.Data $chkBannerViewModel;
        final /* synthetic */ ComposeView $view;
        final /* synthetic */ ItinConfirmationAttachBannerDelegate this$0;

        public C114051(TripsAttachSavingsQuery.Data data, ItinConfirmationAttachBannerDelegate itinConfirmationAttachBannerDelegate, ComposeView composeView) {
            this.$chkBannerViewModel = data;
            this.this$0 = itinConfirmationAttachBannerDelegate;
            this.$view = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$3$lambda$2(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(ItinConfirmationAttachBannerDelegate itinConfirmationAttachBannerDelegate, EgdsStandardLink egdsStandardLink, ComposeView composeView, ClientSideAnalytics clientSideAnalytics) {
            EgdsStandardLink.LinkAction linkAction;
            UiLinkAction uiLinkAction;
            UiLinkAction.Resource resource;
            Uri uri;
            DeepLinkActionHandler deepLinkActionHandler = itinConfirmationAttachBannerDelegate.deepLinkHandler;
            String value = (egdsStandardLink == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(deepLinkActionHandler, value, context, false, 4, null);
            if (clientSideAnalytics != null) {
                itinConfirmationAttachBannerDelegate.analyticsTracking.trackTripsLodgingAttachBannerLinkClick(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            String str;
            UIGraphicFragment uIGraphicFragment;
            UIGraphicFragment.OnIcon onIcon;
            Icon icon;
            TripsAttachSavingsQuery.OnTripsUIAttachSavingsBanner onTripsUIAttachSavingsBanner;
            TripsAttachSavingsQuery.Content content;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1241049260, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationAttachBannerDelegate.BindAttachBanner.<anonymous> (ItinConfirmationAttachBannerDelegate.kt:57)");
            }
            TripsAttachSavingsQuery.TripsAttachSavings tripsAttachSavings = this.$chkBannerViewModel.getTripsAttachSavings();
            TripsAttachSavingsQuery.OnTripsUIMessagingActionCard onTripsUIMessagingActionCard = (tripsAttachSavings == null || (onTripsUIAttachSavingsBanner = tripsAttachSavings.getOnTripsUIAttachSavingsBanner()) == null || (content = onTripsUIAttachSavingsBanner.getContent()) == null) ? null : content.getOnTripsUIMessagingActionCard();
            if (onTripsUIMessagingActionCard != null) {
                final ItinConfirmationAttachBannerDelegate itinConfirmationAttachBannerDelegate = this.this$0;
                TripsAttachSavingsQuery.Data data = this.$chkBannerViewModel;
                final ComposeView composeView = this.$view;
                TripsAttachSavingsQuery.Icon icon2 = onTripsUIMessagingActionCard.getIcon();
                Icon iconCopy$default = (icon2 == null || (uIGraphicFragment = icon2.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : Icon.copy$default(icon, null, null, uh1.LARGE, null, null, null, null, 123, null);
                TripsAttachSavingsQuery.Link link = (TripsAttachSavingsQuery.Link) CollectionsKt.firstOrNull(onTripsUIMessagingActionCard.m177400b());
                final EgdsStandardLink egdsStandardLink = link != null ? link.getEgdsStandardLink() : null;
                ClientSideImpressionEventAnalytics impressionAnalytics = itinConfirmationAttachBannerDelegate.getImpressionAnalytics(data);
                final ClientSideAnalytics clickEventAnalytics = egdsStandardLink != null ? itinConfirmationAttachBannerDelegate.getClickEventAnalytics(egdsStandardLink) : null;
                if (impressionAnalytics != null) {
                    itinConfirmationAttachBannerDelegate.analyticsTracking.trackTripsLodgingAttachBannerImpression(impressionAnalytics.getEvent(), impressionAnalytics.getReferrerId());
                }
                String primary = onTripsUIMessagingActionCard.getPrimary();
                List<String> listM177402d = onTripsUIMessagingActionCard.m177402d();
                if (listM177402d == null || (str = (String) CollectionsKt.firstOrNull(listM177402d)) == null) {
                    str = "";
                }
                String text = egdsStandardLink != null ? egdsStandardLink.getText() : null;
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), "Attach Lodging Banner"), 0.0f, 1, null);
                interfaceC3048a.mo12271u(-562269178);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.itin.confirmation.common.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ItinConfirmationAttachBannerDelegate.C114051.invoke$lambda$7$lambda$3$lambda$2((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, true, (Function1) objMo12199O);
                float fM48299Y1 = c18518c.m48299Y1(interfaceC3048a, i15);
                interfaceC3048a.mo12271u(-562297073);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(itinConfirmationAttachBannerDelegate) | interfaceC3048a.mo12203Q(egdsStandardLink) | interfaceC3048a.mo12203Q(composeView) | interfaceC3048a.mo12203Q(clickEventAnalytics);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ItinConfirmationAttachBannerDelegate.C114051.invoke$lambda$7$lambda$6$lambda$5(itinConfirmationAttachBannerDelegate, egdsStandardLink, composeView, clickEventAnalytics);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C30667v.m91529u(primary, str, null, modifierM241497e, text, null, (Function0) objMo12199O2, null, null, iconCopy$default, null, null, C42759h.m134760k(fM48299Y1), interfaceC3048a, 384, 0, 3488);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public ItinConfirmationAttachBannerDelegate(@NotNull ItinConfirmationRecyclerViewItemType viewType, @NotNull EGLayoutInflater layoutInflater, @NotNull DeepLinkActionHandler deepLinkHandler, @NotNull ItinConfirmationTracking analyticsTracking) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(deepLinkHandler, "deepLinkHandler");
        Intrinsics.checkNotNullParameter(analyticsTracking, "analyticsTracking");
        this.viewType = viewType;
        this.layoutInflater = layoutInflater;
        this.deepLinkHandler = deepLinkHandler;
        this.analyticsTracking = analyticsTracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BindAttachBanner$lambda$0(ItinConfirmationAttachBannerDelegate itinConfirmationAttachBannerDelegate, TripsAttachSavingsQuery.Data data, ComposeView composeView, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        itinConfirmationAttachBannerDelegate.BindAttachBanner(data, composeView, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClientSideAnalytics getClickEventAnalytics(EgdsStandardLink link) {
        return link.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClientSideImpressionEventAnalytics getImpressionAnalytics(TripsAttachSavingsQuery.Data data) {
        TripsAttachSavingsQuery.OnTripsUIAttachSavingsBanner onTripsUIAttachSavingsBanner;
        TripsAttachSavingsQuery.ImpressionAnalytics impressionAnalytics;
        TripsAttachSavingsQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsBanner = tripsAttachSavings.getOnTripsUIAttachSavingsBanner()) == null || (impressionAnalytics = onTripsUIAttachSavingsBanner.getImpressionAnalytics()) == null) {
            return null;
        }
        return impressionAnalytics.getClientSideImpressionEventAnalytics();
    }

    public final void BindAttachBanner(@NotNull final TripsAttachSavingsQuery.Data chkBannerViewModel, @NotNull final ComposeView view, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(chkBannerViewModel, "chkBannerViewModel");
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-839959292);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(chkBannerViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(view) : interfaceC3048aMo12172C.mo12203Q(view) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-839959292, i15, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationAttachBannerDelegate.BindAttachBanner (ItinConfirmationAttachBannerDelegate.kt:55)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(1241049260, true, new C114051(chkBannerViewModel, this, view), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.common.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinConfirmationAttachBannerDelegate.BindAttachBanner$lambda$0(this.f48496d, chkBannerViewModel, view, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    public void bindView(@NotNull final View view, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        ComposeView composeView = (ComposeView) view;
        this.composeView = composeView;
        final TripsAttachSavingsQuery.Data data = (TripsAttachSavingsQuery.Data) item;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(-990611869, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationAttachBannerDelegate.bindView.1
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
                        C3049b.m12472S(-990611869, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationAttachBannerDelegate.bindView.<anonymous> (ItinConfirmationAttachBannerDelegate.kt:47)");
                    }
                    ItinConfirmationAttachBannerDelegate.this.BindAttachBanner(data, (ComposeView) view, interfaceC3048a, ComposeView.f19384f << 3);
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
        return item instanceof TripsAttachSavingsQuery.Data;
    }
}
