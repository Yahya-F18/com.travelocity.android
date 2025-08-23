package p048c;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: INotificationSideChannel.java */
/* renamed from: c.a */
/* loaded from: classes.dex */
public interface InterfaceC7288a extends IInterface {

    /* renamed from: d */
    public static final String f37855d = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    /* compiled from: INotificationSideChannel.java */
    /* renamed from: c.a$a */
    public static abstract class a extends Binder implements InterfaceC7288a {

        /* compiled from: INotificationSideChannel.java */
        /* renamed from: c.a$a$a, reason: collision with other inner class name */
        public static class C89336a implements InterfaceC7288a {

            /* renamed from: e */
            public IBinder f37856e;

            public C89336a(IBinder iBinder) {
                this.f37856e = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f37856e;
            }

            @Override // p048c.InterfaceC7288a
            /* renamed from: t */
            public void mo30703t(String str, int i14, String str2, Notification notification) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC7288a.f37855d);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i14);
                    parcelObtain.writeString(str2);
                    b.m30706b(parcelObtain, notification, 0);
                    this.f37856e.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: S */
        public static InterfaceC7288a m30704S(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC7288a.f37855d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC7288a)) ? new C89336a(iBinder) : (InterfaceC7288a) iInterfaceQueryLocalInterface;
        }
    }

    /* compiled from: INotificationSideChannel.java */
    /* renamed from: c.a$b */
    public static class b {
        /* renamed from: b */
        public static <T extends Parcelable> void m30706b(Parcel parcel, T t14, int i14) {
            if (t14 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t14.writeToParcel(parcel, i14);
            }
        }
    }

    /* renamed from: t */
    void mo30703t(String str, int i14, String str2, Notification notification) throws RemoteException;
}
