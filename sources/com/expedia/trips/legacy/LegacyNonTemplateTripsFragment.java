package com.expedia.trips.legacy;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.trips.C9867R;
import com.expedia.android.trips.databinding.TripsFragmentBinding;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.DebugUtils;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.trips.SDUITripsAddToCalendarEventAttributes;
import com.expedia.bookings.extensions.MiscExtensionsKt;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.result.DisplayError;
import com.expedia.bookings.sdui.TripsEGCItemSpacer;
import com.expedia.bookings.sdui.TripsFabViewModel;
import com.expedia.bookings.sdui.TripsTopViewNavigationViewModel;
import com.expedia.bookings.sdui.factory.EGComponentsRecyclerViewAdapterFactory;
import com.expedia.bookings.sdui.navigation.TripsNavButton;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import db3.C21575f;
import du3.C23268a;
import j23.AbstractC36062d;
import j23.C36063e;
import j23.C36070l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C7545j;
import kotlin.InterfaceC53426d3;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.yd1;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import x43.InterfaceC81566e;
import x43.InterfaceViewOnClickListenerC81572k;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LegacyNonTemplateTripsFragment.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001d\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0003J-\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b,\u0010-J-\u00101\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0003R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006O²\u0006\f\u0010M\u001a\u00020L8\nX\u008a\u0084\u0002²\u0006\f\u0010N\u001a\u00020L8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/trips/legacy/LegacyNonTemplateTripsFragment;", "Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "<init>", "()V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Lj23/l;", "recyclerViewAdapter", "", "setupRecyclerView", "(Landroidx/recyclerview/widget/LinearLayoutManager;Lj23/l;)V", "setupItemDecoration", "addToCalendarNonTemplate", "setupPullToRefresh", "Lcom/expedia/bookings/sdui/TripsFabViewModel;", "fab", "setupFab", "(Lcom/expedia/bookings/sdui/TripsFabViewModel;)V", "showCenterFullWidthFloatingActionButton", "showRightCircleFloatingActionButton", "Lcom/expedia/bookings/platformfeatures/result/DisplayError;", "error", "displayError", "(Lcom/expedia/bookings/platformfeatures/result/DisplayError;)V", "Lx43/k;", "tripsToolbar", "Ln0/d3;", "", "toolBarElevationState", "setupToolbar", "(Lx43/k;Ln0/d3;)V", "swapNavIconAndRightAction", "(Lx43/k;)Lx43/k;", "observerShareData", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "scrollY", "oldScrollY", "handleScrollChange", "(IILandroidx/recyclerview/widget/LinearLayoutManager;Lj23/l;)V", "onDestroyView", "Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "recyclerViewAdapterFactory", "Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "getRecyclerViewAdapterFactory", "()Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;", "setRecyclerViewAdapterFactory", "(Lcom/expedia/bookings/sdui/factory/EGComponentsRecyclerViewAdapterFactory;)V", "Lx43/e;", "toolbarRenderer", "Lx43/e;", "getToolbarRenderer", "()Lx43/e;", "setToolbarRenderer", "(Lx43/e;)V", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "screenDimensionSource", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "getScreenDimensionSource", "()Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "setScreenDimensionSource", "(Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;)V", "Lcom/expedia/android/trips/databinding/TripsFragmentBinding;", "binding", "Lcom/expedia/android/trips/databinding/TripsFragmentBinding;", "Lj23/e;", "normalItemDecoration", "extendedSpacingItemDecorator", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyNonTemplateTripsFragment extends AbstractLegacyTripsFragment {
    public static final int $stable = 8;
    private TripsFragmentBinding binding;
    public EGComponentsRecyclerViewAdapterFactory recyclerViewAdapterFactory;
    public ScreenDimensionSource screenDimensionSource;
    public InterfaceC81566e toolbarRenderer;

    /* compiled from: LegacyNonTemplateTripsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[yd1.values().length];
            try {
                iArr[yd1.f206689g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yd1.f206690h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: LegacyNonTemplateTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.LegacyNonTemplateTripsFragment$addToCalendarNonTemplate$2", m123675f = "LegacyNonTemplateTripsFragment.kt", m123676l = {200}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.LegacyNonTemplateTripsFragment$addToCalendarNonTemplate$2 */
    public static final class C180152 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180152(Continuation<? super C180152> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacyNonTemplateTripsFragment.this.new C180152(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<SDUITripsAddToCalendarEventAttributes> addToCalendar = LegacyNonTemplateTripsFragment.this.getViewModel().getAddToCalendar();
                final LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment = LegacyNonTemplateTripsFragment.this;
                InterfaceC5606j<? super SDUITripsAddToCalendarEventAttributes> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.legacy.LegacyNonTemplateTripsFragment.addToCalendarNonTemplate.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SDUITripsAddToCalendarEventAttributes) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SDUITripsAddToCalendarEventAttributes sDUITripsAddToCalendarEventAttributes, Continuation<? super Unit> continuation) {
                        Context contextRequireContext = legacyNonTemplateTripsFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        if (AddToCalendarEventHandlerKt.addToCalendar(contextRequireContext, sDUITripsAddToCalendarEventAttributes) != null) {
                            legacyNonTemplateTripsFragment.showSnackbar(new SnackbarViewModel(null, Boxing.m123672d(C9867R.string.added_to_calendar), 0, null, null, null, 61, null));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (addToCalendar.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C180152) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LegacyNonTemplateTripsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.LegacyNonTemplateTripsFragment$observerShareData$1", m123675f = "LegacyNonTemplateTripsFragment.kt", m123676l = {335}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.LegacyNonTemplateTripsFragment$observerShareData$1 */
    public static final class C180161 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180161(Continuation<? super C180161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacyNonTemplateTripsFragment.this.new C180161(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<StateShareParams> inviteToTrip = LegacyNonTemplateTripsFragment.this.getViewModel().getInviteToTrip();
                final LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment = LegacyNonTemplateTripsFragment.this;
                InterfaceC5606j<? super StateShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.legacy.LegacyNonTemplateTripsFragment.observerShareData.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((StateShareParams) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(StateShareParams stateShareParams, Continuation<? super Unit> continuation) {
                        ShareParams shareParams = stateShareParams.getShareParams();
                        if (shareParams != null) {
                            legacyNonTemplateTripsFragment.launchShareSheet(shareParams);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (inviteToTrip.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C180161) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    private final void addToCalendarNonTemplate() {
        getViewModel().getRequestCalendarPermission().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNonTemplateTripsFragment.addToCalendarNonTemplate$lambda$23(this.f55111d, (Boolean) obj);
            }
        }));
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C180152(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addToCalendarNonTemplate$lambda$23(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, Boolean bool) {
        if (bool.booleanValue()) {
            PermissionsUtils permissionsUtils = PermissionsUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = legacyNonTemplateTripsFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            permissionsUtils.requestCalendarPermission(fragmentActivityRequireActivity);
        }
        return Unit.f159932a;
    }

    private final void displayError(DisplayError error) {
        TripsFragmentBinding tripsFragmentBinding = this.binding;
        if (tripsFragmentBinding != null) {
            if (error instanceof DisplayError.Hidden) {
                ConstraintLayout errorContainer = tripsFragmentBinding.errorLayout.errorContainer;
                Intrinsics.checkNotNullExpressionValue(errorContainer, "errorContainer");
                errorContainer.setVisibility(8);
            } else {
                if (!(error instanceof DisplayError.Visible)) {
                    throw new NoWhenBranchMatchedException();
                }
                tripsFragmentBinding.errorLayout.errorTitleTextview.setText(((DisplayError.Visible) error).getMessage());
                ConstraintLayout errorContainer2 = tripsFragmentBinding.errorLayout.errorContainer;
                Intrinsics.checkNotNullExpressionValue(errorContainer2, "errorContainer");
                errorContainer2.setVisibility(0);
                LinearLayout skeletonContainer = tripsFragmentBinding.skeleton.skeletonContainer;
                Intrinsics.checkNotNullExpressionValue(skeletonContainer, "skeletonContainer");
                skeletonContainer.setVisibility(8);
            }
        }
    }

    private final void observerShareData() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C180161(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k) {
        legacyNonTemplateTripsFragment.setupToolbar(interfaceViewOnClickListenerC81572k, legacyNonTemplateTripsFragment.getViewModel().getShowToolbarTitleState());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, DisplayError displayError) {
        Intrinsics.m123812g(displayError);
        legacyNonTemplateTripsFragment.displayError(displayError);
        Unit unit = Unit.f159932a;
        MiscExtensionsKt.getExhaustive(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, SnackbarViewModel snackbarViewModel) {
        if (snackbarViewModel != null) {
            legacyNonTemplateTripsFragment.showSnackbar(snackbarViewModel);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, Boolean bool) {
        Iterator<T> it = legacyNonTemplateTripsFragment.getOnChangeListeners().iterator();
        while (it.hasNext()) {
            ((Function3) it.next()).invoke(legacyNonTemplateTripsFragment.getLegacyTripsFragmentBlockId(), bool.booleanValue() ? LegacyTripTemplateLoadingState.REFRESHING : LegacyTripTemplateLoadingState.SUCCESS, Boolean.valueOf(legacyNonTemplateTripsFragment.getState().getRequired()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, Boolean bool) {
        final TripsFragmentBinding tripsFragmentBinding = legacyNonTemplateTripsFragment.binding;
        if (tripsFragmentBinding != null) {
            List<AbstractC36062d<?>> listM18665f = legacyNonTemplateTripsFragment.getViewModel().getListItems().m18665f();
            if (listM18665f == null || listM18665f.isEmpty()) {
                UDSFloatingLoader loadingIndicator = tripsFragmentBinding.loadingIndicator;
                Intrinsics.checkNotNullExpressionValue(loadingIndicator, "loadingIndicator");
                loadingIndicator.setVisibility(8);
                LinearLayout skeletonContainer = tripsFragmentBinding.skeleton.skeletonContainer;
                Intrinsics.checkNotNullExpressionValue(skeletonContainer, "skeletonContainer");
                skeletonContainer.setVisibility(bool.booleanValue() ? 0 : 8);
            }
            legacyNonTemplateTripsFragment.getViewModel().getListItems().m18669j(legacyNonTemplateTripsFragment.getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNonTemplateTripsFragment.onViewCreated$lambda$7$lambda$6$lambda$5(tripsFragmentBinding, (List) obj);
                }
            }));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$6$lambda$5(TripsFragmentBinding tripsFragmentBinding, List list) {
        Intrinsics.m123812g(list);
        if (!list.isEmpty()) {
            LinearLayout skeletonContainer = tripsFragmentBinding.skeleton.skeletonContainer;
            Intrinsics.checkNotNullExpressionValue(skeletonContainer, "skeletonContainer");
            skeletonContainer.setVisibility(8);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                legacyNonTemplateTripsFragment.setupFab((TripsFabViewModel) it.next());
                arrayList.add(Unit.f159932a);
            }
        }
        return Unit.f159932a;
    }

    private final void setupFab(TripsFabViewModel fab) {
        FloatingActionButton floatingActionButton;
        yd1 floatingButtonType = fab != null ? fab.getFloatingButtonType() : null;
        int i14 = floatingButtonType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[floatingButtonType.ordinal()];
        if (i14 == 1) {
            showRightCircleFloatingActionButton(fab);
            return;
        }
        if (i14 == 2) {
            showCenterFullWidthFloatingActionButton(fab);
            return;
        }
        TripsFragmentBinding tripsFragmentBinding = this.binding;
        if (tripsFragmentBinding == null || (floatingActionButton = tripsFragmentBinding.rightCircleFab) == null) {
            return;
        }
        floatingActionButton.m50853l();
    }

    private final void setupItemDecoration() {
        final Lazy lazyM122956b = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.trips.legacy.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LegacyNonTemplateTripsFragment.setupItemDecoration$lambda$14(this.f55120d);
            }
        });
        final Lazy lazyM122956b2 = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.trips.legacy.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LegacyNonTemplateTripsFragment.setupItemDecoration$lambda$16(this.f55121d);
            }
        });
        getViewModel().getFab().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNonTemplateTripsFragment.setupItemDecoration$lambda$21(this.f55122d, lazyM122956b2, lazyM122956b, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C36063e setupItemDecoration$lambda$14(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment) {
        Resources resources = legacyNonTemplateTripsFragment.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new C36063e(new TripsEGCItemSpacer(resources, legacyNonTemplateTripsFragment.getScreenDimensionSource(), null, null, null, false, 60, null));
    }

    private static final C36063e setupItemDecoration$lambda$15(Lazy<C36063e> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C36063e setupItemDecoration$lambda$16(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment) {
        Resources resources = legacyNonTemplateTripsFragment.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new C36063e(new TripsEGCItemSpacer(resources, legacyNonTemplateTripsFragment.getScreenDimensionSource(), Integer.valueOf(legacyNonTemplateTripsFragment.getResources().getDimensionPixelSize(C18515R.dimen.spacing__16x)), null, null, false, 56, null));
    }

    private static final C36063e setupItemDecoration$lambda$17(Lazy<C36063e> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupItemDecoration$lambda$21(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, Lazy lazy, Lazy lazy2, List list) {
        RecyclerView recyclerView;
        TripsFragmentBinding tripsFragmentBinding;
        RecyclerView recyclerView2;
        Intrinsics.m123812g(list);
        List<TripsFabViewModel> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            tripsFragmentBinding = legacyNonTemplateTripsFragment.binding;
            if (tripsFragmentBinding != null) {
                C7545j.m31529a(recyclerView2);
                recyclerView2.addItemDecoration(setupItemDecoration$lambda$15(lazy2));
            }
        } else {
            for (TripsFabViewModel tripsFabViewModel : list2) {
                if ((tripsFabViewModel != null ? tripsFabViewModel.getFloatingButtonType() : null) == yd1.f206690h) {
                    TripsFragmentBinding tripsFragmentBinding2 = legacyNonTemplateTripsFragment.binding;
                    if (tripsFragmentBinding2 != null && (recyclerView = tripsFragmentBinding2.recyclerView) != null) {
                        C7545j.m31529a(recyclerView);
                        recyclerView.addItemDecoration(setupItemDecoration$lambda$17(lazy));
                    }
                }
            }
            tripsFragmentBinding = legacyNonTemplateTripsFragment.binding;
            if (tripsFragmentBinding != null && (recyclerView2 = tripsFragmentBinding.recyclerView) != null) {
                C7545j.m31529a(recyclerView2);
                recyclerView2.addItemDecoration(setupItemDecoration$lambda$15(lazy2));
            }
        }
        return Unit.f159932a;
    }

    private final void setupPullToRefresh() {
        final SwipeRefreshLayout swipeRefreshLayout;
        TripsFragmentBinding tripsFragmentBinding = this.binding;
        if (tripsFragmentBinding == null || (swipeRefreshLayout = tripsFragmentBinding.swipeRefreshLayout) == null) {
            return;
        }
        swipeRefreshLayout.setColorSchemeResources(C18515R.color.loading_spinner__border_color);
        swipeRefreshLayout.setProgressBackgroundColorSchemeResource(C18515R.color.loading_spinner__large__floating__background_color);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.InterfaceC4786j() { // from class: com.expedia.trips.legacy.s
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC4786j
            public final void onRefresh() {
                LegacyNonTemplateTripsFragment.setupPullToRefresh$lambda$25$lambda$24(swipeRefreshLayout, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPullToRefresh$lambda$25$lambda$24(SwipeRefreshLayout swipeRefreshLayout, LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment) {
        swipeRefreshLayout.setRefreshing(false);
        legacyNonTemplateTripsFragment.getViewModel().refresh(legacyNonTemplateTripsFragment.getTripsViewArgs(), true);
    }

    private final void setupRecyclerView(final LinearLayoutManager layoutManager, final C36070l recyclerViewAdapter) {
        RecyclerView recyclerView;
        TripsFragmentBinding tripsFragmentBinding = this.binding;
        if (tripsFragmentBinding != null && (recyclerView = tripsFragmentBinding.recyclerView) != null) {
            recyclerView.setLayoutManager(layoutManager);
            recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            recyclerView.setAdapter(recyclerViewAdapter);
            recyclerView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.expedia.trips.legacy.a0
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i14, int i15, int i16, int i17) {
                    this.f55075a.handleScrollChange(i15, i17, layoutManager, recyclerViewAdapter);
                }
            });
        }
        getViewModel().getListItems().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNonTemplateTripsFragment.setupRecyclerView$lambda$13(recyclerViewAdapter, (List) obj);
            }
        }));
        setupItemDecoration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupRecyclerView$lambda$13(C36070l c36070l, List list) {
        c36070l.submitList(list);
        return Unit.f159932a;
    }

    private final void setupToolbar(InterfaceViewOnClickListenerC81572k tripsToolbar, InterfaceC53426d3<Boolean> toolBarElevationState) {
        TripsFragmentBinding tripsFragmentBinding = this.binding;
        if (tripsFragmentBinding != null) {
            if (Intrinsics.m123810e(getViewModel().isInAModalActivity().m18665f(), Boolean.TRUE)) {
                tripsToolbar = swapNavIconAndRightAction(tripsToolbar);
            }
            InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k = tripsToolbar;
            tripsFragmentBinding.toolbar.setVisibility(8);
            if ((getTripsViewArgs() instanceof TripsViewArgs.Trips) && Intrinsics.m123810e(getViewModel().isInAModalActivity().m18665f(), Boolean.FALSE)) {
                tripsFragmentBinding.appBar.setLiftOnScroll(false);
                tripsFragmentBinding.recyclerView.setClipToPadding(false);
                RecyclerView recyclerView = tripsFragmentBinding.recyclerView;
                recyclerView.setPadding(recyclerView.getPaddingLeft(), DeviceUtils.dpToPx(getContext(), 56), tripsFragmentBinding.recyclerView.getPaddingRight(), tripsFragmentBinding.recyclerView.getPaddingBottom());
                return;
            }
            InterfaceC81566e toolbarRenderer = getToolbarRenderer();
            ComposeView composeToolbarContainer = tripsFragmentBinding.composeToolbarContainer;
            Intrinsics.checkNotNullExpressionValue(composeToolbarContainer, "composeToolbarContainer");
            InterfaceC81566e.a.m258260a(toolbarRenderer, interfaceViewOnClickListenerC81572k, toolBarElevationState, composeToolbarContainer, null, true, 8, null);
        }
    }

    private final void showCenterFullWidthFloatingActionButton(final TripsFabViewModel fab) {
        ComposeView composeView;
        TripsFragmentBinding tripsFragmentBinding = this.binding;
        if (tripsFragmentBinding == null || (composeView = tripsFragmentBinding.centerFullWidthFab) == null) {
            return;
        }
        if (tripsFragmentBinding != null && composeView != null) {
            composeView.setContent(C76975c.m241306c(-810832310, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.legacy.LegacyNonTemplateTripsFragment$showCenterFullWidthFloatingActionButton$1$1

                /* compiled from: LegacyNonTemplateTripsFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.trips.legacy.LegacyNonTemplateTripsFragment$showCenterFullWidthFloatingActionButton$1$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ TripsFabViewModel $fab;
                    final /* synthetic */ LegacyNonTemplateTripsFragment this$0;

                    public AnonymousClass1(TripsFabViewModel tripsFabViewModel, LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment) {
                        this.$fab = tripsFabViewModel;
                        this.this$0 = legacyNonTemplateTripsFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment, TripsFabViewModel tripsFabViewModel) {
                        ComposeView composeView;
                        TripsFragmentBinding tripsFragmentBinding = legacyNonTemplateTripsFragment.binding;
                        if (tripsFragmentBinding != null && (composeView = tripsFragmentBinding.centerFullWidthFab) != null) {
                            tripsFabViewModel.onClick(composeView);
                        }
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
                            C3049b.m12472S(-686330114, i14, -1, "com.expedia.trips.legacy.LegacyNonTemplateTripsFragment.showCenterFullWidthFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (LegacyNonTemplateTripsFragment.kt:238)");
                        }
                        EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.d.f340283b, null, this.$fab.getPrimary(), false, false, false, null, 122, null);
                        interfaceC3048a.mo12271u(913765318);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$fab);
                        final LegacyNonTemplateTripsFragment legacyNonTemplateTripsFragment = this.this$0;
                        final TripsFabViewModel tripsFabViewModel = this.$fab;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005b: CONSTRUCTOR (r1v2 'objMo12199O' java.lang.Object) = 
                                  (r0v4 'legacyNonTemplateTripsFragment' com.expedia.trips.legacy.LegacyNonTemplateTripsFragment A[DONT_INLINE])
                                  (r13v1 'tripsFabViewModel' com.expedia.bookings.sdui.TripsFabViewModel A[DONT_INLINE])
                                 A[MD:(com.expedia.trips.legacy.LegacyNonTemplateTripsFragment, com.expedia.bookings.sdui.TripsFabViewModel):void (m)] (LINE:12) call: com.expedia.trips.legacy.c0.<init>(com.expedia.trips.legacy.LegacyNonTemplateTripsFragment, com.expedia.bookings.sdui.TripsFabViewModel):void type: CONSTRUCTOR in method: com.expedia.trips.legacy.LegacyNonTemplateTripsFragment$showCenterFullWidthFloatingActionButton$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.trips.legacy.c0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 25 more
                                */
                            /*
                                this = this;
                                r0 = r15 & 3
                                r1 = 2
                                if (r0 != r1) goto L10
                                boolean r0 = r14.mo12229d()
                                if (r0 != 0) goto Lc
                                goto L10
                            Lc:
                                r14.mo12256p()
                                return
                            L10:
                                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                if (r0 == 0) goto L1f
                                r0 = -1
                                java.lang.String r1 = "com.expedia.trips.legacy.LegacyNonTemplateTripsFragment.showCenterFullWidthFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (LegacyNonTemplateTripsFragment.kt:238)"
                                r2 = -686330114(0xffffffffd7176efe, float:-1.66502964E14)
                                androidx.compose.runtime.C3049b.m12472S(r2, r15, r0, r1)
                            L1f:
                                xb3.a r3 = new xb3.a
                                xb3.k$d r4 = xb3.AbstractC82441k.d.f340283b
                                com.expedia.bookings.sdui.TripsFabViewModel r15 = r13.$fab
                                java.lang.String r6 = r15.getPrimary()
                                r11 = 122(0x7a, float:1.71E-43)
                                r12 = 0
                                r5 = 0
                                r7 = 0
                                r8 = 0
                                r9 = 0
                                r10 = 0
                                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                                r15 = 913765318(0x3676f3c6, float:3.6798751E-6)
                                r14.mo12271u(r15)
                                com.expedia.trips.legacy.LegacyNonTemplateTripsFragment r15 = r13.this$0
                                boolean r15 = r14.mo12203Q(r15)
                                com.expedia.bookings.sdui.TripsFabViewModel r0 = r13.$fab
                                boolean r0 = r14.mo12203Q(r0)
                                r15 = r15 | r0
                                com.expedia.trips.legacy.LegacyNonTemplateTripsFragment r0 = r13.this$0
                                com.expedia.bookings.sdui.TripsFabViewModel r13 = r13.$fab
                                java.lang.Object r1 = r14.mo12199O()
                                if (r15 != 0) goto L59
                                androidx.compose.runtime.a$a r15 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                java.lang.Object r15 = r15.m12453a()
                                if (r1 != r15) goto L61
                            L59:
                                com.expedia.trips.legacy.c0 r1 = new com.expedia.trips.legacy.c0
                                r1.<init>(r0, r13)
                                r14.mo12187I(r1)
                            L61:
                                r4 = r1
                                kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
                                r14.mo12262r()
                                androidx.compose.ui.Modifier$Companion r13 = androidx.compose.p019ui.Modifier.INSTANCE
                                com.expediagroup.egds.tokens.c r15 = com.expediagroup.egds.tokens.C18518c.f60317a
                                int r0 = com.expediagroup.egds.tokens.C18518c.f60318b
                                float r15 = r15.m48493w5(r14, r0)
                                androidx.compose.ui.Modifier r13 = androidx.compose.foundation.layout.C2043r1.m7574i(r13, r15)
                                java.lang.String r15 = "FloatingFullWidth"
                                androidx.compose.ui.Modifier r5 = androidx.compose.p019ui.platform.C3519q2.m15206a(r13, r15)
                                r8 = 0
                                r9 = 8
                                r6 = 0
                                r7 = r14
                                com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45617f(r3, r4, r5, r6, r7, r8, r9)
                                boolean r13 = androidx.compose.runtime.C3049b.m12463J()
                                if (r13 == 0) goto L8c
                                androidx.compose.runtime.C3049b.m12471R()
                            L8c:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.legacy.C18017xd5f1f3a9.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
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
                            C3049b.m12472S(-810832310, i14, -1, "com.expedia.trips.legacy.LegacyNonTemplateTripsFragment.showCenterFullWidthFloatingActionButton.<anonymous>.<anonymous> (LegacyNonTemplateTripsFragment.kt:237)");
                        }
                        C21575f.m63405d(C21575f.m63406e(interfaceC3048a, 0), C76975c.m241308e(-686330114, true, new AnonymousClass1(fab, this), interfaceC3048a, 54), interfaceC3048a, 48, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
            composeView.setOnClickListener(fab);
        }

        private final void showRightCircleFloatingActionButton(TripsFabViewModel fab) {
            FloatingActionButton floatingActionButton;
            Context context = getContext();
            Object applicationContext = context != null ? context.getApplicationContext() : null;
            BuildConfigProvider buildConfigProvider = applicationContext instanceof BuildConfigProvider ? (BuildConfigProvider) applicationContext : null;
            boolean zIsLegacyBrand = buildConfigProvider != null ? DebugUtils.isLegacyBrand(buildConfigProvider) : false;
            TripsFragmentBinding tripsFragmentBinding = this.binding;
            if (tripsFragmentBinding == null || (floatingActionButton = tripsFragmentBinding.rightCircleFab) == null) {
                return;
            }
            if (zIsLegacyBrand) {
                Context context2 = floatingActionButton.getContext();
                floatingActionButton.setBackgroundTintList(context2 != null ? context2.getColorStateList(C18515R.color.button__floating__default__background_color) : null);
                Context context3 = floatingActionButton.getContext();
                floatingActionButton.setImageTintList(context3 != null ? context3.getColorStateList(C18515R.color.button__floating__active__icon__fill_color) : null);
            } else {
                DrawableResource.ResIdHolder icon = fab.getIcon();
                if (icon != null) {
                    floatingActionButton.setImageResource(icon.getId());
                }
            }
            DrawableResource.ResIdHolder icon2 = fab.getIcon();
            floatingActionButton.setContentDescription(icon2 != null ? icon2.getContentDescription() : null);
            floatingActionButton.m50860s();
            floatingActionButton.setOnClickListener(fab);
        }

        private final InterfaceViewOnClickListenerC81572k swapNavIconAndRightAction(InterfaceViewOnClickListenerC81572k tripsToolbar) {
            if (!(tripsToolbar instanceof TripsTopViewNavigationViewModel)) {
                return tripsToolbar;
            }
            TripsTopViewNavigationViewModel tripsTopViewNavigationViewModel = (TripsTopViewNavigationViewModel) tripsToolbar;
            TripsNavButton navButton = tripsTopViewNavigationViewModel.getNavButton();
            return TripsTopViewNavigationViewModel.copy$default(tripsTopViewNavigationViewModel, null, null, null, new TripsNavButton(new DrawableResource.ResIdHolder(C18515R.drawable.icon__close, null, false, 6, null), navButton != null ? navButton.getAnalytics() : null), null, 19, null);
        }

        @NotNull
        public final EGComponentsRecyclerViewAdapterFactory getRecyclerViewAdapterFactory() {
            EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory = this.recyclerViewAdapterFactory;
            if (eGComponentsRecyclerViewAdapterFactory != null) {
                return eGComponentsRecyclerViewAdapterFactory;
            }
            Intrinsics.m123828w("recyclerViewAdapterFactory");
            return null;
        }

        @NotNull
        public final ScreenDimensionSource getScreenDimensionSource() {
            ScreenDimensionSource screenDimensionSource = this.screenDimensionSource;
            if (screenDimensionSource != null) {
                return screenDimensionSource;
            }
            Intrinsics.m123828w("screenDimensionSource");
            return null;
        }

        @NotNull
        public final InterfaceC81566e getToolbarRenderer() {
            InterfaceC81566e interfaceC81566e = this.toolbarRenderer;
            if (interfaceC81566e != null) {
                return interfaceC81566e;
            }
            Intrinsics.m123828w("toolbarRenderer");
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void handleScrollChange(int r2, int r3, @org.jetbrains.annotations.NotNull androidx.recyclerview.widget.LinearLayoutManager r4, @org.jetbrains.annotations.NotNull j23.C36070l r5) {
            /*
                r1 = this;
                java.lang.String r0 = "layoutManager"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.lang.String r0 = "recyclerViewAdapter"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                com.expedia.bookings.sdui.triplist.TripsFragmentViewModel r0 = r1.getViewModel()
                r0.onScrollChanged(r2, r3)
                com.expedia.bookings.sdui.triplist.TripsFragmentViewModel r2 = r1.getViewModel()
                androidx.lifecycle.e0 r2 = r2.isInAModalActivity()
                java.lang.Object r2 = r2.m18665f()
                java.lang.Boolean r3 = java.lang.Boolean.TRUE
                boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r3)
                if (r2 != 0) goto L2f
                com.expedia.bookings.androidcommon.navigation.TripsViewArgs r2 = r1.getTripsViewArgs()
                boolean r2 = r2 instanceof com.expedia.bookings.androidcommon.navigation.TripsViewArgs.Trips
                if (r2 != 0) goto L2e
                goto L2f
            L2e:
                return
            L2f:
                int r2 = r4.findFirstVisibleItemPosition()
                int r3 = r4.findLastVisibleItemPosition()
                int r4 = r4.getItemCount()
                r0 = 1
                if (r4 <= 0) goto L70
                kotlin.ranges.IntRange r4 = new kotlin.ranges.IntRange
                r4.<init>(r2, r3)
                boolean r2 = r4 instanceof java.util.Collection
                if (r2 == 0) goto L51
                r2 = r4
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L51
                goto L70
            L51:
                java.util.Iterator r2 = r4.iterator()
            L55:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L70
                r3 = r2
                kotlin.collections.IntIterator r3 = (kotlin.collections.IntIterator) r3
                int r3 = r3.nextInt()
                int r3 = r5.getItemViewType(r3)
                j23.g r4 = j23.EnumC36065g.f138290N0
                int r4 = r4.ordinal()
                if (r3 != r4) goto L55
                r2 = r0
                goto L71
            L70:
                r2 = 0
            L71:
                com.expedia.bookings.sdui.triplist.TripsFragmentViewModel r1 = r1.getViewModel()
                r2 = r2 ^ r0
                r1.setToolbarTitleState(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.legacy.LegacyNonTemplateTripsFragment.handleScrollChange(int, int, androidx.recyclerview.widget.LinearLayoutManager, j23.l):void");
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            TripsFragmentBinding tripsFragmentBindingInflate = TripsFragmentBinding.inflate(inflater, container, false);
            this.binding = tripsFragmentBindingInflate;
            if (tripsFragmentBindingInflate != null) {
                return tripsFragmentBindingInflate.getRoot();
            }
            return null;
        }

        @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
        public void onDestroyView() {
            super.onDestroyView();
            this.binding = null;
        }

        @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getViewModel().onViewCreated();
            setupRecyclerView(new LinearLayoutManager(requireContext()), getRecyclerViewAdapterFactory().create(getViewModel()));
            getViewModel().getToolbar().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNonTemplateTripsFragment.onViewCreated$lambda$0(this.f55127d, (InterfaceViewOnClickListenerC81572k) obj);
                }
            }));
            getViewModel().getToast().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNonTemplateTripsFragment.onViewCreated$lambda$2(this.f55128d, (SnackbarViewModel) obj);
                }
            }));
            getViewModel().getDisplayMutationLoading().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNonTemplateTripsFragment.onViewCreated$lambda$4(this.f55129d, (Boolean) obj);
                }
            }));
            getViewModel().getDisplayLoading().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNonTemplateTripsFragment.onViewCreated$lambda$7(this.f55130d, (Boolean) obj);
                }
            }));
            getViewModel().getFab().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNonTemplateTripsFragment.onViewCreated$lambda$9(this.f55131d, (List) obj);
                }
            }));
            getViewModel().getDisplayError().m18669j(getViewLifecycleOwner(), new LegacyNonTemplateTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNonTemplateTripsFragment.onViewCreated$lambda$10(this.f55132d, (DisplayError) obj);
                }
            }));
            setupPullToRefresh();
            addToCalendarNonTemplate();
            observerShareData();
        }

        public final void setRecyclerViewAdapterFactory(@NotNull EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory) {
            Intrinsics.checkNotNullParameter(eGComponentsRecyclerViewAdapterFactory, "<set-?>");
            this.recyclerViewAdapterFactory = eGComponentsRecyclerViewAdapterFactory;
        }

        public final void setScreenDimensionSource(@NotNull ScreenDimensionSource screenDimensionSource) {
            Intrinsics.checkNotNullParameter(screenDimensionSource, "<set-?>");
            this.screenDimensionSource = screenDimensionSource;
        }

        public final void setToolbarRenderer(@NotNull InterfaceC81566e interfaceC81566e) {
            Intrinsics.checkNotNullParameter(interfaceC81566e, "<set-?>");
            this.toolbarRenderer = interfaceC81566e;
        }
    }
