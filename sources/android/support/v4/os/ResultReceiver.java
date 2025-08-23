package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.InterfaceC1488a;
import androidx.annotation.NonNull;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new C1485a();

    /* renamed from: d */
    public final boolean f7236d = false;

    /* renamed from: e */
    public final Handler f7237e = null;

    /* renamed from: f */
    public InterfaceC1488a f7238f;

    /* renamed from: android.support.v4.os.ResultReceiver$a */
    public class C1485a implements Parcelable.Creator<ResultReceiver> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i14) {
            return new ResultReceiver[i14];
        }
    }

    /* renamed from: android.support.v4.os.ResultReceiver$b */
    public class BinderC1486b extends InterfaceC1488a.a {
        public BinderC1486b() {
        }

        @Override // android.support.v4.os.InterfaceC1488a
        /* renamed from: k */
        public void mo4753k(int i14, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f7237e;
            if (handler != null) {
                handler.post(resultReceiver.new RunnableC1487c(i14, bundle));
            } else {
                resultReceiver.mo4598a(i14, bundle);
            }
        }
    }

    /* renamed from: android.support.v4.os.ResultReceiver$c */
    public class RunnableC1487c implements Runnable {

        /* renamed from: d */
        public final int f7240d;

        /* renamed from: e */
        public final Bundle f7241e;

        public RunnableC1487c(int i14, Bundle bundle) {
            this.f7240d = i14;
            this.f7241e = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.mo4598a(this.f7240d, this.f7241e);
        }
    }

    public ResultReceiver(Parcel parcel) {
        this.f7238f = InterfaceC1488a.a.m4754S(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        synchronized (this) {
            try {
                if (this.f7238f == null) {
                    this.f7238f = new BinderC1486b();
                }
                parcel.writeStrongBinder(this.f7238f.asBinder());
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public void mo4598a(int i14, Bundle bundle) {
    }
}
