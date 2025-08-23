package com.p063eg.shareduicomponents.common.composable;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90393j1;
import androidx.view.C90394k1;
import androidx.view.C90395a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import du3.C23268a;
import kotlin.C20499r;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: FullscreenOverlay.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\bH\u0014¢\u0006\u0004\b#\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010(R\u0014\u0010+\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010*R$\u00100\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00048\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\b\u001a\u0010-\u001a\u0004\b.\u0010/R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010-R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\b0\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/FullScreenLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/view/View;", "composeView", "", "extendOverStatusBar", "extendOverNavigationBar", "Lkotlin/Function0;", "", "onBackPressed", "<init>", "(Landroid/view/View;ZZLkotlin/jvm/functions/Function0;)V", "Landroid/view/WindowManager$LayoutParams;", "e", "(ZZ)Landroid/view/WindowManager$LayoutParams;", "Landroid/view/WindowInsets;", "insets", "isStatusBar", "", "g", "(Landroid/view/WindowInsets;Z)I", "Content", "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "content", "h", "(Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "i", "()V", PhoneLaunchActivity.TAG, "onDetachedFromWindow", "d", "Landroid/view/View;", "Lkotlin/jvm/functions/Function0;", "Landroid/view/WindowManager;", "Landroid/view/WindowManager;", "windowManager", "Landroid/view/WindowManager$LayoutParams;", Navigation.CAR_SEARCH_PARAMS, "value", "Z", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "shouldCreateCompositionOnAttachedToWindow", "isDisplayed", "Lxv3/o0;", "j", "Lxv3/o0;", "coroutineScope", "Lxv3/b2;", "k", "Lxv3/b2;", "currentShowDismissJob", "<set-?>", "l", "Ln0/i1;", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
/* loaded from: classes18.dex */
final class FullScreenLayout extends AbstractComposeView {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View composeView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onBackPressed;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final WindowManager windowManager;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final WindowManager.LayoutParams params;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean shouldCreateCompositionOnAttachedToWindow;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isDisplayed;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC84046b2 currentShowDismissJob;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 content;

    /* compiled from: FullscreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.FullScreenLayout$dismiss$1", m123675f = "FullscreenOverlay.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.common.composable.FullScreenLayout$a */
    public static final class C9065a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44713d;

        public C9065a(Continuation<? super C9065a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullScreenLayout.this.new C9065a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44713d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (FullScreenLayout.this.isDisplayed) {
                FullScreenLayout.this.disposeComposition();
                C90393j1.m18708b(FullScreenLayout.this, null);
                FullScreenLayout.this.windowManager.removeViewImmediate(FullScreenLayout.this);
                FullScreenLayout.this.isDisplayed = false;
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C9065a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FullscreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.FullScreenLayout$show$1", m123675f = "FullscreenOverlay.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.common.composable.FullScreenLayout$b */
    public static final class C9066b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44715d;

        public C9066b(Continuation<? super C9066b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullScreenLayout.this.new C9066b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44715d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!FullScreenLayout.this.isDisplayed) {
                WindowManager windowManager = FullScreenLayout.this.windowManager;
                FullScreenLayout fullScreenLayout = FullScreenLayout.this;
                windowManager.addView(fullScreenLayout, fullScreenLayout.params);
                FullScreenLayout.this.isDisplayed = true;
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C9066b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FullScreenLayout(@NotNull View composeView, boolean z14, boolean z15, @NotNull Function0<Unit> onBackPressed) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Context context = composeView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context, null, 0, 6, null);
        this.composeView = composeView;
        this.onBackPressed = onBackPressed;
        Object systemService = composeView.getContext().getSystemService("window");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.params = m35790e(z14, z15);
        this.coroutineScope = C84107p0.m264714a(C84060e1.m264496c().plus(C84137w2.m264752b(null, 1, null)));
        setId(R.id.content);
        C90393j1.m18708b(this, C90393j1.m18707a(composeView));
        C90394k1.m18713b(this, C90394k1.m18712a(composeView));
        C90395a.m22834b(this, C90395a.m22833a(composeView));
        this.content = C53513x2.m167685f(C20499r.f70431a.m59792a(), null, 2, null);
    }

    /* renamed from: e */
    private final WindowManager.LayoutParams m35790e(boolean extendOverStatusBar, boolean extendOverNavigationBar) {
        Window window;
        View decorView;
        WindowInsets rootWindowInsets;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 1000;
        layoutParams.token = this.composeView.getApplicationWindowToken();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.setTitle(" ");
        if (extendOverStatusBar || extendOverNavigationBar) {
            layoutParams.flags = 512;
            Context context = this.composeView.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && (rootWindowInsets = decorView.getRootWindowInsets()) != null) {
                if (!extendOverNavigationBar) {
                    layoutParams.gravity = 80;
                    layoutParams.y = m35791g(rootWindowInsets, false);
                }
                if (!extendOverStatusBar) {
                    layoutParams.gravity = 48;
                    layoutParams.y = m35791g(rootWindowInsets, true);
                }
            }
        }
        return layoutParams;
    }

    /* renamed from: g */
    private final int m35791g(WindowInsets insets, boolean isStatusBar) {
        if (Build.VERSION.SDK_INT < 30) {
            return isStatusBar ? insets.getSystemWindowInsetTop() : insets.getSystemWindowInsetBottom();
        }
        Insets insets2 = insets.getInsets(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        return isStatusBar ? insets2.top : insets2.bottom;
    }

    private final Function2<InterfaceC3048a, Integer, Unit> getContent() {
        return (Function2) this.content.getValue();
    }

    private final void setContent(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        this.content.setValue(function2);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1919453949);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1919453949, i14, -1, "com.eg.shareduicomponents.common.composable.FullScreenLayout.Content (FullscreenOverlay.kt:118)");
        }
        getContent().invoke(interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (event != null && event.getKeyCode() == 4 && event.getAction() == 1) {
            this.onBackPressed.invoke();
        }
        return super.dispatchKeyEvent(event);
    }

    /* renamed from: f */
    public final void m35792f() {
        InterfaceC84046b2 interfaceC84046b2 = this.currentShowDismissJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.currentShowDismissJob = C84086k.m264625d(this.coroutineScope, null, null, new C9065a(null), 3, null);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    /* renamed from: h */
    public final void m35793h(@NotNull AbstractC3050c parent, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(content, "content");
        setParentCompositionContext(parent);
        setContent(content);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    /* renamed from: i */
    public final void m35794i() {
        InterfaceC84046b2 interfaceC84046b2 = this.currentShowDismissJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.currentShowDismissJob = C84086k.m264625d(this.coroutineScope, null, null, new C9066b(null), 3, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C84107p0.m264717d(this.coroutineScope, null, 1, null);
    }
}
