package ih0;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qh0.C62359f;
import xh0.InterfaceC82981k;
import xh0.InterfaceC82988r;
import zg0.C87222a;
import zg0.EnumC87224c;

/* compiled from: WindowCallbackWrapper.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 t2\u00020\u0001:\u0001\u0016B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001f\u001a\u00020\u00152\n\u0010\u001e\u001a\u00060\u001cj\u0002`\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J \u0010$\u001a\u00020#2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010\f0\fH\u0096\u0001¢\u0006\u0004\b$\u0010%J \u0010&\u001a\u00020#2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010\u00180\u0018H\u0096\u0001¢\u0006\u0004\b&\u0010'J \u0010)\u001a\u00020#2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010(0(H\u0096\u0001¢\u0006\u0004\b)\u0010*J \u0010+\u001a\u00020#2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010\f0\fH\u0096\u0001¢\u0006\u0004\b+\u0010%J \u0010-\u001a\u00020\u00152\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010,0,H\u0096\u0001¢\u0006\u0004\b-\u0010.J \u0010/\u001a\u00020\u00152\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010,0,H\u0096\u0001¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b0\u0010\u0017J\u0010\u00101\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b1\u0010\u0017J\"\u00105\u001a\u00020#2\u0006\u0010\"\u001a\u0002022\b\b\u0001\u00104\u001a\u000203H\u0096\u0001¢\u0006\u0004\b5\u00106J\u001a\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\"\u001a\u000202H\u0097\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b:\u0010\u0017J\"\u0010;\u001a\u00020#2\u0006\u0010\"\u001a\u0002022\b\b\u0001\u00104\u001a\u000203H\u0096\u0001¢\u0006\u0004\b;\u00106J\"\u0010<\u001a\u00020\u00152\u0006\u0010\"\u001a\u0002022\b\b\u0001\u00104\u001a\u000203H\u0096\u0001¢\u0006\u0004\b<\u0010=J.\u0010?\u001a\u00020#2\u0006\u0010\"\u001a\u0002022\n\b\u0001\u00104\u001a\u0004\u0018\u0001072\b\b\u0001\u0010>\u001a\u000203H\u0096\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020#H\u0096\u0001¢\u0006\u0004\bA\u0010BJ \u0010A\u001a\u00020#2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010C0CH\u0096\u0001¢\u0006\u0004\bA\u0010DJ \u0010F\u001a\u00020\u00152\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010E0EH\u0096\u0001¢\u0006\u0004\bF\u0010GJ\u0018\u0010H\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0096\u0001¢\u0006\u0004\bH\u0010IJ\"\u0010K\u001a\u0004\u0018\u00010,2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010J0JH\u0097\u0001¢\u0006\u0004\bK\u0010LJ*\u0010K\u001a\u0004\u0018\u00010,2\u000e\u0010\"\u001a\n !*\u0004\u0018\u00010J0J2\u0006\u00104\u001a\u000202H\u0097\u0001¢\u0006\u0004\bK\u0010MJ\u0019\u0010N\u001a\u00020#2\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bN\u0010%J\u001f\u0010R\u001a\u00020#2\u0006\u0010O\u001a\u0002022\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u0019\u0010T\u001a\u00020#2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bT\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001e\u0010Y\u001a\u0004\bZ\u0010[R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR(\u0010s\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u00020\u00020n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r¨\u0006u"}, m122960d2 = {"Lih0/j;", "Landroid/view/Window$Callback;", "Landroid/view/Window;", "window", "Lbf0/b;", "sdkCore", "wrappedCallback", "Lih0/d;", "gesturesDetector", "Lxh0/k;", "interactionPredicate", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "copyEvent", "", "Lxh0/r;", "targetAttributesProviders", "Lbf0/a;", "internalLogger", "<init>", "(Landroid/view/Window;Lbf0/b;Landroid/view/Window$Callback;Lih0/d;Lxh0/k;Lkotlin/jvm/functions/Function1;[Lxh0/r;Lbf0/a;)V", "", "b", "()V", "Landroid/view/KeyEvent;", "event", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)V", "Ljava/lang/NullPointerException;", "Lkotlin/NullPointerException;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/NullPointerException;)V", "kotlin.jvm.PlatformType", "p0", "", "dispatchGenericMotionEvent", "(Landroid/view/MotionEvent;)Z", "dispatchKeyShortcutEvent", "(Landroid/view/KeyEvent;)Z", "Landroid/view/accessibility/AccessibilityEvent;", "dispatchPopulateAccessibilityEvent", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "dispatchTrackballEvent", "Landroid/view/ActionMode;", "onActionModeFinished", "(Landroid/view/ActionMode;)V", "onActionModeStarted", "onAttachedToWindow", "onContentChanged", "", "Landroid/view/Menu;", "p1", "onCreatePanelMenu", "(ILandroid/view/Menu;)Z", "Landroid/view/View;", "onCreatePanelView", "(I)Landroid/view/View;", "onDetachedFromWindow", "onMenuOpened", "onPanelClosed", "(ILandroid/view/Menu;)V", "p2", "onPreparePanel", "(ILandroid/view/View;Landroid/view/Menu;)Z", "onSearchRequested", "()Z", "Landroid/view/SearchEvent;", "(Landroid/view/SearchEvent;)Z", "Landroid/view/WindowManager$LayoutParams;", "onWindowAttributesChanged", "(Landroid/view/WindowManager$LayoutParams;)V", "onWindowFocusChanged", "(Z)V", "Landroid/view/ActionMode$Callback;", "onWindowStartingActionMode", "(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;", "(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;", "dispatchTouchEvent", "featureId", "Landroid/view/MenuItem;", "item", "onMenuItemSelected", "(ILandroid/view/MenuItem;)Z", "dispatchKeyEvent", "d", "Lbf0/b;", "getSdkCore", "()Lbf0/b;", "Landroid/view/Window$Callback;", "getWrappedCallback", "()Landroid/view/Window$Callback;", PhoneLaunchActivity.TAG, "Lih0/d;", "g", "Lxh0/k;", "getInteractionPredicate", "()Lxh0/k;", "h", "Lkotlin/jvm/functions/Function1;", "getCopyEvent", "()Lkotlin/jvm/functions/Function1;", "i", "[Lxh0/r;", "getTargetAttributesProviders", "()[Lxh0/r;", "j", "Lbf0/a;", "getInternalLogger", "()Lbf0/a;", "Ljava/lang/ref/WeakReference;", "k", "Ljava/lang/ref/WeakReference;", "getWindowReference$dd_sdk_android_rum_release", "()Ljava/lang/ref/WeakReference;", "windowReference", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ih0.j */
/* loaded from: classes17.dex */
public final class WindowCallbackC34616j implements Window.Callback {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6449b sdkCore;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Window.Callback wrappedCallback;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C34610d gesturesDetector;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82981k interactionPredicate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<MotionEvent, MotionEvent> copyEvent;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82988r[] targetAttributesProviders;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<Window> windowReference;

    /* compiled from: WindowCallbackWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00000\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/MotionEvent;", "it", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: ih0.j$a */
    public static final class a extends Lambda implements Function1<MotionEvent, MotionEvent> {

        /* renamed from: d */
        public static final a f131700d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MotionEvent invoke(@NotNull MotionEvent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MotionEvent motionEventObtain = MotionEvent.obtain(it);
            Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(it)");
            return motionEventObtain;
        }
    }

    /* compiled from: WindowCallbackWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ih0.j$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f131701d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Received null KeyEvent";
        }
    }

    /* compiled from: WindowCallbackWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ih0.j$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f131702d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Error processing MotionEvent";
        }
    }

    /* compiled from: WindowCallbackWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ih0.j$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final e f131703d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Received null MotionEvent";
        }
    }

    /* compiled from: WindowCallbackWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ih0.j$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final f f131704d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Wrapped Window.Callback failed processing event";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowCallbackC34616j(@NotNull Window window, @NotNull InterfaceC6449b sdkCore, @NotNull Window.Callback wrappedCallback, @NotNull C34610d gesturesDetector, @NotNull InterfaceC82981k interactionPredicate, @NotNull Function1<? super MotionEvent, MotionEvent> copyEvent, @NotNull InterfaceC82988r[] targetAttributesProviders, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(wrappedCallback, "wrappedCallback");
        Intrinsics.checkNotNullParameter(gesturesDetector, "gesturesDetector");
        Intrinsics.checkNotNullParameter(interactionPredicate, "interactionPredicate");
        Intrinsics.checkNotNullParameter(copyEvent, "copyEvent");
        Intrinsics.checkNotNullParameter(targetAttributesProviders, "targetAttributesProviders");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.sdkCore = sdkCore;
        this.wrappedCallback = wrappedCallback;
        this.gesturesDetector = gesturesDetector;
        this.interactionPredicate = interactionPredicate;
        this.copyEvent = copyEvent;
        this.targetAttributesProviders = targetAttributesProviders;
        this.internalLogger = internalLogger;
        this.windowReference = new WeakReference<>(window);
    }

    /* renamed from: a */
    public final void m103128a(KeyEvent event) {
        String strMo194394a = this.interactionPredicate.mo194394a(event);
        if (strMo194394a == null || strMo194394a.length() == 0) {
            strMo194394a = PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK;
        }
        C87222a.m274015a(this.sdkCore).mo171573y(EnumC87224c.BACK, strMo194394a, C41077t.m123590j());
    }

    /* renamed from: b */
    public final void m103129b() {
        View currentFocus;
        Window window = this.windowReference.get();
        if (window == null || (currentFocus = window.getCurrentFocus()) == null) {
            return;
        }
        Map<String, ? extends Object> mapM123595o = C41077t.m123595o(TuplesKt.m122991a("action.target.classname", C34613g.m103127e(currentFocus)), TuplesKt.m122991a("action.target.resource_id", C34613g.m103126d(window.getContext(), currentFocus.getId())));
        for (InterfaceC82988r interfaceC82988r : this.targetAttributesProviders) {
            interfaceC82988r.mo194390a(currentFocus, mapM123595o);
        }
        C87222a.m274015a(this.sdkCore).mo171573y(EnumC87224c.CLICK, C34613g.m103124b(this.interactionPredicate, currentFocus), mapM123595o);
    }

    /* renamed from: c */
    public final void m103130c(NullPointerException e14) {
        String message = e14.getMessage();
        if (message == null || !StringsKt.m130301U(message, "Parameter specified as non-null is null", false, 2, null)) {
            throw e14;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, f.f131704d, e14, false, null, 48, null);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent p04) {
        return this.wrappedCallback.dispatchGenericMotionEvent(p04);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (event == null) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), c.f131701d, null, false, null, 56, null);
        } else if (event.getKeyCode() == 4 && event.getAction() == 1) {
            m103128a(event);
        } else if (event.getKeyCode() == 23 && event.getAction() == 1) {
            m103129b();
        }
        try {
            return this.wrappedCallback.dispatchKeyEvent(event);
        } catch (NullPointerException e14) {
            this.m103130c(e14);
            return true;
        }
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent p04) {
        return this.wrappedCallback.dispatchKeyShortcutEvent(p04);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent p04) {
        return this.wrappedCallback.dispatchPopulateAccessibilityEvent(p04);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (event != null) {
            MotionEvent motionEventInvoke = this.copyEvent.invoke(event);
            try {
                try {
                    this.gesturesDetector.m103108a(motionEventInvoke);
                } catch (Exception e14) {
                    InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), d.f131702d, e14, false, null, 48, null);
                }
                motionEventInvoke.recycle();
            } catch (Throwable th4) {
                motionEventInvoke.recycle();
                throw th4;
            }
        } else {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), e.f131703d, null, false, null, 56, null);
        }
        try {
            return this.wrappedCallback.dispatchTouchEvent(event);
        } catch (NullPointerException e15) {
            this.m103130c(e15);
            return true;
        }
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent p04) {
        return this.wrappedCallback.dispatchTrackballEvent(p04);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode p04) {
        this.wrappedCallback.onActionModeFinished(p04);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode p04) {
        this.wrappedCallback.onActionModeStarted(p04);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.wrappedCallback.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.wrappedCallback.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int p04, @NonNull @NotNull Menu p14) {
        Intrinsics.checkNotNullParameter(p14, "p1");
        return this.wrappedCallback.onCreatePanelMenu(p04, p14);
    }

    @Override // android.view.Window.Callback
    @Nullable
    public View onCreatePanelView(int p04) {
        return this.wrappedCallback.onCreatePanelView(p04);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.wrappedCallback.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int featureId, @NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Window window = this.windowReference.get();
        C87222a.m274015a(this.sdkCore).mo171573y(EnumC87224c.TAP, C34613g.m103124b(this.interactionPredicate, item), C41077t.m123595o(TuplesKt.m122991a("action.target.classname", item.getClass().getCanonicalName()), TuplesKt.m122991a("action.target.resource_id", C34613g.m103126d(window != null ? window.getContext() : null, item.getItemId())), TuplesKt.m122991a("action.target.title", item.getTitle())));
        try {
            return this.wrappedCallback.onMenuItemSelected(featureId, item);
        } catch (NullPointerException e14) {
            this.m103130c(e14);
            return true;
        }
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int p04, @NonNull @NotNull Menu p14) {
        Intrinsics.checkNotNullParameter(p14, "p1");
        return this.wrappedCallback.onMenuOpened(p04, p14);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int p04, @NonNull @NotNull Menu p14) {
        Intrinsics.checkNotNullParameter(p14, "p1");
        this.wrappedCallback.onPanelClosed(p04, p14);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int p04, @Nullable View p14, @NonNull @NotNull Menu p24) {
        Intrinsics.checkNotNullParameter(p24, "p2");
        return this.wrappedCallback.onPreparePanel(p04, p14, p24);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.wrappedCallback.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams p04) {
        this.wrappedCallback.onWindowAttributesChanged(p04);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean p04) {
        this.wrappedCallback.onWindowFocusChanged(p04);
    }

    @Override // android.view.Window.Callback
    @Nullable
    public ActionMode onWindowStartingActionMode(ActionMode.Callback p04) {
        return this.wrappedCallback.onWindowStartingActionMode(p04);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent p04) {
        return this.wrappedCallback.onSearchRequested(p04);
    }

    @Override // android.view.Window.Callback
    @Nullable
    public ActionMode onWindowStartingActionMode(ActionMode.Callback p04, int p14) {
        return this.wrappedCallback.onWindowStartingActionMode(p04, p14);
    }

    public /* synthetic */ WindowCallbackC34616j(Window window, InterfaceC6449b interfaceC6449b, Window.Callback callback, C34610d c34610d, InterfaceC82981k interfaceC82981k, Function1 function1, InterfaceC82988r[] interfaceC82988rArr, InterfaceC6448a interfaceC6448a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(window, interfaceC6449b, callback, c34610d, (i14 & 16) != 0 ? new C62359f() : interfaceC82981k, (i14 & 32) != 0 ? a.f131700d : function1, (i14 & 64) != 0 ? new InterfaceC82988r[0] : interfaceC82988rArr, interfaceC6448a);
    }
}
