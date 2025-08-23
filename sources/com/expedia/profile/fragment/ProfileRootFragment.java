package com.expedia.profile.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.profile.databinding.ProfileFullScreenLayoutBinding;
import com.expedia.profile.utils.ActivityEvent;
import com.expedia.profile.utils.NetworkDialogState;
import com.expedia.profile.utils.ProfileNavigation;
import com.google.android.material.snackbar.Snackbar;
import du3.C23268a;
import gk0.C30307c;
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

/* compiled from: ProfileRootFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u001d\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u00062\u0012\u0010\u0015\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0003J!\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R(\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b2\u0010\u0003\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileRootFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "", "showSnackbar", "(Ljava/lang/String;)V", "", "position", "scrollToPosition", "(I)V", "setupDialog", "setupToolBar", "", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "elements", "setupAnchorView", "(Ljava/util/List;)V", "Lj23/d;", "items", "submitList", "Lcom/expedia/profile/utils/ProfileNavigation;", "navigation", "navigate", "(Lcom/expedia/profile/utils/ProfileNavigation;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/profile/databinding/ProfileFullScreenLayoutBinding;", "_binding", "Lcom/expedia/profile/databinding/ProfileFullScreenLayoutBinding;", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/profile/fragment/ProfileRootFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/profile/fragment/ProfileRootFragmentViewModel;", "viewModel", "Lcom/expedia/profile/fragment/ProfileNavigationViewModel;", "navViewModel$delegate", "getNavViewModel", "()Lcom/expedia/profile/fragment/ProfileNavigationViewModel;", "navViewModel", "Lj23/l;", "egcAdapter", "Lj23/l;", "getBinding", "()Lcom/expedia/profile/databinding/ProfileFullScreenLayoutBinding;", "binding", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileRootFragment extends Fragment {
    public static final int $stable = 8;
    private ProfileFullScreenLayoutBinding _binding;
    private C36070l egcAdapter;

    /* renamed from: navViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navViewModel;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;

    /* compiled from: ProfileRootFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$2 */
    public /* synthetic */ class C176062 extends FunctionReferenceImpl implements Function1<List<? extends AbstractC36062d<?>>, Unit> {
        public C176062(Object obj) {
            super(1, obj, ProfileRootFragment.class, "submitList", "submitList(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends AbstractC36062d<?>> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends AbstractC36062d<?>> list) {
            ((ProfileRootFragment) this.receiver).submitList(list);
        }
    }

    /* compiled from: ProfileRootFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$3 */
    public /* synthetic */ class C176073 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public C176073(Object obj) {
            super(1, obj, C30307c.class, "setVisibility", "setVisibility(Landroid/view/View;Z)V", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            C30307c.m90562a((View) this.receiver, z14);
        }
    }

    /* compiled from: ProfileRootFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$4 */
    public /* synthetic */ class C176084 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public C176084(Object obj) {
            super(1, obj, ProfileRootFragment.class, "showSnackbar", "showSnackbar(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((ProfileRootFragment) this.receiver).showSnackbar(p04);
        }
    }

    /* compiled from: ProfileRootFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$5 */
    public /* synthetic */ class C176095 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public C176095(Object obj) {
            super(1, obj, ProfileRootFragment.class, "scrollToPosition", "scrollToPosition(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(int i14) {
            ((ProfileRootFragment) this.receiver).scrollToPosition(i14);
        }
    }

    /* compiled from: ProfileRootFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$6 */
    public /* synthetic */ class C176106 extends FunctionReferenceImpl implements Function1<ProfileNavigation, Unit> {
        public C176106(Object obj) {
            super(1, obj, ProfileRootFragment.class, "navigate", "navigate(Lcom/expedia/profile/utils/ProfileNavigation;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProfileNavigation profileNavigation) {
            invoke2(profileNavigation);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ProfileNavigation p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((ProfileRootFragment) this.receiver).navigate(p04);
        }
    }

    /* compiled from: ProfileRootFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$7 */
    public /* synthetic */ class C176117 extends FunctionReferenceImpl implements Function1<List<? extends SDUIElement>, Unit> {
        public C176117(Object obj) {
            super(1, obj, ProfileRootFragment.class, "setupAnchorView", "setupAnchorView(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends SDUIElement> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends SDUIElement> p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((ProfileRootFragment) this.receiver).setupAnchorView(p04);
        }
    }

    /* compiled from: ProfileRootFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$8", m123675f = "ProfileRootFragment.kt", m123676l = {98}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$8 */
    public static final class C176128 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: ProfileRootFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$8$1", m123675f = "ProfileRootFragment.kt", m123676l = {99}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$onViewCreated$8$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProfileRootFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ProfileRootFragment profileRootFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = profileRootFragment;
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
                    final ProfileRootFragment profileRootFragment = this.this$0;
                    InterfaceC5606j<? super ActivityEvent> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.fragment.ProfileRootFragment.onViewCreated.8.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((ActivityEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(ActivityEvent activityEvent, Continuation<? super Unit> continuation) {
                            Object objEmit = profileRootFragment.getNavViewModel().getActivityEventState().emit(activityEvent, continuation);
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

        public C176128(Continuation<? super C176128> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileRootFragment.this.new C176128(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = ProfileRootFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProfileRootFragment.this, null);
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
            return ((C176128) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfileRootFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.profile.fragment.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54730d.getViewModelProvider();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(ProfileRootFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$special$$inlined$viewModels$default$4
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
        this.navViewModel = C4030r0.m18440b(this, Reflection.m123839c(ProfileNavigationViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$special$$inlined$activityViewModels$default$1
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
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$special$$inlined$activityViewModels$default$2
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
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.profile.fragment.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54731d.getViewModelProvider();
            }
        });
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
    public final ProfileRootFragmentViewModel getViewModel() {
        return (ProfileRootFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(ProfileNavigation navigation) {
        getNavViewModel().navigate(navigation, C38792d.m115975a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollToPosition(int position) {
        getBinding().recyclerView.smoothScrollToPosition(position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupAnchorView(List<? extends SDUIElement> elements) {
        ComposeView anchoredComposeView = getBinding().anchoredComposeView;
        Intrinsics.checkNotNullExpressionValue(anchoredComposeView, "anchoredComposeView");
        anchoredComposeView.setVisibility(0);
        anchoredComposeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        AppThemeKt.setAppContent(anchoredComposeView, C76975c.m241306c(-1312678408, true, new ProfileRootFragment$setupAnchorView$1$1(elements, this)));
    }

    private final void setupDialog() {
        getBinding().dialogComposeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        getBinding().dialogComposeView.setContent(C76975c.m241306c(1036712641, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$setupDialog$1$1

            /* compiled from: ProfileRootFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$setupDialog$1$1$1 */
            public static final class C176131 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ ProfileRootFragment this$0;

                public C176131(ProfileRootFragment profileRootFragment) {
                    this.this$0 = profileRootFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$disMiss(ProfileRootFragment profileRootFragment) {
                    C84086k.m264625d(C4151y.m18797a(profileRootFragment), null, null, new ProfileRootFragment$setupDialog$1$1$1$disMiss$1(profileRootFragment, null), 3, null);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1(ProfileRootFragment profileRootFragment, NetworkDialogState networkDialogState) {
                    profileRootFragment.getViewModel().load(((NetworkDialogState.Open) networkDialogState).getCall());
                    invoke$disMiss(profileRootFragment);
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
                        C3049b.m12472S(-1157443850, i14, -1, "com.expedia.profile.fragment.ProfileRootFragment.setupDialog.<anonymous>.<anonymous>.<anonymous> (ProfileRootFragment.kt:118)");
                    }
                    final NetworkDialogState networkDialogState = (NetworkDialogState) C53493s2.m167614a(this.this$0.getViewModel().getShowDialog(), NetworkDialogState.Dismiss.INSTANCE, null, interfaceC3048a, 48, 2).getValue();
                    if (networkDialogState instanceof NetworkDialogState.Open) {
                        interfaceC3048a.mo12271u(1447245286);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                        ProfileRootFragment profileRootFragment = this.this$0;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new ProfileRootFragment$setupDialog$1$1$1$1$1(profileRootFragment);
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        Function0 function0 = (Function0) ((KFunction) objMo12199O);
                        interfaceC3048a.mo12271u(1447245754);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(networkDialogState);
                        final ProfileRootFragment profileRootFragment2 = this.this$0;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008c: CONSTRUCTOR (r0v6 'objMo12199O2' java.lang.Object) = 
                                  (r6v2 'profileRootFragment2' com.expedia.profile.fragment.ProfileRootFragment A[DONT_INLINE])
                                  (r7v3 'networkDialogState' com.expedia.profile.utils.NetworkDialogState A[DONT_INLINE])
                                 A[MD:(com.expedia.profile.fragment.ProfileRootFragment, com.expedia.profile.utils.NetworkDialogState):void (m)] (LINE:16) call: com.expedia.profile.fragment.q.<init>(com.expedia.profile.fragment.ProfileRootFragment, com.expedia.profile.utils.NetworkDialogState):void type: CONSTRUCTOR in method: com.expedia.profile.fragment.ProfileRootFragment$setupDialog$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.profile.fragment.q, state: NOT_LOADED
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
                                java.lang.String r1 = "com.expedia.profile.fragment.ProfileRootFragment.setupDialog.<anonymous>.<anonymous>.<anonymous> (ProfileRootFragment.kt:118)"
                                r2 = -1157443850(0xffffffffbb02cef6, float:-0.0019959784)
                                androidx.compose.runtime.C3049b.m12472S(r2, r8, r0, r1)
                            L1f:
                                com.expedia.profile.fragment.ProfileRootFragment r8 = r6.this$0
                                com.expedia.profile.fragment.ProfileRootFragmentViewModel r8 = com.expedia.profile.fragment.ProfileRootFragment.access$getViewModel(r8)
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
                                r8 = 1447245286(0x564335e6, float:5.3659065E13)
                                r3.mo12271u(r8)
                                com.expedia.profile.fragment.ProfileRootFragment r8 = r6.this$0
                                boolean r8 = r3.mo12203Q(r8)
                                com.expedia.profile.fragment.ProfileRootFragment r0 = r6.this$0
                                java.lang.Object r1 = r3.mo12199O()
                                if (r8 != 0) goto L5a
                                androidx.compose.runtime.a$a r8 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                java.lang.Object r8 = r8.m12453a()
                                if (r1 != r8) goto L62
                            L5a:
                                com.expedia.profile.fragment.ProfileRootFragment$setupDialog$1$1$1$1$1 r1 = new com.expedia.profile.fragment.ProfileRootFragment$setupDialog$1$1$1$1$1
                                r1.<init>(r0)
                                r3.mo12187I(r1)
                            L62:
                                kotlin.reflect.KFunction r1 = (kotlin.reflect.KFunction) r1
                                r3.mo12262r()
                                kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                                r8 = 1447245754(0x564337ba, float:5.3661028E13)
                                r3.mo12271u(r8)
                                com.expedia.profile.fragment.ProfileRootFragment r8 = r6.this$0
                                boolean r8 = r3.mo12203Q(r8)
                                boolean r0 = r3.mo12203Q(r7)
                                r8 = r8 | r0
                                com.expedia.profile.fragment.ProfileRootFragment r6 = r6.this$0
                                java.lang.Object r0 = r3.mo12199O()
                                if (r8 != 0) goto L8a
                                androidx.compose.runtime.a$a r8 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                java.lang.Object r8 = r8.m12453a()
                                if (r0 != r8) goto L92
                            L8a:
                                com.expedia.profile.fragment.q r0 = new com.expedia.profile.fragment.q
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
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.fragment.ProfileRootFragment$setupDialog$1$1.C176131.invoke(androidx.compose.runtime.a, int):void");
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
                            C3049b.m12472S(1036712641, i14, -1, "com.expedia.profile.fragment.ProfileRootFragment.setupDialog.<anonymous>.<anonymous> (ProfileRootFragment.kt:117)");
                        }
                        AppThemeKt.AppTheme(C76975c.m241308e(-1157443850, true, new C176131(this.this$0), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }

            private final void setupToolBar() {
                getBinding().toolbarComposeView.setContent(C76975c.m241306c(-502717576, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$setupToolBar$1$1

                    /* compiled from: ProfileRootFragment.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.profile.fragment.ProfileRootFragment$setupToolBar$1$1$1 */
                    public static final class C176141 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ ProfileRootFragment this$0;

                        public C176141(ProfileRootFragment profileRootFragment) {
                            this.this$0 = profileRootFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(ProfileRootFragment profileRootFragment) {
                            if (!C38792d.m115975a(profileRootFragment).m100283f0()) {
                                profileRootFragment.requireActivity().finish();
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
                                C3049b.m12472S(197907939, i14, -1, "com.expedia.profile.fragment.ProfileRootFragment.setupToolBar.<anonymous>.<anonymous>.<anonymous> (ProfileRootFragment.kt:143)");
                            }
                            EnumC54975x enumC54975x = EnumC54975x.f217496e;
                            EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(this.this$0.getViewModel().getToolbarTitle(), null, null, 6, null);
                            EnumC54971t enumC54971t = EnumC54971t.f217476f;
                            String toolbarIconContDesc = this.this$0.getViewModel().getToolbarIconContDesc();
                            interfaceC3048a.mo12271u(-1463634325);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final ProfileRootFragment profileRootFragment = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0064: CONSTRUCTOR (r2v3 'objMo12199O' java.lang.Object) = (r0v1 'profileRootFragment' com.expedia.profile.fragment.ProfileRootFragment A[DONT_INLINE]) A[MD:(com.expedia.profile.fragment.ProfileRootFragment):void (m)] (LINE:12) call: com.expedia.profile.fragment.r.<init>(com.expedia.profile.fragment.ProfileRootFragment):void type: CONSTRUCTOR in method: com.expedia.profile.fragment.ProfileRootFragment$setupToolBar$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes6.dex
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.profile.fragment.r, state: NOT_LOADED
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
                                    java.lang.String r4 = "com.expedia.profile.fragment.ProfileRootFragment.setupToolBar.<anonymous>.<anonymous>.<anonymous> (ProfileRootFragment.kt:143)"
                                    r5 = 197907939(0xbcbd5e3, float:7.8514577E-32)
                                    androidx.compose.runtime.C3049b.m12472S(r5, r1, r2, r4)
                                L25:
                                    nd3.x r7 = nd3.EnumC54975x.f217496e
                                    nd3.w r8 = new nd3.w
                                    com.expedia.profile.fragment.ProfileRootFragment r1 = r0.this$0
                                    com.expedia.profile.fragment.ProfileRootFragmentViewModel r1 = com.expedia.profile.fragment.ProfileRootFragment.access$getViewModel(r1)
                                    java.lang.String r9 = r1.getToolbarTitle()
                                    r12 = 6
                                    r13 = 0
                                    r10 = 0
                                    r11 = 0
                                    r8.<init>(r9, r10, r11, r12, r13)
                                    nd3.t r10 = nd3.EnumC54971t.f217476f
                                    com.expedia.profile.fragment.ProfileRootFragment r1 = r0.this$0
                                    com.expedia.profile.fragment.ProfileRootFragmentViewModel r1 = com.expedia.profile.fragment.ProfileRootFragment.access$getViewModel(r1)
                                    java.lang.String r13 = r1.getToolbarIconContDesc()
                                    r1 = -1463634325(0xffffffffa8c2b66b, float:-2.1617438E-14)
                                    r3.mo12271u(r1)
                                    com.expedia.profile.fragment.ProfileRootFragment r1 = r0.this$0
                                    boolean r1 = r3.mo12203Q(r1)
                                    com.expedia.profile.fragment.ProfileRootFragment r0 = r0.this$0
                                    java.lang.Object r2 = r3.mo12199O()
                                    if (r1 != 0) goto L62
                                    androidx.compose.runtime.a$a r1 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                    java.lang.Object r1 = r1.m12453a()
                                    if (r2 != r1) goto L6a
                                L62:
                                    com.expedia.profile.fragment.r r2 = new com.expedia.profile.fragment.r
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
                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.fragment.ProfileRootFragment$setupToolBar$1$1.C176141.invoke(androidx.compose.runtime.a, int):void");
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
                                C3049b.m12472S(-502717576, i14, -1, "com.expedia.profile.fragment.ProfileRootFragment.setupToolBar.<anonymous>.<anonymous> (ProfileRootFragment.kt:142)");
                            }
                            AppThemeKt.AppTheme(C76975c.m241308e(197907939, true, new C176141(this.this$0), interfaceC3048a, 54), interfaceC3048a, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }));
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
                    getViewModel().setPosition(items);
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
                    this.egcAdapter = getViewModel().getEgcAdapter();
                    setupToolBar();
                    RecyclerView recyclerView = getBinding().recyclerView;
                    C36070l c36070l = this.egcAdapter;
                    if (c36070l == null) {
                        Intrinsics.m123828w("egcAdapter");
                        c36070l = null;
                    }
                    recyclerView.setAdapter(c36070l);
                    recyclerView.addItemDecoration(new SpaceDecoration(0, getViewModel().getRecyclerViewSpacing(), 0, 0, 0, 0, 0, 0, 253, null));
                    setupDialog();
                    C4117m.m18719c(getViewModel().getEgcItems(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileRootFragment$sam$androidx_lifecycle_Observer$0(new C176062(this)));
                    AbstractC4088e0 abstractC4088e0M18719c = C4117m.m18719c(getViewModel().getLoadingFlow(), null, 0L, 3, null);
                    InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
                    UDSFloatingLoader loader = getBinding().loader;
                    Intrinsics.checkNotNullExpressionValue(loader, "loader");
                    abstractC4088e0M18719c.m18669j(viewLifecycleOwner, new ProfileRootFragment$sam$androidx_lifecycle_Observer$0(new C176073(loader)));
                    C4117m.m18719c(getViewModel().getShowSnackbar(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileRootFragment$sam$androidx_lifecycle_Observer$0(new C176084(this)));
                    C4117m.m18719c(getViewModel().getPositionFlow(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileRootFragment$sam$androidx_lifecycle_Observer$0(new C176095(this)));
                    C4117m.m18719c(getViewModel().getNavigationFlow(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileRootFragment$sam$androidx_lifecycle_Observer$0(new C176106(this)));
                    C4117m.m18719c(getViewModel().getAnchoredViewsFlow(), null, 0L, 3, null).m18669j(getViewLifecycleOwner(), new ProfileRootFragment$sam$androidx_lifecycle_Observer$0(new C176117(this)));
                    getViewModel().getData(getNavViewModel().getData());
                    InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
                    Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C176128(null), 3, null);
                }

                public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
                    Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                    this.viewModelProvider = cVar;
                }

                public static /* synthetic */ void getViewModelProvider$annotations() {
                }
            }
