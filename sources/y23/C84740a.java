package y23;

import android.view.View;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSCardView;
import p264g8.InterfaceC29070a;

/* compiled from: LoadingStateCellBinding.java */
/* renamed from: y23.a */
/* loaded from: classes3.dex */
public final class C84740a implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final UDSCardView f349026a;

    public C84740a(@NonNull UDSCardView uDSCardView) {
        this.f349026a = uDSCardView;
    }

    @NonNull
    /* renamed from: a */
    public static C84740a m266767a(@NonNull View view) {
        if (view != null) {
            return new C84740a((UDSCardView) view);
        }
        throw new NullPointerException("rootView");
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UDSCardView getRoot() {
        return this.f349026a;
    }
}
