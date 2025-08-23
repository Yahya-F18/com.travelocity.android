package com.salesforce.marketingcloud.messages.iam;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.messages.iam.c */
/* loaded from: classes11.dex */
public class C20229c extends Fragment {

    /* renamed from: a */
    private C20237k f69107a;

    /* renamed from: a */
    private int m58447a(InAppMessage inAppMessage) {
        return inAppMessage.type() == InAppMessage.Type.bannerTop ? C20059R.layout.mcsdk_iam_banner_top : C20059R.layout.mcsdk_iam_banner_bottom;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f69107a = (C20237k) getArguments().getParcelable("messageHandler");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i14, boolean z14, int i15) throws Resources.NotFoundException {
        View view;
        Animation animationOnCreateAnimation = super.onCreateAnimation(i14, z14, i15);
        if (animationOnCreateAnimation == null && i15 != 0) {
            animationOnCreateAnimation = AnimationUtils.loadAnimation(getActivity(), i15);
        }
        if (animationOnCreateAnimation != null && (view = getView()) != null) {
            view.setLayerType(2, null);
            animationOnCreateAnimation.setAnimationListener(new a(z14));
        }
        return animationOnCreateAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C20237k c20237k = this.f69107a;
        if (c20237k == null) {
            return null;
        }
        View viewInflate = layoutInflater.inflate(m58447a(c20237k.m58496d()), viewGroup, false);
        C20228b c20228b = new C20228b(getActivity() instanceof View.OnClickListener ? (View.OnClickListener) getActivity() : null, this.f69107a.m58502k());
        c20228b.m58460a(viewInflate, this.f69107a);
        SwipeDismissConstraintLayout swipeDismissConstraintLayout = (SwipeDismissConstraintLayout) viewInflate.findViewById(c20228b.mo58445g());
        if (swipeDismissConstraintLayout != null && (getActivity() instanceof SwipeDismissConstraintLayout.SwipeDismissListener)) {
            swipeDismissConstraintLayout.setListener((SwipeDismissConstraintLayout.SwipeDismissListener) getActivity());
        }
        return viewInflate;
    }

    /* renamed from: a */
    public static C20229c m58448a(C20237k c20237k) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("messageHandler", c20237k);
        C20229c c20229c = new C20229c();
        c20229c.setArguments(bundle);
        return c20229c;
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.c$a */
    public class a implements Animation.AnimationListener {

        /* renamed from: a */
        final /* synthetic */ boolean f69108a;

        public a(boolean z14) {
            this.f69108a = z14;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            FragmentActivity activity;
            View view = C20229c.this.getView();
            if (view != null) {
                view.setLayerType(0, null);
            }
            if (this.f69108a || (activity = C20229c.this.getActivity()) == null) {
                return;
            }
            activity.finish();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
