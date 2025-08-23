package io.branch.indexing;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.branch.referral.C35122c;
import io.branch.referral.C35134i;
import io.branch.referral.C35148o;
import io.branch.referral.C35149o0;
import io.branch.referral.EnumC35159v;
import io.branch.referral.util.ContentMetadata;
import io.branch.referral.util.LinkProperties;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class BranchUniversalObject implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C35115a();

    /* renamed from: d */
    public String f133635d;

    /* renamed from: e */
    public String f133636e;

    /* renamed from: f */
    public String f133637f;

    /* renamed from: g */
    public String f133638g;

    /* renamed from: h */
    public String f133639h;

    /* renamed from: i */
    public ContentMetadata f133640i;

    /* renamed from: j */
    public EnumC35116b f133641j;

    /* renamed from: k */
    public final ArrayList<String> f133642k;

    /* renamed from: l */
    public long f133643l;

    /* renamed from: m */
    public EnumC35116b f133644m;

    /* renamed from: n */
    public long f133645n;

    /* renamed from: io.branch.indexing.BranchUniversalObject$a */
    public class C35115a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BranchUniversalObject createFromParcel(Parcel parcel) {
            return new BranchUniversalObject(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BranchUniversalObject[] newArray(int i14) {
            return new BranchUniversalObject[i14];
        }
    }

    /* renamed from: io.branch.indexing.BranchUniversalObject$b */
    public enum EnumC35116b {
        PUBLIC,
        PRIVATE
    }

    public /* synthetic */ BranchUniversalObject(Parcel parcel, C35115a c35115a) {
        this(parcel);
    }

    /* renamed from: a */
    public JSONObject m104756a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectM105231b = this.f133640i.m105231b();
            Iterator<String> itKeys = jSONObjectM105231b.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectM105231b.get(next));
            }
            if (!TextUtils.isEmpty(this.f133637f)) {
                jSONObject.put(EnumC35159v.ContentTitle.m105251b(), this.f133637f);
            }
            if (!TextUtils.isEmpty(this.f133635d)) {
                jSONObject.put(EnumC35159v.CanonicalIdentifier.m105251b(), this.f133635d);
            }
            if (!TextUtils.isEmpty(this.f133636e)) {
                jSONObject.put(EnumC35159v.CanonicalUrl.m105251b(), this.f133636e);
            }
            if (this.f133642k.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = this.f133642k.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(EnumC35159v.ContentKeyWords.m105251b(), jSONArray);
            }
            if (!TextUtils.isEmpty(this.f133638g)) {
                jSONObject.put(EnumC35159v.ContentDesc.m105251b(), this.f133638g);
            }
            if (!TextUtils.isEmpty(this.f133639h)) {
                jSONObject.put(EnumC35159v.ContentImgUrl.m105251b(), this.f133639h);
            }
            if (this.f133643l > 0) {
                jSONObject.put(EnumC35159v.ContentExpiryTime.m105251b(), this.f133643l);
            }
            jSONObject.put(EnumC35159v.PublicallyIndexable.m105251b(), m104764i());
            jSONObject.put(EnumC35159v.LocallyIndexable.m105251b(), m104763h());
            jSONObject.put(EnumC35159v.CreationTimestamp.m105251b(), this.f133645n);
            return jSONObject;
        } catch (JSONException e14) {
            C35134i.m105067a(e14.getMessage());
            return jSONObject;
        }
    }

    /* renamed from: b */
    public void m104757b(@NonNull Context context, @NonNull LinkProperties linkProperties, C35122c.d dVar) {
        if (!C35149o0.m105192d(context) || dVar == null) {
            m104760e(context, linkProperties).m105183e(dVar);
        } else {
            dVar.mo41029a(m104760e(context, linkProperties).m105184f(), null);
        }
    }

    /* renamed from: c */
    public ContentMetadata m104758c() {
        return this.f133640i;
    }

    /* renamed from: d */
    public JSONArray m104759d() {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f133642k.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public final C35148o m104760e(@NonNull Context context, @NonNull LinkProperties linkProperties) {
        return m104761f(new C35148o(context), linkProperties);
    }

    /* renamed from: f */
    public final C35148o m104761f(@NonNull C35148o c35148o, @NonNull LinkProperties linkProperties) throws JSONException {
        if (linkProperties.m105247i() != null) {
            c35148o.mo105182b(linkProperties.m105247i());
        }
        if (linkProperties.m105244f() != null) {
            c35148o.m105189k(linkProperties.m105244f());
        }
        if (linkProperties.m105240b() != null) {
            c35148o.m105185g(linkProperties.m105240b());
        }
        if (linkProperties.m105242d() != null) {
            c35148o.m105187i(linkProperties.m105242d());
        }
        if (linkProperties.m105246h() != null) {
            c35148o.m105190l(linkProperties.m105246h());
        }
        if (linkProperties.m105241c() != null) {
            c35148o.m105186h(linkProperties.m105241c());
        }
        if (linkProperties.m105245g() > 0) {
            c35148o.m105188j(linkProperties.m105245g());
        }
        if (!TextUtils.isEmpty(this.f133637f)) {
            c35148o.mo105181a(EnumC35159v.ContentTitle.m105251b(), this.f133637f);
        }
        if (!TextUtils.isEmpty(this.f133635d)) {
            c35148o.mo105181a(EnumC35159v.CanonicalIdentifier.m105251b(), this.f133635d);
        }
        if (!TextUtils.isEmpty(this.f133636e)) {
            c35148o.mo105181a(EnumC35159v.CanonicalUrl.m105251b(), this.f133636e);
        }
        JSONArray jSONArrayM104759d = m104759d();
        if (jSONArrayM104759d.length() > 0) {
            c35148o.mo105181a(EnumC35159v.ContentKeyWords.m105251b(), jSONArrayM104759d);
        }
        if (!TextUtils.isEmpty(this.f133638g)) {
            c35148o.mo105181a(EnumC35159v.ContentDesc.m105251b(), this.f133638g);
        }
        if (!TextUtils.isEmpty(this.f133639h)) {
            c35148o.mo105181a(EnumC35159v.ContentImgUrl.m105251b(), this.f133639h);
        }
        if (this.f133643l > 0) {
            c35148o.mo105181a(EnumC35159v.ContentExpiryTime.m105251b(), "" + this.f133643l);
        }
        c35148o.mo105181a(EnumC35159v.PublicallyIndexable.m105251b(), "" + m104764i());
        JSONObject jSONObjectM105231b = this.f133640i.m105231b();
        try {
            Iterator<String> itKeys = jSONObjectM105231b.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                c35148o.mo105181a(next, jSONObjectM105231b.get(next));
            }
        } catch (JSONException e14) {
            e14.printStackTrace();
        }
        HashMap<String, String> mapM105243e = linkProperties.m105243e();
        for (String str : mapM105243e.keySet()) {
            c35148o.mo105181a(str, mapM105243e.get(str));
        }
        return c35148o;
    }

    /* renamed from: g */
    public String m104762g(@NonNull Context context, @NonNull LinkProperties linkProperties) {
        return m104760e(context, linkProperties).m105184f();
    }

    /* renamed from: h */
    public boolean m104763h() {
        return this.f133644m == EnumC35116b.PUBLIC;
    }

    /* renamed from: i */
    public boolean m104764i() {
        return this.f133641j == EnumC35116b.PUBLIC;
    }

    /* renamed from: j */
    public BranchUniversalObject m104765j(@NonNull String str) {
        this.f133635d = str;
        return this;
    }

    /* renamed from: k */
    public BranchUniversalObject m104766k(@NonNull String str) {
        this.f133636e = str;
        return this;
    }

    /* renamed from: n */
    public BranchUniversalObject m104767n(@NonNull String str) {
        this.f133639h = str;
        return this;
    }

    /* renamed from: o */
    public BranchUniversalObject m104768o(@NonNull String str) {
        this.f133637f = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeLong(this.f133645n);
        parcel.writeString(this.f133635d);
        parcel.writeString(this.f133636e);
        parcel.writeString(this.f133637f);
        parcel.writeString(this.f133638g);
        parcel.writeString(this.f133639h);
        parcel.writeLong(this.f133643l);
        parcel.writeInt(this.f133641j.ordinal());
        parcel.writeSerializable(this.f133642k);
        parcel.writeParcelable(this.f133640i, i14);
        parcel.writeInt(this.f133644m.ordinal());
    }

    public BranchUniversalObject() {
        this.f133640i = new ContentMetadata();
        this.f133642k = new ArrayList<>();
        this.f133635d = "";
        this.f133636e = "";
        this.f133637f = "";
        this.f133638g = "";
        EnumC35116b enumC35116b = EnumC35116b.PUBLIC;
        this.f133641j = enumC35116b;
        this.f133644m = enumC35116b;
        this.f133643l = 0L;
        this.f133645n = System.currentTimeMillis();
    }

    public BranchUniversalObject(Parcel parcel) {
        this();
        this.f133645n = parcel.readLong();
        this.f133635d = parcel.readString();
        this.f133636e = parcel.readString();
        this.f133637f = parcel.readString();
        this.f133638g = parcel.readString();
        this.f133639h = parcel.readString();
        this.f133643l = parcel.readLong();
        this.f133641j = EnumC35116b.values()[parcel.readInt()];
        ArrayList arrayList = (ArrayList) parcel.readSerializable();
        if (arrayList != null) {
            this.f133642k.addAll(arrayList);
        }
        this.f133640i = (ContentMetadata) parcel.readParcelable(ContentMetadata.class.getClassLoader());
        this.f133644m = EnumC35116b.values()[parcel.readInt()];
    }
}
