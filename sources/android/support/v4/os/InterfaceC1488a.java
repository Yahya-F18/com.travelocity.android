package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: IResultReceiver.java */
/* renamed from: android.support.v4.os.a */
/* loaded from: classes.dex */
public interface InterfaceC1488a extends IInterface {

    /* renamed from: a */
    public static final String f7243a = "android$support$v4$os$IResultReceiver".replace('$', '.');

    /* compiled from: IResultReceiver.java */
    /* renamed from: android.support.v4.os.a$b */
    public static class b {
        /* renamed from: b */
        public static <T> T m4756b(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    /* renamed from: k */
    void mo4753k(int i14, Bundle bundle) throws RemoteException;

    /* compiled from: IResultReceiver.java */
    /* renamed from: android.support.v4.os.a$a */
    public static abstract class a extends Binder implements InterfaceC1488a {

        /* compiled from: IResultReceiver.java */
        /* renamed from: android.support.v4.os.a$a$a, reason: collision with other inner class name */
        public static class C89060a implements InterfaceC1488a {

            /* renamed from: e */
            public IBinder f7244e;

            public C89060a(IBinder iBinder) {
                this.f7244e = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7244e;
            }
        }

        public a() {
            attachInterface(this, InterfaceC1488a.f7243a);
        }

        /* renamed from: S */
        public static InterfaceC1488a m4754S(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC1488a.f7243a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1488a)) ? new C89060a(iBinder) : (InterfaceC1488a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
            String str = InterfaceC1488a.f7243a;
            if (i14 >= 1 && i14 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i14 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i14 != 1) {
                return super.onTransact(i14, parcel, parcel2, i15);
            }
            mo4753k(parcel.readInt(), (Bundle) b.m4756b(parcel, Bundle.CREATOR));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
