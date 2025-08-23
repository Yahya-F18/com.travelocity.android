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

/* compiled from: UdsSwitchLeadingBinding.java */
/* renamed from: dk0.g */
/* loaded from: classes17.dex */
public final class C22227g implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f76834a;

    /* renamed from: b */
    @NonNull
    public final SwitchCompat f76835b;

    /* renamed from: c */
    @NonNull
    public final TextView f76836c;

    /* renamed from: d */
    @NonNull
    public final TextView f76837d;

    public C22227g(@NonNull View view, @NonNull SwitchCompat switchCompat, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f76834a = view;
        this.f76835b = switchCompat;
        this.f76836c = textView;
        this.f76837d = textView2;
    }

    @NonNull
    /* renamed from: a */
    public static C22227g m65074a(@NonNull View view) {
        int i14 = C8877R.id.udsSwitchCompat;
        SwitchCompat switchCompat = (SwitchCompat) view.findViewById(i14);
        if (switchCompat != null) {
            i14 = C8877R.id.udsSwitchDescription;
            TextView textView = (TextView) view.findViewById(i14);
            if (textView != null) {
                i14 = C8877R.id.udsSwitchLabel;
                TextView textView2 = (TextView) view.findViewById(i14);
                if (textView2 != null) {
                    return new C22227g(view, switchCompat, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C22227g m65075b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C8877R.layout.uds_switch_leading, viewGroup);
        return m65074a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f76834a;
    }
}
