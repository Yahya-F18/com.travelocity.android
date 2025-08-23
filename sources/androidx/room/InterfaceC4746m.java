package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.InterfaceC4745l;

/* compiled from: IMultiInstanceInvalidationService.java */
/* renamed from: androidx.room.m */
/* loaded from: classes12.dex */
public interface InterfaceC4746m extends IInterface {

    /* renamed from: c */
    public static final String f26192c = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    /* renamed from: F */
    void mo22643F(int i14, String[] strArr) throws RemoteException;

    /* renamed from: I */
    int mo22644I(InterfaceC4745l interfaceC4745l, String str) throws RemoteException;

    /* renamed from: Q */
    void mo22645Q(InterfaceC4745l interfaceC4745l, int i14) throws RemoteException;

    /* compiled from: IMultiInstanceInvalidationService.java */
    /* renamed from: androidx.room.m$a */
    public static abstract class a extends Binder implements InterfaceC4746m {

        /* compiled from: IMultiInstanceInvalidationService.java */
        /* renamed from: androidx.room.m$a$a, reason: collision with other inner class name */
        public static class C89274a implements InterfaceC4746m {

            /* renamed from: e */
            public IBinder f26193e;

            public C89274a(IBinder iBinder) {
                this.f26193e = iBinder;
            }

            @Override // androidx.room.InterfaceC4746m
            /* renamed from: F */
            public void mo22643F(int i14, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4746m.f26192c);
                    parcelObtain.writeInt(i14);
                    parcelObtain.writeStringArray(strArr);
                    this.f26193e.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC4746m
            /* renamed from: I */
            public int mo22644I(InterfaceC4745l interfaceC4745l, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4746m.f26192c);
                    parcelObtain.writeStrongInterface(interfaceC4745l);
                    parcelObtain.writeString(str);
                    this.f26193e.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC4746m
            /* renamed from: Q */
            public void mo22645Q(InterfaceC4745l interfaceC4745l, int i14) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4746m.f26192c);
                    parcelObtain.writeStrongInterface(interfaceC4745l);
                    parcelObtain.writeInt(i14);
                    this.f26193e.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f26193e;
            }
        }

        public a() {
            attachInterface(this, InterfaceC4746m.f26192c);
        }

        /* renamed from: S */
        public static InterfaceC4746m m22738S(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC4746m.f26192c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4746m)) ? new C89274a(iBinder) : (InterfaceC4746m) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
            String str = InterfaceC4746m.f26192c;
            if (i14 >= 1 && i14 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i14 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i14 == 1) {
                int iMo22644I = mo22644I(InterfaceC4745l.a.m22737S(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo22644I);
            } else if (i14 == 2) {
                mo22645Q(InterfaceC4745l.a.m22737S(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i14 != 3) {
                    return super.onTransact(i14, parcel, parcel2, i15);
                }
                mo22643F(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
