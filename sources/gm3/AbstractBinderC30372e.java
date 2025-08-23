package gm3;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.e */
/* loaded from: classes10.dex */
public abstract class AbstractBinderC30372e extends BinderC30369b implements InterfaceC30373f {
    /* renamed from: T */
    public static InterfaceC30373f m90735T(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC30373f ? (InterfaceC30373f) iInterfaceQueryLocalInterface : new C30371d(iBinder);
    }
}
