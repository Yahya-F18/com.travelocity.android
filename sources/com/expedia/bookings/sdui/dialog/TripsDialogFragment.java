package com.expedia.bookings.sdui.dialog;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4117m;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.android.trips.databinding.EgDialogBinding;
import com.expedia.bookings.androidcommon.dialog.EGDialogFragment;
import com.expedia.bookings.androidcommon.snackbar.SnackbarShower;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import j23.AbstractC36062d;
import j23.C36063e;
import j23.C36070l;
import java.util.List;
import kotlin.C33736j;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: TripsDialogFragment.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR(\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0013\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDialogFragment;", "Lcom/expedia/bookings/androidcommon/dialog/EGDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "snackbarShower", "setSnackbarShower", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;)V", "Lcom/expedia/bookings/sdui/dialog/TripsDialogFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/bookings/sdui/dialog/TripsDialogFragmentArgs;", "args", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/sdui/dialog/TripsDialogFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/sdui/dialog/TripsDialogFragmentViewModel;", "viewModel", "_snackbarShower", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "Lcom/expedia/android/trips/databinding/EgDialogBinding;", "_binding", "Lcom/expedia/android/trips/databinding/EgDialogBinding;", "getSnackbarShower", "()Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "getBinding", "()Lcom/expedia/android/trips/databinding/EgDialogBinding;", "binding", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsDialogFragment extends EGDialogFragment {
    public static final int $stable = 8;
    private EgDialogBinding _binding;
    private SnackbarShower _snackbarShower;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args = new C33736j(Reflection.m123839c(TripsDialogFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.bookings.sdui.dialog.TripsDialogFragment$special$$inlined$navArgs$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Bundle invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    /* compiled from: TripsDialogFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogFragment$onViewCreated$3 */
    public /* synthetic */ class C122823 extends FunctionReferenceImpl implements Function1<List<AbstractC36062d<?>>, Unit> {
        public C122823(Object obj) {
            super(1, obj, C36070l.class, "submitList", "submitList(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC36062d<?>> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<AbstractC36062d<?>> list) {
            ((C36070l) this.receiver).submitList(list);
        }
    }

    public TripsDialogFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.bookings.sdui.dialog.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49022d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.bookings.sdui.dialog.TripsDialogFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.sdui.dialog.TripsDialogFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsDialogFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.dialog.TripsDialogFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.dialog.TripsDialogFragment$special$$inlined$viewModels$default$4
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

    /* JADX WARN: Multi-variable type inference failed */
    private final TripsDialogFragmentArgs getArgs() {
        return (TripsDialogFragmentArgs) this.args.getValue();
    }

    private final EgDialogBinding getBinding() {
        EgDialogBinding egDialogBinding = this._binding;
        Intrinsics.m123812g(egDialogBinding);
        return egDialogBinding;
    }

    private final SnackbarShower getSnackbarShower() {
        SnackbarShower snackbarShower = this._snackbarShower;
        Intrinsics.m123812g(snackbarShower);
        return snackbarShower;
    }

    private final TripsDialogFragmentViewModel getViewModel() {
        return (TripsDialogFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(TripsDialogFragment tripsDialogFragment, Boolean bool) {
        ConstraintLayout loadingDialogLayout = tripsDialogFragment.getBinding().includeLoadingDialog.loadingDialogLayout;
        Intrinsics.checkNotNullExpressionValue(loadingDialogLayout, "loadingDialogLayout");
        loadingDialogLayout.setVisibility(bool.booleanValue() ? 0 : 8);
        RecyclerView recyclerView = tripsDialogFragment.getBinding().recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        recyclerView.setVisibility(bool.booleanValue() ? 8 : 0);
        tripsDialogFragment.setCancelable(!bool.booleanValue());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(TripsDialogFragment tripsDialogFragment, Unit unit) {
        tripsDialogFragment.dismiss();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(TripsDialogFragment tripsDialogFragment, String str) {
        tripsDialogFragment.getSnackbarShower().showSnackbar(new SnackbarViewModel(str, null, 0, null, null, null, 62, null));
        tripsDialogFragment.setCancelable(true);
        tripsDialogFragment.dismiss();
        return Unit.f159932a;
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = EgDialogBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.expedia.bookings.androidcommon.dialog.EGDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().setDialogJson(getArgs().getDialogJson());
        C36070l c36070l = new C36070l(null, null, 3, null);
        RecyclerView recyclerView = getBinding().recyclerView;
        recyclerView.setAdapter(c36070l);
        Resources resources = recyclerView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        recyclerView.addItemDecoration(new C36063e(new TripsDialogSpacer(resources)));
        C4117m.m18719c(getViewModel().isLoaderVisible(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new TripsDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.dialog.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsDialogFragment.onViewCreated$lambda$2(this.f49023d, (Boolean) obj);
            }
        }));
        C4117m.m18719c(getViewModel().getItems(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new TripsDialogFragment$sam$androidx_lifecycle_Observer$0(new C122823(c36070l)));
        C4117m.m18719c(getViewModel().getCloseDialog(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new TripsDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.dialog.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsDialogFragment.onViewCreated$lambda$3(this.f49024d, (Unit) obj);
            }
        }));
        C4117m.m18719c(getViewModel().getCloseDialogAndDisplaySnackbar(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new TripsDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.dialog.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsDialogFragment.onViewCreated$lambda$4(this.f49025d, (String) obj);
            }
        }));
    }

    public final void setSnackbarShower(SnackbarShower snackbarShower) {
        this._snackbarShower = snackbarShower;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
