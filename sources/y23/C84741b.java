package y23;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.egcomponents.C9494R;
import com.expedia.android.design.component.UDSToolbar;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: TopViewNavigationBinding.java */
/* renamed from: y23.b */
/* loaded from: classes3.dex */
public final class C84741b implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final LinearLayout f349027a;

    /* renamed from: b */
    @NonNull
    public final TextView f349028b;

    /* renamed from: c */
    @NonNull
    public final TextView f349029c;

    /* renamed from: d */
    @NonNull
    public final UDSToolbar f349030d;

    public C84741b(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull UDSToolbar uDSToolbar) {
        this.f349027a = linearLayout;
        this.f349028b = textView;
        this.f349029c = textView2;
        this.f349030d = uDSToolbar;
    }

    @NonNull
    /* renamed from: a */
    public static C84741b m266769a(@NonNull View view) {
        int i14 = C9494R.id.top_view_nav_primary_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9494R.id.top_view_nav_secondary_text;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9494R.id.top_view_nav_toolbar;
                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                if (uDSToolbar != null) {
                    return new C84741b((LinearLayout) view, textView, textView2, uDSToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f349027a;
    }
}
