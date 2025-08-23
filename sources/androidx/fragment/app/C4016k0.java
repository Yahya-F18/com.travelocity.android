package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.fragment.C3954R;
import androidx.fragment.app.AbstractC4038v0;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4101i1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import p423m3.C46023c1;
import p464o4.C56963b;

/* compiled from: FragmentStateManager.java */
/* renamed from: androidx.fragment.app.k0 */
/* loaded from: classes.dex */
public class C4016k0 {

    /* renamed from: a */
    public final C4045z f22206a;

    /* renamed from: b */
    public final C4018l0 f22207b;

    /* renamed from: c */
    @NonNull
    public final Fragment f22208c;

    /* renamed from: d */
    public boolean f22209d = false;

    /* renamed from: e */
    public int f22210e = -1;

    /* compiled from: FragmentStateManager.java */
    /* renamed from: androidx.fragment.app.k0$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22213a;

        static {
            int[] iArr = new int[AbstractC4126q.b.values().length];
            f22213a = iArr;
            try {
                iArr[AbstractC4126q.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22213a[AbstractC4126q.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22213a[AbstractC4126q.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22213a[AbstractC4126q.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C4016k0(@NonNull C4045z c4045z, @NonNull C4018l0 c4018l0, @NonNull Fragment fragment) {
        this.f22206a = c4045z;
        this.f22207b = c4018l0;
        this.f22208c = fragment;
    }

    /* renamed from: a */
    public void m18328a() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f22208c);
        }
        Bundle bundle = this.f22208c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f22208c.performActivityCreated(bundle2);
        this.f22206a.m18526a(this.f22208c, bundle2, false);
    }

    /* renamed from: b */
    public void m18329b() {
        Fragment fragmentM18078r0 = FragmentManager.m18078r0(this.f22208c.mContainer);
        Fragment parentFragment = this.f22208c.getParentFragment();
        if (fragmentM18078r0 != null && !fragmentM18078r0.equals(parentFragment)) {
            Fragment fragment = this.f22208c;
            C56963b.m177603o(fragment, fragmentM18078r0, fragment.mContainerId);
        }
        int iM18362j = this.f22207b.m18362j(this.f22208c);
        Fragment fragment2 = this.f22208c;
        fragment2.mContainer.addView(fragment2.mView, iM18362j);
    }

    /* renamed from: c */
    public void m18330c() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f22208c);
        }
        Fragment fragment = this.f22208c;
        Fragment fragment2 = fragment.mTarget;
        C4016k0 c4016k0M18366n = null;
        if (fragment2 != null) {
            C4016k0 c4016k0M18366n2 = this.f22207b.m18366n(fragment2.mWho);
            if (c4016k0M18366n2 == null) {
                throw new IllegalStateException("Fragment " + this.f22208c + " declared target fragment " + this.f22208c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f22208c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            c4016k0M18366n = c4016k0M18366n2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (c4016k0M18366n = this.f22207b.m18366n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f22208c + " declared target fragment " + this.f22208c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (c4016k0M18366n != null) {
            c4016k0M18366n.m18340m();
        }
        Fragment fragment4 = this.f22208c;
        fragment4.mHost = fragment4.mFragmentManager.m18093E0();
        Fragment fragment5 = this.f22208c;
        fragment5.mParentFragment = fragment5.mFragmentManager.m18102H0();
        this.f22206a.m18532g(this.f22208c, false);
        this.f22208c.performAttach();
        this.f22206a.m18527b(this.f22208c, false);
    }

    /* renamed from: d */
    public int m18331d() {
        Fragment fragment = this.f22208c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f22210e;
        int i14 = b.f22213a[fragment.mMaxState.ordinal()];
        if (i14 != 1) {
            iMin = i14 != 2 ? i14 != 3 ? i14 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment2 = this.f22208c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f22210e, 2);
                View view = this.f22208c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f22210e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f22208c;
        if (fragment3.mInDynamicContainer && fragment3.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f22208c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.f22208c;
        ViewGroup viewGroup = fragment4.mContainer;
        AbstractC4038v0.d.a aVarM18487s = viewGroup != null ? AbstractC4038v0.m18470u(viewGroup, fragment4.getParentFragmentManager()).m18487s(this) : null;
        if (aVarM18487s == AbstractC4038v0.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarM18487s == AbstractC4038v0.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.f22208c;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.f22208c;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f22208c.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f22208c);
        }
        return iMin;
    }

    /* renamed from: e */
    public void m18332e() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f22208c);
        }
        Bundle bundle = this.f22208c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f22208c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f22206a.m18533h(fragment, bundle2, false);
            this.f22208c.performCreate(bundle2);
            this.f22206a.m18528c(this.f22208c, bundle2, false);
        }
    }

    /* renamed from: f */
    public void m18333f() throws Resources.NotFoundException {
        String resourceName;
        if (this.f22208c.mFromLayout) {
            return;
        }
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f22208c);
        }
        Bundle bundle = this.f22208c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f22208c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f22208c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i14 = fragment.mContainerId;
            if (i14 != 0) {
                if (i14 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f22208c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.m18205y0().mo18045c(this.f22208c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f22208c;
                    if (!fragment2.mRestored && !fragment2.mInDynamicContainer) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f22208c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f22208c.mContainerId) + " (" + resourceName + ") for fragment " + this.f22208c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C56963b.m177602n(this.f22208c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f22208c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f22208c.mView != null) {
            if (FragmentManager.m18064R0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f22208c);
            }
            this.f22208c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f22208c;
            fragment4.mView.setTag(C3954R.id.fragment_container_view_tag, fragment4);
            if (viewGroup != null) {
                m18329b();
            }
            Fragment fragment5 = this.f22208c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (this.f22208c.mView.isAttachedToWindow()) {
                C46023c1.m145015k0(this.f22208c.mView);
            } else {
                View view = this.f22208c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f22208c.performViewCreated();
            C4045z c4045z = this.f22206a;
            Fragment fragment6 = this.f22208c;
            c4045z.m18538m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f22208c.mView.getVisibility();
            this.f22208c.setPostOnViewCreatedAlpha(this.f22208c.mView.getAlpha());
            Fragment fragment7 = this.f22208c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f22208c.setFocusedView(viewFindFocus);
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f22208c);
                    }
                }
                this.f22208c.mView.setAlpha(0.0f);
            }
        }
        this.f22208c.mState = 2;
    }

    /* renamed from: g */
    public void m18334g() {
        Fragment fragmentM18358f;
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f22208c);
        }
        Fragment fragment = this.f22208c;
        boolean zIsChangingConfigurations = true;
        boolean z14 = fragment.mRemoving && !fragment.isInBackStack();
        if (z14) {
            Fragment fragment2 = this.f22208c;
            if (!fragment2.mBeingSaved) {
                this.f22207b.m18352B(fragment2.mWho, null);
            }
        }
        if (!z14 && !this.f22207b.m18368p().m18316A3(this.f22208c)) {
            String str = this.f22208c.mTargetWho;
            if (str != null && (fragmentM18358f = this.f22207b.m18358f(str)) != null && fragmentM18358f.mRetainInstance) {
                this.f22208c.mTarget = fragmentM18358f;
            }
            this.f22208c.mState = 0;
            return;
        }
        AbstractC4037v<?> abstractC4037v = this.f22208c.mHost;
        if (abstractC4037v instanceof InterfaceC4101i1) {
            zIsChangingConfigurations = this.f22207b.m18368p().m18325x3();
        } else if (abstractC4037v.getContext() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC4037v.getContext()).isChangingConfigurations();
        }
        if ((z14 && !this.f22208c.mBeingSaved) || zIsChangingConfigurations) {
            this.f22207b.m18368p().m18318p3(this.f22208c, false);
        }
        this.f22208c.performDestroy();
        this.f22206a.m18529d(this.f22208c, false);
        for (C4016k0 c4016k0 : this.f22207b.m18363k()) {
            if (c4016k0 != null) {
                Fragment fragmentM18338k = c4016k0.m18338k();
                if (this.f22208c.mWho.equals(fragmentM18338k.mTargetWho)) {
                    fragmentM18338k.mTarget = this.f22208c;
                    fragmentM18338k.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f22208c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f22207b.m18358f(str2);
        }
        this.f22207b.m18371s(this);
    }

    /* renamed from: h */
    public void m18335h() {
        View view;
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f22208c);
        }
        Fragment fragment = this.f22208c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f22208c.performDestroyView();
        this.f22206a.m18539n(this.f22208c, false);
        Fragment fragment2 = this.f22208c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.mo18675p(null);
        this.f22208c.mInLayout = false;
    }

    /* renamed from: i */
    public void m18336i() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f22208c);
        }
        this.f22208c.performDetach();
        this.f22206a.m18530e(this.f22208c, false);
        Fragment fragment = this.f22208c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f22207b.m18368p().m18316A3(this.f22208c)) {
            return;
        }
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f22208c);
        }
        this.f22208c.initState();
    }

    /* renamed from: j */
    public void m18337j() {
        Fragment fragment = this.f22208c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.m18064R0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f22208c);
            }
            Bundle bundle = this.f22208c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f22208c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f22208c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f22208c;
                fragment3.mView.setTag(C3954R.id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f22208c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f22208c.performViewCreated();
                C4045z c4045z = this.f22206a;
                Fragment fragment5 = this.f22208c;
                c4045z.m18538m(fragment5, fragment5.mView, bundle2, false);
                this.f22208c.mState = 2;
            }
        }
    }

    @NonNull
    /* renamed from: k */
    public Fragment m18338k() {
        return this.f22208c;
    }

    /* renamed from: l */
    public final boolean m18339l(@NonNull View view) {
        if (view == this.f22208c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f22208c.mView) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public void m18340m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f22209d) {
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m18338k());
                return;
            }
            return;
        }
        try {
            this.f22209d = true;
            boolean z14 = false;
            while (true) {
                int iM18331d = m18331d();
                Fragment fragment = this.f22208c;
                int i14 = fragment.mState;
                if (iM18331d == i14) {
                    if (!z14 && i14 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f22208c.mBeingSaved) {
                        if (FragmentManager.m18064R0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f22208c);
                        }
                        this.f22207b.m18368p().m18318p3(this.f22208c, true);
                        this.f22207b.m18371s(this);
                        if (FragmentManager.m18064R0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f22208c);
                        }
                        this.f22208c.initState();
                    }
                    Fragment fragment2 = this.f22208c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            AbstractC4038v0 abstractC4038v0M18470u = AbstractC4038v0.m18470u(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f22208c.mHidden) {
                                abstractC4038v0M18470u.m18479k(this);
                            } else {
                                abstractC4038v0M18470u.m18481m(this);
                            }
                        }
                        Fragment fragment3 = this.f22208c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.m18125P0(fragment3);
                        }
                        Fragment fragment4 = this.f22208c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f22208c.mChildFragmentManager.m18118N();
                    }
                    this.f22209d = false;
                    return;
                }
                if (iM18331d <= i14) {
                    switch (i14 - 1) {
                        case -1:
                            m18336i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f22207b.m18369q(fragment.mWho) == null) {
                                this.f22207b.m18352B(this.f22208c.mWho, m18345r());
                            }
                            m18334g();
                            break;
                        case 1:
                            m18335h();
                            this.f22208c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.m18064R0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f22208c);
                            }
                            Fragment fragment5 = this.f22208c;
                            if (fragment5.mBeingSaved) {
                                this.f22207b.m18352B(fragment5.mWho, m18345r());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                m18346s();
                            }
                            Fragment fragment6 = this.f22208c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                AbstractC4038v0.m18470u(viewGroup2, fragment6.getParentFragmentManager()).m18480l(this);
                            }
                            this.f22208c.mState = 3;
                            break;
                        case 4:
                            m18349v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            m18341n();
                            break;
                    }
                } else {
                    switch (i14 + 1) {
                        case 0:
                            m18330c();
                            break;
                        case 1:
                            m18332e();
                            break;
                        case 2:
                            m18337j();
                            m18333f();
                            break;
                        case 3:
                            m18328a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                AbstractC4038v0.m18470u(viewGroup3, fragment.getParentFragmentManager()).m18478j(AbstractC4038v0.d.b.m18517i(this.f22208c.mView.getVisibility()), this);
                            }
                            this.f22208c.mState = 4;
                            break;
                        case 5:
                            m18348u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            m18343p();
                            break;
                    }
                }
                z14 = true;
            }
        } catch (Throwable th4) {
            this.f22209d = false;
            throw th4;
        }
    }

    /* renamed from: n */
    public void m18341n() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f22208c);
        }
        this.f22208c.performPause();
        this.f22206a.m18531f(this.f22208c, false);
    }

    /* renamed from: o */
    public void m18342o(@NonNull ClassLoader classLoader) {
        Bundle bundle = this.f22208c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f22208c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f22208c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f22208c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f22208c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.f22208c.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                Fragment fragment3 = this.f22208c;
                fragment3.mTargetWho = fragmentState.f22119p;
                fragment3.mTargetRequestCode = fragmentState.f22120q;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f22208c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = fragmentState.f22121r;
                }
            }
            Fragment fragment4 = this.f22208c;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e14) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + m18338k(), e14);
        }
    }

    /* renamed from: p */
    public void m18343p() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f22208c);
        }
        View focusedView = this.f22208c.getFocusedView();
        if (focusedView != null && m18339l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (FragmentManager.m18064R0(2)) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("requestFocus: Restoring focused view ");
                sb4.append(focusedView);
                sb4.append(" ");
                sb4.append(zRequestFocus ? "succeeded" : "failed");
                sb4.append(" on Fragment ");
                sb4.append(this.f22208c);
                sb4.append(" resulting in focused view ");
                sb4.append(this.f22208c.mView.findFocus());
                Log.v("FragmentManager", sb4.toString());
            }
        }
        this.f22208c.setFocusedView(null);
        this.f22208c.performResume();
        this.f22206a.m18534i(this.f22208c, false);
        this.f22207b.m18352B(this.f22208c.mWho, null);
        Fragment fragment = this.f22208c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* renamed from: q */
    public Fragment.SavedState m18344q() {
        if (this.f22208c.mState > -1) {
            return new Fragment.SavedState(m18345r());
        }
        return null;
    }

    @NonNull
    /* renamed from: r */
    public Bundle m18345r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f22208c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.f22208c));
        if (this.f22208c.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.f22208c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f22206a.m18535j(this.f22208c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f22208c.mSavedStateRegistryController.m247844e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM18208z1 = this.f22208c.mChildFragmentManager.m18208z1();
            if (!bundleM18208z1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM18208z1);
            }
            if (this.f22208c.mView != null) {
                m18346s();
            }
            SparseArray<Parcelable> sparseArray = this.f22208c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f22208c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f22208c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle(Condition.JSON_PROPERTY_ARGUMENTS, bundle6);
        }
        return bundle2;
    }

    /* renamed from: s */
    public void m18346s() {
        if (this.f22208c.mView == null) {
            return;
        }
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f22208c + " with view " + this.f22208c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f22208c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f22208c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f22208c.mViewLifecycleOwner.m18433e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f22208c.mSavedViewRegistryState = bundle;
    }

    /* renamed from: t */
    public void m18347t(int i14) {
        this.f22210e = i14;
    }

    /* renamed from: u */
    public void m18348u() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f22208c);
        }
        this.f22208c.performStart();
        this.f22206a.m18536k(this.f22208c, false);
    }

    /* renamed from: v */
    public void m18349v() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f22208c);
        }
        this.f22208c.performStop();
        this.f22206a.m18537l(this.f22208c, false);
    }

    public C4016k0(@NonNull C4045z c4045z, @NonNull C4018l0 c4018l0, @NonNull ClassLoader classLoader, @NonNull C4035u c4035u, @NonNull Bundle bundle) {
        this.f22206a = c4045z;
        this.f22207b = c4018l0;
        Fragment fragmentM18234a = ((FragmentState) bundle.getParcelable("state")).m18234a(c4035u, classLoader);
        this.f22208c = fragmentM18234a;
        fragmentM18234a.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle(Condition.JSON_PROPERTY_ARGUMENTS);
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentM18234a.setArguments(bundle2);
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentM18234a);
        }
    }

    /* compiled from: FragmentStateManager.java */
    /* renamed from: androidx.fragment.app.k0$a */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: d */
        public final /* synthetic */ View f22211d;

        public a(View view) {
            this.f22211d = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f22211d.removeOnAttachStateChangeListener(this);
            C46023c1.m145015k0(this.f22211d);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public C4016k0(@NonNull C4045z c4045z, @NonNull C4018l0 c4018l0, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        this.f22206a = c4045z;
        this.f22207b = c4018l0;
        this.f22208c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle(Condition.JSON_PROPERTY_ARGUMENTS);
    }
}
