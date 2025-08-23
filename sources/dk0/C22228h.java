package dk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* compiled from: UdsSwitchTrailingBinding.java */
/* renamed from: dk0.h */
/* loaded from: classes17.dex */
public final class C22228h implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f76838a;

    /* renamed from: b */
    @NonNull
    public final SwitchCompat f76839b;

    /* renamed from: c */
    @NonNull
    public final TextView f76840c;

    /* renamed from: d */
    @NonNull
    public final TextView f76841d;

    public C22228h(@NonNull View view, @NonNull SwitchCompat switchCompat, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f76838a = view;
        this.f76839b = switchCompat;
        this.f76840c = textView;
        this.f76841d = textView2;
    }

    @NonNull
    /* renamed from: a */
    public static C22228h m65076a(@NonNull View view) {
        int i14 = C8877R.id.udsSwitchCompat;
        SwitchCompat switchCompat = (SwitchCompat) view.findViewById(i14);
        if (switchCompat != null) {
            i14 = C8877R.id.udsSwitchDescription;
            TextView textView = (TextView) view.findViewById(i14);
            if (textView != null) {
                i14 = C8877R.id.udsSwitchLabel;
                TextView textView2 = (TextView) view.findViewById(i14);
                if (textView2 != null) {
                    return new C22228h(view, switchCompat, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C22228h m65077b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C8877R.layout.uds_switch_trailing, viewGroup);
        return m65076a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f76838a;
    }
}
