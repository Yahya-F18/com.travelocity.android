package bn3;

import android.text.TextUtils;
import com.google.firebase.abt.AbtException;
import en3.InterfaceC25292a;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* compiled from: AbtExperimentInfo.java */
/* renamed from: bn3.a */
/* loaded from: classes10.dex */
public class C6754a {

    /* renamed from: g */
    public static final String[] f35342g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* renamed from: h */
    public static final DateFormat f35343h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* renamed from: a */
    public final String f35344a;

    /* renamed from: b */
    public final String f35345b;

    /* renamed from: c */
    public final String f35346c;

    /* renamed from: d */
    public final Date f35347d;

    /* renamed from: e */
    public final long f35348e;

    /* renamed from: f */
    public final long f35349f;

    public C6754a(String str, String str2, String str3, Date date, long j14, long j15) {
        this.f35344a = str;
        this.f35345b = str2;
        this.f35346c = str3;
        this.f35347d = date;
        this.f35348e = j14;
        this.f35349f = j15;
    }

    /* renamed from: a */
    public static C6754a m29154a(InterfaceC25292a.c cVar) {
        String str = cVar.f91183d;
        if (str == null) {
            str = "";
        }
        return new C6754a(cVar.f91181b, String.valueOf(cVar.f91182c), str, new Date(cVar.f91192m), cVar.f91184e, cVar.f91189j);
    }

    /* renamed from: b */
    public static C6754a m29155b(Map<String, String> map) throws AbtException, NumberFormatException, ParseException {
        m29156g(map);
        try {
            return new C6754a(map.get("experimentId"), map.get("variantId"), map.containsKey("triggerEvent") ? map.get("triggerEvent") : "", f35343h.parse(map.get("experimentStartTime")), Long.parseLong(map.get("triggerTimeoutMillis")), Long.parseLong(map.get("timeToLiveMillis")));
        } catch (NumberFormatException e14) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e14);
        } catch (ParseException e15) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e15);
        }
    }

    /* renamed from: g */
    public static void m29156g(Map<String, String> map) throws AbtException {
        ArrayList arrayList = new ArrayList();
        for (String str : f35342g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    /* renamed from: c */
    public String m29157c() {
        return this.f35344a;
    }

    /* renamed from: d */
    public long m29158d() {
        return this.f35347d.getTime();
    }

    /* renamed from: e */
    public String m29159e() {
        return this.f35345b;
    }

    /* renamed from: f */
    public InterfaceC25292a.c m29160f(String str) {
        InterfaceC25292a.c cVar = new InterfaceC25292a.c();
        cVar.f91180a = str;
        cVar.f91192m = m29158d();
        cVar.f91181b = this.f35344a;
        cVar.f91182c = this.f35345b;
        cVar.f91183d = TextUtils.isEmpty(this.f35346c) ? null : this.f35346c;
        cVar.f91184e = this.f35348e;
        cVar.f91189j = this.f35349f;
        return cVar;
    }
}
