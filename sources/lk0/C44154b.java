package lk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import com.p063eg.checkout.C8904R;
import p264g8.InterfaceC29070a;

/* compiled from: CkoWebViewLayoutBinding.java */
/* renamed from: lk0.b */
/* loaded from: classes17.dex */
public final class C44154b implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final FragmentContainerView f177044a;

    /* renamed from: b */
    @NonNull
    public final FragmentContainerView f177045b;

    public C44154b(@NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.f177044a = fragmentContainerView;
        this.f177045b = fragmentContainerView2;
    }

    @NonNull
    /* renamed from: a */
    public static C44154b m138988a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
        return new C44154b(fragmentContainerView, fragmentContainerView);
    }

    @NonNull
    /* renamed from: c */
    public static C44154b m138989c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C8904R.layout.cko_web_view_layout, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return m138988a(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FragmentContainerView getRoot() {
        return this.f177044a;
    }
}
