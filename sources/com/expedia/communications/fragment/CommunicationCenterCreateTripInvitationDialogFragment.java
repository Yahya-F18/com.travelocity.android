package com.expedia.communications.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment;
import com.expedia.bookings.androidcommon.trips.TripsShareDialogListener;
import com.expedia.bookings.androidcommon.utils.ContextExtensionsKt;
import com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: CommunicationCenterCreateTripInvitationDialogFragment.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/communications/fragment/CommunicationCenterCreateTripInvitationDialogFragment;", "Lcom/expedia/bookings/androidcommon/trips/AbstractTripsShareDialogFragment;", "<init>", "()V", "viewModel", "Lcom/expedia/communications/vm/CommunicationCenterCreateTripInvitationDialogViewModel;", "getViewModel", "()Lcom/expedia/communications/vm/CommunicationCenterCreateTripInvitationDialogViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationCenterCreateTripInvitationDialogFragment extends AbstractTripsShareDialogFragment {

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CommunicationCenterCreateTripInvitationDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/communications/fragment/CommunicationCenterCreateTripInvitationDialogFragment$Companion;", "", "<init>", "()V", "showDialog", "", "context", "Landroid/content/Context;", "tripViewId", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void showDialog(@NotNull Context context, @NotNull String tripViewId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            AppCompatActivity appCompatActivityFindActivity = ContextExtensionsKt.findActivity(context);
            if (appCompatActivityFindActivity != 0) {
                FragmentManager supportFragmentManager = appCompatActivityFindActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                Bundle bundle = new Bundle();
                bundle.putString("tripViewId", tripViewId);
                CommunicationCenterCreateTripInvitationDialogFragment communicationCenterCreateTripInvitationDialogFragment = new CommunicationCenterCreateTripInvitationDialogFragment();
                if (!(appCompatActivityFindActivity instanceof TripsShareDialogListener)) {
                    throw new IllegalStateException("Missing listener on activity");
                }
                communicationCenterCreateTripInvitationDialogFragment.setTripShareDialogListener((TripsShareDialogListener) appCompatActivityFindActivity);
                communicationCenterCreateTripInvitationDialogFragment.setArguments(bundle);
                communicationCenterCreateTripInvitationDialogFragment.show(supportFragmentManager, (String) null);
            }
        }

        private Companion() {
        }
    }

    public CommunicationCenterCreateTripInvitationDialogFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.communications.fragment.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51433d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.communications.fragment.CommunicationCenterCreateTripInvitationDialogFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.communications.fragment.CommunicationCenterCreateTripInvitationDialogFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(CommunicationCenterCreateTripInvitationDialogViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.communications.fragment.CommunicationCenterCreateTripInvitationDialogFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.communications.fragment.CommunicationCenterCreateTripInvitationDialogFragment$special$$inlined$viewModels$default$4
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

    @Override // com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment, com.expedia.bookings.androidcommon.dialog.EGDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("tripViewId") : null;
        if (string == null || string.length() <= 0) {
            getViewModel().triggerError();
        } else {
            getViewModel().loadIntent(string);
        }
    }

    @Override // com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment
    @NotNull
    public CommunicationCenterCreateTripInvitationDialogViewModel getViewModel() {
        return (CommunicationCenterCreateTripInvitationDialogViewModel) this.viewModel.getValue();
    }
}
