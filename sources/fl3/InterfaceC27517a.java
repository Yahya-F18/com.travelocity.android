package fl3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import lk3.BinderC44161b;
import lk3.C44160a;
import lk3.C44162c;

/* compiled from: IGetInstallReferrerService.java */
/* renamed from: fl3.a */
/* loaded from: classes10.dex */
public interface InterfaceC27517a extends IInterface {

    /* compiled from: IGetInstallReferrerService.java */
    /* renamed from: fl3.a$a */
    public static abstract class a extends BinderC44161b implements InterfaceC27517a {

        /* compiled from: IGetInstallReferrerService.java */
        /* renamed from: fl3.a$a$a, reason: collision with other inner class name */
        public static class C89697a extends C44160a implements InterfaceC27517a {
            public C89697a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // fl3.InterfaceC27517a
            /* renamed from: i */
            public final Bundle mo81857i(Bundle bundle) throws RemoteException {
                Parcel parcelM138997S = m138997S();
                C44162c.m139000b(parcelM138997S, bundle);
                Parcel parcelM138998T = m138998T(parcelM138997S);
                Bundle bundle2 = (Bundle) C44162c.m138999a(parcelM138998T, Bundle.CREATOR);
                parcelM138998T.recycle();
                return bundle2;
            }
        }

        /* renamed from: S */
        public static InterfaceC27517a m81858S(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof InterfaceC27517a ? (InterfaceC27517a) iInterfaceQueryLocalInterface : new C89697a(iBinder);
        }
    }

    /* renamed from: i */
    Bundle mo81857i(Bundle bundle) throws RemoteException;
}
