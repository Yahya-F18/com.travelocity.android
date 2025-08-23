package com.expedia.bookings.sdui.bottomSheet;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.FragmentExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityState;
import com.expedia.bookings.androidcommon.utils.HardwareKeyboardState;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.TripsEGCItemSpacer;
import com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment;
import com.expedia.bookings.sdui.dialog.OfflineDialogKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.google.android.material.bottomsheet.C18874b;
import com.p063eg.android.p064ui.components.TextView;
import du3.C23268a;
import j23.AbstractC36062d;
import j23.C36063e;
import j23.C36070l;
import java.util.List;
import kotlin.C33735i0;
import kotlin.C33736j;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsBottomSheetFragment.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003R(\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "setupOfflineDialog", "onResume", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;", "accessibilityState", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;", "getAccessibilityState", "()Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;", "setAccessibilityState", "(Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;)V", "Lcom/expedia/bookings/androidcommon/utils/HardwareKeyboardState;", "hardwareKeyboardState", "Lcom/expedia/bookings/androidcommon/utils/HardwareKeyboardState;", "getHardwareKeyboardState", "()Lcom/expedia/bookings/androidcommon/utils/HardwareKeyboardState;", "setHardwareKeyboardState", "(Lcom/expedia/bookings/androidcommon/utils/HardwareKeyboardState;)V", "Lcom/expedia/bookings/sdui/bottomSheet/BottomSheetFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/sdui/bottomSheet/BottomSheetFragmentViewModel;", "viewModel", "Lcom/expedia/bookings/sdui/bottomSheet/TripsBottomSheetFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/bookings/sdui/bottomSheet/TripsBottomSheetFragmentArgs;", "args", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsBottomSheetFragment extends C18874b {
    public static final int $stable = 8;
    public AccessibilityState accessibilityState;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args;
    public HardwareKeyboardState hardwareKeyboardState;
    public StringSource stringSource;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;

    /* compiled from: TripsBottomSheetFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$onViewCreated$2 */
    public /* synthetic */ class C122092 extends FunctionReferenceImpl implements Function1<List<AbstractC36062d<?>>, Unit> {
        public C122092(Object obj) {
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

    /* compiled from: TripsBottomSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$setupOfflineDialog$1", m123675f = "TripsBottomSheetFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$setupOfflineDialog$1 */
    public static final class C122101 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ComposeView $offlineDialog;
        final /* synthetic */ InterfaceC53449i1<Boolean> $showDialogState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122101(ComposeView composeView, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C122101> continuation) {
            super(2, continuation);
            this.$offlineDialog = composeView;
            this.$showDialogState = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C122101(this.$offlineDialog, this.$showDialogState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ComposeView composeView = this.$offlineDialog;
            if (composeView != null) {
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showDialogState;
                composeView.setContent(C76975c.m241306c(-638577609, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment.setupOfflineDialog.1.1

                    /* compiled from: TripsBottomSheetFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$setupOfflineDialog$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894181 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ InterfaceC53449i1<Boolean> $showDialogState;

                        public C894181(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                            this.$showDialogState = interfaceC53449i1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1) {
                            interfaceC53449i1.setValue(Boolean.FALSE);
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
                                C3049b.m12472S(421157959, i14, -1, "com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment.setupOfflineDialog.<anonymous>.<anonymous>.<anonymous> (TripsBottomSheetFragment.kt:81)");
                            }
                            interfaceC3048a.mo12271u(-2084905330);
                            boolean zMo12268t = interfaceC3048a.mo12268t(this.$showDialogState);
                            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showDialogState;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.bookings.sdui.bottomSheet.e
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TripsBottomSheetFragment.C122101.AnonymousClass1.C894181.invoke$lambda$1$lambda$0(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            OfflineDialogKt.OfflineDialog((Function0) objMo12199O, interfaceC3048a, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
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
                            C3049b.m12472S(-638577609, i14, -1, "com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment.setupOfflineDialog.<anonymous>.<anonymous> (TripsBottomSheetFragment.kt:79)");
                        }
                        if (interfaceC53449i1.getValue().booleanValue()) {
                            AppThemeKt.AppTheme(C76975c.m241308e(421157959, true, new C894181(interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, 6);
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C122101) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsBottomSheetFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.bookings.sdui.bottomSheet.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48993d.getViewModelProvider();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(BottomSheetFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$special$$inlined$viewModels$default$4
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
        this.args = new C33736j(Reflection.m123839c(TripsBottomSheetFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsBottomSheetFragment$special$$inlined$navArgs$1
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TripsBottomSheetFragmentArgs getArgs() {
        return (TripsBottomSheetFragmentArgs) this.args.getValue();
    }

    private final BottomSheetFragmentViewModel getViewModel() {
        return (BottomSheetFragmentViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final AccessibilityState getAccessibilityState() {
        AccessibilityState accessibilityState = this.accessibilityState;
        if (accessibilityState != null) {
            return accessibilityState;
        }
        Intrinsics.m123828w("accessibilityState");
        return null;
    }

    @NotNull
    public final HardwareKeyboardState getHardwareKeyboardState() {
        HardwareKeyboardState hardwareKeyboardState = this.hardwareKeyboardState;
        if (hardwareKeyboardState != null) {
            return hardwareKeyboardState;
        }
        Intrinsics.m123828w("hardwareKeyboardState");
        return null;
    }

    @NotNull
    public final StringSource getStringSource() {
        StringSource stringSource = this.stringSource;
        if (stringSource != null) {
            return stringSource;
        }
        Intrinsics.m123828w("stringSource");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelProvider() {
        C4095g1.c cVar = this.viewModelProvider;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(C9867R.layout.eg_bottom_sheet, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentExtensionsKt.addNavigateUpOnBackPressedCallback(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        C33735i0.m100156f(view, C38792d.m115975a(this));
        C36070l c36070l = new C36070l(null, null, 3, null);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C9867R.id.bottom_sheet_recyclerview);
        recyclerView.setAdapter(c36070l);
        Resources resources = recyclerView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        recyclerView.addItemDecoration(new C36063e(new TripsEGCItemSpacer(resources, null, null, null, null, false, 62, null)));
        getViewModel().setupBottomSheet(getArgs().getBottomSheetActionJson());
        getViewModel().getListItems().m18669j(getViewLifecycleOwner(), new TripsBottomSheetFragment$sam$androidx_lifecycle_Observer$0(new C122092(c36070l)));
        if (getAccessibilityState().isEnabled() || getHardwareKeyboardState().isAttached()) {
            TextView textView = (TextView) view.findViewById(C9867R.id.close_button);
            Intrinsics.m123812g(textView);
            textView.setVisibility(0);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.sdui.bottomSheet.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f48994d.dismiss();
                }
            });
            textView.setText(getStringSource().fetch(C10001R.string.close_dialog));
            textView.setContentDescription(getStringSource().fetch(C10001R.string.close_button));
        }
    }

    public final void setAccessibilityState(@NotNull AccessibilityState accessibilityState) {
        Intrinsics.checkNotNullParameter(accessibilityState, "<set-?>");
        this.accessibilityState = accessibilityState;
    }

    public final void setHardwareKeyboardState(@NotNull HardwareKeyboardState hardwareKeyboardState) {
        Intrinsics.checkNotNullParameter(hardwareKeyboardState, "<set-?>");
        this.hardwareKeyboardState = hardwareKeyboardState;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelProvider = cVar;
    }

    public final void setupOfflineDialog() {
        View view = getView();
        ComposeView composeView = view != null ? (ComposeView) view.findViewById(C9867R.id.offline_dialog) : null;
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        if (composeView != null) {
            composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        }
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C122101(composeView, interfaceC53449i1M167685f, null), 3, null);
    }

    public static /* synthetic */ void getViewModelProvider$annotations() {
    }
}
