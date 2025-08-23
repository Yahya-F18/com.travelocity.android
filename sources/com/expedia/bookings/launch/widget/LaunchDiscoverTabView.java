package com.expedia.bookings.launch.widget;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4128r;
import androidx.view.C4151y;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.InterfaceC8620h0;
import com.airbnb.lottie.InterfaceC8624j0;
import com.airbnb.lottie.LottieAnimationView;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.bookings.launch.p080vm.LaunchDiscoverTabViewModel;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LaunchDiscoverTabView.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0019\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010+R+\u00105\u001a\u00020-2\u0006\u0010.\u001a\u00020-8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/launch/widget/LaunchDiscoverTabView;", "Lcom/expedia/bookings/launch/widget/LaunchTabView;", "Landroid/animation/Animator$AnimatorListener;", "Lcom/airbnb/lottie/h0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/expedia/bookings/launch/vm/LaunchDiscoverTabViewModel;", "vm", "", "listenForAnimationSelectedStateChange", "(Lcom/expedia/bookings/launch/vm/LaunchDiscoverTabViewModel;)V", "listenForAnimationPlaybackTrigger", "configureAnimationLoadedListener", "configureAnimatorListener", "()V", "setAnimationVisible", "setIconVisible", "inflate", "Landroid/animation/Animator;", DialogElement.JSON_PROPERTY_ANIMATION, "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationRepeat", "onAnimationCancel", "onAnimationEnd", "result", "onResult", "(Ljava/lang/Throwable;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "tabDefaultAnimation$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getTabDefaultAnimation", "()Lcom/airbnb/lottie/LottieAnimationView;", "tabDefaultAnimation", "tabSelectedAnimation$delegate", "getTabSelectedAnimation", "tabSelectedAnimation", "Landroid/widget/FrameLayout;", "tabAnimationFrame$delegate", "getTabAnimationFrame", "()Landroid/widget/FrameLayout;", "tabAnimationFrame", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "setViewModel", "(Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;)V", "viewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LaunchDiscoverTabView extends LaunchTabView implements Animator.AnimatorListener, InterfaceC8620h0<Throwable> {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LaunchDiscoverTabView.class, "tabDefaultAnimation", "getTabDefaultAnimation()Lcom/airbnb/lottie/LottieAnimationView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LaunchDiscoverTabView.class, "tabSelectedAnimation", "getTabSelectedAnimation()Lcom/airbnb/lottie/LottieAnimationView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LaunchDiscoverTabView.class, "tabAnimationFrame", "getTabAnimationFrame()Landroid/widget/FrameLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LaunchDiscoverTabView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: tabAnimationFrame$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabAnimationFrame;

    /* renamed from: tabDefaultAnimation$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabDefaultAnimation;

    /* renamed from: tabSelectedAnimation$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabSelectedAnimation;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* compiled from: LaunchDiscoverTabView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.widget.LaunchDiscoverTabView$listenForAnimationPlaybackTrigger$1", m123675f = "LaunchDiscoverTabView.kt", m123676l = {56}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.widget.LaunchDiscoverTabView$listenForAnimationPlaybackTrigger$1 */
    public static final class C119041 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LaunchDiscoverTabViewModel $vm;
        int label;
        final /* synthetic */ LaunchDiscoverTabView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C119041(LaunchDiscoverTabViewModel launchDiscoverTabViewModel, LaunchDiscoverTabView launchDiscoverTabView, Continuation<? super C119041> continuation) {
            super(2, continuation);
            this.$vm = launchDiscoverTabViewModel;
            this.this$0 = launchDiscoverTabView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C119041(this.$vm, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Boolean> playbackState = this.$vm.getAnimationStateHolder().getPlaybackState();
                final LaunchDiscoverTabView launchDiscoverTabView = this.this$0;
                InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.widget.LaunchDiscoverTabView.listenForAnimationPlaybackTrigger.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        if (z14) {
                            launchDiscoverTabView.setAnimationVisible();
                            launchDiscoverTabView.getTabDefaultAnimation().m34733t();
                            launchDiscoverTabView.getTabSelectedAnimation().m34733t();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (playbackState.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C119041) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LaunchDiscoverTabView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.widget.LaunchDiscoverTabView$listenForAnimationSelectedStateChange$1", m123675f = "LaunchDiscoverTabView.kt", m123676l = {42}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.widget.LaunchDiscoverTabView$listenForAnimationSelectedStateChange$1 */
    public static final class C119051 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LaunchDiscoverTabViewModel $vm;
        int label;
        final /* synthetic */ LaunchDiscoverTabView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C119051(LaunchDiscoverTabViewModel launchDiscoverTabViewModel, LaunchDiscoverTabView launchDiscoverTabView, Continuation<? super C119051> continuation) {
            super(2, continuation);
            this.$vm = launchDiscoverTabViewModel;
            this.this$0 = launchDiscoverTabView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C119051(this.$vm, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Boolean> selectedState = this.$vm.getAnimationStateHolder().getSelectedState();
                final LaunchDiscoverTabView launchDiscoverTabView = this.this$0;
                InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.widget.LaunchDiscoverTabView.listenForAnimationSelectedStateChange.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        if (z14) {
                            launchDiscoverTabView.getTabSelectedAnimation().bringToFront();
                            launchDiscoverTabView.getTabSelectedAnimation().invalidate();
                        } else {
                            launchDiscoverTabView.getTabDefaultAnimation().bringToFront();
                            launchDiscoverTabView.getTabDefaultAnimation().invalidate();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (selectedState.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C119051) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchDiscoverTabView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tabDefaultAnimation = KotterKnifeKt.bindView(this, C9869R.id.tab_default_animation);
        this.tabSelectedAnimation = KotterKnifeKt.bindView(this, C9869R.id.tab_selected_animation);
        this.tabAnimationFrame = KotterKnifeKt.bindView(this, C9869R.id.tab_animation_frame);
        getTabDefaultAnimation().setFailureListener(this);
        getTabSelectedAnimation().setFailureListener(this);
        this.viewModel = new NotNullObservableProperty<LaunchTabViewModel>() { // from class: com.expedia.bookings.launch.widget.LaunchDiscoverTabView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LaunchTabViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LaunchTabViewModel launchTabViewModel = newValue;
                super/*com.expedia.bookings.launch.widget.LaunchTabView*/.setViewModel(launchTabViewModel);
                LaunchDiscoverTabViewModel launchDiscoverTabViewModel = (LaunchDiscoverTabViewModel) launchTabViewModel;
                this.this$0.configureAnimatorListener();
                this.this$0.configureAnimationLoadedListener(launchDiscoverTabViewModel);
                this.this$0.listenForAnimationPlaybackTrigger(launchDiscoverTabViewModel);
                this.this$0.listenForAnimationSelectedStateChange(launchDiscoverTabViewModel);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureAnimationLoadedListener(final LaunchDiscoverTabViewModel vm4) {
        getTabDefaultAnimation().m34723j(new InterfaceC8624j0() { // from class: com.expedia.bookings.launch.widget.c
            @Override // com.airbnb.lottie.InterfaceC8624j0
            /* renamed from: a */
            public final void mo34872a(C8619h c8619h) {
                LaunchDiscoverTabView.configureAnimationLoadedListener$lambda$1(vm4, c8619h);
            }
        });
        getTabSelectedAnimation().m34723j(new InterfaceC8624j0() { // from class: com.expedia.bookings.launch.widget.d
            @Override // com.airbnb.lottie.InterfaceC8624j0
            /* renamed from: a */
            public final void mo34872a(C8619h c8619h) {
                LaunchDiscoverTabView.configureAnimationLoadedListener$lambda$2(vm4, c8619h);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureAnimationLoadedListener$lambda$1(LaunchDiscoverTabViewModel launchDiscoverTabViewModel, C8619h c8619h) {
        launchDiscoverTabViewModel.getAnimationStateHolder().updateAnimationPlaybackState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureAnimationLoadedListener$lambda$2(LaunchDiscoverTabViewModel launchDiscoverTabViewModel, C8619h c8619h) {
        launchDiscoverTabViewModel.getAnimationStateHolder().updateAnimationPlaybackState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureAnimatorListener() {
        getTabDefaultAnimation().m34722i(this);
        getTabSelectedAnimation().m34722i(this);
    }

    private final FrameLayout getTabAnimationFrame() {
        return (FrameLayout) this.tabAnimationFrame.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LottieAnimationView getTabDefaultAnimation() {
        return (LottieAnimationView) this.tabDefaultAnimation.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LottieAnimationView getTabSelectedAnimation() {
        return (LottieAnimationView) this.tabSelectedAnimation.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void listenForAnimationPlaybackTrigger(LaunchDiscoverTabViewModel vm4) {
        AbstractC4128r abstractC4128rM18797a;
        FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(this);
        if (parentActivity == null || (abstractC4128rM18797a = C4151y.m18797a(parentActivity)) == null) {
            return;
        }
        C84086k.m264625d(abstractC4128rM18797a, null, null, new C119041(vm4, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void listenForAnimationSelectedStateChange(LaunchDiscoverTabViewModel vm4) {
        AbstractC4128r abstractC4128rM18797a;
        FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(this);
        if (parentActivity == null || (abstractC4128rM18797a = C4151y.m18797a(parentActivity)) == null) {
            return;
        }
        C84086k.m264625d(abstractC4128rM18797a, null, null, new C119051(vm4, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAnimationVisible() {
        getTabIcon().setVisibility(8);
        getTabAnimationFrame().setVisibility(0);
    }

    private final void setIconVisible() {
        getTabAnimationFrame().setVisibility(8);
        getTabIcon().setVisibility(0);
    }

    @Override // com.expedia.bookings.launch.widget.LaunchTabView
    @NotNull
    public LaunchTabViewModel getViewModel() {
        return (LaunchTabViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.expedia.bookings.launch.widget.LaunchTabView
    public void inflate() {
        View.inflate(getContext(), C9869R.layout.launch_discover_tab_view, this);
    }

    @Override // android.animation.Animator.AnimatorListener
    @NoTestCoverageGenerated
    public void onAnimationCancel(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        setIconVisible();
        LaunchTabViewModel viewModel = getViewModel();
        Intrinsics.m123813h(viewModel, "null cannot be cast to non-null type com.expedia.bookings.launch.vm.LaunchDiscoverTabViewModel");
        ((LaunchDiscoverTabViewModel) viewModel).getAnimationStateHolder().animationComplete();
    }

    @Override // android.animation.Animator.AnimatorListener
    @NoTestCoverageGenerated
    public void onAnimationRepeat(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    @NoTestCoverageGenerated
    public void onAnimationStart(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // com.expedia.bookings.launch.widget.LaunchTabView
    public void setViewModel(@NotNull LaunchTabViewModel launchTabViewModel) {
        Intrinsics.checkNotNullParameter(launchTabViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], launchTabViewModel);
    }

    @Override // com.airbnb.lottie.InterfaceC8620h0
    public void onResult(Throwable result) {
        LaunchTabViewModel viewModel = getViewModel();
        Intrinsics.m123813h(viewModel, "null cannot be cast to non-null type com.expedia.bookings.launch.vm.LaunchDiscoverTabViewModel");
        ((LaunchDiscoverTabViewModel) viewModel).logAnimationFailedTelemetry(result);
    }
}
