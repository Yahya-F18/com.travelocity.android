package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.core.app.AbstractC3754x;
import androidx.core.app.C3731a;
import androidx.core.app.C3740j;
import androidx.core.app.C3752v;
import androidx.core.app.InterfaceC3748r;
import androidx.core.app.InterfaceC3749s;
import androidx.view.AbstractC4126q;
import androidx.view.C1525t;
import androidx.view.C4098h1;
import androidx.view.C4153z;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC1528w;
import androidx.view.InterfaceC4101i1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p005a3.InterfaceC0150b;
import p005a3.InterfaceC0151c;
import p194e.InterfaceC23731b;
import p224f.AbstractC26145c;
import p224f.InterfaceC26146d;
import p397l3.InterfaceC42819b;
import p423m3.InterfaceC46022c0;
import p423m3.InterfaceC46103x;
import p695w7.C78942c;
import p695w7.InterfaceC78944e;
import p799z4.AbstractC86769a;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements C3731a.g {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final C4153z mFragmentLifecycleRegistry;
    final C4033t mFragments;
    boolean mResumed;
    boolean mStopped;

    /* renamed from: androidx.fragment.app.FragmentActivity$a */
    public class C3970a extends AbstractC4037v<FragmentActivity> implements InterfaceC0150b, InterfaceC0151c, InterfaceC3748r, InterfaceC3749s, InterfaceC4101i1, InterfaceC1528w, InterfaceC26146d, InterfaceC78944e, InterfaceC4012i0, InterfaceC46103x {
        public C3970a() {
            super(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.InterfaceC4012i0
        /* renamed from: a */
        public void mo18053a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            FragmentActivity.this.onAttachFragment(fragment);
        }

        @Override // p423m3.InterfaceC46103x
        public void addMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0) {
            FragmentActivity.this.addMenuProvider(interfaceC46022c0);
        }

        @Override // p005a3.InterfaceC0150b
        public void addOnConfigurationChangedListener(@NonNull InterfaceC42819b<Configuration> interfaceC42819b) {
            FragmentActivity.this.addOnConfigurationChangedListener(interfaceC42819b);
        }

        @Override // androidx.core.app.InterfaceC3748r
        public void addOnMultiWindowModeChangedListener(@NonNull InterfaceC42819b<C3740j> interfaceC42819b) {
            FragmentActivity.this.addOnMultiWindowModeChangedListener(interfaceC42819b);
        }

        @Override // androidx.core.app.InterfaceC3749s
        public void addOnPictureInPictureModeChangedListener(@NonNull InterfaceC42819b<C3752v> interfaceC42819b) {
            FragmentActivity.this.addOnPictureInPictureModeChangedListener(interfaceC42819b);
        }

        @Override // p005a3.InterfaceC0151c
        public void addOnTrimMemoryListener(@NonNull InterfaceC42819b<Integer> interfaceC42819b) {
            FragmentActivity.this.addOnTrimMemoryListener(interfaceC42819b);
        }

        @Override // androidx.fragment.app.AbstractC4037v, androidx.fragment.app.AbstractC4031s
        /* renamed from: c */
        public View mo18045c(int i14) {
            return FragmentActivity.this.findViewById(i14);
        }

        @Override // androidx.fragment.app.AbstractC4037v, androidx.fragment.app.AbstractC4031s
        /* renamed from: d */
        public boolean mo18046d() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p224f.InterfaceC26146d
        @NonNull
        public AbstractC26145c getActivityResultRegistry() {
            return FragmentActivity.this.getActivityResultRegistry();
        }

        @Override // androidx.view.InterfaceC4149x
        @NonNull
        public AbstractC4126q getLifecycle() {
            return FragmentActivity.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.view.InterfaceC1528w
        @NonNull
        public C1525t getOnBackPressedDispatcher() {
            return FragmentActivity.this.getOnBackPressedDispatcher();
        }

        @Override // p695w7.InterfaceC78944e
        @NonNull
        public C78942c getSavedStateRegistry() {
            return FragmentActivity.this.getSavedStateRegistry();
        }

        @Override // androidx.view.InterfaceC4101i1
        @NonNull
        public C4098h1 getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.AbstractC4037v
        /* renamed from: i */
        public void mo18054i(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC4037v
        @NonNull
        /* renamed from: k */
        public LayoutInflater mo18056k() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.AbstractC4037v
        /* renamed from: m */
        public boolean mo18057m(@NonNull String str) {
            return C3731a.m16212j(FragmentActivity.this, str);
        }

        @Override // androidx.fragment.app.AbstractC4037v
        /* renamed from: p */
        public void mo18058p() {
            m18059q();
        }

        /* renamed from: q */
        public void m18059q() {
            FragmentActivity.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.AbstractC4037v
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public FragmentActivity mo18055j() {
            return FragmentActivity.this;
        }

        @Override // p423m3.InterfaceC46103x
        public void removeMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0) {
            FragmentActivity.this.removeMenuProvider(interfaceC46022c0);
        }

        @Override // p005a3.InterfaceC0150b
        public void removeOnConfigurationChangedListener(@NonNull InterfaceC42819b<Configuration> interfaceC42819b) {
            FragmentActivity.this.removeOnConfigurationChangedListener(interfaceC42819b);
        }

        @Override // androidx.core.app.InterfaceC3748r
        public void removeOnMultiWindowModeChangedListener(@NonNull InterfaceC42819b<C3740j> interfaceC42819b) {
            FragmentActivity.this.removeOnMultiWindowModeChangedListener(interfaceC42819b);
        }

        @Override // androidx.core.app.InterfaceC3749s
        public void removeOnPictureInPictureModeChangedListener(@NonNull InterfaceC42819b<C3752v> interfaceC42819b) {
            FragmentActivity.this.removeOnPictureInPictureModeChangedListener(interfaceC42819b);
        }

        @Override // p005a3.InterfaceC0151c
        public void removeOnTrimMemoryListener(@NonNull InterfaceC42819b<Integer> interfaceC42819b) {
            FragmentActivity.this.removeOnTrimMemoryListener(interfaceC42819b);
        }
    }

    public FragmentActivity() {
        this.mFragments = C4033t.m18445b(new C3970a());
        this.mFragmentLifecycleRegistry = new C4153z(this);
        this.mStopped = true;
        init();
    }

    /* renamed from: f */
    public static /* synthetic */ Bundle m18051f(FragmentActivity fragmentActivity) {
        fragmentActivity.markFragmentsCreated();
        fragmentActivity.mFragmentLifecycleRegistry.m18803i(AbstractC4126q.a.ON_STOP);
        return new Bundle();
    }

    private void init() {
        getSavedStateRegistry().m247837h(LIFECYCLE_TAG, new C78942c.c() { // from class: androidx.fragment.app.n
            @Override // p695w7.C78942c.c
            public final Bundle saveState() {
                return FragmentActivity.m18051f(this.f22253a);
            }
        });
        addOnConfigurationChangedListener(new InterfaceC42819b() { // from class: androidx.fragment.app.o
            @Override // p397l3.InterfaceC42819b
            public final void accept(Object obj) {
                this.f22257a.mFragments.m18457m();
            }
        });
        addOnNewIntentListener(new InterfaceC42819b() { // from class: androidx.fragment.app.p
            @Override // p397l3.InterfaceC42819b
            public final void accept(Object obj) {
                this.f22274a.mFragments.m18457m();
            }
        });
        addOnContextAvailableListener(new InterfaceC23731b() { // from class: androidx.fragment.app.q
            @Override // p194e.InterfaceC23731b
            public final void onContextAvailable(Context context) {
                this.f22281a.mFragments.m18446a(null);
            }
        });
    }

    private static boolean markState(FragmentManager fragmentManager, AbstractC4126q.b bVar) {
        boolean zMarkState = false;
        for (Fragment fragment : fragmentManager.m18090D0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zMarkState |= markState(fragment.getChildFragmentManager(), bVar);
                }
                C4028q0 c4028q0 = fragment.mViewLifecycleOwner;
                if (c4028q0 != null && c4028q0.getLifecycle().getState().m18755b(AbstractC4126q.b.STARTED)) {
                    fragment.mViewLifecycleOwner.m18434f(bVar);
                    zMarkState = true;
                }
                if (fragment.mLifecycleRegistry.getState().m18755b(AbstractC4126q.b.STARTED)) {
                    fragment.mLifecycleRegistry.m18808n(bVar);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    public final View dispatchFragmentsOnCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.mFragments.m18458n(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                AbstractC86769a.m272408b(this).mo272409a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.m18456l().m18148b0(str, fileDescriptor, printWriter, strArr);
        }
    }

    @NonNull
    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.m18456l();
    }

    @NonNull
    @Deprecated
    public AbstractC86769a getSupportLoaderManager() {
        return AbstractC86769a.m272408b(this);
    }

    public void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), AbstractC4126q.b.CREATED)) {
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i14, int i15, Intent intent) {
        this.mFragments.m18457m();
        super.onActivityResult(i14, i15, intent);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.m18803i(AbstractC4126q.a.ON_CREATE);
        this.mFragments.m18449e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.m18450f();
        this.mFragmentLifecycleRegistry.m18803i(AbstractC4126q.a.ON_DESTROY);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i14, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i14, menuItem)) {
            return true;
        }
        if (i14 == 6) {
            return this.mFragments.m18448d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.m18451g();
        this.mFragmentLifecycleRegistry.m18803i(AbstractC4126q.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i14, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.mFragments.m18457m();
        super.onRequestPermissionsResult(i14, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.m18457m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.m18455k();
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.m18803i(AbstractC4126q.a.ON_RESUME);
        this.mFragments.m18452h();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.m18457m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.m18447c();
        }
        this.mFragments.m18455k();
        this.mFragmentLifecycleRegistry.m18803i(AbstractC4126q.a.ON_START);
        this.mFragments.m18453i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m18457m();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.m18454j();
        this.mFragmentLifecycleRegistry.m18803i(AbstractC4126q.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(AbstractC3754x abstractC3754x) {
        C3731a.m16210h(this, abstractC3754x);
    }

    public void setExitSharedElementCallback(AbstractC3754x abstractC3754x) {
        C3731a.m16211i(this, abstractC3754x);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, @NonNull Intent intent, int i14) {
        startActivityFromFragment(fragment, intent, i14, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(@NonNull Fragment fragment, @NonNull IntentSender intentSender, int i14, Intent intent, int i15, int i16, int i17, Bundle bundle) throws IntentSender.SendIntentException {
        if (i14 == -1) {
            C3731a.m16214l(this, intentSender, i14, intent, i15, i16, i17, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i14, intent, i15, i16, i17, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        C3731a.m16204b(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        C3731a.m16206d(this);
    }

    public void supportStartPostponedEnterTransition() {
        C3731a.m16215m(this);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, @NonNull Intent intent, int i14, Bundle bundle) {
        if (i14 == -1) {
            C3731a.m16213k(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i14, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public FragmentActivity(int i14) {
        super(i14);
        this.mFragments = C4033t.m18445b(new C3970a());
        this.mFragmentLifecycleRegistry = new C4153z(this);
        this.mStopped = true;
        init();
    }

    @Deprecated
    public void onAttachFragment(@NonNull Fragment fragment) {
    }

    @Override // androidx.core.app.C3731a.g
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i14) {
    }
}
