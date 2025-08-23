package androidx.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.core.app.C3731a;
import androidx.core.app.C3733c;
import androidx.core.app.C3740j;
import androidx.core.app.C3752v;
import androidx.core.app.InterfaceC3748r;
import androidx.core.app.InterfaceC3749s;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4142v0;
import androidx.view.C4152y0;
import androidx.view.C4153z;
import androidx.view.C90393j1;
import androidx.view.C90394k1;
import androidx.view.C90395a;
import androidx.view.ComponentActivity;
import androidx.view.FragmentC4127q0;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import androidx.view.result.IntentSenderRequest;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p005a3.InterfaceC0150b;
import p005a3.InterfaceC0151c;
import p057c8.C7614a;
import p194e.C23730a;
import p194e.InterfaceC23731b;
import p224f.AbstractC26144b;
import p224f.AbstractC26145c;
import p224f.InterfaceC26143a;
import p224f.InterfaceC26146d;
import p255g.AbstractC28646a;
import p397l3.InterfaceC42819b;
import p423m3.C46014a0;
import p423m3.InterfaceC46022c0;
import p423m3.InterfaceC46103x;
import p692w4.AbstractC78835a;
import p692w4.C78838d;
import p695w7.C78942c;
import p695w7.C78943d;
import p695w7.InterfaceC78944e;

/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements InterfaceC4149x, InterfaceC4101i1, InterfaceC4121o, InterfaceC78944e, InterfaceC1528w, InterfaceC26146d, InterfaceC0150b, InterfaceC0151c, InterfaceC3748r, InterfaceC3749s, InterfaceC46103x, InterfaceC1519q {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final AbstractC26145c mActivityResultRegistry;
    private int mContentLayoutId;
    final C23730a mContextAwareHelper;
    private C4095g1.c mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;

    @NonNull
    final C1518p mFullyDrawnReporter;
    private final C4153z mLifecycleRegistry;
    private final C46014a0 mMenuHostHelper;
    private final AtomicInteger mNextLocalRequestCode;
    private C1525t mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<InterfaceC42819b<Configuration>> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC42819b<C3740j>> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC42819b<Intent>> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<InterfaceC42819b<C3752v>> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC42819b<Integer>> mOnTrimMemoryListeners;
    final InterfaceExecutorC1498j mReportFullyDrawnExecutor;
    final C78943d mSavedStateRegistryController;
    private C4098h1 mViewModelStore;

    /* renamed from: androidx.activity.ComponentActivity$a */
    public class C1489a extends AbstractC26145c {

        /* renamed from: androidx.activity.ComponentActivity$a$a */
        public class a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ int f7246d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC28646a.a f7247e;

            public a(int i14, AbstractC28646a.a aVar) {
                this.f7246d = i14;
                this.f7247e = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1489a.this.m77486c(this.f7246d, this.f7247e.m85361a());
            }
        }

        /* renamed from: androidx.activity.ComponentActivity$a$b */
        public class b implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ int f7249d;

            /* renamed from: e */
            public final /* synthetic */ IntentSender.SendIntentException f7250e;

            public b(int i14, IntentSender.SendIntentException sendIntentException) {
                this.f7249d = i14;
                this.f7250e = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1489a.this.m77485b(this.f7249d, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f7250e));
            }
        }

        public C1489a() {
        }

        @Override // p224f.AbstractC26145c
        /* renamed from: f */
        public <I, O> void mo4760f(int i14, @NonNull AbstractC28646a<I, O> abstractC28646a, I i15, C3733c c3733c) {
            Bundle bundleMo16232c;
            int i16;
            ComponentActivity componentActivity = ComponentActivity.this;
            AbstractC28646a.a<O> aVarMo85360b = abstractC28646a.mo85360b(componentActivity, i15);
            if (aVarMo85360b != null) {
                new Handler(Looper.getMainLooper()).post(new a(i14, aVarMo85360b));
                return;
            }
            Intent intentMo18220a = abstractC28646a.mo18220a(componentActivity, i15);
            if (intentMo18220a.getExtras() != null && intentMo18220a.getExtras().getClassLoader() == null) {
                intentMo18220a.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentMo18220a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleMo16232c = intentMo18220a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentMo18220a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleMo16232c = c3733c != null ? c3733c.mo16232c() : null;
            }
            Bundle bundle = bundleMo16232c;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo18220a.getAction())) {
                String[] stringArrayExtra = intentMo18220a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                C3731a.m16208f(componentActivity, stringArrayExtra, i14);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo18220a.getAction())) {
                C3731a.m16213k(componentActivity, intentMo18220a, i14, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentMo18220a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i16 = i14;
            } catch (IntentSender.SendIntentException e14) {
                e = e14;
                i16 = i14;
            }
            try {
                C3731a.m16214l(componentActivity, intentSenderRequest.getIntentSender(), i16, intentSenderRequest.getFillInIntent(), intentSenderRequest.getFlagsMask(), intentSenderRequest.getFlagsValues(), 0, bundle);
            } catch (IntentSender.SendIntentException e15) {
                e = e15;
                new Handler(Looper.getMainLooper()).post(new b(i16, e));
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$b */
    public class C1490b implements InterfaceC4139u {
        public C1490b() {
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            if (aVar == AbstractC4126q.a.ON_STOP) {
                Window window = ComponentActivity.this.getWindow();
                View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                if (viewPeekDecorView != null) {
                    C1495g.m4761a(viewPeekDecorView);
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$c */
    public class C1491c implements InterfaceC4139u {
        public C1491c() {
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            if (aVar == AbstractC4126q.a.ON_DESTROY) {
                ComponentActivity.this.mContextAwareHelper.m69717b();
                if (!ComponentActivity.this.isChangingConfigurations()) {
                    ComponentActivity.this.getViewModelStore().m18703a();
                }
                ComponentActivity.this.mReportFullyDrawnExecutor.mo4763O();
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$d */
    public class C1492d implements InterfaceC4139u {
        public C1492d() {
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            ComponentActivity.this.ensureViewModelStore();
            ComponentActivity.this.getLifecycle().mo18746d(this);
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$e */
    public class RunnableC1493e implements Runnable {
        public RunnableC1493e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e14) {
                if (!TextUtils.equals(e14.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e14;
                }
            } catch (NullPointerException e15) {
                if (!TextUtils.equals(e15.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e15;
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$f */
    public class C1494f implements InterfaceC4139u {
        public C1494f() {
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            if (aVar != AbstractC4126q.a.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                return;
            }
            ComponentActivity.this.mOnBackPressedDispatcher.m4811o(C1496h.m4762a((ComponentActivity) interfaceC4149x));
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$g */
    public static class C1495g {
        /* renamed from: a */
        public static void m4761a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$h */
    public static class C1496h {
        /* renamed from: a */
        public static OnBackInvokedDispatcher m4762a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$i */
    public static final class C1497i {

        /* renamed from: a */
        public Object f7257a;

        /* renamed from: b */
        public C4098h1 f7258b;
    }

    /* renamed from: androidx.activity.ComponentActivity$j */
    public interface InterfaceExecutorC1498j extends Executor {
        /* renamed from: O */
        void mo4763O();

        /* renamed from: s */
        void mo4764s(@NonNull View view);
    }

    /* renamed from: androidx.activity.ComponentActivity$k */
    public class ViewTreeObserverOnDrawListenerC1499k implements InterfaceExecutorC1498j, ViewTreeObserver.OnDrawListener, Runnable {

        /* renamed from: e */
        public Runnable f7260e;

        /* renamed from: d */
        public final long f7259d = SystemClock.uptimeMillis() + ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY;

        /* renamed from: f */
        public boolean f7261f = false;

        public ViewTreeObserverOnDrawListenerC1499k() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m4765a(ViewTreeObserverOnDrawListenerC1499k viewTreeObserverOnDrawListenerC1499k) {
            Runnable runnable = viewTreeObserverOnDrawListenerC1499k.f7260e;
            if (runnable != null) {
                runnable.run();
                viewTreeObserverOnDrawListenerC1499k.f7260e = null;
            }
        }

        @Override // androidx.view.ComponentActivity.InterfaceExecutorC1498j
        /* renamed from: O */
        public void mo4763O() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f7260e = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.f7261f) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.ViewTreeObserverOnDrawListenerC1499k.m4765a(this.f7273d);
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f7260e;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f7259d) {
                    this.f7261f = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f7260e = null;
            if (ComponentActivity.this.mFullyDrawnReporter.m4782c()) {
                this.f7261f = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // androidx.view.ComponentActivity.InterfaceExecutorC1498j
        /* renamed from: s */
        public void mo4764s(@NonNull View view) {
            if (this.f7261f) {
                return;
            }
            this.f7261f = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        this.mContextAwareHelper = new C23730a();
        this.mMenuHostHelper = new C46014a0(new Runnable() { // from class: androidx.activity.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f7269d.invalidateMenu();
            }
        });
        this.mLifecycleRegistry = new C4153z(this);
        C78943d c78943dM247840a = C78943d.m247840a(this);
        this.mSavedStateRegistryController = c78943dM247840a;
        this.mOnBackPressedDispatcher = null;
        InterfaceExecutorC1498j interfaceExecutorC1498jCreateFullyDrawnExecutor = createFullyDrawnExecutor();
        this.mReportFullyDrawnExecutor = interfaceExecutorC1498jCreateFullyDrawnExecutor;
        this.mFullyDrawnReporter = new C1518p(interfaceExecutorC1498jCreateFullyDrawnExecutor, new Function0() { // from class: androidx.activity.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentActivity.m4759c(this.f7270d);
            }
        });
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new C1489a();
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().mo18743a(new C1490b());
        getLifecycle().mo18743a(new C1491c());
        getLifecycle().mo18743a(new C1492d());
        c78943dM247840a.m247842c();
        C4142v0.m18789c(this);
        getSavedStateRegistry().m247837h(ACTIVITY_RESULT_TAG, new C78942c.c() { // from class: androidx.activity.f
            @Override // p695w7.C78942c.c
            public final Bundle saveState() {
                return ComponentActivity.m4758b(this.f7271a);
            }
        });
        addOnContextAvailableListener(new InterfaceC23731b() { // from class: androidx.activity.g
            @Override // p194e.InterfaceC23731b
            public final void onContextAvailable(Context context) {
                ComponentActivity.m4757a(this.f7272a, context);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m4757a(ComponentActivity componentActivity, Context context) {
        Bundle bundleM247832b = componentActivity.getSavedStateRegistry().m247832b(ACTIVITY_RESULT_TAG);
        if (bundleM247832b != null) {
            componentActivity.mActivityResultRegistry.m77489g(bundleM247832b);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Bundle m4758b(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        componentActivity.mActivityResultRegistry.m77490h(bundle);
        return bundle;
    }

    /* renamed from: c */
    public static /* synthetic */ Unit m4759c(ComponentActivity componentActivity) {
        componentActivity.reportFullyDrawn();
        return null;
    }

    private InterfaceExecutorC1498j createFullyDrawnExecutor() {
        return new ViewTreeObserverOnDrawListenerC1499k();
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo4764s(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // p423m3.InterfaceC46103x
    public void addMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0) {
        this.mMenuHostHelper.m144915c(interfaceC46022c0);
    }

    @Override // p005a3.InterfaceC0150b
    public final void addOnConfigurationChangedListener(@NonNull InterfaceC42819b<Configuration> interfaceC42819b) {
        this.mOnConfigurationChangedListeners.add(interfaceC42819b);
    }

    public final void addOnContextAvailableListener(@NonNull InterfaceC23731b interfaceC23731b) {
        this.mContextAwareHelper.m69716a(interfaceC23731b);
    }

    @Override // androidx.core.app.InterfaceC3748r
    public final void addOnMultiWindowModeChangedListener(@NonNull InterfaceC42819b<C3740j> interfaceC42819b) {
        this.mOnMultiWindowModeChangedListeners.add(interfaceC42819b);
    }

    public final void addOnNewIntentListener(@NonNull InterfaceC42819b<Intent> interfaceC42819b) {
        this.mOnNewIntentListeners.add(interfaceC42819b);
    }

    @Override // androidx.core.app.InterfaceC3749s
    public final void addOnPictureInPictureModeChangedListener(@NonNull InterfaceC42819b<C3752v> interfaceC42819b) {
        this.mOnPictureInPictureModeChangedListeners.add(interfaceC42819b);
    }

    @Override // p005a3.InterfaceC0151c
    public final void addOnTrimMemoryListener(@NonNull InterfaceC42819b<Integer> interfaceC42819b) {
        this.mOnTrimMemoryListeners.add(interfaceC42819b);
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            C1497i c1497i = (C1497i) getLastNonConfigurationInstance();
            if (c1497i != null) {
                this.mViewModelStore = c1497i.f7258b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new C4098h1();
            }
        }
    }

    @Override // p224f.InterfaceC26146d
    @NonNull
    public final AbstractC26145c getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // androidx.view.InterfaceC4121o
    @NonNull
    public AbstractC78835a getDefaultViewModelCreationExtras() {
        C78838d c78838d = new C78838d();
        if (getApplication() != null) {
            c78838d.m247561c(C4095g1.a.f22514e, getApplication());
        }
        c78838d.m247561c(C4142v0.f22646a, this);
        c78838d.m247561c(C4142v0.f22647b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            c78838d.m247561c(C4142v0.f22648c, getIntent().getExtras());
        }
        return c78838d;
    }

    @Override // androidx.view.InterfaceC4121o
    @NonNull
    public C4095g1.c getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new C4152y0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    @NonNull
    public C1518p getFullyDrawnReporter() {
        return this.mFullyDrawnReporter;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        C1497i c1497i = (C1497i) getLastNonConfigurationInstance();
        if (c1497i != null) {
            return c1497i.f7257a;
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.view.InterfaceC4149x
    @NonNull
    public AbstractC4126q getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // androidx.view.InterfaceC1528w
    @NonNull
    public final C1525t getOnBackPressedDispatcher() {
        if (this.mOnBackPressedDispatcher == null) {
            this.mOnBackPressedDispatcher = new C1525t(new RunnableC1493e());
            getLifecycle().mo18743a(new C1494f());
        }
        return this.mOnBackPressedDispatcher;
    }

    @Override // p695w7.InterfaceC78944e
    @NonNull
    public final C78942c getSavedStateRegistry() {
        return this.mSavedStateRegistryController.getSavedStateRegistry();
    }

    @Override // androidx.view.InterfaceC4101i1
    @NonNull
    public C4098h1 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    public void initializeViewTreeOwners() {
        C90393j1.m18708b(getWindow().getDecorView(), this);
        C90394k1.m18713b(getWindow().getDecorView(), this);
        C90395a.m22834b(getWindow().getDecorView(), this);
        C90392z.m4834b(getWindow().getDecorView(), this);
        View.m4832a(getWindow().getDecorView(), this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    @Deprecated
    public void onActivityResult(int i14, int i15, Intent intent) {
        if (this.mActivityResultRegistry.m77485b(i14, i15, intent)) {
            return;
        }
        super.onActivityResult(i14, i15, intent);
    }

    @Override // android.app.Activity
    @Deprecated
    public void onBackPressed() {
        getOnBackPressedDispatcher().m4808l();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<InterfaceC42819b<Configuration>> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.m247843d(bundle);
        this.mContextAwareHelper.m69718c(this);
        super.onCreate(bundle);
        FragmentC4127q0.m18756e(this);
        int i14 = this.mContentLayoutId;
        if (i14 != 0) {
            setContentView(i14);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i14, @NonNull Menu menu) {
        if (i14 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i14, menu);
        this.mMenuHostHelper.m144918f(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i14, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i14, menuItem)) {
            return true;
        }
        if (i14 == 0) {
            return this.mMenuHostHelper.m144920h(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z14) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<InterfaceC42819b<C3740j>> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C3740j(z14));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness", "MissingNullability"}) Intent intent) {
        super.onNewIntent(intent);
        Iterator<InterfaceC42819b<Intent>> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i14, @NonNull Menu menu) {
        this.mMenuHostHelper.m144919g(menu);
        super.onPanelClosed(i14, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z14) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<InterfaceC42819b<C3752v>> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C3752v(z14));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i14, View view, @NonNull Menu menu) {
        if (i14 != 0) {
            return true;
        }
        super.onPreparePanel(i14, view, menu);
        this.mMenuHostHelper.m144921i(menu);
        return true;
    }

    @Override // android.app.Activity
    @Deprecated
    public void onRequestPermissionsResult(int i14, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (this.mActivityResultRegistry.m77485b(i14, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i14, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C1497i c1497i;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        C4098h1 c4098h1 = this.mViewModelStore;
        if (c4098h1 == null && (c1497i = (C1497i) getLastNonConfigurationInstance()) != null) {
            c4098h1 = c1497i.f7258b;
        }
        if (c4098h1 == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        C1497i c1497i2 = new C1497i();
        c1497i2.f7257a = objOnRetainCustomNonConfigurationInstance;
        c1497i2.f7258b = c4098h1;
        return c1497i2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        AbstractC4126q lifecycle = getLifecycle();
        if (lifecycle instanceof C4153z) {
            ((C4153z) lifecycle).m18808n(AbstractC4126q.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.m247844e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i14) {
        super.onTrimMemory(i14);
        Iterator<InterfaceC42819b<Integer>> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i14));
        }
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.getContext();
    }

    @NonNull
    public final <I, O> AbstractC26144b<I> registerForActivityResult(@NonNull AbstractC28646a<I, O> abstractC28646a, @NonNull AbstractC26145c abstractC26145c, @NonNull InterfaceC26143a<O> interfaceC26143a) {
        return abstractC26145c.m77491i("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, abstractC28646a, interfaceC26143a);
    }

    @Override // p423m3.InterfaceC46103x
    public void removeMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0) {
        this.mMenuHostHelper.m144922j(interfaceC46022c0);
    }

    @Override // p005a3.InterfaceC0150b
    public final void removeOnConfigurationChangedListener(@NonNull InterfaceC42819b<Configuration> interfaceC42819b) {
        this.mOnConfigurationChangedListeners.remove(interfaceC42819b);
    }

    public final void removeOnContextAvailableListener(@NonNull InterfaceC23731b interfaceC23731b) {
        this.mContextAwareHelper.m69720e(interfaceC23731b);
    }

    @Override // androidx.core.app.InterfaceC3748r
    public final void removeOnMultiWindowModeChangedListener(@NonNull InterfaceC42819b<C3740j> interfaceC42819b) {
        this.mOnMultiWindowModeChangedListeners.remove(interfaceC42819b);
    }

    public final void removeOnNewIntentListener(@NonNull InterfaceC42819b<Intent> interfaceC42819b) {
        this.mOnNewIntentListeners.remove(interfaceC42819b);
    }

    @Override // androidx.core.app.InterfaceC3749s
    public final void removeOnPictureInPictureModeChangedListener(@NonNull InterfaceC42819b<C3752v> interfaceC42819b) {
        this.mOnPictureInPictureModeChangedListeners.remove(interfaceC42819b);
    }

    @Override // p005a3.InterfaceC0151c
    public final void removeOnTrimMemoryListener(@NonNull InterfaceC42819b<Integer> interfaceC42819b) {
        this.mOnTrimMemoryListeners.remove(interfaceC42819b);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C7614a.m31704d()) {
                C7614a.m31701a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.mFullyDrawnReporter.m4781b();
        } finally {
            C7614a.m31702b();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i14) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo4764s(getWindow().getDecorView());
        super.setContentView(i14);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i14) {
        super.startActivityForResult(intent, i14);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@NonNull IntentSender intentSender, int i14, Intent intent, int i15, int i16, int i17) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i14, intent, i15, i16, i17);
    }

    public void addMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0, @NonNull InterfaceC4149x interfaceC4149x) {
        this.mMenuHostHelper.m144916d(interfaceC46022c0, interfaceC4149x);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i14, Bundle bundle) {
        super.startActivityForResult(intent, i14, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@NonNull IntentSender intentSender, int i14, Intent intent, int i15, int i16, int i17, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i14, intent, i15, i16, i17, bundle);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0, @NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.b bVar) {
        this.mMenuHostHelper.m144917e(interfaceC46022c0, interfaceC4149x, bVar);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z14, @NonNull Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z14, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<InterfaceC42819b<C3740j>> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C3740j(z14, configuration));
            }
        } catch (Throwable th4) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th4;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z14, @NonNull Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z14, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<InterfaceC42819b<C3752v>> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C3752v(z14, configuration));
            }
        } catch (Throwable th4) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th4;
        }
    }

    @NonNull
    public final <I, O> AbstractC26144b<I> registerForActivityResult(@NonNull AbstractC28646a<I, O> abstractC28646a, @NonNull InterfaceC26143a<O> interfaceC26143a) {
        return registerForActivityResult(abstractC28646a, this.mActivityResultRegistry, interfaceC26143a);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo4764s(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo4764s(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    public ComponentActivity(int i14) {
        this();
        this.mContentLayoutId = i14;
    }
}
