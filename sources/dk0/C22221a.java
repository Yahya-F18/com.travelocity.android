package dk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsSearchPlaybackBinding.java */
/* renamed from: dk0.a */
/* loaded from: classes17.dex */
public final class C22221a implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f76794a;

    /* renamed from: b */
    @NonNull
    public final AppCompatImageView f76795b;

    /* renamed from: c */
    @NonNull
    public final TextView f76796c;

    /* renamed from: d */
    @NonNull
    public final EGDSSkeleton f76797d;

    /* renamed from: e */
    @NonNull
    public final TextView f76798e;

    /* renamed from: f */
    @NonNull
    public final TextView f76799f;

    public C22221a(@NonNull View view, @NonNull AppCompatImageView appCompatImageView, @NonNull TextView textView, @NonNull EGDSSkeleton eGDSSkeleton, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f76794a = view;
        this.f76795b = appCompatImageView;
        this.f76796c = textView;
        this.f76797d = eGDSSkeleton;
        this.f76798e = textView2;
        this.f76799f = textView3;
    }

    @NonNull
    /* renamed from: a */
    public static C22221a m65058a(@NonNull View view) {
        int i14 = C8877R.id.searchPlaybackDrawable;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i14);
        if (appCompatImageView != null) {
            i14 = C8877R.id.searchPlaybackSecondSubtitle;
            TextView textView = (TextView) view.findViewById(i14);
            if (textView != null) {
                i14 = C8877R.id.searchPlaybackSkeleton;
                EGDSSkeleton eGDSSkeleton = (EGDSSkeleton) view.findViewById(i14);
                if (eGDSSkeleton != null) {
                    i14 = C8877R.id.searchPlaybackSubtitle;
                    TextView textView2 = (TextView) view.findViewById(i14);
                    if (textView2 != null) {
                        i14 = C8877R.id.searchPlaybackTitle;
                        TextView textView3 = (TextView) view.findViewById(i14);
                        if (textView3 != null) {
                            return new C22221a(view, appCompatImageView, textView, eGDSSkeleton, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C22221a m65059b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C8877R.layout.egds_search_playback, viewGroup);
        return m65058a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f76794a;
    }
}
