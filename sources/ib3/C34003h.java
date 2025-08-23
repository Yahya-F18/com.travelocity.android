package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.expediagroup.egds.components.core.C18376R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsSpotlightBinding.java */
/* renamed from: ib3.h */
/* loaded from: classes7.dex */
public final class C34003h implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final FrameLayout f129013a;

    /* renamed from: b */
    @NonNull
    public final AppCompatImageView f129014b;

    public C34003h(@NonNull FrameLayout frameLayout, @NonNull AppCompatImageView appCompatImageView) {
        this.f129013a = frameLayout;
        this.f129014b = appCompatImageView;
    }

    @NonNull
    /* renamed from: a */
    public static C34003h m101168a(@NonNull View view) {
        int i14 = C18376R.id.egdsIconSpotlightIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) C29071b.m86554a(view, i14);
        if (appCompatImageView != null) {
            return new C34003h((FrameLayout) view, appCompatImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: c */
    public static C34003h m101169c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C18376R.layout.egds_spotlight, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return m101168a(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f129013a;
    }
}
