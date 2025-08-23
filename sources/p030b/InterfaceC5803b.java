package p030b;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;

/* compiled from: ICustomTabsService.java */
/* renamed from: b.b */
/* loaded from: classes.dex */
public interface InterfaceC5803b extends IInterface {

    /* compiled from: ICustomTabsService.java */
    /* renamed from: b.b$a */
    public static abstract class a extends Binder implements InterfaceC5803b {

        /* compiled from: ICustomTabsService.java */
        /* renamed from: b.b$a$a, reason: collision with other inner class name */
        public static class C89310a implements InterfaceC5803b {

            /* renamed from: e */
            public IBinder f30709e;

            public C89310a(IBinder iBinder) {
                this.f30709e = iBinder;
            }

            @Override // p030b.InterfaceC5803b
            /* renamed from: B */
            public boolean mo26257B(InterfaceC5802a interfaceC5802a, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    parcelObtain.writeStrongInterface(interfaceC5802a);
                    b.m26263b(parcelObtain, bundle, 0);
                    this.f30709e.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p030b.InterfaceC5803b
            /* renamed from: J */
            public boolean mo26258J(InterfaceC5802a interfaceC5802a, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    parcelObtain.writeStrongInterface(interfaceC5802a);
                    b.m26263b(parcelObtain, uri, 0);
                    b.m26263b(parcelObtain, bundle, 0);
                    parcelObtain.writeTypedList(list);
                    this.f30709e.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30709e;
            }

            @Override // p030b.InterfaceC5803b
            /* renamed from: m */
            public boolean mo26259m(long j14) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    parcelObtain.writeLong(j14);
                    this.f30709e.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p030b.InterfaceC5803b
            /* renamed from: n */
            public boolean mo26260n(InterfaceC5802a interfaceC5802a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    parcelObtain.writeStrongInterface(interfaceC5802a);
                    this.f30709e.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: S */
        public static InterfaceC5803b m26261S(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC5803b)) ? new C89310a(iBinder) : (InterfaceC5803b) iInterfaceQueryLocalInterface;
        }
    }

    /* compiled from: ICustomTabsService.java */
    /* renamed from: b.b$b */
    public static class b {
        /* renamed from: b */
        public static <T extends Parcelable> void m26263b(Parcel parcel, T t14, int i14) {
            if (t14 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t14.writeToParcel(parcel, i14);
            }
        }
    }

    /* renamed from: B */
    boolean mo26257B(InterfaceC5802a interfaceC5802a, Bundle bundle) throws RemoteException;

    /* renamed from: J */
    boolean mo26258J(InterfaceC5802a interfaceC5802a, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException;

    /* renamed from: m */
    boolean mo26259m(long j14) throws RemoteException;

    /* renamed from: n */
    boolean mo26260n(InterfaceC5802a interfaceC5802a) throws RemoteException;
}
