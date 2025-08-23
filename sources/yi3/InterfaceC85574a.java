package yi3;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IReceiverService.java */
/* renamed from: yi3.a */
/* loaded from: classes9.dex */
public interface InterfaceC85574a extends IInterface {

    /* compiled from: IReceiverService.java */
    /* renamed from: yi3.a$a */
    public static abstract class a extends Binder implements InterfaceC85574a {

        /* compiled from: IReceiverService.java */
        /* renamed from: yi3.a$a$a, reason: collision with other inner class name */
        public static class C90340a implements InterfaceC85574a {

            /* renamed from: f */
            public static InterfaceC85574a f353087f;

            /* renamed from: e */
            public IBinder f353088e;

            public C90340a(IBinder iBinder) {
                this.f353088e = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f353088e;
            }

            @Override // yi3.InterfaceC85574a
            /* renamed from: y */
            public int mo268846y(Bundle bundle) throws RemoteException {
                int iMo268846y;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.ppml.receiver.IReceiverService");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f353088e.transact(1, parcelObtain, parcelObtain2, 0) || a.m268848T() == null) {
                        parcelObtain2.readException();
                        iMo268846y = parcelObtain2.readInt();
                    } else {
                        iMo268846y = a.m268848T().mo268846y(bundle);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iMo268846y;
                } catch (Throwable th4) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th4;
                }
            }
        }

        /* renamed from: S */
        public static InterfaceC85574a m268847S(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.ppml.receiver.IReceiverService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC85574a)) ? new C90340a(iBinder) : (InterfaceC85574a) iInterfaceQueryLocalInterface;
        }

        /* renamed from: T */
        public static InterfaceC85574a m268848T() {
            return C90340a.f353087f;
        }
    }

    /* renamed from: y */
    int mo268846y(Bundle bundle) throws RemoteException;
}
