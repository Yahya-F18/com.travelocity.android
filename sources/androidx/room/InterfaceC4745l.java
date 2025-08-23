package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IMultiInstanceInvalidationCallback.java */
/* renamed from: androidx.room.l */
/* loaded from: classes12.dex */
public interface InterfaceC4745l extends IInterface {

    /* renamed from: b */
    public static final String f26190b = "androidx$room$IMultiInstanceInvalidationCallback".replace('$', '.');

    /* renamed from: c */
    void mo22736c(String[] strArr) throws RemoteException;

    /* compiled from: IMultiInstanceInvalidationCallback.java */
    /* renamed from: androidx.room.l$a */
    public static abstract class a extends Binder implements InterfaceC4745l {

        /* compiled from: IMultiInstanceInvalidationCallback.java */
        /* renamed from: androidx.room.l$a$a, reason: collision with other inner class name */
        public static class C89273a implements InterfaceC4745l {

            /* renamed from: e */
            public IBinder f26191e;

            public C89273a(IBinder iBinder) {
                this.f26191e = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f26191e;
            }

            @Override // androidx.room.InterfaceC4745l
            /* renamed from: c */
            public void mo22736c(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4745l.f26190b);
                    parcelObtain.writeStringArray(strArr);
                    this.f26191e.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC4745l.f26190b);
        }

        /* renamed from: S */
        public static InterfaceC4745l m22737S(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC4745l.f26190b);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4745l)) ? new C89273a(iBinder) : (InterfaceC4745l) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
            String str = InterfaceC4745l.f26190b;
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
            mo22736c(parcel.createStringArray());
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
