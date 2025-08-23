package dk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* compiled from: UdsBadgeBinding.java */
/* renamed from: dk0.d */
/* loaded from: classes17.dex */
public final class C22224d implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f76810a;

    /* renamed from: b */
    @NonNull
    public final ImageView f76811b;

    /* renamed from: c */
    @NonNull
    public final ImageView f76812c;

    /* renamed from: d */
    @NonNull
    public final FrameLayout f76813d;

    /* renamed from: e */
    @NonNull
    public final TextView f76814e;

    public C22224d(@NonNull View view, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull FrameLayout frameLayout, @NonNull TextView textView) {
        this.f76810a = view;
        this.f76811b = imageView;
        this.f76812c = imageView2;
        this.f76813d = frameLayout;
        this.f76814e = textView;
    }

    @NonNull
    /* renamed from: a */
    public static C22224d m65066a(@NonNull View view) {
        int i14 = C8877R.id.udsBadgeDot;
        ImageView imageView = (ImageView) view.findViewById(i14);
        if (imageView != null) {
            i14 = C8877R.id.udsBadgeIcon;
            ImageView imageView2 = (ImageView) view.findViewById(i14);
            if (imageView2 != null) {
                i14 = C8877R.id.udsBadgeIconDotContainer;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(i14);
                if (frameLayout != null) {
                    i14 = C8877R.id.udsBadgeText;
                    TextView textView = (TextView) view.findViewById(i14);
                    if (textView != null) {
                        return new C22224d(view, imageView, imageView2, frameLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C22224d m65067b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C8877R.layout.uds_badge, viewGroup);
        return m65066a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f76810a;
    }
}
