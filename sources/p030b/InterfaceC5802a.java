package p030b;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: ICustomTabsCallback.java */
/* renamed from: b.a */
/* loaded from: classes.dex */
public interface InterfaceC5802a extends IInterface {

    /* compiled from: ICustomTabsCallback.java */
    /* renamed from: b.a$b */
    public static class b {
        /* renamed from: c */
        public static <T> T m26255c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* renamed from: d */
        public static <T extends Parcelable> void m26256d(Parcel parcel, T t14, int i14) {
            if (t14 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t14.writeToParcel(parcel, i14);
            }
        }
    }

    /* renamed from: A */
    void mo26246A(String str, Bundle bundle) throws RemoteException;

    /* renamed from: N */
    void mo26247N(String str, Bundle bundle) throws RemoteException;

    /* renamed from: O */
    void mo26248O(Bundle bundle) throws RemoteException;

    /* renamed from: P */
    void mo26249P(int i14, Uri uri, boolean z14, Bundle bundle) throws RemoteException;

    /* renamed from: g */
    Bundle mo26250g(String str, Bundle bundle) throws RemoteException;

    /* renamed from: p */
    void mo26251p(int i14, int i15, Bundle bundle) throws RemoteException;

    /* renamed from: r */
    void mo26252r(int i14, Bundle bundle) throws RemoteException;

    /* compiled from: ICustomTabsCallback.java */
    /* renamed from: b.a$a */
    public static abstract class a extends Binder implements InterfaceC5802a {
        public a() {
            attachInterface(this, "android.support.customtabs.ICustomTabsCallback");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
            if (i14 >= 1 && i14 <= 16777215) {
                parcel.enforceInterface("android.support.customtabs.ICustomTabsCallback");
            }
            if (i14 == 1598968902) {
                parcel2.writeString("android.support.customtabs.ICustomTabsCallback");
                return true;
            }
            switch (i14) {
                case 2:
                    mo26252r(parcel.readInt(), (Bundle) b.m26255c(parcel, Bundle.CREATOR));
                    return true;
                case 3:
                    mo26246A(parcel.readString(), (Bundle) b.m26255c(parcel, Bundle.CREATOR));
                    return true;
                case 4:
                    mo26248O((Bundle) b.m26255c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    mo26247N(parcel.readString(), (Bundle) b.m26255c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    mo26249P(parcel.readInt(), (Uri) b.m26255c(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) b.m26255c(parcel, Bundle.CREATOR));
                    return true;
                case 7:
                    Bundle bundleMo26250g = mo26250g(parcel.readString(), (Bundle) b.m26255c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.m26256d(parcel2, bundleMo26250g, 1);
                    return true;
                case 8:
                    mo26251p(parcel.readInt(), parcel.readInt(), (Bundle) b.m26255c(parcel, Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i14, parcel, parcel2, i15);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
