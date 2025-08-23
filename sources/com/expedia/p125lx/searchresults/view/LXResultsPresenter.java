package com.expedia.p125lx.searchresults.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.view.C1525t;
import androidx.view.ComponentActivity;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.LXGraphQLExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXHelperProvider;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.error.LXErrorWidget;
import com.expedia.p125lx.searchresults.filterfloatingbutton.FilterButtonWithCountWidget;
import com.expedia.p125lx.searchresults.map.ActivitiesMapViewKt;
import com.expedia.p125lx.searchresults.map.ActivityItem;
import com.expedia.p125lx.searchresults.map.ActivityMapData;
import com.expedia.p125lx.searchresults.map.ActivityMapDataKt;
import com.expedia.p125lx.searchresults.map.ActivityMapDetailComponentKt;
import com.expedia.p125lx.searchresults.sortfilter.SortFilterAndMapButtonKt;
import com.expedia.p125lx.searchresults.view.LXResultsPresenter;
import com.expedia.p125lx.searchresults.viewmodel.LXResultsPresenterViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C90423g0;
import kotlin.Function0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p396l2.C42759h;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p475of.Activity;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: LXResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001a\u0010\u000eJ3\u0010!\u001a\u00020\n2\u001a\u0010\u001e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c0\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\n¢\u0006\u0004\b%\u0010\u000eR\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010(\u001a\u0004\b=\u0010>R\u001b\u0010B\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010(\u001a\u0004\bA\u0010>R\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER+\u0010\u0017\u001a\u00020\u00162\u0006\u0010F\u001a\u00020\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u0019¨\u0006O²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010L\u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010N\u001a\u00020M8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/lx/searchresults/view/LXResultsPresenter;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "resultCount", "", "announceNumberFilteredResults", "(I)V", "setupToolbar", "()V", "showSortAndFilterWithMapButton", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/lx/searchresults/map/ActivityMapData;", "activityMapData", "showMap", "(Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lcom/expedia/lx/searchresults/map/ActivityMapData;)V", "Lcom/expedia/lx/searchresults/viewmodel/LXResultsPresenterViewModel;", "viewModel", "setupSortAndFilter", "(Lcom/expedia/lx/searchresults/viewmodel/LXResultsPresenterViewModel;)V", "onFinishInflate", "Ln0/i1;", "Lkotlin/Pair;", "Lcom/expedia/lx/searchresults/map/ActivityItem;", "selectedActivityCard", "", "isActivityCardVisible", "ActivityDetailContainer", "(Ln0/i1;ZLandroidx/compose/runtime/a;I)V", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "()Z", "cleanup", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Lcom/expedia/lx/searchresults/view/LXSearchResultsWidget;", "lxNewSearchResultsWidget$delegate", "getLxNewSearchResultsWidget", "()Lcom/expedia/lx/searchresults/view/LXSearchResultsWidget;", "lxNewSearchResultsWidget", "Lcom/expedia/lx/error/LXErrorWidget;", "errorWidget$delegate", "getErrorWidget", "()Lcom/expedia/lx/error/LXErrorWidget;", "errorWidget", "Lcom/expedia/lx/searchresults/filterfloatingbutton/FilterButtonWithCountWidget;", "sortFilterButton$delegate", "getSortFilterButton", "()Lcom/expedia/lx/searchresults/filterfloatingbutton/FilterButtonWithCountWidget;", "sortFilterButton", "Landroidx/compose/ui/platform/ComposeView;", "sortFilterWithMapButton$delegate", "getSortFilterWithMapButton", "()Landroidx/compose/ui/platform/ComposeView;", "sortFilterWithMapButton", "lxMapContainer$delegate", "getLxMapContainer", "lxMapContainer", "Landroid/view/View;", "toolbarSearchButton", "Landroid/view/View;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/LXResultsPresenterViewModel;", "setViewModel", "visibility", "Ll2/h;", "buttonPadding", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXResultsPresenter extends Presenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXResultsPresenter.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXResultsPresenter.class, "lxNewSearchResultsWidget", "getLxNewSearchResultsWidget()Lcom/expedia/lx/searchresults/view/LXSearchResultsWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXResultsPresenter.class, "errorWidget", "getErrorWidget()Lcom/expedia/lx/error/LXErrorWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXResultsPresenter.class, "sortFilterButton", "getSortFilterButton()Lcom/expedia/lx/searchresults/filterfloatingbutton/FilterButtonWithCountWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXResultsPresenter.class, "sortFilterWithMapButton", "getSortFilterWithMapButton()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXResultsPresenter.class, "lxMapContainer", "getLxMapContainer()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXResultsPresenter.class, "viewModel", "getViewModel()Lcom/expedia/lx/searchresults/viewmodel/LXResultsPresenterViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: errorWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorWidget;

    /* renamed from: lxMapContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lxMapContainer;

    /* renamed from: lxNewSearchResultsWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lxNewSearchResultsWidget;

    /* renamed from: sortFilterButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty sortFilterButton;

    /* renamed from: sortFilterWithMapButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty sortFilterWithMapButton;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;
    private View toolbarSearchButton;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* compiled from: LXResultsPresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1 */
    public static final class C162851 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ActivityMapData $activityMapData;
        final /* synthetic */ EGMapMemoryLogger $egMapMemoryLogger;
        final /* synthetic */ LXResultsPresenter this$0;

        public C162851(ActivityMapData activityMapData, LXResultsPresenter lXResultsPresenter, EGMapMemoryLogger eGMapMemoryLogger) {
            this.$activityMapData = activityMapData;
            this.this$0 = lXResultsPresenter;
            this.$egMapMemoryLogger = eGMapMemoryLogger;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$hideCard(InterfaceC53449i1<Pair<ActivityItem, Integer>> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            interfaceC53449i1.setValue(null);
            invoke$lambda$3(interfaceC53449i12, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        private static final void invoke$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$5(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$6(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$updateSelectedCard(ActivityMapData activityMapData, InterfaceC53449i1<Pair<ActivityItem, Integer>> interfaceC53449i1, LXResultsPresenter lXResultsPresenter, InterfaceC53449i1<Boolean> interfaceC53449i12, MapFeature mapFeature) {
            Object obj;
            Iterator<T> it = activityMapData.getActivity().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ActivityItem activityItem = (ActivityItem) next;
                if (Intrinsics.m123810e(activityItem != null ? activityItem.getActivityId() : null, mapFeature.getId())) {
                    obj = next;
                    break;
                }
            }
            ActivityItem activityItem2 = (ActivityItem) obj;
            if (activityItem2 != null) {
                invoke$lambda$3(interfaceC53449i12, true);
                interfaceC53449i1.setValue(new Pair<>(activityItem2, Integer.valueOf(activityMapData.getActivity().indexOf(activityItem2))));
                lXResultsPresenter.getViewModel().trackLXMapMarkerClicked(TypeaheadConstants.DOT_VALUE + activityItem2.getPriceSection().getLockupPrice());
            }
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
                C3049b.m12472S(1164625007, i14, -1, "com.expedia.lx.searchresults.view.LXResultsPresenter.showMap.<anonymous> (LXResultsPresenter.kt:226)");
            }
            interfaceC3048a.mo12271u(1627599101);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1627601502);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1627603582);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048a.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(1627606225);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new LXResultsPresenter$showMap$1$1$1(interfaceC53449i13, null);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048a, 6);
            C33416e c33416e = C33416e.f126056a;
            final ActivityMapData activityMapData = this.$activityMapData;
            final LXResultsPresenter lXResultsPresenter = this.this$0;
            final EGMapMemoryLogger eGMapMemoryLogger = this.$egMapMemoryLogger;
            c33416e.m99020b(C76975c.m241308e(132537367, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter.showMap.1.2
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
                        C3049b.m12472S(132537367, i15, -1, "com.expedia.lx.searchresults.view.LXResultsPresenter.showMap.<anonymous>.<anonymous> (LXResultsPresenter.kt:250)");
                    }
                    final InterfaceC53449i1<Boolean> interfaceC53449i14 = interfaceC53449i13;
                    final ActivityMapData activityMapData2 = activityMapData;
                    final LXResultsPresenter lXResultsPresenter2 = lXResultsPresenter;
                    final EGMapMemoryLogger eGMapMemoryLogger2 = eGMapMemoryLogger;
                    final InterfaceC53449i1<Pair<ActivityItem, Integer>> interfaceC53449i15 = interfaceC53449i1;
                    final InterfaceC53449i1<Boolean> interfaceC53449i16 = interfaceC53449i12;
                    Function0.m31514c(C76975c.m241308e(1993313090, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter.showMap.1.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                            if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1993313090, i16, -1, "com.expedia.lx.searchresults.view.LXResultsPresenter.showMap.<anonymous>.<anonymous>.<anonymous> (LXResultsPresenter.kt:251)");
                            }
                            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "ActivitiesMapView");
                            final InterfaceC53449i1<Boolean> interfaceC53449i17 = interfaceC53449i14;
                            final ActivityMapData activityMapData3 = activityMapData2;
                            final LXResultsPresenter lXResultsPresenter3 = lXResultsPresenter2;
                            final EGMapMemoryLogger eGMapMemoryLogger3 = eGMapMemoryLogger2;
                            final InterfaceC53449i1<Pair<ActivityItem, Integer>> interfaceC53449i18 = interfaceC53449i15;
                            final InterfaceC53449i1<Boolean> interfaceC53449i19 = interfaceC53449i16;
                            interfaceC3048a3.mo12197N(-270267587);
                            interfaceC3048a3.mo12197N(-3687241);
                            Object objMo12199O5 = interfaceC3048a3.mo12199O();
                            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                            if (objMo12199O5 == companion2.m12453a()) {
                                objMo12199O5 = new C3673l0();
                                interfaceC3048a3.mo12187I(objMo12199O5);
                            }
                            interfaceC3048a3.mo12221Z();
                            final C3673l0 c3673l0 = (C3673l0) objMo12199O5;
                            interfaceC3048a3.mo12197N(-3687241);
                            Object objMo12199O6 = interfaceC3048a3.mo12199O();
                            if (objMo12199O6 == companion2.m12453a()) {
                                objMo12199O6 = new ConstraintLayoutScope();
                                interfaceC3048a3.mo12187I(objMo12199O6);
                            }
                            interfaceC3048a3.mo12221Z();
                            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O6;
                            interfaceC3048a3.mo12197N(-3687241);
                            Object objMo12199O7 = interfaceC3048a3.mo12199O();
                            if (objMo12199O7 == companion2.m12453a()) {
                                objMo12199O7 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                                interfaceC3048a3.mo12187I(objMo12199O7);
                            }
                            interfaceC3048a3.mo12221Z();
                            Pair<InterfaceC3321k0, kotlin.jvm.functions.Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O7, c3673l0, interfaceC3048a3, 4544);
                            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
                            final kotlin.jvm.functions.Function0<Unit> function0M122968b = pairM15574j.m122968b();
                            final int i17 = 6;
                            C3297c0.m13978a(C77028m.m241498f(modifierM15206a, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$invoke$$inlined$ConstraintLayout$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                                    invoke2(interfaceC77038w);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                    C3679o0.m15752a(semantics, c3673l0);
                                }
                            }, 1, null), C76975c.m241305b(interfaceC3048a3, -819894182, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$invoke$$inlined$ConstraintLayout$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a4, int i18) {
                                    if (((i18 & 11) ^ 2) == 0 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                                    constraintLayoutScope.mo15579m();
                                    interfaceC3048a4.mo12271u(-1048751777);
                                    boolean zInvoke$lambda$5 = LXResultsPresenter.C162851.invoke$lambda$5(interfaceC53449i17);
                                    interfaceC3048a4.mo12271u(-1557848477);
                                    Object objMo12199O8 = interfaceC3048a4.mo12199O();
                                    InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                                    if (objMo12199O8 == companion3.m12453a()) {
                                        objMo12199O8 = new Function1<Integer, Integer>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$1$1$1
                                            public final Integer invoke(int i19) {
                                                return Integer.valueOf(i19 / 2);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                                                return invoke(num.intValue());
                                            }
                                        };
                                        interfaceC3048a4.mo12187I(objMo12199O8);
                                    }
                                    interfaceC3048a4.mo12262r();
                                    AbstractC1840u abstractC1840uM6493G = C1836s.m6493G(null, (Function1) objMo12199O8, 1, null);
                                    interfaceC3048a4.mo12271u(-1557845821);
                                    Object objMo12199O9 = interfaceC3048a4.mo12199O();
                                    if (objMo12199O9 == companion3.m12453a()) {
                                        objMo12199O9 = new Function1<Integer, Integer>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$1$2$1
                                            public final Integer invoke(int i19) {
                                                return Integer.valueOf(i19 / 2);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                                                return invoke(num.intValue());
                                            }
                                        };
                                        interfaceC3048a4.mo12187I(objMo12199O9);
                                    }
                                    interfaceC3048a4.mo12262r();
                                    AbstractC1844w abstractC1844wM6499M = C1836s.m6499M(null, (Function1) objMo12199O9, 1, null);
                                    final ActivityMapData activityMapData4 = activityMapData3;
                                    final LXResultsPresenter lXResultsPresenter4 = lXResultsPresenter3;
                                    final EGMapMemoryLogger eGMapMemoryLogger4 = eGMapMemoryLogger3;
                                    final InterfaceC53449i1 interfaceC53449i110 = interfaceC53449i18;
                                    final InterfaceC53449i1 interfaceC53449i111 = interfaceC53449i19;
                                    C1811f.m6367g(zInvoke$lambda$5, null, abstractC1840uM6493G, abstractC1844wM6499M, null, C76975c.m241308e(1870181813, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$1$3
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a5, Integer num) {
                                            invoke(interfaceC1813g, interfaceC3048a5, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a5, int i19) {
                                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(1870181813, i19, -1, "com.expedia.lx.searchresults.view.LXResultsPresenter.showMap.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LXResultsPresenter.kt:262)");
                                            }
                                            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                                            InterfaceC3070c interfaceC3070cM12799b = InterfaceC3070c.INSTANCE.m12799b();
                                            final ActivityMapData activityMapData5 = activityMapData4;
                                            final LXResultsPresenter lXResultsPresenter5 = lXResultsPresenter4;
                                            EGMapMemoryLogger eGMapMemoryLogger5 = eGMapMemoryLogger4;
                                            final InterfaceC53449i1<Pair<ActivityItem, Integer>> interfaceC53449i112 = interfaceC53449i110;
                                            final InterfaceC53449i1<Boolean> interfaceC53449i113 = interfaceC53449i111;
                                            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12799b, false);
                                            int iM167445a = C53447i.m167445a(interfaceC3048a5, 0);
                                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a5.mo12239i();
                                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a5, modifierM7571f);
                                            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                                            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                                            if (interfaceC3048a5.mo12178E() == null) {
                                                C53447i.m167447c();
                                            }
                                            interfaceC3048a5.mo12250n();
                                            if (interfaceC3048a5.mo12169B()) {
                                                interfaceC3048a5.mo12213V(function0M14357a);
                                            } else {
                                                interfaceC3048a5.mo12241j();
                                            }
                                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a5);
                                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                                            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                                            }
                                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                                            C2024l c2024l = C2024l.f10204a;
                                            Context context = lXResultsPresenter5.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                            interfaceC3048a5.mo12271u(-73722535);
                                            Object objMo12199O10 = interfaceC3048a5.mo12199O();
                                            InterfaceC3048a.Companion companion5 = InterfaceC3048a.INSTANCE;
                                            if (objMo12199O10 == companion5.m12453a()) {
                                                objMo12199O10 = new kotlin.jvm.functions.Function0<Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$1$3$1$1$1
                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.f159932a;
                                                    }
                                                };
                                                interfaceC3048a5.mo12187I(objMo12199O10);
                                            }
                                            kotlin.jvm.functions.Function0 function0 = (kotlin.jvm.functions.Function0) objMo12199O10;
                                            interfaceC3048a5.mo12262r();
                                            interfaceC3048a5.mo12271u(-73720519);
                                            Object objMo12199O11 = interfaceC3048a5.mo12199O();
                                            if (objMo12199O11 == companion5.m12453a()) {
                                                objMo12199O11 = new Function1<EGLatLng, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$1$3$1$2$1
                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(EGLatLng it) {
                                                        Intrinsics.checkNotNullParameter(it, "it");
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(EGLatLng eGLatLng) {
                                                        invoke2(eGLatLng);
                                                        return Unit.f159932a;
                                                    }
                                                };
                                                interfaceC3048a5.mo12187I(objMo12199O11);
                                            }
                                            Function1 function1 = (Function1) objMo12199O11;
                                            interfaceC3048a5.mo12262r();
                                            interfaceC3048a5.mo12271u(-73718307);
                                            boolean zMo12203Q = interfaceC3048a5.mo12203Q(activityMapData5) | interfaceC3048a5.mo12203Q(lXResultsPresenter5);
                                            Object objMo12199O12 = interfaceC3048a5.mo12199O();
                                            if (zMo12203Q || objMo12199O12 == companion5.m12453a()) {
                                                objMo12199O12 = new Function1<MapFeature, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$1$3$1$3$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(MapFeature mapFeature) {
                                                        invoke2(mapFeature);
                                                        return Unit.f159932a;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(MapFeature it) {
                                                        Intrinsics.checkNotNullParameter(it, "it");
                                                        LXResultsPresenter.C162851.invoke$updateSelectedCard(activityMapData5, interfaceC53449i112, lXResultsPresenter5, interfaceC53449i113, it);
                                                    }
                                                };
                                                interfaceC3048a5.mo12187I(objMo12199O12);
                                            }
                                            Function1 function12 = (Function1) objMo12199O12;
                                            interfaceC3048a5.mo12262r();
                                            interfaceC3048a5.mo12271u(-73713103);
                                            Object objMo12199O13 = interfaceC3048a5.mo12199O();
                                            if (objMo12199O13 == companion5.m12453a()) {
                                                objMo12199O13 = new kotlin.jvm.functions.Function0<Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$1$3$1$4$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.f159932a;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        LXResultsPresenter.C162851.invoke$hideCard(interfaceC53449i112, interfaceC53449i113);
                                                    }
                                                };
                                                interfaceC3048a5.mo12187I(objMo12199O13);
                                            }
                                            kotlin.jvm.functions.Function0 function02 = (kotlin.jvm.functions.Function0) objMo12199O13;
                                            interfaceC3048a5.mo12262r();
                                            interfaceC3048a5.mo12271u(-73708399);
                                            Object objMo12199O14 = interfaceC3048a5.mo12199O();
                                            if (objMo12199O14 == companion5.m12453a()) {
                                                objMo12199O14 = new kotlin.jvm.functions.Function0<Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$showMap$1$2$1$1$3$1$5$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                                        invoke2();
                                                        return Unit.f159932a;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2() {
                                                        LXResultsPresenter.C162851.invoke$hideCard(interfaceC53449i112, interfaceC53449i113);
                                                    }
                                                };
                                                interfaceC3048a5.mo12187I(objMo12199O14);
                                            }
                                            interfaceC3048a5.mo12262r();
                                            ActivitiesMapViewKt.ActivitiesMapView(activityMapData5, context, eGMapMemoryLogger5, function0, function1, function12, function02, (kotlin.jvm.functions.Function0) objMo12199O14, interfaceC3048a5, (EGMapMemoryLogger.$stable << 6) | 14183424);
                                            lXResultsPresenter5.ActivityDetailContainer(interfaceC53449i112, LXResultsPresenter.C162851.invoke$lambda$2(interfaceC53449i113), interfaceC3048a5, 6);
                                            interfaceC3048a5.mo12244l();
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a4, 54), interfaceC3048a4, 200064, 18);
                                    interfaceC3048a4.mo12262r();
                                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                        function0M122968b.invoke();
                                    }
                                }
                            }), interfaceC3321k0M122967a, interfaceC3048a3, 48, 0);
                            interfaceC3048a3.mo12221Z();
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 6 | (C33416e.f126058c << 3));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXResultsPresenter(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = KotterKnifeKt.bindView(this, C16007R.id.lx_results_toolbar);
        this.lxNewSearchResultsWidget = KotterKnifeKt.bindView(this, C16007R.id.lx_search_results_widget);
        this.errorWidget = KotterKnifeKt.bindView(this, C16007R.id.error_widget);
        this.sortFilterButton = KotterKnifeKt.bindView(this, C16007R.id.sort_filter_button_container);
        this.sortFilterWithMapButton = KotterKnifeKt.bindView(this, C16007R.id.sort_and_filter_with_map_button_container);
        this.lxMapContainer = KotterKnifeKt.bindView(this, C16007R.id.lx_search_results_map_container);
        this.viewModel = new NotNullObservableProperty<LXResultsPresenterViewModel>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXResultsPresenterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXResultsPresenterViewModel lXResultsPresenterViewModel = newValue;
                this.this$0.setupSortAndFilter(lXResultsPresenterViewModel);
                this.this$0.getLxNewSearchResultsWidget().setViewModel(lXResultsPresenterViewModel.getLxSearchResultsViewModel());
                this.this$0.getErrorWidget().setViewModel(lXResultsPresenterViewModel.getErrorWidgetViewModel());
                ObservableViewExtensionsKt.subscribeVisibility(lXResultsPresenterViewModel.getResultsWidgetVisibilityStream(), this.this$0.getLxNewSearchResultsWidget());
                ObservableViewExtensionsKt.subscribeVisibility(lXResultsPresenterViewModel.getErrorWidgetVisibilityStream(), this.this$0.getErrorWidget());
                C83961b disposable = lXResultsPresenterViewModel.getDisposable();
                C78332b<String> titleStream = lXResultsPresenterViewModel.getTitleStream();
                final LXResultsPresenter lXResultsPresenter = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = titleStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        lXResultsPresenter.getToolbar().setToolbarTitle(str);
                    }
                });
                C78332b<Boolean> lxToolbarCloseBtn = lXResultsPresenterViewModel.getLxToolbarCloseBtn();
                final LXResultsPresenter lXResultsPresenter2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = lxToolbarCloseBtn.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        LXUtils lXUtils = LXUtils.INSTANCE;
                        UDSToolbar toolbar = lXResultsPresenter2.getToolbar();
                        Intrinsics.m123812g(bool);
                        lXUtils.showLXToolbarBtn(toolbar, bool.booleanValue());
                    }
                });
                C78332b<Pair<LocalDate, LocalDate>> subtitleStream = lXResultsPresenterViewModel.getSubtitleStream();
                final LXResultsPresenter lXResultsPresenter3 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe3 = subtitleStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Pair<LocalDate, LocalDate> pair) {
                        lXResultsPresenter3.getToolbar().setToolbarSubtitle(lXResultsPresenterViewModel.getDateRangeText(pair.m122970e(), pair.m122971f()));
                        lXResultsPresenter3.getToolbar().getToolbarSubtitle().setContentDescription(lXResultsPresenterViewModel.getDateText(pair.m122970e(), pair.m122971f()));
                    }
                });
                C78332b<Unit> showErrorScreenStream = lXResultsPresenterViewModel.getShowErrorScreenStream();
                final LXResultsPresenter lXResultsPresenter4 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe4 = showErrorScreenStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        C78332b<Boolean> modifySearchVisibilityStream = lXResultsPresenterViewModel.getModifySearchVisibilityStream();
                        Boolean bool = Boolean.TRUE;
                        modifySearchVisibilityStream.onNext(bool);
                        lXResultsPresenterViewModel.getResultsWidgetVisibilityStream().onNext(Boolean.FALSE);
                        lXResultsPresenterViewModel.getErrorWidgetVisibilityStream().onNext(bool);
                        lXResultsPresenter4.getSortFilterButton().setVisibility(8);
                    }
                });
                C78332b<Boolean> sortFilterButtonVisibilityStream = lXResultsPresenterViewModel.getSortFilterButtonVisibilityStream();
                final LXResultsPresenter lXResultsPresenter5 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe5 = sortFilterButtonVisibilityStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (Intrinsics.m123810e(bool, Boolean.FALSE)) {
                            lXResultsPresenter5.getSortFilterButton().setVisibility(8);
                            lXResultsPresenter5.getSortFilterWithMapButton().setVisibility(8);
                            return;
                        }
                        if (!Intrinsics.m123810e(bool, Boolean.TRUE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        lXResultsPresenter5.getSortFilterButton().showNumberOfFilters(lXResultsPresenterViewModel.getAppliedFilterCount());
                        if (!lXResultsPresenterViewModel.getLxSearchResultsViewModel().shouldShowMapAndFiltersInSRP()) {
                            lXResultsPresenter5.getSortFilterWithMapButton().setVisibility(8);
                            lXResultsPresenter5.getSortFilterButton().setVisibility(0);
                        } else {
                            lXResultsPresenter5.getLxMapContainer().setVisibility(8);
                            lXResultsPresenter5.getLxNewSearchResultsWidget().setVisibility(0);
                            lXResultsPresenter5.getSortFilterButton().setVisibility(8);
                            lXResultsPresenter5.showSortAndFilterWithMapButton();
                        }
                    }
                });
                C78332b<Unit> mapClickedStream = lXResultsPresenterViewModel.getMapClickedStream();
                C78332b<AndroidActivityResultsActivitySearchQuery.ActivitySearch> mapResponseStream = lXResultsPresenterViewModel.getLxSearchResultsViewModel().getMapResponseStream();
                final LXResultsPresenter lXResultsPresenter6 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe6 = mapClickedStream.withLatestFrom(mapResponseStream, new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$6
                    @Override // zs3.InterfaceC88513c
                    public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                        apply((Unit) obj, (AndroidActivityResultsActivitySearchQuery.ActivitySearch) obj2);
                        return Unit.f159932a;
                    }

                    public final void apply(Unit unit, AndroidActivityResultsActivitySearchQuery.ActivitySearch activitySearch) {
                        Intrinsics.m123812g(activitySearch);
                        List<AndroidActivityResultsActivitySearchQuery.ActivityTile> activityMapTiles = LXGraphQLExtensionsKt.toActivityMapTiles(activitySearch);
                        LXResultsPresenter lXResultsPresenter7 = lXResultsPresenter6;
                        EGMapMemoryLogger egMapMemoryLogger = lXResultsPresenterViewModel.getLxDependencySource().getEgMapMemoryLogger();
                        List<AndroidActivityResultsActivitySearchQuery.ActivityTile> list = activityMapTiles;
                        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Activity activity = ((AndroidActivityResultsActivitySearchQuery.ActivityTile) it.next()).getActivity();
                            arrayList.add(activity != null ? ActivityMapDataKt.toActivityItem(activity) : null);
                        }
                        lXResultsPresenter7.showMap(egMapMemoryLogger, new ActivityMapData(arrayList));
                        lXResultsPresenterViewModel.getLxToolbarCloseBtn().onNext(Boolean.TRUE);
                        lXResultsPresenter6.getSortFilterWithMapButton().setVisibility(8);
                    }
                }).subscribe();
                C78332b<Integer> announceNumberFilteredResultsStream = lXResultsPresenterViewModel.getLxSearchResultsViewModel().getAnnounceNumberFilteredResultsStream();
                final LXResultsPresenter lXResultsPresenter7 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe7 = announceNumberFilteredResultsStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(final Integer num) {
                        ViewExtensionsKt.setFocusForView(lXResultsPresenter7.getSortFilterButton());
                        final LXResultsPresenter lXResultsPresenter8 = lXResultsPresenter7;
                        lXResultsPresenter8.postDelayed(new Runnable() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$7.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                LXResultsPresenter lXResultsPresenter9 = lXResultsPresenter8;
                                Integer num2 = num;
                                Intrinsics.m123812g(num2);
                                lXResultsPresenter9.announceNumberFilteredResults(num2.intValue());
                            }
                        }, 500L);
                    }
                });
                C78332b<Boolean> modifySearchVisibilityStream = lXResultsPresenterViewModel.getModifySearchVisibilityStream();
                View view = this.this$0.toolbarSearchButton;
                if (view == null) {
                    Intrinsics.m123828w("toolbarSearchButton");
                    view = null;
                }
                disposable.m264281d(interfaceC83962cSubscribe, interfaceC83962cSubscribe2, interfaceC83962cSubscribe3, interfaceC83962cSubscribe4, interfaceC83962cSubscribe5, interfaceC83962cSubscribe6, interfaceC83962cSubscribe7, ObservableViewExtensionsKt.subscribeVisibility(modifySearchVisibilityStream, view));
                final View viewFindViewById = this.this$0.findViewById(C16007R.id.swp_loader_container);
                if (!lXResultsPresenterViewModel.getLxSearchResultsViewModel().shouldShowLXSRPSlimCard()) {
                    InterfaceC83962c interfaceC83962cSubscribe8 = lXResultsPresenterViewModel.getSwpToggleStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$8
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Unit unit) {
                            viewFindViewById.setVisibility(0);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, lXResultsPresenterViewModel.getDisposable());
                }
                InterfaceC83962c interfaceC83962cSubscribe9 = lXResultsPresenterViewModel.getHideSwpLoaderStream().filter(new InterfaceC88527q() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$9
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(Unit unit) {
                        View view2 = viewFindViewById;
                        Intrinsics.m123812g(view2);
                        return ViewExtensionsKt.isVisible(view2);
                    }
                }).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$viewModel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        viewFindViewById.setVisibility(8);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe9, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe9, lXResultsPresenterViewModel.getDisposable());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ActivityDetailContainer$lambda$3(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityDetailContainer$lambda$8(LXResultsPresenter lXResultsPresenter, InterfaceC53449i1 interfaceC53449i1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        lXResultsPresenter.ActivityDetailContainer(interfaceC53449i1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void announceNumberFilteredResults(int resultCount) {
        announceForAccessibility(getViewModel().getLxDependencySource().getStringSource().template(C10001R.plurals.number_filtered_results_announcement_text_TEMPLATE, resultCount).put("result_count", resultCount).format());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXErrorWidget getErrorWidget() {
        return (LXErrorWidget) this.errorWidget.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getLxMapContainer() {
        return (ComposeView) this.lxMapContainer.getValue(this, $$delegatedProperties[5]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXSearchResultsWidget getLxNewSearchResultsWidget() {
        return (LXSearchResultsWidget) this.lxNewSearchResultsWidget.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FilterButtonWithCountWidget getSortFilterButton() {
        return (FilterButtonWithCountWidget) this.sortFilterButton.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getSortFilterWithMapButton() {
        return (ComposeView) this.sortFilterWithMapButton.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupSortAndFilter(final LXResultsPresenterViewModel viewModel) {
        ViewOnClickExtensionsKt.setOnClickListenerWithDebounce(getSortFilterButton(), new Function1() { // from class: com.expedia.lx.searchresults.view.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LXResultsPresenter.setupSortAndFilter$lambda$9(viewModel, this, (View) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupSortAndFilter$lambda$9(LXResultsPresenterViewModel lXResultsPresenterViewModel, LXResultsPresenter lXResultsPresenter, View view) {
        lXResultsPresenterViewModel.trackAllFiltersModalOpened();
        LXNavigator navigator = lXResultsPresenterViewModel.getLxDependencySource().getNavigator();
        Context context = lXResultsPresenter.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        navigator.goToLXFilters(context, null);
        return Unit.f159932a;
    }

    private final void setupToolbar() {
        getToolbar().inflateMenu(C16007R.menu.lx_results_details_menu);
        View viewFindViewById = getToolbar().findViewById(C16007R.id.menu_open_search);
        this.toolbarSearchButton = viewFindViewById;
        View view = null;
        if (viewFindViewById == null) {
            Intrinsics.m123828w("toolbarSearchButton");
            viewFindViewById = null;
        }
        viewFindViewById.setVisibility(8);
        View view2 = this.toolbarSearchButton;
        if (view2 == null) {
            Intrinsics.m123828w("toolbarSearchButton");
        } else {
            view = view2;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(getResources().getString(C10001R.string.edit_search));
        sb4.append(getResources().getString(C9671R.string.unicode_space));
        sb4.append(getResources().getString(C10001R.string.accessibility_cont_desc_role_button));
        view.setContentDescription(sb4);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.lx.searchresults.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                LXResultsPresenter.setupToolbar$lambda$1(this.f53352d, view3);
            }
        });
        getToolbar().setOnMenuItemClickListener(new Toolbar.InterfaceC1676h() { // from class: com.expedia.lx.searchresults.view.b
            @Override // androidx.appcompat.widget.Toolbar.InterfaceC1676h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return LXResultsPresenter.setupToolbar$lambda$2(this.f53353a, menuItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$1(LXResultsPresenter lXResultsPresenter, View view) {
        C1525t onBackPressedDispatcher;
        if (ViewExtensionsKt.isVisible(lXResultsPresenter.getLxMapContainer())) {
            lXResultsPresenter.getLxNewSearchResultsWidget().setVisibility(0);
            lXResultsPresenter.getLxMapContainer().setVisibility(8);
            lXResultsPresenter.showSortAndFilterWithMapButton();
            lXResultsPresenter.getViewModel().getLxToolbarCloseBtn().onNext(Boolean.FALSE);
            lXResultsPresenter.getViewModel().trackLXMapCloseButtonClicked();
            return;
        }
        Context context = lXResultsPresenter.getContext();
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity == null || (onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.m4808l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupToolbar$lambda$2(LXResultsPresenter lXResultsPresenter, MenuItem menuItem) {
        if (menuItem.getItemId() != C16007R.id.menu_open_search) {
            return false;
        }
        lXResultsPresenter.getViewModel().trackLocationSearchBox();
        lXResultsPresenter.getViewModel().getShowModifySearchStream().onNext(Unit.f159932a);
        if (!ViewExtensionsKt.isVisible(lXResultsPresenter.getLxMapContainer())) {
            return true;
        }
        lXResultsPresenter.back();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMap(EGMapMemoryLogger egMapMemoryLogger, ActivityMapData activityMapData) {
        getLxMapContainer().setContent(C76975c.m241306c(1164625007, true, new C162851(activityMapData, this, egMapMemoryLogger)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSortAndFilterWithMapButton() {
        getSortFilterWithMapButton().setVisibility(0);
        getSortFilterWithMapButton().setContent(C76975c.m241306c(-254179576, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter.showSortAndFilterWithMapButton.1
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
                    C3049b.m12472S(-254179576, i14, -1, "com.expedia.lx.searchresults.view.LXResultsPresenter.showSortAndFilterWithMapButton.<anonymous> (LXResultsPresenter.kt:198)");
                }
                C33416e c33416e = C33416e.f126056a;
                final LXResultsPresenter lXResultsPresenter = LXResultsPresenter.this;
                c33416e.m99020b(C76975c.m241308e(-237563728, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter.showSortAndFilterWithMapButton.1.1

                    /* compiled from: LXResultsPresenter.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.lx.searchresults.view.LXResultsPresenter$showSortAndFilterWithMapButton$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895211 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ LXResultsPresenter this$0;

                        public C895211(LXResultsPresenter lXResultsPresenter) {
                            this.this$0 = lXResultsPresenter;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(LXResultsPresenter lXResultsPresenter) {
                            lXResultsPresenter.getViewModel().trackAllFiltersModalOpened();
                            LXNavigator navigator = lXResultsPresenter.getViewModel().getLxDependencySource().getNavigator();
                            Context context = lXResultsPresenter.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            navigator.goToLXFilters(context, null);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(LXResultsPresenter lXResultsPresenter) {
                            lXResultsPresenter.getLxNewSearchResultsWidget().setVisibility(8);
                            lXResultsPresenter.getLxMapContainer().setVisibility(0);
                            C78332b<Unit> mapClickedStream = lXResultsPresenter.getViewModel().getMapClickedStream();
                            Unit unit = Unit.f159932a;
                            mapClickedStream.onNext(unit);
                            lXResultsPresenter.getViewModel().trackLXMapToggleButtonClicked();
                            return unit;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final int invoke$lambda$5$lambda$4(LXResultsPresenter lXResultsPresenter) {
                            return lXResultsPresenter.getViewModel().getAppliedFilterCount();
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
                                C3049b.m12472S(-892458597, i14, -1, "com.expedia.lx.searchresults.view.LXResultsPresenter.showSortAndFilterWithMapButton.<anonymous>.<anonymous>.<anonymous> (LXResultsPresenter.kt:200)");
                            }
                            interfaceC3048a.mo12271u(-379365265);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final LXResultsPresenter lXResultsPresenter = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new kotlin.jvm.functions.Function0() { // from class: com.expedia.lx.searchresults.view.e
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return LXResultsPresenter.C162861.AnonymousClass1.C895211.invoke$lambda$1$lambda$0(lXResultsPresenter);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            kotlin.jvm.functions.Function0 function0 = (kotlin.jvm.functions.Function0) objMo12199O;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(-379354849);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                            final LXResultsPresenter lXResultsPresenter2 = this.this$0;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new kotlin.jvm.functions.Function0() { // from class: com.expedia.lx.searchresults.view.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return LXResultsPresenter.C162861.AnonymousClass1.C895211.invoke$lambda$3$lambda$2(lXResultsPresenter2);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            kotlin.jvm.functions.Function0 function02 = (kotlin.jvm.functions.Function0) objMo12199O2;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(-379344168);
                            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
                            final LXResultsPresenter lXResultsPresenter3 = this.this$0;
                            Object objMo12199O3 = interfaceC3048a.mo12199O();
                            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O3 = new kotlin.jvm.functions.Function0() { // from class: com.expedia.lx.searchresults.view.g
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Integer.valueOf(LXResultsPresenter.C162861.AnonymousClass1.C895211.invoke$lambda$5$lambda$4(lXResultsPresenter3));
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O3);
                            }
                            interfaceC3048a.mo12262r();
                            SortFilterAndMapButtonKt.LXMapAndFilterButtonContainer(function0, function02, (kotlin.jvm.functions.Function0) objMo12199O3, interfaceC3048a, 0);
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
                            C3049b.m12472S(-237563728, i15, -1, "com.expedia.lx.searchresults.view.LXResultsPresenter.showSortAndFilterWithMapButton.<anonymous>.<anonymous> (LXResultsPresenter.kt:199)");
                        }
                        Function0.m31514c(C76975c.m241308e(-892458597, true, new C895211(lXResultsPresenter), interfaceC3048a2, 54), interfaceC3048a2, 6);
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

    public final void ActivityDetailContainer(@NotNull final InterfaceC53449i1<Pair<ActivityItem, Integer>> selectedActivityCard, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        final LXResultsPresenter lXResultsPresenter;
        final boolean z15;
        final InterfaceC53449i1<Pair<ActivityItem, Integer>> interfaceC53449i1;
        Intrinsics.checkNotNullParameter(selectedActivityCard, "selectedActivityCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(625046710);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(selectedActivityCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lXResultsPresenter = this;
            z15 = z14;
            interfaceC53449i1 = selectedActivityCard;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(625046710, i15, -1, "com.expedia.lx.searchresults.view.LXResultsPresenter.ActivityDetailContainer (LXResultsPresenter.kt:299)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1288245384);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1288244552);
                fM48461s5 = C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53426d3<C42759h> interfaceC53426d3M240889c = C76886c.m240889c(fM48461s5, C76914j.m240974n(300, 0, null, 6, null), null, null, interfaceC3048aMo12172C, 48, 12);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), "MapFooter");
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            final C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, kotlin.jvm.functions.Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            final kotlin.jvm.functions.Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$ActivityDetailContainer$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C3679o0.m15752a(semantics, c3673l0);
                }
            }, 1, null);
            final int i16 = 6;
            Function2<InterfaceC3048a, Integer, Unit> function2 = new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$ActivityDetailContainer$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) throws Resources.NotFoundException {
                    if (((i17 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.mo15579m();
                    interfaceC3048a2.mo12271u(2059579074);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(companion2, null, false, 3, null), 0.0f, 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048a2, 48);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                    kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.mo12169B()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                    if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    String strM223057b = C71330i.m223057b(C10001R.string.show_list, interfaceC3048a2, 0);
                    Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, LXResultsPresenter.ActivityDetailContainer$lambda$3(interfaceC53426d3M240889c), 7, null);
                    interfaceC3048a2.mo12271u(-1449610280);
                    boolean zMo12203Q = interfaceC3048a2.mo12203Q(this);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        final LXResultsPresenter lXResultsPresenter2 = this;
                        objMo12199O4 = new kotlin.jvm.functions.Function0<Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$ActivityDetailContainer$1$1$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                lXResultsPresenter2.getLxNewSearchResultsWidget().setVisibility(0);
                                lXResultsPresenter2.getLxMapContainer().setVisibility(8);
                                lXResultsPresenter2.getViewModel().getLxToolbarCloseBtn().onNext(Boolean.FALSE);
                                lXResultsPresenter2.showSortAndFilterWithMapButton();
                                lXResultsPresenter2.getViewModel().trackLXMapListButtonClicked();
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a2.mo12262r();
                    SortFilterAndMapButtonKt.MapListButton(modifierM7352o, (kotlin.jvm.functions.Function0) objMo12199O4, strM223057b, true, interfaceC3048a2, 3072, 0);
                    interfaceC3048a2.mo12271u(-1449591865);
                    if (z14) {
                        InterfaceC53449i1 interfaceC53449i12 = selectedActivityCard;
                        LXHelperProvider lXHelperProvider = new LXHelperProvider(this.getViewModel().getLxDependencySource().getStringSource());
                        interfaceC3048a2.mo12271u(-1449585218);
                        boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(this);
                        Object objMo12199O5 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                            final LXResultsPresenter lXResultsPresenter3 = this;
                            objMo12199O5 = new Function1<ActivityItem, Unit>() { // from class: com.expedia.lx.searchresults.view.LXResultsPresenter$ActivityDetailContainer$1$1$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(ActivityItem activityItem) {
                                    invoke2(activityItem);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(ActivityItem it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    lXResultsPresenter3.getViewModel().getLxSearchResultsViewModel().getSelectedActivityIdStream().onNext(it.getActivityId());
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O5);
                        }
                        interfaceC3048a2.mo12262r();
                        ActivityMapDetailComponentKt.ActivityCard(interfaceC53449i12, lXHelperProvider, (Function1) objMo12199O5, interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12262r();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0M122968b.invoke();
                    }
                }
            };
            lXResultsPresenter = this;
            z15 = z14;
            interfaceC53449i1 = selectedActivityCard;
            C3297c0.m13978a(modifierM241498f, C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, function2), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.lx.searchresults.view.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LXResultsPresenter.ActivityDetailContainer$lambda$8(this.f53356d, interfaceC53449i1, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        getViewModel().getLxSearchResultsViewModel().getLxResultsRecyclerAdapterViewModel().getOneKeyViewHolderViewModel().onBackPressed();
        if (!ViewExtensionsKt.isVisible(getLxMapContainer())) {
            return super.back();
        }
        getLxNewSearchResultsWidget().setVisibility(0);
        getLxMapContainer().setVisibility(8);
        showSortAndFilterWithMapButton();
        getViewModel().getLxToolbarCloseBtn().onNext(Boolean.FALSE);
        getViewModel().trackLXMapCloseButtonClicked();
        return true;
    }

    public final void cleanup() {
        getViewModel().getDisposable().m264282e();
        getViewModel().cleanup();
    }

    @NotNull
    public final LXResultsPresenterViewModel getViewModel() {
        return (LXResultsPresenterViewModel) this.viewModel.getValue(this, $$delegatedProperties[6]);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        show(getLxNewSearchResultsWidget());
        setupToolbar();
        getContext().getTheme().resolveAttribute(C10001R.attr.hotel_select_room_ripple_drawable, new TypedValue(), true);
    }

    public final void setViewModel(@NotNull LXResultsPresenterViewModel lXResultsPresenterViewModel) {
        Intrinsics.checkNotNullParameter(lXResultsPresenterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[6], lXResultsPresenterViewModel);
    }
}
