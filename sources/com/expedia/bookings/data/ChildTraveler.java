package com.expedia.bookings.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.platformfeatures.json.JSONable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ChildTraveler implements JSONable, Parcelable, Comparable<ChildTraveler> {
    public static final Parcelable.Creator<ChildTraveler> CREATOR = new Parcelable.Creator<ChildTraveler>() { // from class: com.expedia.bookings.data.ChildTraveler.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChildTraveler createFromParcel(Parcel parcel) {
            return new ChildTraveler(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChildTraveler[] newArray(int i14) {
            return new ChildTraveler[i14];
        }
    };
    private int mAge;
    private boolean mUsingSeat;

    public ChildTraveler() {
        new ChildTraveler(0, false);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ChildTraveler childTraveler = (ChildTraveler) obj;
            if (this.mAge == childTraveler.mAge && this.mUsingSeat == childTraveler.mUsingSeat) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        try {
            this.mUsingSeat = jSONObject.getBoolean("usingSeat");
            this.mAge = jSONObject.getInt("age");
            return true;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }

    public int getAge() {
        return this.mAge;
    }

    public void setAge(int i14) {
        this.mAge = i14;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("age", this.mAge);
            jSONObject.put("usingSeat", this.mUsingSeat);
            return jSONObject;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }

    public String toString() {
        return toJson().toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.mAge);
        parcel.writeBooleanArray(new boolean[]{this.mUsingSeat});
    }

    @Override // java.lang.Comparable
    public int compareTo(ChildTraveler childTraveler) {
        return getAge() - childTraveler.getAge();
    }

    public ChildTraveler(int i14, boolean z14) {
        this.mAge = i14;
        this.mUsingSeat = z14;
        if (i14 > 1) {
            this.mUsingSeat = true;
        }
    }

    public ChildTraveler(Parcel parcel) {
        this.mAge = parcel.readInt();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.mUsingSeat = zArr[0];
    }
}
