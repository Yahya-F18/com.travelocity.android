package com.expedia.bookings.androidcommon.error;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSEmptyState;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.databinding.ErrorFragmentBinding;
import com.expedia.bookings.androidcommon.error.ErrorFragment;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.bookings.androidcommon.navigation.NavigationSourceProvider;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p273h.C31123a;
import p658v0.C76975c;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ErrorFragment.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/ErrorFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "onBackPressed", "()Z", "", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function0;", "onClick", "NoNearbyFlightsFoundActionButton", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "viewModel", "Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;)V", "Lcom/expedia/bookings/androidcommon/databinding/ErrorFragmentBinding;", "_binding", "Lcom/expedia/bookings/androidcommon/databinding/ErrorFragmentBinding;", "getBinding", "()Lcom/expedia/bookings/androidcommon/databinding/ErrorFragmentBinding;", "binding", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ErrorFragment extends Fragment implements FragmentBackPress {
    private ErrorFragmentBinding _binding;
    public ErrorFragmentViewModel viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String SHOW_CLOSE_BUTTON = FlightsConstants.SHOW_CLOSE_BUTTON;

    /* compiled from: ErrorFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/ErrorFragment$Companion;", "", "<init>", "()V", "SHOW_CLOSE_BUTTON", "", "getSHOW_CLOSE_BUTTON", "()Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getSHOW_CLOSE_BUTTON() {
            return ErrorFragment.SHOW_CLOSE_BUTTON;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoNearbyFlightsFoundActionButton$lambda$6$lambda$5(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoNearbyFlightsFoundActionButton$lambda$7(ErrorFragment errorFragment, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        errorFragment.NoNearbyFlightsFoundActionButton(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final ErrorFragmentBinding getBinding() {
        ErrorFragmentBinding errorFragmentBinding = this._binding;
        Intrinsics.m123812g(errorFragmentBinding);
        return errorFragmentBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2$lambda$1(ErrorFragment errorFragment, View view) {
        errorFragment.requireActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4$lambda$3(ErrorFragment errorFragment, View view) {
        errorFragment.getViewModel().handleErrorButtonClick();
    }

    public final void NoNearbyFlightsFoundActionButton(@NotNull String label, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1698293927);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(label) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = label;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1698293927, i16, -1, "com.expedia.bookings.androidcommon.error.ErrorFragment.NoNearbyFlightsFoundActionButton (ErrorFragment.kt:108)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, label, false, false, false, null, 122, null);
            str = label;
            interfaceC3048aMo12172C.mo12271u(1758293489);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.error.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ErrorFragment.NoNearbyFlightsFoundActionButton$lambda$6$lambda$5(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048a2, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.error.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ErrorFragment.NoNearbyFlightsFoundActionButton$lambda$7(this.f47591d, str, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final ErrorFragmentViewModel getViewModel() {
        ErrorFragmentViewModel errorFragmentViewModel = this.viewModel;
        if (errorFragmentViewModel != null) {
            return errorFragmentViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        NavigationSource navigationSource;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        NavigationSourceProvider navigationSourceProvider = context instanceof NavigationSourceProvider ? (NavigationSourceProvider) context : null;
        if (navigationSourceProvider == null || (navigationSource = navigationSourceProvider.getNavigationSource()) == null) {
            return;
        }
        navigationSource.setFragmentArguments(getArguments());
        getViewModel().setNavigationSource(navigationSource);
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C10637Ui.setFullScreen(getContext(), false);
        Bundle arguments = getArguments();
        boolean z14 = arguments != null ? arguments.getBoolean(SHOW_CLOSE_BUTTON) : false;
        this._binding = ErrorFragmentBinding.inflate(inflater, container, false);
        UDSToolbar uDSToolbar = getBinding().errorToolbar;
        String toolbarSubTitle = null;
        Pair<String, String> packagesToolbarData = getViewModel().isFromPackage() ? getViewModel().getPackagesToolbarData() : null;
        uDSToolbar.setToolbarTitle(GenericExtensionKt.isNotNull(packagesToolbarData) ? packagesToolbarData != null ? packagesToolbarData.m122970e() : null : getViewModel().getToolbarTitle());
        if (!GenericExtensionKt.isNotNull(packagesToolbarData != null ? packagesToolbarData.m122971f() : null)) {
            toolbarSubTitle = getViewModel().getToolbarSubTitle();
        } else if (packagesToolbarData != null) {
            toolbarSubTitle = packagesToolbarData.m122971f();
        }
        uDSToolbar.setToolbarSubtitle(toolbarSubTitle);
        if (z14) {
            uDSToolbar.setNavIcon(C31123a.m92802b(uDSToolbar.getContext(), C18515R.drawable.icon__close));
            uDSToolbar.setNavIconContentDescription(uDSToolbar.getContext().getString(C9671R.string.toolbar_nav_icon_close_cont_desc));
        }
        uDSToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.error.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorFragment.onCreateView$lambda$2$lambda$1(this.f47595d, view);
            }
        });
        uDSToolbar.disableToolbarAccessibility();
        UDSEmptyState uDSEmptyState = getBinding().errorState;
        uDSEmptyState.setIconImageResource(getViewModel().getErrorImage());
        uDSEmptyState.setHeading(getViewModel().getErrorHeading());
        uDSEmptyState.setBodyText(getViewModel().getErrorBody());
        if (!getViewModel().isNoNearbyFlightsFoundError()) {
            uDSEmptyState.setButtonText(getViewModel().getErrorButtonText());
            uDSEmptyState.setOnclickListenerForButton(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.error.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ErrorFragment.onCreateView$lambda$4$lambda$3(this.f47596d, view);
                }
            });
        }
        if (getViewModel().isNoNearbyFlightsFoundError()) {
            getBinding().flightsErrorComposeView.disposeComposition();
            getBinding().flightsErrorComposeView.setVisibility(0);
            getBinding().flightsErrorComposeView.setContent(C76975c.m241306c(-927568152, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.error.ErrorFragment.onCreateView.3

                /* compiled from: ErrorFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.androidcommon.error.ErrorFragment$onCreateView$3$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ ErrorFragment this$0;

                    public AnonymousClass1(ErrorFragment errorFragment) {
                        this.this$0 = errorFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(ErrorFragment errorFragment) {
                        errorFragment.getViewModel().handleErrorButtonClick();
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
                            C3049b.m12472S(2058754835, i14, -1, "com.expedia.bookings.androidcommon.error.ErrorFragment.onCreateView.<anonymous>.<anonymous> (ErrorFragment.kt:81)");
                        }
                        ErrorFragment errorFragment = this.this$0;
                        String errorButtonText = errorFragment.getViewModel().getErrorButtonText();
                        if (errorButtonText == null) {
                            errorButtonText = "";
                        }
                        interfaceC3048a.mo12271u(1083975329);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                        final ErrorFragment errorFragment2 = this.this$0;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.error.e
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ErrorFragment.C101883.AnonymousClass1.invoke$lambda$1$lambda$0(errorFragment2);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        errorFragment.NoNearbyFlightsFoundActionButton(errorButtonText, (Function0) objMo12199O, interfaceC3048a, 0);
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
                        C3049b.m12472S(-927568152, i14, -1, "com.expedia.bookings.androidcommon.error.ErrorFragment.onCreateView.<anonymous> (ErrorFragment.kt:80)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(2058754835, true, new AnonymousClass1(ErrorFragment.this), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        UDSToolbar errorToolbar = getBinding().errorToolbar;
        Intrinsics.checkNotNullExpressionValue(errorToolbar, "errorToolbar");
        AccessibilityUtil.setFocusToToolbarNavigationIcon(errorToolbar);
    }

    public final void setViewModel(@NotNull ErrorFragmentViewModel errorFragmentViewModel) {
        Intrinsics.checkNotNullParameter(errorFragmentViewModel, "<set-?>");
        this.viewModel = errorFragmentViewModel;
    }
}
