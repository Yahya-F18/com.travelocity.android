package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new C3956a();

    /* renamed from: d */
    public final List<String> f21974d;

    /* renamed from: e */
    public final List<BackStackRecordState> f21975e;

    /* renamed from: androidx.fragment.app.BackStackState$a */
    public class C3956a implements Parcelable.Creator<BackStackState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i14) {
            return new BackStackState[i14];
        }
    }

    public BackStackState(List<String> list, List<BackStackRecordState> list2) {
        this.f21974d = list;
        this.f21975e = list2;
    }

    @NonNull
    /* renamed from: a */
    public List<C3995a> m18035a(@NonNull FragmentManager fragmentManager, Map<String, Fragment> map) {
        HashMap map2 = new HashMap(this.f21974d.size());
        for (String str : this.f21974d) {
            Fragment fragment = map.get(str);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundleM18352B = fragmentManager.m18087C0().m18352B(str, null);
                if (bundleM18352B != null) {
                    ClassLoader classLoader = fragmentManager.m18093E0().getContext().getClassLoader();
                    Fragment fragmentM18234a = ((FragmentState) bundleM18352B.getParcelable("state")).m18234a(fragmentManager.m18084B0(), classLoader);
                    fragmentM18234a.mSavedFragmentState = bundleM18352B;
                    if (bundleM18352B.getBundle("savedInstanceState") == null) {
                        fragmentM18234a.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleM18352B.getBundle(Condition.JSON_PROPERTY_ARGUMENTS);
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    fragmentM18234a.setArguments(bundle);
                    map2.put(fragmentM18234a.mWho, fragmentM18234a);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<BackStackRecordState> it = this.f21975e.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m18032c(fragmentManager, map2));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeStringList(this.f21974d);
        parcel.writeTypedList(this.f21975e);
    }

    public BackStackState(@NonNull Parcel parcel) {
        this.f21974d = parcel.createStringArrayList();
        this.f21975e = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }
}
