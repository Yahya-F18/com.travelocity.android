package androidx.view.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class ActivityResult implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityResult> CREATOR = new C1520a();

    /* renamed from: d */
    public final int f7287d;

    /* renamed from: e */
    public final Intent f7288e;

    /* renamed from: androidx.activity.result.ActivityResult$a */
    public class C1520a implements Parcelable.Creator<ActivityResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResult createFromParcel(@NonNull Parcel parcel) {
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult[] newArray(int i14) {
            return new ActivityResult[i14];
        }
    }

    public ActivityResult(int i14, Intent intent) {
        this.f7287d = i14;
        this.f7288e = intent;
    }

    @NonNull
    /* renamed from: c */
    public static String m4783c(int i14) {
        return i14 != -1 ? i14 != 0 ? String.valueOf(i14) : "RESULT_CANCELED" : "RESULT_OK";
    }

    /* renamed from: a */
    public Intent m4784a() {
        return this.f7288e;
    }

    /* renamed from: b */
    public int m4785b() {
        return this.f7287d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + m4783c(this.f7287d) + ", data=" + this.f7288e + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeInt(this.f7287d);
        parcel.writeInt(this.f7288e == null ? 0 : 1);
        Intent intent = this.f7288e;
        if (intent != null) {
            intent.writeToParcel(parcel, i14);
        }
    }

    public ActivityResult(Parcel parcel) {
        this.f7287d = parcel.readInt();
        this.f7288e = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
