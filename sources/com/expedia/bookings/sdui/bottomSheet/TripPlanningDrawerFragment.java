package com.expedia.bookings.sdui.bottomSheet;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4088e0;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.utils.Event;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p692w4.AbstractC78835a;
import sw3.AbstractC70099b;
import vt3.C78332b;

/* compiled from: TripPlanningDrawerFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripPlanningDrawerFragment;", "Lcom/expedia/bookings/sdui/bottomSheet/AbstractTripsDrawerFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissValue;", "dismissValue", "displayToastAndCloseSheet", "(Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissValue;)V", "Lcom/expedia/bookings/sdui/bottomSheet/TripsComposableDrawerViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/sdui/bottomSheet/TripsComposableDrawerViewModel;", "viewModel", "Lvt3/b;", "", "_listener", "Lvt3/b;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripPlanningDrawerFragment extends AbstractTripsDrawerFragment {
    private C78332b<Boolean> _listener;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripPlanningDrawerFragment.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripPlanningDrawerFragment$Companion;", "", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$OpenTripsPlan;", "tripsPlan", "Lvt3/b;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/sdui/bottomSheet/TripPlanningDrawerFragment;", "create", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction$OpenTripsPlan;Lvt3/b;)Lcom/expedia/bookings/sdui/bottomSheet/TripPlanningDrawerFragment;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TripPlanningDrawerFragment create(@NotNull TripsAction.OpenTripsPlan tripsPlan, @NotNull C78332b<Boolean> listener) {
            Intrinsics.checkNotNullParameter(tripsPlan, "tripsPlan");
            Intrinsics.checkNotNullParameter(listener, "listener");
            TripPlanningDrawerFragment tripPlanningDrawerFragment = new TripPlanningDrawerFragment();
            AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
            companion.getSerializersModule();
            tripPlanningDrawerFragment.setArguments(C33545c.m99648b(TuplesKt.m122991a(AbstractTripsDrawerFragmentKt.KEY_TRIPS_DRAWER, companion.mo175549c(TripsAction.INSTANCE.serializer(), tripsPlan))));
            tripPlanningDrawerFragment._listener = listener;
            return tripPlanningDrawerFragment;
        }

        private Companion() {
        }
    }

    public TripPlanningDrawerFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.bookings.sdui.bottomSheet.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48992d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripPlanningDrawerFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripPlanningDrawerFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsComposableDrawerViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripPlanningDrawerFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripPlanningDrawerFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function0);
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerFragment
    public void displayToastAndCloseSheet(TripsDrawerDismissValue dismissValue) {
        C78332b<Boolean> c78332b;
        super.displayToastAndCloseSheet(dismissValue);
        if (dismissValue == null || (c78332b = this._listener) == null) {
            return;
        }
        c78332b.onNext(Boolean.valueOf(dismissValue.getSuccess()));
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString(AbstractTripsDrawerFragmentKt.KEY_TRIPS_DRAWER)) != null && savedInstanceState == null) {
            getViewModel().setupTripsDrawer(string);
        }
        AbstractC4088e0<Event<Boolean>> loginStateChanged = getViewModel().getLoginStateChanged();
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        loginStateChanged.m18669j(viewLifecycleOwner, new InterfaceC4106k0() { // from class: com.expedia.bookings.sdui.bottomSheet.TripPlanningDrawerFragment$onViewCreated$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Bundle arguments2;
                String string2;
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled == null || !((Boolean) contentIfNotHandled).booleanValue() || (arguments2 = this.this$0.getArguments()) == null || (string2 = arguments2.getString(AbstractTripsDrawerFragmentKt.KEY_TRIPS_DRAWER)) == null) {
                    return;
                }
                this.this$0.getViewModel().clear();
                this.this$0.getViewModel().setupTripsDrawer(string2);
            }
        });
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerFragment
    @NotNull
    public TripsComposableDrawerViewModel getViewModel() {
        return (TripsComposableDrawerViewModel) this.viewModel.getValue();
    }
}
