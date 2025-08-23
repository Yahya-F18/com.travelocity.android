package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.core.app.AbstractC3754x;
import androidx.core.app.C3733c;
import androidx.view.AbstractC4088e0;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4103j0;
import androidx.view.C4142v0;
import androidx.view.C4152y0;
import androidx.view.C4153z;
import androidx.view.C90393j1;
import androidx.view.C90394k1;
import androidx.view.C90395a;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p224f.AbstractC26144b;
import p224f.AbstractC26145c;
import p224f.InterfaceC26143a;
import p224f.InterfaceC26146d;
import p255g.AbstractC28646a;
import p423m3.C46097v;
import p434n.InterfaceC53405a;
import p464o4.C56963b;
import p692w4.AbstractC78835a;
import p692w4.C78838d;
import p695w7.C78942c;
import p695w7.C78943d;
import p695w7.InterfaceC78944e;
import p799z4.AbstractC86769a;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC4149x, InterfaceC4101i1, InterfaceC4121o, InterfaceC78944e {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    C3968k mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;

    @NonNull
    FragmentManager mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    C4095g1.c mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    FragmentManager mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC4037v<?> mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    C4153z mLifecycleRegistry;
    AbstractC4126q.b mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<AbstractC3969l> mOnPreAttachedListeners;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final AbstractC3969l mSavedStateAttachListener;
    C78943d mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mTransitioning;
    boolean mUserVisibleHint;
    View mView;
    C4028q0 mViewLifecycleOwner;
    C4103j0<InterfaceC4149x> mViewLifecycleOwnerLiveData;

    @NonNull
    String mWho;

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(@NonNull String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* renamed from: androidx.fragment.app.Fragment$a */
    public class C3958a<I> extends AbstractC26144b<I> {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f21977a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC28646a f21978b;

        public C3958a(AtomicReference atomicReference, AbstractC28646a abstractC28646a) {
            this.f21977a = atomicReference;
            this.f21978b = abstractC28646a;
        }

        @Override // p224f.AbstractC26144b
        /* renamed from: b */
        public void mo18042b(I i14, C3733c c3733c) {
            AbstractC26144b abstractC26144b = (AbstractC26144b) this.f21977a.get();
            if (abstractC26144b == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            abstractC26144b.mo18042b(i14, c3733c);
        }

        @Override // p224f.AbstractC26144b
        /* renamed from: c */
        public void mo18043c() {
            AbstractC26144b abstractC26144b = (AbstractC26144b) this.f21977a.getAndSet(null);
            if (abstractC26144b != null) {
                abstractC26144b.mo18043c();
            }
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$b */
    public class RunnableC3959b implements Runnable {
        public RunnableC3959b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.startPostponedEnterTransition();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$c */
    public class C3960c extends AbstractC3969l {
        public C3960c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.AbstractC3969l
        /* renamed from: a */
        public void mo18044a() {
            Fragment.this.mSavedStateRegistryController.m247842c();
            C4142v0.m18789c(Fragment.this);
            Bundle bundle = Fragment.this.mSavedFragmentState;
            Fragment.this.mSavedStateRegistryController.m247843d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$d */
    public class RunnableC3961d implements Runnable {
        public RunnableC3961d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.callStartTransitionListener(false);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$e */
    public class RunnableC3962e implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4038v0 f21983d;

        public RunnableC3962e(AbstractC4038v0 abstractC4038v0) {
            this.f21983d = abstractC4038v0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21983d.m18489w()) {
                this.f21983d.m18482n();
            }
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$f */
    public class C3963f extends AbstractC4031s {
        public C3963f() {
        }

        @Override // androidx.fragment.app.AbstractC4031s
        /* renamed from: c */
        public View mo18045c(int i14) {
            View view = Fragment.this.mView;
            if (view != null) {
                return view.findViewById(i14);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC4031s
        /* renamed from: d */
        public boolean mo18046d() {
            return Fragment.this.mView != null;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$g */
    public class C3964g implements InterfaceC4139u {
        public C3964g() {
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            View view;
            if (aVar != AbstractC4126q.a.ON_STOP || (view = Fragment.this.mView) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$h */
    public class C3965h implements InterfaceC53405a<Void, AbstractC26145c> {
        public C3965h() {
        }

        @Override // p434n.InterfaceC53405a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC26145c apply(Void r24) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.mHost;
            return obj instanceof InterfaceC26146d ? ((InterfaceC26146d) obj).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$i */
    public class C3966i implements InterfaceC53405a<Void, AbstractC26145c> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC26145c f21988a;

        public C3966i(AbstractC26145c abstractC26145c) {
            this.f21988a = abstractC26145c;
        }

        @Override // p434n.InterfaceC53405a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC26145c apply(Void r14) {
            return this.f21988a;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$j */
    public class C3967j extends AbstractC3969l {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53405a f21990a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f21991b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC28646a f21992c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26143a f21993d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3967j(InterfaceC53405a interfaceC53405a, AtomicReference atomicReference, AbstractC28646a abstractC28646a, InterfaceC26143a interfaceC26143a) {
            super(null);
            this.f21990a = interfaceC53405a;
            this.f21991b = atomicReference;
            this.f21992c = abstractC28646a;
            this.f21993d = interfaceC26143a;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC3969l
        /* renamed from: a */
        public void mo18044a() {
            String strGenerateActivityResultKey = Fragment.this.generateActivityResultKey();
            this.f21991b.set(((AbstractC26145c) this.f21990a.apply(null)).m77491i(strGenerateActivityResultKey, Fragment.this, this.f21992c, this.f21993d));
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$k */
    public static class C3968k {

        /* renamed from: a */
        public View f21995a;

        /* renamed from: b */
        public boolean f21996b;

        /* renamed from: c */
        public int f21997c;

        /* renamed from: d */
        public int f21998d;

        /* renamed from: e */
        public int f21999e;

        /* renamed from: f */
        public int f22000f;

        /* renamed from: g */
        public int f22001g;

        /* renamed from: h */
        public ArrayList<String> f22002h;

        /* renamed from: i */
        public ArrayList<String> f22003i;

        /* renamed from: j */
        public Object f22004j = null;

        /* renamed from: k */
        public Object f22005k;

        /* renamed from: l */
        public Object f22006l;

        /* renamed from: m */
        public Object f22007m;

        /* renamed from: n */
        public Object f22008n;

        /* renamed from: o */
        public Object f22009o;

        /* renamed from: p */
        public Boolean f22010p;

        /* renamed from: q */
        public Boolean f22011q;

        /* renamed from: r */
        public AbstractC3754x f22012r;

        /* renamed from: s */
        public AbstractC3754x f22013s;

        /* renamed from: t */
        public float f22014t;

        /* renamed from: u */
        public View f22015u;

        /* renamed from: v */
        public boolean f22016v;

        public C3968k() {
            Object obj = Fragment.USE_DEFAULT_TRANSITION;
            this.f22005k = obj;
            this.f22006l = null;
            this.f22007m = obj;
            this.f22008n = null;
            this.f22009o = obj;
            this.f22012r = null;
            this.f22013s = null;
            this.f22014t = 1.0f;
            this.f22015u = null;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$l */
    public static abstract class AbstractC3969l {
        public AbstractC3969l() {
        }

        /* renamed from: a */
        public abstract void mo18044a();

        public /* synthetic */ AbstractC3969l(RunnableC3959b runnableC3959b) {
            this();
        }
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new C4008g0();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new RunnableC3959b();
        this.mMaxState = AbstractC4126q.b.RESUMED;
        this.mViewLifecycleOwnerLiveData = new C4103j0<>();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new C3960c();
        initLifecycle();
    }

    /* renamed from: b */
    public static /* synthetic */ void m18038b(Fragment fragment) {
        fragment.mViewLifecycleOwner.m18432d(fragment.mSavedViewRegistryState);
        fragment.mSavedViewRegistryState = null;
    }

    private C3968k ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new C3968k();
        }
        return this.mAnimationInfo;
    }

    private int getMinimumMaxLifecycleState() {
        AbstractC4126q.b bVar = this.mMaxState;
        return (bVar == AbstractC4126q.b.INITIALIZED || this.mParentFragment == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new C4153z(this);
        this.mSavedStateRegistryController = C78943d.m247840a(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        registerOnPreAttachListener(this.mSavedStateAttachListener);
    }

    @NonNull
    @Deprecated
    public static Fragment instantiate(@NonNull Context context, @NonNull String str) {
        return instantiate(context, str, null);
    }

    @NonNull
    private <I, O> AbstractC26144b<I> prepareCallInternal(@NonNull AbstractC28646a<I, O> abstractC28646a, @NonNull InterfaceC53405a<Void, AbstractC26145c> interfaceC53405a, @NonNull InterfaceC26143a<O> interfaceC26143a) {
        if (this.mState <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            registerOnPreAttachListener(new C3967j(interfaceC53405a, atomicReference, abstractC28646a, interfaceC26143a));
            return new C3958a(atomicReference, abstractC28646a);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    private void registerOnPreAttachListener(@NonNull AbstractC3969l abstractC3969l) {
        if (this.mState >= 0) {
            abstractC3969l.mo18044a();
        } else {
            this.mOnPreAttachedListeners.add(abstractC3969l);
        }
    }

    public void callStartTransitionListener(boolean z14) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k != null) {
            c3968k.f22016v = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (fragmentManager = this.mFragmentManager) == null) {
            return;
        }
        AbstractC4038v0 abstractC4038v0M18470u = AbstractC4038v0.m18470u(viewGroup, fragmentManager);
        abstractC4038v0M18470u.m18490x();
        if (z14) {
            this.mHost.getHandler().post(new RunnableC3962e(abstractC4038v0M18470u));
        } else {
            abstractC4038v0M18470u.m18482n();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    @NonNull
    public AbstractC4031s createFragmentContainer() {
        return new C3963f();
    }

    public void dump(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment targetFragment = getTargetFragment(false);
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            AbstractC86769a.m272408b(this).mo272409a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.m18148b0(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Fragment findFragmentByWho(@NonNull String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.m18180p0(str);
    }

    @NonNull
    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final FragmentActivity getActivity() {
        AbstractC4037v<?> abstractC4037v = this.mHost;
        if (abstractC4037v == null) {
            return null;
        }
        return (FragmentActivity) abstractC4037v.getActivity();
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null || (bool = c3968k.f22011q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null || (bool = c3968k.f22010p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        return c3968k.f21995a;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    @NonNull
    public final FragmentManager getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public Context getContext() {
        AbstractC4037v<?> abstractC4037v = this.mHost;
        if (abstractC4037v == null) {
            return null;
        }
        return abstractC4037v.getContext();
    }

    @Override // androidx.view.InterfaceC4121o
    @NonNull
    public AbstractC78835a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C78838d c78838d = new C78838d();
        if (application != null) {
            c78838d.m247561c(C4095g1.a.f22514e, application);
        }
        c78838d.m247561c(C4142v0.f22646a, this);
        c78838d.m247561c(C4142v0.f22647b, this);
        if (getArguments() != null) {
            c78838d.m247561c(C4142v0.f22648c, getArguments());
        }
        return c78838d;
    }

    @Override // androidx.view.InterfaceC4121o
    @NonNull
    public C4095g1.c getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.m18064R0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new C4152y0(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return 0;
        }
        return c3968k.f21997c;
    }

    public Object getEnterTransition() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        return c3968k.f22004j;
    }

    public AbstractC3754x getEnterTransitionCallback() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        return c3968k.f22012r;
    }

    public int getExitAnim() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return 0;
        }
        return c3968k.f21998d;
    }

    public Object getExitTransition() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        return c3968k.f22006l;
    }

    public AbstractC3754x getExitTransitionCallback() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        return c3968k.f22013s;
    }

    public View getFocusedView() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        return c3968k.f22015u;
    }

    @Deprecated
    public final FragmentManager getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC4037v<?> abstractC4037v = this.mHost;
        if (abstractC4037v == null) {
            return null;
        }
        return abstractC4037v.mo18055j();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @NonNull
    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.view.InterfaceC4149x
    @NonNull
    public AbstractC4126q getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @NonNull
    @Deprecated
    public AbstractC86769a getLoaderManager() {
        return AbstractC86769a.m272408b(this);
    }

    public int getNextTransition() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return 0;
        }
        return c3968k.f22001g;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    @NonNull
    public final FragmentManager getParentFragmentManager() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public boolean getPopDirection() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return false;
        }
        return c3968k.f21996b;
    }

    public int getPopEnterAnim() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return 0;
        }
        return c3968k.f21999e;
    }

    public int getPopExitAnim() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return 0;
        }
        return c3968k.f22000f;
    }

    public float getPostOnViewCreatedAlpha() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return 1.0f;
        }
        return c3968k.f22014t;
    }

    public Object getReenterTransition() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        Object obj = c3968k.f22007m;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    @NonNull
    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        C56963b.m177596h(this);
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        Object obj = c3968k.f22005k;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p695w7.InterfaceC78944e
    @NonNull
    public final C78942c getSavedStateRegistry() {
        return this.mSavedStateRegistryController.getSavedStateRegistry();
    }

    public Object getSharedElementEnterTransition() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        return c3968k.f22008n;
    }

    public Object getSharedElementReturnTransition() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return null;
        }
        Object obj = c3968k.f22009o;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    @NonNull
    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        C3968k c3968k = this.mAnimationInfo;
        return (c3968k == null || (arrayList = c3968k.f22002h) == null) ? new ArrayList<>() : arrayList;
    }

    @NonNull
    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        C3968k c3968k = this.mAnimationInfo;
        return (c3968k == null || (arrayList = c3968k.f22003i) == null) ? new ArrayList<>() : arrayList;
    }

    @NonNull
    public final String getString(int i14) {
        return getResources().getString(i14);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return getTargetFragment(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        C56963b.m177597i(this);
        return this.mTargetRequestCode;
    }

    @NonNull
    public final CharSequence getText(int i14) {
        return getResources().getText(i14);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    @NonNull
    public InterfaceC4149x getViewLifecycleOwner() {
        C4028q0 c4028q0 = this.mViewLifecycleOwner;
        if (c4028q0 != null) {
            return c4028q0;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner for " + this + " when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    @NonNull
    public AbstractC4088e0<InterfaceC4149x> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.view.InterfaceC4101i1
    @NonNull
    public C4098h1 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (getMinimumMaxLifecycleState() != AbstractC4126q.b.INITIALIZED.ordinal()) {
            return this.mFragmentManager.m18116M0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        initLifecycle();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new C4008g0();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        return fragmentManager != null && fragmentManager.m18135U0(this.mParentFragment);
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        return fragmentManager == null || fragmentManager.m18137V0(this.mParentFragment);
    }

    public boolean isPostponed() {
        C3968k c3968k = this.mAnimationInfo;
        if (c3968k == null) {
            return false;
        }
        return c3968k.f22016v;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.m18143Y0();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.m18153d1();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i14, int i15, Intent intent) {
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i14 + " resultCode: " + i15 + " data: " + intent);
        }
    }

    public void onAttach(@NonNull Context context) {
        this.mCalled = true;
        AbstractC4037v<?> abstractC4037v = this.mHost;
        Activity activityM18459e = abstractC4037v == null ? null : abstractC4037v.getActivity();
        if (activityM18459e != null) {
            this.mCalled = false;
            onAttach(activityM18459e);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(@NonNull MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        if (this.mChildFragmentManager.m18141X0(1)) {
            return;
        }
        this.mChildFragmentManager.m18098G();
    }

    public Animation onCreateAnimation(int i14, boolean z14, int i15) {
        return null;
    }

    public Animator onCreateAnimator(int i14, boolean z14, int i15) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(@NonNull ContextMenu contextMenu, @NonNull View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i14 = this.mContentLayoutId;
        if (i14 != 0) {
            return layoutInflater.inflate(i14, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    @NonNull
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onInflate(@NonNull Context context, @NonNull AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        AbstractC4037v<?> abstractC4037v = this.mHost;
        Activity activityM18459e = abstractC4037v == null ? null : abstractC4037v.getActivity();
        if (activityM18459e != null) {
            this.mCalled = false;
            onInflate(activityM18459e, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    @Deprecated
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        return false;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.m18153d1();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            restoreViewState();
            this.mChildFragmentManager.m18086C();
        } else {
            throw new C4042x0("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    public void performAttach() {
        Iterator<AbstractC3969l> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().mo18044a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.m18179p(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.getContext());
        if (this.mCalled) {
            this.mFragmentManager.m18115M(this);
            this.mChildFragmentManager.m18089D();
        } else {
            throw new C4042x0("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    public void performConfigurationChanged(@NonNull Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(@NonNull MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m18095F(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.m18153d1();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.mo18743a(new C3964g());
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.m18803i(AbstractC4126q.a.ON_CREATE);
            return;
        }
        throw new C4042x0("Fragment " + this + " did not call through to super.onCreate()");
    }

    public boolean performCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        boolean z14 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z14 = true;
        }
        return this.mChildFragmentManager.m18101H(menu, menuInflater) | z14;
    }

    public void performCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.m18153d1();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C4028q0(this, getViewModelStore(), new Runnable() { // from class: androidx.fragment.app.m
            @Override // java.lang.Runnable
            public final void run() {
                Fragment.m18038b(this.f22224d);
            }
        });
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.m18431c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.m18430b();
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        C90393j1.m18708b(this.mView, this.mViewLifecycleOwner);
        C90394k1.m18713b(this.mView, this.mViewLifecycleOwner);
        C90395a.m22834b(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.mo18675p(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.m18104I();
        this.mLifecycleRegistry.m18803i(AbstractC4126q.a.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            return;
        }
        throw new C4042x0("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public void performDestroyView() {
        this.mChildFragmentManager.m18107J();
        if (this.mView != null && this.mViewLifecycleOwner.getLifecycle().getState().m18755b(AbstractC4126q.b.CREATED)) {
            this.mViewLifecycleOwner.m18429a(AbstractC4126q.a.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            AbstractC86769a.m272408b(this).mo272411d();
            this.mPerformedCreateView = false;
        } else {
            throw new C4042x0("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled) {
            if (this.mChildFragmentManager.m18128Q0()) {
                return;
            }
            this.mChildFragmentManager.m18104I();
            this.mChildFragmentManager = new C4008g0();
            return;
        }
        throw new C4042x0("Fragment " + this + " did not call through to super.onDetach()");
    }

    @NonNull
    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z14) {
        onMultiWindowModeChanged(z14);
    }

    public boolean performOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m18121O(menuItem);
    }

    public void performOptionsMenuClosed(@NonNull Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.m18124P(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.m18129R();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m18429a(AbstractC4126q.a.ON_PAUSE);
        }
        this.mLifecycleRegistry.m18803i(AbstractC4126q.a.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (this.mCalled) {
            return;
        }
        throw new C4042x0("Fragment " + this + " did not call through to super.onPause()");
    }

    public void performPictureInPictureModeChanged(boolean z14) {
        onPictureInPictureModeChanged(z14);
    }

    public boolean performPrepareOptionsMenu(@NonNull Menu menu) {
        boolean z14 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z14 = true;
        }
        return this.mChildFragmentManager.m18132T(menu) | z14;
    }

    public void performPrimaryNavigationFragmentChanged() {
        boolean zM18139W0 = this.mFragmentManager.m18139W0(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zM18139W0) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zM18139W0);
            onPrimaryNavigationFragmentChanged(zM18139W0);
            this.mChildFragmentManager.m18134U();
        }
    }

    public void performResume() {
        this.mChildFragmentManager.m18153d1();
        this.mChildFragmentManager.m18156f0(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new C4042x0("Fragment " + this + " did not call through to super.onResume()");
        }
        C4153z c4153z = this.mLifecycleRegistry;
        AbstractC4126q.a aVar = AbstractC4126q.a.ON_RESUME;
        c4153z.m18803i(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m18429a(aVar);
        }
        this.mChildFragmentManager.m18136V();
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.m18153d1();
        this.mChildFragmentManager.m18156f0(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new C4042x0("Fragment " + this + " did not call through to super.onStart()");
        }
        C4153z c4153z = this.mLifecycleRegistry;
        AbstractC4126q.a aVar = AbstractC4126q.a.ON_START;
        c4153z.m18803i(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m18429a(aVar);
        }
        this.mChildFragmentManager.m18138W();
    }

    public void performStop() {
        this.mChildFragmentManager.m18142Y();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m18429a(AbstractC4126q.a.ON_STOP);
        }
        this.mLifecycleRegistry.m18803i(AbstractC4126q.a.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (this.mCalled) {
            return;
        }
        throw new C4042x0("Fragment " + this + " did not call through to super.onStop()");
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.m18144Z();
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f22016v = true;
    }

    @NonNull
    public final <I, O> AbstractC26144b<I> registerForActivityResult(@NonNull AbstractC28646a<I, O> abstractC28646a, @NonNull InterfaceC26143a<O> interfaceC26143a) {
        return prepareCallInternal(abstractC28646a, new C3965h(), interfaceC26143a);
    }

    public void registerForContextMenu(@NonNull View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(@NonNull String[] strArr, int i14) {
        if (this.mHost != null) {
            getParentFragmentManager().m18145Z0(this, strArr, i14);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @NonNull
    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @NonNull
    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    @NonNull
    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @NonNull
    @Deprecated
    public final FragmentManager requireFragmentManager() {
        return getParentFragmentManager();
    }

    @NonNull
    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a host.");
    }

    @NonNull
    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException("Fragment " + this + " is not attached to any Fragment or host");
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    @NonNull
    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.m18203x1(bundle);
        this.mChildFragmentManager.m18098G();
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (this.mCalled) {
            if (this.mView != null) {
                this.mViewLifecycleOwner.m18429a(AbstractC4126q.a.ON_CREATE);
            }
        } else {
            throw new C4042x0("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z14) {
        ensureAnimationInfo().f22011q = Boolean.valueOf(z14);
    }

    public void setAllowReturnTransitionOverlap(boolean z14) {
        ensureAnimationInfo().f22010p = Boolean.valueOf(z14);
    }

    public void setAnimations(int i14, int i15, int i16, int i17) {
        if (this.mAnimationInfo == null && i14 == 0 && i15 == 0 && i16 == 0 && i17 == 0) {
            return;
        }
        ensureAnimationInfo().f21997c = i14;
        ensureAnimationInfo().f21998d = i15;
        ensureAnimationInfo().f21999e = i16;
        ensureAnimationInfo().f22000f = i17;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(AbstractC3754x abstractC3754x) {
        ensureAnimationInfo().f22012r = abstractC3754x;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().f22004j = obj;
    }

    public void setExitSharedElementCallback(AbstractC3754x abstractC3754x) {
        ensureAnimationInfo().f22013s = abstractC3754x;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().f22006l = obj;
    }

    public void setFocusedView(View view) {
        ensureAnimationInfo().f22015u = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z14) {
        if (this.mHasMenu != z14) {
            this.mHasMenu = z14;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.mo18058p();
        }
    }

    public void setInitialSavedState(SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (savedState == null || (bundle = savedState.f21976d) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z14) {
        if (this.mMenuVisible != z14) {
            this.mMenuVisible = z14;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.mo18058p();
            }
        }
    }

    public void setNextTransition(int i14) {
        if (this.mAnimationInfo == null && i14 == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.f22001g = i14;
    }

    public void setPopDirection(boolean z14) {
        if (this.mAnimationInfo == null) {
            return;
        }
        ensureAnimationInfo().f21996b = z14;
    }

    public void setPostOnViewCreatedAlpha(float f14) {
        ensureAnimationInfo().f22014t = f14;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().f22007m = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z14) {
        C56963b.m177599k(this);
        this.mRetainInstance = z14;
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z14) {
            fragmentManager.m18173n(this);
        } else {
            fragmentManager.m18191t1(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().f22005k = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().f22008n = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        ensureAnimationInfo();
        C3968k c3968k = this.mAnimationInfo;
        c3968k.f22002h = arrayList;
        c3968k.f22003i = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().f22009o = obj;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i14) {
        if (fragment != null) {
            C56963b.m177600l(this, fragment, i14);
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        FragmentManager fragmentManager2 = fragment != null ? fragment.mFragmentManager : null;
        if (fragmentManager != null && fragmentManager2 != null && fragmentManager != fragmentManager2) {
            throw new IllegalArgumentException("Fragment " + fragment + " must share the same FragmentManager to be set as a target fragment");
        }
        for (Fragment targetFragment = fragment; targetFragment != null; targetFragment = targetFragment.getTargetFragment(false)) {
            if (targetFragment.equals(this)) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i14;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z14) {
        C56963b.m177601m(this, z14);
        if (!this.mUserVisibleHint && z14 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            FragmentManager fragmentManager = this.mFragmentManager;
            fragmentManager.m18157f1(fragmentManager.m18080A(this));
        }
        this.mUserVisibleHint = z14;
        this.mDeferStart = this.mState < 5 && !z14;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z14);
        }
    }

    public boolean shouldShowRequestPermissionRationale(@NonNull String str) {
        AbstractC4037v<?> abstractC4037v = this.mHost;
        if (abstractC4037v != null) {
            return abstractC4037v.mo18057m(str);
        }
        return false;
    }

    public void startActivity(@NonNull Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i14) {
        startActivityForResult(intent, i14, null);
    }

    @Deprecated
    public void startIntentSenderForResult(@NonNull IntentSender intentSender, int i14, Intent intent, int i15, int i16, int i17, Bundle bundle) throws IntentSender.SendIntentException {
        Bundle bundle2;
        if (this.mHost == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        if (FragmentManager.m18064R0(2)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Fragment ");
            sb4.append(this);
            sb4.append(" received the following in startIntentSenderForResult() requestCode: ");
            sb4.append(i14);
            sb4.append(" IntentSender: ");
            sb4.append(intentSender);
            sb4.append(" fillInIntent: ");
            sb4.append(intent);
            sb4.append(" options: ");
            bundle2 = bundle;
            sb4.append(bundle2);
            Log.v("FragmentManager", sb4.toString());
        } else {
            bundle2 = bundle;
        }
        getParentFragmentManager().m18149b1(this, intentSender, i14, intent, i15, i16, i17, bundle2);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !ensureAnimationInfo().f22016v) {
            return;
        }
        if (this.mHost == null) {
            ensureAnimationInfo().f22016v = false;
        } else if (Looper.myLooper() != this.mHost.getHandler().getLooper()) {
            this.mHost.getHandler().postAtFrontOfQueue(new RunnableC3961d());
        } else {
            callStartTransitionListener(true);
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder(128);
        sb4.append(getClass().getSimpleName());
        sb4.append("{");
        sb4.append(Integer.toHexString(System.identityHashCode(this)));
        sb4.append("}");
        sb4.append(" (");
        sb4.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb4.append(" id=0x");
            sb4.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb4.append(" tag=");
            sb4.append(this.mTag);
        }
        sb4.append(")");
        return sb4.toString();
    }

    public void unregisterForContextMenu(@NonNull View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new C3957a();

        /* renamed from: d */
        public final Bundle f21976d;

        /* renamed from: androidx.fragment.app.Fragment$SavedState$a */
        public class C3957a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Bundle bundle) {
            this.f21976d = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            parcel.writeBundle(this.f21976d);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f21976d = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    private Fragment getTargetFragment(boolean z14) {
        String str;
        if (z14) {
            C56963b.m177598j(this);
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return fragmentManager.m18166k0(str);
    }

    @NonNull
    @Deprecated
    public static Fragment instantiate(@NonNull Context context, @NonNull String str, Bundle bundle) throws IllegalAccessException, java.lang.InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Fragment fragmentNewInstance = C4035u.loadFragmentClass(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragmentNewInstance;
            }
            bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
            fragmentNewInstance.setArguments(bundle);
            return fragmentNewInstance;
        } catch (IllegalAccessException e14) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e14);
        } catch (java.lang.InstantiationException e15) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e15);
        } catch (NoSuchMethodException e16) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e16);
        } catch (InvocationTargetException e17) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e17);
        }
    }

    @NonNull
    public final String getString(int i14, Object... objArr) {
        return getResources().getString(i14, objArr);
    }

    public final void postponeEnterTransition(long j14, @NonNull TimeUnit timeUnit) {
        ensureAnimationInfo().f22016v = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            this.mPostponedHandler = fragmentManager.m18093E0().getHandler();
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j14));
    }

    @NonNull
    public final <I, O> AbstractC26144b<I> registerForActivityResult(@NonNull AbstractC28646a<I, O> abstractC28646a, @NonNull AbstractC26145c abstractC26145c, @NonNull InterfaceC26143a<O> interfaceC26143a) {
        return prepareCallInternal(abstractC28646a, new C3966i(abstractC26145c), interfaceC26143a);
    }

    public void startActivity(@NonNull Intent intent, Bundle bundle) {
        AbstractC4037v<?> abstractC4037v = this.mHost;
        if (abstractC4037v != null) {
            abstractC4037v.m18464n(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i14, Bundle bundle) {
        if (this.mHost != null) {
            getParentFragmentManager().m18147a1(this, intent, i14, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @NonNull
    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC4037v<?> abstractC4037v = this.mHost;
        if (abstractC4037v != null) {
            LayoutInflater layoutInflaterMo18056k = abstractC4037v.mo18056k();
            C46097v.m145455a(layoutInflaterMo18056k, this.mChildFragmentManager.m18096F0());
            return layoutInflaterMo18056k;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(@NonNull Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(@NonNull Activity activity, @NonNull AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    private void restoreViewState() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle = this.mSavedFragmentState;
            restoreViewState(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
    }

    public Fragment(int i14) {
        this();
        this.mContentLayoutId = i14;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    @Deprecated
    public void onAttachFragment(@NonNull Fragment fragment) {
    }

    public void onHiddenChanged(boolean z14) {
    }

    public void onMultiWindowModeChanged(boolean z14) {
    }

    @Deprecated
    public void onOptionsMenuClosed(@NonNull Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z14) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(@NonNull Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z14) {
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }

    @Deprecated
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
    }

    public void onViewCreated(@NonNull View view, Bundle bundle) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i14, @NonNull String[] strArr, @NonNull int[] iArr) {
    }
}
