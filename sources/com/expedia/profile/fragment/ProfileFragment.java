package com.expedia.profile.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC4088e0;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4117m;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.databinding.ProfileFullScreenLayoutBinding;
import com.expedia.profile.personalinfo.EventHandler;
import com.expedia.profile.utils.ActivityEvent;
import com.expedia.profile.utils.NetworkDialogState;
import com.expedia.profile.utils.ProfileActionDialog;
import com.expedia.profile.utils.ProfileNavigation;
import com.expedia.profile.utils.ToolbarOptions;
import com.google.android.material.snackbar.Snackbar;
import du3.C23268a;
import j23.AbstractC36062d;
import j23.C36070l;
import java.util.List;
import kotlin.C53493s2;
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
import kotlin.reflect.KFunction;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProfileFragment.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0012\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0003J!\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R(\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0003\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "setupToolBar", "setupSubscriptions", "setupRecyclerView", "", GrowthMobileProviderImpl.MESSAGE, "showSnackbar", "(Ljava/lang/String;)V", "", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "elements", "setupAnchorView", "(Ljava/util/List;)V", "Lj23/d;", "items", "submitList", "setupDialog", "Lcom/expedia/profile/utils/ProfileNavigation;", "navigation", "navigate", "(Lcom/expedia/profile/utils/ProfileNavigation;)V", "sdUiElement", "showDialog", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/profile/databinding/ProfileFullScreenLayoutBinding;", "_binding", "Lcom/expedia/profile/databinding/ProfileFullScreenLayoutBinding;", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/profile/fragment/ProfileNavigationViewModel;", "navViewModel$delegate", "Lkotlin/Lazy;", "getNavViewModel", "()Lcom/expedia/profile/fragment/ProfileNavigationViewModel;", "navViewModel", "Lcom/expedia/profile/fragment/ProfileFragmentViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/expedia/profile/fragment/ProfileFragmentViewModel;", "viewModel", "Lj23/l;", "egcAdapter", "Lj23/l;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "analyticsLogger", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "getAnalyticsLogger", "()Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "setAnalyticsLogger", "(Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;)V", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "Lcom/expedia/profile/personalinfo/EventHandler;", "getEventHandler", "()Lcom/expedia/profile/personalinfo/EventHandler;", "setEventHandler", "(Lcom/expedia/profile/personalinfo/EventHandler;)V", "getBinding", "()Lcom/expedia/profile/databinding/ProfileFullScreenLayoutBinding;", "binding", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileFragment extends Fragment {
    public static final int $stable = 8;
    private ProfileFullScreenLayoutBinding _binding;
    public ProfileAnalyticsLogger analyticsLogger;
    private C36070l egcAdapter;
    public EventHandler eventHandler;

    /* renamed from: navViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navViewModel;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;

    /* compiled from: ProfileFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$1 */
    public /* synthetic */ class C175891 extends FunctionReferenceImpl implements Function1<List<? extends AbstractC36062d<?>>, Unit> {
        public C175891(Object obj) {
            super(1, obj, ProfileFragment.class, "submitList", "submitList(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends AbstractC36062d<?>> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends AbstractC36062d<?>> list) {
            ((ProfileFragment) this.receiver).submitList(list);
        }
    }

    /* compiled from: ProfileFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$2 */
    public /* synthetic */ class C175902 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public C175902(Object obj) {
            super(1, obj, ViewExtensionsKt.class, "setVisibility", "setVisibility(Landroid/view/View;Z)V", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            ViewExtensionsKt.setVisibility((View) this.receiver, z14);
        }
    }

    /* compiled from: ProfileFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$3 */
    public /* synthetic */ class C175913 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public C175913(Object obj) {
            super(1, obj, ProfileFragment.class, "showSnackbar", "showSnackbar(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((ProfileFragment) this.receiver).showSnackbar(p04);
        }
    }

    /* compiled from: ProfileFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$4 */
    public /* synthetic */ class C175924 extends FunctionReferenceImpl implements Function1<ProfileNavigation, Unit> {
        public C175924(Object obj) {
            super(1, obj, ProfileFragment.class, "navigate", "navigate(Lcom/expedia/profile/utils/ProfileNavigation;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProfileNavigation profileNavigation) {
            invoke2(profileNavigation);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ProfileNavigation p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((ProfileFragment) this.receiver).navigate(p04);
        }
    }

    /* compiled from: ProfileFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$5 */
    public /* synthetic */ class C175935 extends FunctionReferenceImpl implements Function1<List<? extends SDUIElement>, Unit> {
        public C175935(Object obj) {
            super(1, obj, ProfileFragment.class, "setupAnchorView", "setupAnchorView(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends SDUIElement> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends SDUIElement> p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((ProfileFragment) this.receiver).setupAnchorView(p04);
        }
    }

    /* compiled from: ProfileFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$6 */
    public /* synthetic */ class C175946 extends FunctionReferenceImpl implements Function1<SDUIElement, Unit> {
        public C175946(Object obj) {
            super(1, obj, ProfileFragment.class, "showDialog", "showDialog(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SDUIElement sDUIElement) {
            invoke2(sDUIElement);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(SDUIElement p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((ProfileFragment) this.receiver).showDialog(p04);
        }
    }

    /* compiled from: ProfileFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$7", m123675f = "ProfileFragment.kt", m123676l = {Constants.SWIPE_MIN_DISTANCE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$7 */
    public static final class C175957 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: ProfileFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$7$1", m123675f = "ProfileFragment.kt", m123676l = {121}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupSubscriptions$7$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProfileFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ProfileFragment profileFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = profileFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i<ActivityEvent> activityFlow = this.this$0.getViewModel().getActivityFlow();
                    final ProfileFragment profileFragment = this.this$0;
                    InterfaceC5606j<? super ActivityEvent> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.fragment.ProfileFragment.setupSubscriptions.7.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((ActivityEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(ActivityEvent activityEvent, Continuation<? super Unit> continuation) {
                            Object objEmit = profileFragment.getNavViewModel().getActivityEventState().emit(activityEvent, continuation);
                            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (activityFlow.collect(interfaceC5606j, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C175957(Continuation<? super C175957> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileFragment.this.new C175957(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = ProfileFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProfileFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C175957) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfileFragment() {
        final Function0 function0 = null;
        this.navViewModel = C4030r0.m18440b(this, Reflection.m123839c(ProfileNavigationViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.fragment.ProfileFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.fragment.ProfileFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC78835a = (AbstractC78835a) function02.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.profile.fragment.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54723d.getViewModelProvider();
            }
        });
        Function0 function02 = new Function0() { // from class: com.expedia.profile.fragment.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54724d.getViewModelProvider();
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.expedia.profile.fragment.ProfileFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.profile.fragment.ProfileFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function03.invoke();
            }
        });
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(ProfileFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.fragment.ProfileFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.fragment.ProfileFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function0;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function02);
    }

    private final ProfileFullScreenLayoutBinding getBinding() {
        ProfileFullScreenLayoutBinding profileFullScreenLayoutBinding = this._binding;
        Intrinsics.m123812g(profileFullScreenLayoutBinding);
        return profileFullScreenLayoutBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfileNavigationViewModel getNavViewModel() {
        return (ProfileNavigationViewModel) this.navViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfileFragmentViewModel getViewModel() {
        return (ProfileFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(ProfileNavigation navigation) {
        getNavViewModel().navigate(navigation, C38792d.m115975a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupAnchorView(final List<? extends SDUIElement> elements) {
        ComposeView anchoredComposeView = getBinding().anchoredComposeView;
        Intrinsics.checkNotNullExpressionValue(anchoredComposeView, "anchoredComposeView");
        anchoredComposeView.setVisibility(0);
        anchoredComposeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        anchoredComposeView.setContent(C76975c.m241306c(-397693551, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1

            /* compiled from: ProfileFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1 */
            public static final class C175871 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ List<SDUIElement> $elements;
                final /* synthetic */ ProfileFragment this$0;

                /* JADX WARN: Multi-variable type inference failed */
                public C175871(List<? extends SDUIElement> list, ProfileFragment profileFragment) {
                    this.$elements = list;
                    this.this$0 = profileFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1(final List list, final ProfileFragment profileFragment, InterfaceC2252x LazyColumn) {
                    Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                    final C17583xd9d2a7e9 c17583xd9d2a7e9 = C17583xd9d2a7e9.INSTANCE;
                    LazyColumn.mo7967j(list.size(), null, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001e: INVOKE 
                          (r5v0 'LazyColumn' androidx.compose.foundation.lazy.x)
                          (wrap:int:0x0007: INVOKE (r3v0 'list' java.util.List) INTERFACE call: java.util.List.size():int A[MD:():int (c), WRAPPED] (LINE:8))
                          (null kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object>)
                          (wrap:kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Object>:0x000d: CONSTRUCTOR 
                          (r0v1 'c17583xd9d2a7e9' com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$1 A[DONT_INLINE])
                          (r3v0 'list' java.util.List A[DONT_INLINE])
                         A[MD:(kotlin.jvm.functions.Function1, java.util.List):void (m), WRAPPED] (LINE:14) call: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$3.<init>(kotlin.jvm.functions.Function1, java.util.List):void type: CONSTRUCTOR)
                          (wrap:v0.a:0x0019: INVOKE 
                          (-632812321 int)
                          true
                          (wrap:kotlin.jvm.functions.Function4<androidx.compose.foundation.lazy.c, java.lang.Integer, androidx.compose.runtime.a, java.lang.Integer, kotlin.Unit>:0x0012: CONSTRUCTOR 
                          (r3v0 'list' java.util.List A[DONT_INLINE])
                          (r4v0 'profileFragment' com.expedia.profile.fragment.ProfileFragment A[DONT_INLINE])
                         A[MD:(java.util.List, com.expedia.profile.fragment.ProfileFragment):void (m), WRAPPED] (LINE:19) call: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$4.<init>(java.util.List, com.expedia.profile.fragment.ProfileFragment):void type: CONSTRUCTOR)
                         STATIC call: v0.c.c(int, boolean, java.lang.Object):v0.a A[MD:(int, boolean, java.lang.Object):v0.a (m), WRAPPED] (LINE:26))
                         INTERFACE call: androidx.compose.foundation.lazy.x.j(int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4):void A[MD:(int, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object>, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object>, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.c, ? super java.lang.Integer, ? super androidx.compose.runtime.a, ? super java.lang.Integer, kotlin.Unit>):void (m)] (LINE:31) in method: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1.1.invoke$lambda$2$lambda$1(java.util.List, com.expedia.profile.fragment.ProfileFragment, androidx.compose.foundation.lazy.x):kotlin.Unit, file: classes6.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$3, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 15 more
                        */
                    /*
                        java.lang.String r0 = "$this$LazyColumn"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$1 r0 = com.expedia.profile.fragment.C17583xd9d2a7e9.INSTANCE
                        int r1 = r3.size()
                        com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$3 r2 = new com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$3
                        r2.<init>(r0, r3)
                        com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$4 r0 = new com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$4
                        r0.<init>(r3, r4)
                        r3 = -632812321(0xffffffffda480cdf, float:-1.40772868E16)
                        r4 = 1
                        v0.a r3 = p658v0.C76975c.m241306c(r3, r4, r0)
                        r4 = 0
                        r5.mo7967j(r1, r4, r2, r3)
                        kotlin.Unit r3 = kotlin.Unit.f159932a
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1.C175871.invoke$lambda$2$lambda$1(java.util.List, com.expedia.profile.fragment.ProfileFragment, androidx.compose.foundation.lazy.x):kotlin.Unit");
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
                        C3049b.m12472S(1703117254, i14, -1, "com.expedia.profile.fragment.ProfileFragment.setupAnchorView.<anonymous>.<anonymous>.<anonymous> (ProfileFragment.kt:148)");
                    }
                    Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                    C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                    InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                    interfaceC3048a.mo12271u(320011529);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$elements) | interfaceC3048a.mo12203Q(this.this$0);
                    final List<SDUIElement> list = this.$elements;
                    final ProfileFragment profileFragment = this.this$0;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005b: CONSTRUCTOR (r6v1 'objMo12199O' java.lang.Object) = 
                              (r3v4 'list' java.util.List<com.expedia.bookings.data.sdui.element.SDUIElement> A[DONT_INLINE])
                              (r0v0 'profileFragment' com.expedia.profile.fragment.ProfileFragment A[DONT_INLINE])
                             A[MD:(java.util.List, com.expedia.profile.fragment.ProfileFragment):void (m)] (LINE:11) call: com.expedia.profile.fragment.k.<init>(java.util.List, com.expedia.profile.fragment.ProfileFragment):void type: CONSTRUCTOR in method: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.profile.fragment.k, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            this = this;
                            r2 = r14 & 3
                            r3 = 2
                            if (r2 != r3) goto L10
                            boolean r2 = r13.mo12229d()
                            if (r2 != 0) goto Lc
                            goto L10
                        Lc:
                            r13.mo12256p()
                            return
                        L10:
                            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                            if (r2 == 0) goto L1f
                            r2 = -1
                            java.lang.String r3 = "com.expedia.profile.fragment.ProfileFragment.setupAnchorView.<anonymous>.<anonymous>.<anonymous> (ProfileFragment.kt:148)"
                            r4 = 1703117254(0x658381c6, float:7.762799E22)
                            androidx.compose.runtime.C3049b.m12472S(r4, r14, r2, r3)
                        L1f:
                            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.p019ui.Modifier.INSTANCE
                            r2 = 1
                            r3 = 0
                            r4 = 0
                            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.C2043r1.m7573h(r1, r4, r2, r3)
                            androidx.compose.foundation.layout.g r2 = androidx.compose.foundation.layout.C2008g.f10113a
                            androidx.compose.foundation.layout.g$f r4 = r2.m7421b()
                            androidx.compose.ui.c$a r2 = androidx.compose.p019ui.InterfaceC3070c.INSTANCE
                            androidx.compose.ui.c$b r5 = r2.m12804g()
                            r2 = 320011529(0x1312fd09, float:1.8552547E-27)
                            r13.mo12271u(r2)
                            java.util.List<com.expedia.bookings.data.sdui.element.SDUIElement> r2 = r12.$elements
                            boolean r2 = r13.mo12203Q(r2)
                            com.expedia.profile.fragment.ProfileFragment r3 = r12.this$0
                            boolean r3 = r13.mo12203Q(r3)
                            r2 = r2 | r3
                            java.util.List<com.expedia.bookings.data.sdui.element.SDUIElement> r3 = r12.$elements
                            com.expedia.profile.fragment.ProfileFragment r0 = r12.this$0
                            java.lang.Object r6 = r13.mo12199O()
                            if (r2 != 0) goto L59
                            androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                            java.lang.Object r2 = r2.m12453a()
                            if (r6 != r2) goto L61
                        L59:
                            com.expedia.profile.fragment.k r6 = new com.expedia.profile.fragment.k
                            r6.<init>(r3, r0)
                            r13.mo12187I(r6)
                        L61:
                            r8 = r6
                            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                            r13.mo12262r()
                            r10 = 221190(0x36006, float:3.09953E-40)
                            r11 = 206(0xce, float:2.89E-43)
                            r0 = r1
                            r1 = 0
                            r2 = 0
                            r3 = 0
                            r6 = 0
                            r7 = 0
                            r9 = r13
                            androidx.compose.foundation.lazy.C2080b.m7739a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                            if (r0 == 0) goto L7f
                            androidx.compose.runtime.C3049b.m12471R()
                        L7f:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.fragment.ProfileFragment$setupAnchorView$1$1.C175871.invoke(androidx.compose.runtime.a, int):void");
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
                        C3049b.m12472S(-397693551, i14, -1, "com.expedia.profile.fragment.ProfileFragment.setupAnchorView.<anonymous>.<anonymous> (ProfileFragment.kt:147)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(1703117254, true, new C175871(elements, this), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        private final void setupDialog() {
            getBinding().dialogComposeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
            getBinding().dialogComposeView.setContent(C76975c.m241306c(-1817267131, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ProfileFragment$setupDialog$1$1

                /* compiled from: ProfileFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupDialog$1$1$1 */
                public static final class C175881 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ ProfileFragment this$0;

                    public C175881(ProfileFragment profileFragment) {
                        this.this$0 = profileFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invoke$dismiss(ProfileFragment profileFragment) {
                        C84086k.m264625d(C4151y.m18797a(profileFragment), null, null, new ProfileFragment$setupDialog$1$1$1$dismiss$1(profileFragment, null), 3, null);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(ProfileFragment profileFragment, NetworkDialogState networkDialogState) {
                        profileFragment.getViewModel().load(((NetworkDialogState.Open) networkDialogState).getCall());
                        invoke$dismiss(profileFragment);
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
                            C3049b.m12472S(564432250, i14, -1, "com.expedia.profile.fragment.ProfileFragment.setupDialog.<anonymous>.<anonymous>.<anonymous> (ProfileFragment.kt:172)");
                        }
                        final NetworkDialogState networkDialogState = (NetworkDialogState) C53493s2.m167614a(this.this$0.getViewModel().getShowDialog(), NetworkDialogState.Dismiss.INSTANCE, null, interfaceC3048a, 48, 2).getValue();
                        if (networkDialogState instanceof NetworkDialogState.Open) {
                            interfaceC3048a.mo12271u(-554491420);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            ProfileFragment profileFragment = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new ProfileFragment$setupDialog$1$1$1$1$1(profileFragment);
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            Function0 function0 = (Function0) ((KFunction) objMo12199O);
                            interfaceC3048a.mo12271u(-554490952);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(networkDialogState);
                            final ProfileFragment profileFragment2 = this.this$0;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008c: CONSTRUCTOR (r0v6 'objMo12199O2' java.lang.Object) = 
                                      (r6v2 'profileFragment2' com.expedia.profile.fragment.ProfileFragment A[DONT_INLINE])
                                      (r7v3 'networkDialogState' com.expedia.profile.utils.NetworkDialogState A[DONT_INLINE])
                                     A[MD:(com.expedia.profile.fragment.ProfileFragment, com.expedia.profile.utils.NetworkDialogState):void (m)] (LINE:16) call: com.expedia.profile.fragment.l.<init>(com.expedia.profile.fragment.ProfileFragment, com.expedia.profile.utils.NetworkDialogState):void type: CONSTRUCTOR in method: com.expedia.profile.fragment.ProfileFragment$setupDialog$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.profile.fragment.l, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 31 more
                                    */
                                /*
                                    this = this;
                                    r0 = r8 & 3
                                    r1 = 2
                                    if (r0 != r1) goto L10
                                    boolean r0 = r7.mo12229d()
                                    if (r0 != 0) goto Lc
                                    goto L10
                                Lc:
                                    r7.mo12256p()
                                    return
                                L10:
                                    boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                    if (r0 == 0) goto L1f
                                    r0 = -1
                                    java.lang.String r1 = "com.expedia.profile.fragment.ProfileFragment.setupDialog.<anonymous>.<anonymous>.<anonymous> (ProfileFragment.kt:172)"
                                    r2 = 564432250(0x21a48d7a, float:1.1150521E-18)
                                    androidx.compose.runtime.C3049b.m12472S(r2, r8, r0, r1)
                                L1f:
                                    com.expedia.profile.fragment.ProfileFragment r8 = r6.this$0
                                    com.expedia.profile.fragment.ProfileFragmentViewModel r8 = com.expedia.profile.fragment.ProfileFragment.access$getViewModel(r8)
                                    aw3.d0 r0 = r8.getShowDialog()
                                    com.expedia.profile.utils.NetworkDialogState$Dismiss r1 = com.expedia.profile.utils.NetworkDialogState.Dismiss.INSTANCE
                                    r4 = 48
                                    r5 = 2
                                    r2 = 0
                                    r3 = r7
                                    n0.d3 r7 = kotlin.C53493s2.m167614a(r0, r1, r2, r3, r4, r5)
                                    java.lang.Object r7 = r7.getValue()
                                    com.expedia.profile.utils.NetworkDialogState r7 = (com.expedia.profile.utils.NetworkDialogState) r7
                                    boolean r8 = r7 instanceof com.expedia.profile.utils.NetworkDialogState.Open
                                    if (r8 == 0) goto L9b
                                    r8 = -554491420(0xffffffffdef321e4, float:-8.7597674E18)
                                    r3.mo12271u(r8)
                                    com.expedia.profile.fragment.ProfileFragment r8 = r6.this$0
                                    boolean r8 = r3.mo12203Q(r8)
                                    com.expedia.profile.fragment.ProfileFragment r0 = r6.this$0
                                    java.lang.Object r1 = r3.mo12199O()
                                    if (r8 != 0) goto L5a
                                    androidx.compose.runtime.a$a r8 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r8 = r8.m12453a()
                                    if (r1 != r8) goto L62
                                L5a:
                                    com.expedia.profile.fragment.ProfileFragment$setupDialog$1$1$1$1$1 r1 = new com.expedia.profile.fragment.ProfileFragment$setupDialog$1$1$1$1$1
                                    r1.<init>(r0)
                                    r3.mo12187I(r1)
                                L62:
                                    kotlin.reflect.KFunction r1 = (kotlin.reflect.KFunction) r1
                                    r3.mo12262r()
                                    kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                                    r8 = -554490952(0xffffffffdef323b8, float:-8.7600246E18)
                                    r3.mo12271u(r8)
                                    com.expedia.profile.fragment.ProfileFragment r8 = r6.this$0
                                    boolean r8 = r3.mo12203Q(r8)
                                    boolean r0 = r3.mo12203Q(r7)
                                    r8 = r8 | r0
                                    com.expedia.profile.fragment.ProfileFragment r6 = r6.this$0
                                    java.lang.Object r0 = r3.mo12199O()
                                    if (r8 != 0) goto L8a
                                    androidx.compose.runtime.a$a r8 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r8 = r8.m12453a()
                                    if (r0 != r8) goto L92
                                L8a:
                                    com.expedia.profile.fragment.l r0 = new com.expedia.profile.fragment.l
                                    r0.<init>(r6, r7)
                                    r3.mo12187I(r0)
                                L92:
                                    kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                                    r3.mo12262r()
                                    r6 = 0
                                    com.expedia.profile.compose.NetworkErrorDialogKt.NetworkErrorDialog(r1, r0, r3, r6)
                                L9b:
                                    boolean r6 = androidx.compose.runtime.C3049b.m12463J()
                                    if (r6 == 0) goto La4
                                    androidx.compose.runtime.C3049b.m12471R()
                                La4:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.fragment.ProfileFragment$setupDialog$1$1.C175881.invoke(androidx.compose.runtime.a, int):void");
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
                                C3049b.m12472S(-1817267131, i14, -1, "com.expedia.profile.fragment.ProfileFragment.setupDialog.<anonymous>.<anonymous> (ProfileFragment.kt:171)");
                            }
                            AppThemeKt.AppTheme(C76975c.m241308e(564432250, true, new C175881(this.this$0), interfaceC3048a, 54), interfaceC3048a, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }));
                }

                private final void setupRecyclerView() {
                    this.egcAdapter = getViewModel().getEgcAdapter();
                    RecyclerView recyclerView = getBinding().recyclerView;
                    C36070l c36070l = this.egcAdapter;
                    if (c36070l == null) {
                        Intrinsics.m123828w("egcAdapter");
                        c36070l = null;
                    }
                    recyclerView.setAdapter(c36070l);
                    recyclerView.addItemDecoration(new SpaceDecoration(0, getViewModel().getRecyclerViewSpacing(), 0, 0, 0, 0, 0, 0, 253, null));
                }

                private final void setupSubscriptions() {
                    setupDialog();
                    C4117m.m18719c(getViewModel().getEgcItems(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileFragment$sam$androidx_lifecycle_Observer$0(new C175891(this)));
                    AbstractC4088e0 abstractC4088e0M18719c = C4117m.m18719c(getViewModel().getLoadingFlow(), null, 0L, 3, null);
                    InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
                    UDSFloatingLoader loader = getBinding().loader;
                    Intrinsics.checkNotNullExpressionValue(loader, "loader");
                    abstractC4088e0M18719c.m18669j(viewLifecycleOwner, new ProfileFragment$sam$androidx_lifecycle_Observer$0(new C175902(loader)));
                    C4117m.m18719c(getViewModel().getShowSnackbar(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileFragment$sam$androidx_lifecycle_Observer$0(new C175913(this)));
                    C4117m.m18719c(getViewModel().getNavigationFlow(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileFragment$sam$androidx_lifecycle_Observer$0(new C175924(this)));
                    C4117m.m18719c(getViewModel().getAnchoredViewsFlow(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileFragment$sam$androidx_lifecycle_Observer$0(new C175935(this)));
                    C4117m.m18719c(getViewModel().getSdUiDialogFlow(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileFragment$sam$androidx_lifecycle_Observer$0(new C175946(this)));
                    getViewModel().setupContent(getNavViewModel().getData());
                    InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
                    Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C175957(null), 3, null);
                }

                private final void setupToolBar() {
                    final ToolbarOptions toolbarOptions = getViewModel().getToolbarOptions();
                    ComposeView composeView = getBinding().toolbarComposeView;
                    composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
                    composeView.setContent(C76975c.m241306c(104891388, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ProfileFragment$setupToolBar$1$1

                        /* compiled from: ProfileFragment.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.profile.fragment.ProfileFragment$setupToolBar$1$1$1 */
                        public static final class C175961 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ ToolbarOptions $toolbarOptions;
                            final /* synthetic */ ProfileFragment this$0;

                            public C175961(ProfileFragment profileFragment, ToolbarOptions toolbarOptions) {
                                this.this$0 = profileFragment;
                                this.$toolbarOptions = toolbarOptions;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(ProfileFragment profileFragment) {
                                C38792d.m115975a(profileFragment).m100283f0();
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
                                    C3049b.m12472S(923128167, i14, -1, "com.expedia.profile.fragment.ProfileFragment.setupToolBar.<anonymous>.<anonymous>.<anonymous> (ProfileFragment.kt:93)");
                                }
                                EnumC54975x enumC54975x = EnumC54975x.f217496e;
                                EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(this.this$0.getViewModel().getToolbarTitle(), null, null, 6, null);
                                EnumC54971t navIcon = this.$toolbarOptions.getNavIcon();
                                String contentDescription = this.$toolbarOptions.getContentDescription();
                                interfaceC3048a.mo12271u(904886824);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                final ProfileFragment profileFragment = this.this$0;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0064: CONSTRUCTOR (r2v3 'objMo12199O' java.lang.Object) = (r0v1 'profileFragment' com.expedia.profile.fragment.ProfileFragment A[DONT_INLINE]) A[MD:(com.expedia.profile.fragment.ProfileFragment):void (m)] (LINE:12) call: com.expedia.profile.fragment.m.<init>(com.expedia.profile.fragment.ProfileFragment):void type: CONSTRUCTOR in method: com.expedia.profile.fragment.ProfileFragment$setupToolBar$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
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
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.profile.fragment.m, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 25 more
                                        */
                                    /*
                                        this = this;
                                        r0 = r17
                                        r3 = r18
                                        r1 = r19
                                        r2 = r1 & 3
                                        r4 = 2
                                        if (r2 != r4) goto L16
                                        boolean r2 = r3.mo12229d()
                                        if (r2 != 0) goto L12
                                        goto L16
                                    L12:
                                        r3.mo12256p()
                                        return
                                    L16:
                                        boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                                        if (r2 == 0) goto L25
                                        r2 = -1
                                        java.lang.String r4 = "com.expedia.profile.fragment.ProfileFragment.setupToolBar.<anonymous>.<anonymous>.<anonymous> (ProfileFragment.kt:93)"
                                        r5 = 923128167(0x3705d167, float:7.976173E-6)
                                        androidx.compose.runtime.C3049b.m12472S(r5, r1, r2, r4)
                                    L25:
                                        nd3.x r7 = nd3.EnumC54975x.f217496e
                                        nd3.w r8 = new nd3.w
                                        com.expedia.profile.fragment.ProfileFragment r1 = r0.this$0
                                        com.expedia.profile.fragment.ProfileFragmentViewModel r1 = com.expedia.profile.fragment.ProfileFragment.access$getViewModel(r1)
                                        java.lang.String r9 = r1.getToolbarTitle()
                                        r12 = 6
                                        r13 = 0
                                        r10 = 0
                                        r11 = 0
                                        r8.<init>(r9, r10, r11, r12, r13)
                                        com.expedia.profile.utils.ToolbarOptions r1 = r0.$toolbarOptions
                                        nd3.t r10 = r1.getNavIcon()
                                        com.expedia.profile.utils.ToolbarOptions r1 = r0.$toolbarOptions
                                        java.lang.String r13 = r1.getContentDescription()
                                        r1 = 904886824(0x35ef7a28, float:1.784244E-6)
                                        r3.mo12271u(r1)
                                        com.expedia.profile.fragment.ProfileFragment r1 = r0.this$0
                                        boolean r1 = r3.mo12203Q(r1)
                                        com.expedia.profile.fragment.ProfileFragment r0 = r0.this$0
                                        java.lang.Object r2 = r3.mo12199O()
                                        if (r1 != 0) goto L62
                                        androidx.compose.runtime.a$a r1 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                        java.lang.Object r1 = r1.m12453a()
                                        if (r2 != r1) goto L6a
                                    L62:
                                        com.expedia.profile.fragment.m r2 = new com.expedia.profile.fragment.m
                                        r2.<init>(r0)
                                        r3.mo12187I(r2)
                                    L6a:
                                        r14 = r2
                                        kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
                                        r3.mo12262r()
                                        nd3.u r9 = new nd3.u
                                        r11 = 0
                                        r12 = 0
                                        r15 = 6
                                        r16 = 0
                                        r9.<init>(r10, r11, r12, r13, r14, r15, r16)
                                        nd3.f r0 = new nd3.f
                                        r11 = 8
                                        r12 = 0
                                        r10 = 0
                                        r6 = r9
                                        r9 = r8
                                        r8 = r6
                                        r6 = r0
                                        r6.<init>(r7, r8, r9, r10, r11, r12)
                                        r4 = 0
                                        r5 = 6
                                        r1 = 0
                                        r2 = 0
                                        gb3.C29275d.m87111b(r0, r1, r2, r3, r4, r5)
                                        boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                        if (r0 == 0) goto L97
                                        androidx.compose.runtime.C3049b.m12471R()
                                    L97:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.fragment.ProfileFragment$setupToolBar$1$1.C175961.invoke(androidx.compose.runtime.a, int):void");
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
                                    C3049b.m12472S(104891388, i14, -1, "com.expedia.profile.fragment.ProfileFragment.setupToolBar.<anonymous>.<anonymous> (ProfileFragment.kt:92)");
                                }
                                AppThemeKt.AppTheme(C76975c.m241308e(923128167, true, new C175961(this.this$0, toolbarOptions), interfaceC3048a, 54), interfaceC3048a, 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final void showDialog(final SDUIElement sdUiElement) {
                        if (sdUiElement instanceof SDUIProfileElement.DialogComponent) {
                            getBinding().dialogComposeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
                            getBinding().dialogComposeView.setContent(C76975c.m241306c(-56189637, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ProfileFragment$showDialog$1$1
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
                                        C3049b.m12472S(-56189637, i14, -1, "com.expedia.profile.fragment.ProfileFragment.showDialog.<anonymous>.<anonymous> (ProfileFragment.kt:202)");
                                    }
                                    final ProfileFragment profileFragment = this.this$0;
                                    final SDUIElement sDUIElement = sdUiElement;
                                    AppThemeKt.AppTheme(C76975c.m241308e(1105250800, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ProfileFragment$showDialog$1$1.1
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
                                                C3049b.m12472S(1105250800, i15, -1, "com.expedia.profile.fragment.ProfileFragment.showDialog.<anonymous>.<anonymous>.<anonymous> (ProfileFragment.kt:203)");
                                            }
                                            new ProfileActionDialog.Builder(profileFragment.getAnalyticsLogger()).heading(((SDUIProfileElement.DialogComponent) sDUIElement).getHeading()).content(((SDUIProfileElement.DialogComponent) sDUIElement).getContent()).actionButtons(profileFragment.getEventHandler(), ((SDUIProfileElement.DialogComponent) sDUIElement).getAnchoredViews()).impressionAnalytics(((SDUIProfileElement.DialogComponent) sDUIElement).getImpression()).build(interfaceC3048a2, 0).invoke(interfaceC3048a2, 0);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a, 54), interfaceC3048a, 6);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }));
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final void showSnackbar(String message) {
                        Snackbar.m51575o0(getBinding().container, message, 0).mo51544a0();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final void submitList(List<? extends AbstractC36062d<?>> items) {
                        C36070l c36070l = this.egcAdapter;
                        if (c36070l == null) {
                            Intrinsics.m123828w("egcAdapter");
                            c36070l = null;
                        }
                        c36070l.submitList(items);
                    }

                    @NotNull
                    public final ProfileAnalyticsLogger getAnalyticsLogger() {
                        ProfileAnalyticsLogger profileAnalyticsLogger = this.analyticsLogger;
                        if (profileAnalyticsLogger != null) {
                            return profileAnalyticsLogger;
                        }
                        Intrinsics.m123828w("analyticsLogger");
                        return null;
                    }

                    @NotNull
                    public final EventHandler getEventHandler() {
                        EventHandler eventHandler = this.eventHandler;
                        if (eventHandler != null) {
                            return eventHandler;
                        }
                        Intrinsics.m123828w("eventHandler");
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
                    @NotNull
                    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        this._binding = ProfileFullScreenLayoutBinding.inflate(inflater, container, false);
                        FrameLayout root = getBinding().getRoot();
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
                        setupToolBar();
                        setupRecyclerView();
                        setupSubscriptions();
                    }

                    public final void setAnalyticsLogger(@NotNull ProfileAnalyticsLogger profileAnalyticsLogger) {
                        Intrinsics.checkNotNullParameter(profileAnalyticsLogger, "<set-?>");
                        this.analyticsLogger = profileAnalyticsLogger;
                    }

                    public final void setEventHandler(@NotNull EventHandler eventHandler) {
                        Intrinsics.checkNotNullParameter(eventHandler, "<set-?>");
                        this.eventHandler = eventHandler;
                    }

                    public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
                        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                        this.viewModelProvider = cVar;
                    }

                    public static /* synthetic */ void getViewModelProvider$annotations() {
                    }
                }
