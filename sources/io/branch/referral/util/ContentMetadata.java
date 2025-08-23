package io.branch.referral.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ds3.EnumC23109b;
import ds3.EnumC23111d;
import ds3.EnumC23113f;
import io.branch.referral.EnumC35159v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ContentMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C35156a();

    /* renamed from: d */
    public EnumC23109b f133891d;

    /* renamed from: e */
    public Double f133892e;

    /* renamed from: f */
    public Double f133893f;

    /* renamed from: g */
    public EnumC23111d f133894g;

    /* renamed from: h */
    public String f133895h;

    /* renamed from: i */
    public String f133896i;

    /* renamed from: j */
    public String f133897j;

    /* renamed from: k */
    public EnumC23113f f133898k;

    /* renamed from: l */
    public EnumC35157b f133899l;

    /* renamed from: m */
    public String f133900m;

    /* renamed from: n */
    public Double f133901n;

    /* renamed from: o */
    public Double f133902o;

    /* renamed from: p */
    public Integer f133903p;

    /* renamed from: q */
    public Double f133904q;

    /* renamed from: r */
    public String f133905r;

    /* renamed from: s */
    public String f133906s;

    /* renamed from: t */
    public String f133907t;

    /* renamed from: u */
    public String f133908u;

    /* renamed from: v */
    public String f133909v;

    /* renamed from: w */
    public Double f133910w;

    /* renamed from: x */
    public Double f133911x;

    /* renamed from: y */
    public final ArrayList<String> f133912y;

    /* renamed from: z */
    public final HashMap<String, String> f133913z;

    /* renamed from: io.branch.referral.util.ContentMetadata$a */
    public class C35156a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContentMetadata createFromParcel(Parcel parcel) {
            return new ContentMetadata(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContentMetadata[] newArray(int i14) {
            return new ContentMetadata[i14];
        }
    }

    /* renamed from: io.branch.referral.util.ContentMetadata$b */
    public enum EnumC35157b {
        OTHER,
        NEW,
        GOOD,
        FAIR,
        POOR,
        USED,
        REFURBISHED,
        EXCELLENT;

        /* renamed from: b */
        public static EnumC35157b m105238b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            for (EnumC35157b enumC35157b : values()) {
                if (enumC35157b.name().equalsIgnoreCase(str)) {
                    return enumC35157b;
                }
            }
            return null;
        }
    }

    public /* synthetic */ ContentMetadata(Parcel parcel, C35156a c35156a) {
        this(parcel);
    }

    /* renamed from: a */
    public ContentMetadata m105230a(String str, String str2) {
        this.f133913z.put(str, str2);
        return this;
    }

    /* renamed from: b */
    public JSONObject m105231b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f133891d != null) {
                jSONObject.put(EnumC35159v.ContentSchema.m105251b(), this.f133891d.name());
            }
            if (this.f133892e != null) {
                jSONObject.put(EnumC35159v.Quantity.m105251b(), this.f133892e);
            }
            if (this.f133893f != null) {
                jSONObject.put(EnumC35159v.Price.m105251b(), this.f133893f);
            }
            if (this.f133894g != null) {
                jSONObject.put(EnumC35159v.PriceCurrency.m105251b(), this.f133894g.toString());
            }
            if (!TextUtils.isEmpty(this.f133895h)) {
                jSONObject.put(EnumC35159v.SKU.m105251b(), this.f133895h);
            }
            if (!TextUtils.isEmpty(this.f133896i)) {
                jSONObject.put(EnumC35159v.ProductName.m105251b(), this.f133896i);
            }
            if (!TextUtils.isEmpty(this.f133897j)) {
                jSONObject.put(EnumC35159v.ProductBrand.m105251b(), this.f133897j);
            }
            if (this.f133898k != null) {
                jSONObject.put(EnumC35159v.ProductCategory.m105251b(), this.f133898k.m67674b());
            }
            if (this.f133899l != null) {
                jSONObject.put(EnumC35159v.Condition.m105251b(), this.f133899l.name());
            }
            if (!TextUtils.isEmpty(this.f133900m)) {
                jSONObject.put(EnumC35159v.ProductVariant.m105251b(), this.f133900m);
            }
            if (this.f133901n != null) {
                jSONObject.put(EnumC35159v.Rating.m105251b(), this.f133901n);
            }
            if (this.f133902o != null) {
                jSONObject.put(EnumC35159v.RatingAverage.m105251b(), this.f133902o);
            }
            if (this.f133903p != null) {
                jSONObject.put(EnumC35159v.RatingCount.m105251b(), this.f133903p);
            }
            if (this.f133904q != null) {
                jSONObject.put(EnumC35159v.RatingMax.m105251b(), this.f133904q);
            }
            if (!TextUtils.isEmpty(this.f133905r)) {
                jSONObject.put(EnumC35159v.AddressStreet.m105251b(), this.f133905r);
            }
            if (!TextUtils.isEmpty(this.f133906s)) {
                jSONObject.put(EnumC35159v.AddressCity.m105251b(), this.f133906s);
            }
            if (!TextUtils.isEmpty(this.f133907t)) {
                jSONObject.put(EnumC35159v.AddressRegion.m105251b(), this.f133907t);
            }
            if (!TextUtils.isEmpty(this.f133908u)) {
                jSONObject.put(EnumC35159v.AddressCountry.m105251b(), this.f133908u);
            }
            if (!TextUtils.isEmpty(this.f133909v)) {
                jSONObject.put(EnumC35159v.AddressPostalCode.m105251b(), this.f133909v);
            }
            if (this.f133910w != null) {
                jSONObject.put(EnumC35159v.Latitude.m105251b(), this.f133910w);
            }
            if (this.f133911x != null) {
                jSONObject.put(EnumC35159v.Longitude.m105251b(), this.f133911x);
            }
            if (this.f133912y.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                jSONObject.put(EnumC35159v.ImageCaptions.m105251b(), jSONArray);
                Iterator<String> it = this.f133912y.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
            }
            if (this.f133913z.size() > 0) {
                for (String str : this.f133913z.keySet()) {
                    jSONObject.put(str, this.f133913z.get(str));
                }
            }
            return jSONObject;
        } catch (JSONException e14) {
            e14.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: c */
    public ContentMetadata m105232c(Double d14, EnumC23111d enumC23111d) {
        this.f133893f = d14;
        this.f133894g = enumC23111d;
        return this;
    }

    /* renamed from: d */
    public ContentMetadata m105233d(String str) {
        this.f133896i = str;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public ContentMetadata m105234e(Double d14) {
        this.f133892e = d14;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        EnumC23109b enumC23109b = this.f133891d;
        parcel.writeString(enumC23109b != null ? enumC23109b.name() : "");
        parcel.writeSerializable(this.f133892e);
        parcel.writeSerializable(this.f133893f);
        EnumC23111d enumC23111d = this.f133894g;
        parcel.writeString(enumC23111d != null ? enumC23111d.name() : "");
        parcel.writeString(this.f133895h);
        parcel.writeString(this.f133896i);
        parcel.writeString(this.f133897j);
        EnumC23113f enumC23113f = this.f133898k;
        parcel.writeString(enumC23113f != null ? enumC23113f.m67674b() : "");
        EnumC35157b enumC35157b = this.f133899l;
        parcel.writeString(enumC35157b != null ? enumC35157b.name() : "");
        parcel.writeString(this.f133900m);
        parcel.writeSerializable(this.f133901n);
        parcel.writeSerializable(this.f133902o);
        parcel.writeSerializable(this.f133903p);
        parcel.writeSerializable(this.f133904q);
        parcel.writeString(this.f133905r);
        parcel.writeString(this.f133906s);
        parcel.writeString(this.f133907t);
        parcel.writeString(this.f133908u);
        parcel.writeString(this.f133909v);
        parcel.writeSerializable(this.f133910w);
        parcel.writeSerializable(this.f133911x);
        parcel.writeSerializable(this.f133912y);
        parcel.writeSerializable(this.f133913z);
    }

    public ContentMetadata() {
        this.f133912y = new ArrayList<>();
        this.f133913z = new HashMap<>();
    }

    public ContentMetadata(Parcel parcel) {
        this();
        this.f133891d = EnumC23109b.m67655b(parcel.readString());
        this.f133892e = (Double) parcel.readSerializable();
        this.f133893f = (Double) parcel.readSerializable();
        this.f133894g = EnumC23111d.m67670b(parcel.readString());
        this.f133895h = parcel.readString();
        this.f133896i = parcel.readString();
        this.f133897j = parcel.readString();
        this.f133898k = EnumC23113f.m67673i(parcel.readString());
        this.f133899l = EnumC35157b.m105238b(parcel.readString());
        this.f133900m = parcel.readString();
        this.f133901n = (Double) parcel.readSerializable();
        this.f133902o = (Double) parcel.readSerializable();
        this.f133903p = (Integer) parcel.readSerializable();
        this.f133904q = (Double) parcel.readSerializable();
        this.f133905r = parcel.readString();
        this.f133906s = parcel.readString();
        this.f133907t = parcel.readString();
        this.f133908u = parcel.readString();
        this.f133909v = parcel.readString();
        this.f133910w = (Double) parcel.readSerializable();
        this.f133911x = (Double) parcel.readSerializable();
        this.f133912y.addAll((ArrayList) parcel.readSerializable());
        this.f133913z.putAll((HashMap) parcel.readSerializable());
    }
}
