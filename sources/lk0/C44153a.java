package lk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.p063eg.checkout.C8904R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: CkoWebViewFragmentBinding.java */
/* renamed from: lk0.a */
/* loaded from: classes17.dex */
public final class C44153a implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final FrameLayout f177042a;

    /* renamed from: b */
    @NonNull
    public final WebCheckoutView f177043b;

    public C44153a(@NonNull FrameLayout frameLayout, @NonNull WebCheckoutView webCheckoutView) {
        this.f177042a = frameLayout;
        this.f177043b = webCheckoutView;
    }

    @NonNull
    /* renamed from: a */
    public static C44153a m138985a(@NonNull View view) {
        int i14 = C8904R.id.checkout_web_view;
        WebCheckoutView webCheckoutView = (WebCheckoutView) C29071b.m86554a(view, i14);
        if (webCheckoutView != null) {
            return new C44153a((FrameLayout) view, webCheckoutView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: c */
    public static C44153a m138986c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C8904R.layout.cko_web_view_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return m138985a(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f177042a;
    }
}
