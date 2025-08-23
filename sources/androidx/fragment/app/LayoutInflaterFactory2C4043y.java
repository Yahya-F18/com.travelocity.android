package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.C3954R;
import p464o4.C56963b;

/* compiled from: FragmentLayoutInflaterFactory.java */
/* renamed from: androidx.fragment.app.y */
/* loaded from: classes.dex */
public class LayoutInflaterFactory2C4043y implements LayoutInflater.Factory2 {

    /* renamed from: d */
    public final FragmentManager f22352d;

    public LayoutInflaterFactory2C4043y(FragmentManager fragmentManager) {
        this.f22352d = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        C4016k0 c4016k0M18080A;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f22352d);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3954R.styleable.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(C3954R.styleable.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C3954R.styleable.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(C3954R.styleable.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !C4035u.isFragmentClass(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id4 = view != null ? view.getId() : 0;
        if (id4 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM18174n0 = resourceId != -1 ? this.f22352d.m18174n0(resourceId) : null;
        if (fragmentM18174n0 == null && string != null) {
            fragmentM18174n0 = this.f22352d.m18177o0(string);
        }
        if (fragmentM18174n0 == null && id4 != -1) {
            fragmentM18174n0 = this.f22352d.m18174n0(id4);
        }
        if (fragmentM18174n0 == null) {
            fragmentM18174n0 = this.f22352d.m18084B0().instantiate(context.getClassLoader(), attributeValue);
            fragmentM18174n0.mFromLayout = true;
            fragmentM18174n0.mFragmentId = resourceId != 0 ? resourceId : id4;
            fragmentM18174n0.mContainerId = id4;
            fragmentM18174n0.mTag = string;
            fragmentM18174n0.mInLayout = true;
            FragmentManager fragmentManager = this.f22352d;
            fragmentM18174n0.mFragmentManager = fragmentManager;
            fragmentM18174n0.mHost = fragmentManager.m18093E0();
            fragmentM18174n0.onInflate(this.f22352d.m18093E0().getContext(), attributeSet, fragmentM18174n0.mSavedFragmentState);
            c4016k0M18080A = this.f22352d.m18168l(fragmentM18174n0);
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM18174n0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM18174n0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id4) + " with another fragment for " + attributeValue);
            }
            fragmentM18174n0.mInLayout = true;
            FragmentManager fragmentManager2 = this.f22352d;
            fragmentM18174n0.mFragmentManager = fragmentManager2;
            fragmentM18174n0.mHost = fragmentManager2.m18093E0();
            fragmentM18174n0.onInflate(this.f22352d.m18093E0().getContext(), attributeSet, fragmentM18174n0.mSavedFragmentState);
            c4016k0M18080A = this.f22352d.m18080A(fragmentM18174n0);
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM18174n0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        C56963b.m177595g(fragmentM18174n0, viewGroup);
        fragmentM18174n0.mContainer = viewGroup;
        c4016k0M18080A.m18340m();
        c4016k0M18080A.m18337j();
        View view2 = fragmentM18174n0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM18174n0.mView.getTag() == null) {
            fragmentM18174n0.mView.setTag(string);
        }
        fragmentM18174n0.mView.addOnAttachStateChangeListener(new a(c4016k0M18080A));
        return fragmentM18174n0.mView;
    }

    /* compiled from: FragmentLayoutInflaterFactory.java */
    /* renamed from: androidx.fragment.app.y$a */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: d */
        public final /* synthetic */ C4016k0 f22353d;

        public a(C4016k0 c4016k0) {
            this.f22353d = c4016k0;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentM18338k = this.f22353d.m18338k();
            this.f22353d.m18340m();
            AbstractC4038v0.m18470u((ViewGroup) fragmentM18338k.mView.getParent(), LayoutInflaterFactory2C4043y.this.f22352d).m18485q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
