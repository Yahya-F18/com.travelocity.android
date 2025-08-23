package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new C3992a();

    /* renamed from: d */
    public ArrayList<String> f22099d;

    /* renamed from: e */
    public ArrayList<String> f22100e;

    /* renamed from: f */
    public BackStackRecordState[] f22101f;

    /* renamed from: g */
    public int f22102g;

    /* renamed from: h */
    public String f22103h;

    /* renamed from: i */
    public ArrayList<String> f22104i;

    /* renamed from: j */
    public ArrayList<BackStackState> f22105j;

    /* renamed from: k */
    public ArrayList<FragmentManager.LaunchedFragmentInfo> f22106k;

    /* renamed from: androidx.fragment.app.FragmentManagerState$a */
    public class C3992a implements Parcelable.Creator<FragmentManagerState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i14) {
            return new FragmentManagerState[i14];
        }
    }

    public FragmentManagerState() {
        this.f22103h = null;
        this.f22104i = new ArrayList<>();
        this.f22105j = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeStringList(this.f22099d);
        parcel.writeStringList(this.f22100e);
        parcel.writeTypedArray(this.f22101f, i14);
        parcel.writeInt(this.f22102g);
        parcel.writeString(this.f22103h);
        parcel.writeStringList(this.f22104i);
        parcel.writeTypedList(this.f22105j);
        parcel.writeTypedList(this.f22106k);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f22103h = null;
        this.f22104i = new ArrayList<>();
        this.f22105j = new ArrayList<>();
        this.f22099d = parcel.createStringArrayList();
        this.f22100e = parcel.createStringArrayList();
        this.f22101f = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f22102g = parcel.readInt();
        this.f22103h = parcel.readString();
        this.f22104i = parcel.createStringArrayList();
        this.f22105j = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f22106k = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
