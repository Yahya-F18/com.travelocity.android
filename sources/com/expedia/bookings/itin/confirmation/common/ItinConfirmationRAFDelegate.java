package com.expedia.bookings.itin.confirmation.common;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.C9494R;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.IRAFGraphqlServiceRepo;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.utils.navigation.ReferFriendLauncher;
import com.expedia.bookings.utils.raf.ReferFriendHelper;
import com.expedia.bookings.utils.raf.ReferFriendItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.EnumC68177b;

/* compiled from: ItinConfirmationRAFDelegate.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010$J\u001f\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010(J'\u0010.\u001a\u00020&2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00162\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00106R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00107R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRAFDelegate;", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "viewType", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "layoutInflater", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "confirmationTracking", "Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "rafGraphqlServiceRepo", "Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;", "referFriendLauncher", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "resId", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/View;", "createView", "(ILandroid/view/ViewGroup;)Landroid/view/View;", "getViewType", "()I", "", "item", "", "isItemForView", "(Ljava/lang/Object;)Z", "(Landroid/view/ViewGroup;)Landroid/view/View;", "view", "", "bindView", "(Landroid/view/View;Ljava/lang/Object;)V", "Lcom/expedia/bookings/utils/raf/ReferFriendHelper;", "referFriendHelper", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcom/expedia/bookings/utils/raf/ReferFriendItem;", "ReferFriendItem", "SetUpContent", "(Lcom/expedia/bookings/utils/raf/ReferFriendHelper;ILcom/expedia/bookings/utils/raf/ReferFriendItem;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinConfirmationRAFDelegate implements IViewAdapterDelegate {

    @NotNull
    public static final String RAF_CONFIRMATION_PAGE_LOCATION = "CKOCONF";

    @NotNull
    private final ABTestEvaluator abTestEvaluator;
    private ComposeView composeView;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final EGLayoutInflater layoutInflater;

    @NotNull
    private final IRAFGraphqlServiceRepo rafGraphqlServiceRepo;

    @NotNull
    private final ReferFriendLauncher referFriendLauncher;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    @NotNull
    private final ItinConfirmationRecyclerViewItemType viewType;
    public static final int $stable = 8;

    public ItinConfirmationRAFDelegate(@NotNull ItinConfirmationRecyclerViewItemType viewType, @NotNull EGLayoutInflater layoutInflater, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull IRAFGraphqlServiceRepo rafGraphqlServiceRepo, @NotNull ReferFriendLauncher referFriendLauncher, @NotNull FeatureSource featureSource, @NotNull IBaseUserStateManager userStateManager, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(rafGraphqlServiceRepo, "rafGraphqlServiceRepo");
        Intrinsics.checkNotNullParameter(referFriendLauncher, "referFriendLauncher");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.viewType = viewType;
        this.layoutInflater = layoutInflater;
        this.confirmationTracking = confirmationTracking;
        this.rafGraphqlServiceRepo = rafGraphqlServiceRepo;
        this.referFriendLauncher = referFriendLauncher;
        this.featureSource = featureSource;
        this.userStateManager = userStateManager;
        this.abTestEvaluator = abTestEvaluator;
        this.tnLEvaluator = tnLEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetUpContent$lambda$1$lambda$0(ItinConfirmationRAFDelegate itinConfirmationRAFDelegate, int i14) {
        itinConfirmationRAFDelegate.confirmationTracking.trackFriendReferralCardViewClick(i14);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetUpContent$lambda$2(ItinConfirmationRAFDelegate itinConfirmationRAFDelegate, ReferFriendHelper referFriendHelper, int i14, ReferFriendItem referFriendItem, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        itinConfirmationRAFDelegate.SetUpContent(referFriendHelper, i14, referFriendItem, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    public final void SetUpContent(@NotNull ReferFriendHelper referFriendHelper, final int i14, @NotNull ReferFriendItem ReferFriendItem, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        ReferFriendHelper referFriendHelper2;
        final ReferFriendItem referFriendItem;
        Intrinsics.checkNotNullParameter(referFriendHelper, "referFriendHelper");
        Intrinsics.checkNotNullParameter(ReferFriendItem, "ReferFriendItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(276366191);
        if ((i15 & 6) == 0) {
            i16 = ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(referFriendHelper) : interfaceC3048aMo12172C.mo12203Q(referFriendHelper) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= (i15 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(ReferFriendItem) : interfaceC3048aMo12172C.mo12203Q(ReferFriendItem) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            referFriendHelper2 = referFriendHelper;
            referFriendItem = ReferFriendItem;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(276366191, i16, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationRAFDelegate.SetUpContent (ItinConfirmationRAFDelegate.kt:76)");
            }
            Pair pairM122991a = TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.RAF_CARD_COLOR_ACCENT50, false, 2, null) ? TuplesKt.m122991a(Boolean.FALSE, EnumC68177b.f272722n) : TuplesKt.m122991a(Boolean.TRUE, EnumC68177b.f272713e);
            boolean zBooleanValue = ((Boolean) pairM122991a.m122967a()).booleanValue();
            EnumC68177b enumC68177b = (EnumC68177b) pairM122991a.m122968b();
            interfaceC3048aMo12172C.mo12271u(207076226);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ItinConfirmationRAFDelegate.SetUpContent$lambda$1$lambda$0(this.f48510d, i14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            referFriendHelper2 = referFriendHelper;
            referFriendHelper2.SetUpComposableComponent(ReferFriendItem, zBooleanValue, enumC68177b, RAF_CONFIRMATION_PAGE_LOCATION, (Function0) objMo12199O, interfaceC3048aMo12172C, ReferFriendItem.$stable | 3072 | ((i16 >> 6) & 14) | (ReferFriendHelper.$stable << 15) | ((i16 << 15) & 458752), 0);
            referFriendItem = ReferFriendItem;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final ReferFriendHelper referFriendHelper3 = referFriendHelper2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.common.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinConfirmationRAFDelegate.SetUpContent$lambda$2(this.f48512d, referFriendHelper3, i14, referFriendItem, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    public void bindView(@NotNull View view, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        this.composeView = (ComposeView) view;
        final ReferFriendItem referFriendItem = (ReferFriendItem) item;
        final ReferFriendHelper referFriendHelper = new ReferFriendHelper(this.rafGraphqlServiceRepo, this.referFriendLauncher, this.featureSource, this.userStateManager, this.abTestEvaluator);
        Integer position = referFriendItem.getPosition();
        final int iIntValue = position != null ? position.intValue() : 0;
        this.confirmationTracking.trackFriendReferralCardViewLoading(iIntValue);
        ComposeView composeView = this.composeView;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(-2059239389, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationRAFDelegate.bindView.1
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
                        C3049b.m12472S(-2059239389, i14, -1, "com.expedia.bookings.itin.confirmation.common.ItinConfirmationRAFDelegate.bindView.<anonymous> (ItinConfirmationRAFDelegate.kt:66)");
                    }
                    ItinConfirmationRAFDelegate.this.SetUpContent(referFriendHelper, iIntValue, referFriendItem, interfaceC3048a, ReferFriendHelper.$stable | (ReferFriendItem.$stable << 6));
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
        return item instanceof ReferFriendItem;
    }

    private final View createView(int resId, ViewGroup parent) {
        return this.layoutInflater.inflate(resId, parent, false);
    }
}
