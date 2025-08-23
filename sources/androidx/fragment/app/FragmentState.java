package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new C3993a();

    /* renamed from: d */
    public final String f22107d;

    /* renamed from: e */
    public final String f22108e;

    /* renamed from: f */
    public final boolean f22109f;

    /* renamed from: g */
    public final boolean f22110g;

    /* renamed from: h */
    public final int f22111h;

    /* renamed from: i */
    public final int f22112i;

    /* renamed from: j */
    public final String f22113j;

    /* renamed from: k */
    public final boolean f22114k;

    /* renamed from: l */
    public final boolean f22115l;

    /* renamed from: m */
    public final boolean f22116m;

    /* renamed from: n */
    public final boolean f22117n;

    /* renamed from: o */
    public final int f22118o;

    /* renamed from: p */
    public final String f22119p;

    /* renamed from: q */
    public final int f22120q;

    /* renamed from: r */
    public final boolean f22121r;

    /* renamed from: androidx.fragment.app.FragmentState$a */
    public class C3993a implements Parcelable.Creator<FragmentState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i14) {
            return new FragmentState[i14];
        }
    }

    public FragmentState(Fragment fragment) {
        this.f22107d = fragment.getClass().getName();
        this.f22108e = fragment.mWho;
        this.f22109f = fragment.mFromLayout;
        this.f22110g = fragment.mInDynamicContainer;
        this.f22111h = fragment.mFragmentId;
        this.f22112i = fragment.mContainerId;
        this.f22113j = fragment.mTag;
        this.f22114k = fragment.mRetainInstance;
        this.f22115l = fragment.mRemoving;
        this.f22116m = fragment.mDetached;
        this.f22117n = fragment.mHidden;
        this.f22118o = fragment.mMaxState.ordinal();
        this.f22119p = fragment.mTargetWho;
        this.f22120q = fragment.mTargetRequestCode;
        this.f22121r = fragment.mUserVisibleHint;
    }

    @NonNull
    /* renamed from: a */
    public Fragment m18234a(@NonNull C4035u c4035u, @NonNull ClassLoader classLoader) {
        Fragment fragmentInstantiate = c4035u.instantiate(classLoader, this.f22107d);
        fragmentInstantiate.mWho = this.f22108e;
        fragmentInstantiate.mFromLayout = this.f22109f;
        fragmentInstantiate.mInDynamicContainer = this.f22110g;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = this.f22111h;
        fragmentInstantiate.mContainerId = this.f22112i;
        fragmentInstantiate.mTag = this.f22113j;
        fragmentInstantiate.mRetainInstance = this.f22114k;
        fragmentInstantiate.mRemoving = this.f22115l;
        fragmentInstantiate.mDetached = this.f22116m;
        fragmentInstantiate.mHidden = this.f22117n;
        fragmentInstantiate.mMaxState = AbstractC4126q.b.values()[this.f22118o];
        fragmentInstantiate.mTargetWho = this.f22119p;
        fragmentInstantiate.mTargetRequestCode = this.f22120q;
        fragmentInstantiate.mUserVisibleHint = this.f22121r;
        return fragmentInstantiate;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder(128);
        sb4.append("FragmentState{");
        sb4.append(this.f22107d);
        sb4.append(" (");
        sb4.append(this.f22108e);
        sb4.append(")}:");
        if (this.f22109f) {
            sb4.append(" fromLayout");
        }
        if (this.f22110g) {
            sb4.append(" dynamicContainer");
        }
        if (this.f22112i != 0) {
            sb4.append(" id=0x");
            sb4.append(Integer.toHexString(this.f22112i));
        }
        String str = this.f22113j;
        if (str != null && !str.isEmpty()) {
            sb4.append(" tag=");
            sb4.append(this.f22113j);
        }
        if (this.f22114k) {
            sb4.append(" retainInstance");
        }
        if (this.f22115l) {
            sb4.append(" removing");
        }
        if (this.f22116m) {
            sb4.append(" detached");
        }
        if (this.f22117n) {
            sb4.append(" hidden");
        }
        if (this.f22119p != null) {
            sb4.append(" targetWho=");
            sb4.append(this.f22119p);
            sb4.append(" targetRequestCode=");
            sb4.append(this.f22120q);
        }
        if (this.f22121r) {
            sb4.append(" userVisibleHint");
        }
        return sb4.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f22107d);
        parcel.writeString(this.f22108e);
        parcel.writeInt(this.f22109f ? 1 : 0);
        parcel.writeInt(this.f22110g ? 1 : 0);
        parcel.writeInt(this.f22111h);
        parcel.writeInt(this.f22112i);
        parcel.writeString(this.f22113j);
        parcel.writeInt(this.f22114k ? 1 : 0);
        parcel.writeInt(this.f22115l ? 1 : 0);
        parcel.writeInt(this.f22116m ? 1 : 0);
        parcel.writeInt(this.f22117n ? 1 : 0);
        parcel.writeInt(this.f22118o);
        parcel.writeString(this.f22119p);
        parcel.writeInt(this.f22120q);
        parcel.writeInt(this.f22121r ? 1 : 0);
    }

    public FragmentState(Parcel parcel) {
        this.f22107d = parcel.readString();
        this.f22108e = parcel.readString();
        this.f22109f = parcel.readInt() != 0;
        this.f22110g = parcel.readInt() != 0;
        this.f22111h = parcel.readInt();
        this.f22112i = parcel.readInt();
        this.f22113j = parcel.readString();
        this.f22114k = parcel.readInt() != 0;
        this.f22115l = parcel.readInt() != 0;
        this.f22116m = parcel.readInt() != 0;
        this.f22117n = parcel.readInt() != 0;
        this.f22118o = parcel.readInt();
        this.f22119p = parcel.readString();
        this.f22120q = parcel.readInt();
        this.f22121r = parcel.readInt() != 0;
    }
}
