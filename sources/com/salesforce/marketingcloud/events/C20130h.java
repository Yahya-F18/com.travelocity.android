package com.salesforce.marketingcloud.events;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.internal.C20164m;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.events.h */
/* loaded from: classes11.dex */
public final class C20130h {

    /* renamed from: a */
    @NotNull
    private final String f68640a;

    /* renamed from: b */
    @NotNull
    private final String f68641b;

    /* renamed from: c */
    private final Date f68642c;

    /* renamed from: d */
    private final List<C20129g> f68643d;

    /* renamed from: e */
    @NotNull
    private final List<C20127e> f68644e;

    /* renamed from: f */
    private String f68645f;

    public C20130h(@NotNull String id4, @NotNull String key, Date date, List<C20129g> list, @NotNull List<C20127e> outcomes, String str) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(outcomes, "outcomes");
        this.f68640a = id4;
        this.f68641b = key;
        this.f68642c = date;
        this.f68643d = list;
        this.f68644e = outcomes;
        this.f68645f = str;
    }

    @NotNull
    /* renamed from: a */
    public final String m57893a() {
        return this.f68640a;
    }

    @NotNull
    /* renamed from: b */
    public final String m57895b() {
        return this.f68641b;
    }

    /* renamed from: c */
    public final Date m57896c() {
        return this.f68642c;
    }

    /* renamed from: d */
    public final List<C20129g> m57897d() {
        return this.f68643d;
    }

    @NotNull
    /* renamed from: e */
    public final List<C20127e> m57898e() {
        return this.f68644e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20130h)) {
            return false;
        }
        C20130h c20130h = (C20130h) obj;
        return Intrinsics.m123810e(this.f68640a, c20130h.f68640a) && Intrinsics.m123810e(this.f68641b, c20130h.f68641b) && Intrinsics.m123810e(this.f68642c, c20130h.f68642c) && Intrinsics.m123810e(this.f68643d, c20130h.f68643d) && Intrinsics.m123810e(this.f68644e, c20130h.f68644e) && Intrinsics.m123810e(this.f68645f, c20130h.f68645f);
    }

    /* renamed from: f */
    public final String m57899f() {
        return this.f68645f;
    }

    /* renamed from: g */
    public final String m57900g() {
        return this.f68645f;
    }

    @NotNull
    /* renamed from: h */
    public final String m57901h() {
        return this.f68640a;
    }

    public int hashCode() {
        int iHashCode = ((this.f68640a.hashCode() * 31) + this.f68641b.hashCode()) * 31;
        Date date = this.f68642c;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        List<C20129g> list = this.f68643d;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.f68644e.hashCode()) * 31;
        String str = this.f68645f;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final String m57902i() {
        return this.f68641b;
    }

    @NotNull
    /* renamed from: j */
    public final List<C20127e> m57903j() {
        return this.f68644e;
    }

    /* renamed from: k */
    public final List<C20129g> m57904k() {
        return this.f68643d;
    }

    /* renamed from: l */
    public final Date m57905l() {
        return this.f68642c;
    }

    @NotNull
    /* renamed from: m */
    public final JSONObject m57906m() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.f68640a);
        jSONObject.put(Element.JSON_PROPERTY_KEY, this.f68641b);
        Date date = this.f68642c;
        if (date != null) {
            jSONObject.put("startDateUtc", C20164m.m58126a(date));
        }
        List<C20129g> list = this.f68643d;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C20129g) it.next()).m57886k());
            }
            Unit unit = Unit.f159932a;
            jSONObject.put("rules", jSONArray);
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator<T> it4 = this.f68644e.iterator();
        while (it4.hasNext()) {
            jSONArray2.put(((C20127e) it4.next()).m57873g());
        }
        Unit unit2 = Unit.f159932a;
        jSONObject.put("outcomes", jSONArray2);
        String str = this.f68645f;
        if (str != null) {
            jSONObject.put("evalLogic", str);
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "Trigger(id=" + this.f68640a + ", key=" + this.f68641b + ", startDateUtc=" + this.f68642c + ", rules=" + this.f68643d + ", outcomes=" + this.f68644e + ", evalLogic=" + this.f68645f + ")";
    }

    public /* synthetic */ C20130h(String str, String str2, Date date, List list, List list2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : date, (i14 & 8) != 0 ? null : list, list2, (i14 & 32) != 0 ? null : str3);
    }

    @NotNull
    /* renamed from: a */
    public final C20130h m57892a(@NotNull String id4, @NotNull String key, Date date, List<C20129g> list, @NotNull List<C20127e> outcomes, String str) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(outcomes, "outcomes");
        return new C20130h(id4, key, date, list, outcomes, str);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public C20130h(@org.jetbrains.annotations.NotNull org.json.JSONObject r21) {
        /*
            Method dump skipped, instructions count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.events.C20130h.<init>(org.json.JSONObject):void");
    }

    /* renamed from: a */
    public static /* synthetic */ C20130h m57891a(C20130h c20130h, String str, String str2, Date date, List list, List list2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = c20130h.f68640a;
        }
        if ((i14 & 2) != 0) {
            str2 = c20130h.f68641b;
        }
        if ((i14 & 4) != 0) {
            date = c20130h.f68642c;
        }
        if ((i14 & 8) != 0) {
            list = c20130h.f68643d;
        }
        if ((i14 & 16) != 0) {
            list2 = c20130h.f68644e;
        }
        if ((i14 & 32) != 0) {
            str3 = c20130h.f68645f;
        }
        List list3 = list2;
        String str4 = str3;
        return c20130h.m57892a(str, str2, date, list, list3, str4);
    }

    /* renamed from: a */
    public final void m57894a(String str) {
        this.f68645f = str;
    }
}
