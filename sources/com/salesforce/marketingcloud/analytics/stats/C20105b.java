package com.salesforce.marketingcloud.analytics.stats;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import java.util.Date;
import org.json.JSONException;

/* renamed from: com.salesforce.marketingcloud.analytics.stats.b */
/* loaded from: classes11.dex */
public class C20105b {

    /* renamed from: f */
    public static final int f68378f = 100;

    /* renamed from: g */
    public static final int f68379g = 101;

    /* renamed from: h */
    public static final int f68380h = 102;

    /* renamed from: i */
    public static final int f68381i = 103;

    /* renamed from: j */
    public static final int f68382j = 104;

    /* renamed from: k */
    public static final int f68383k = 105;

    /* renamed from: l */
    public static final int f68384l = 106;

    /* renamed from: m */
    public static final int f68385m = 107;

    /* renamed from: a */
    C20107d f68386a;

    /* renamed from: b */
    private Integer f68387b;

    /* renamed from: c */
    private int f68388c;

    /* renamed from: d */
    private Date f68389d;

    /* renamed from: e */
    private boolean f68390e;

    private C20105b(Integer num, int i14, Date date, C20107d c20107d, boolean z14) {
        this.f68387b = num;
        this.f68388c = i14;
        this.f68389d = date;
        this.f68386a = c20107d;
        this.f68390e = z14;
    }

    @NonNull
    /* renamed from: a */
    public static C20105b m57704a(int i14, @NonNull Date date, @NonNull C20107d c20107d, boolean z14) {
        return new C20105b(null, i14, date, c20107d, z14);
    }

    /* renamed from: b */
    public Integer m57708b() {
        return this.f68387b;
    }

    @NonNull
    /* renamed from: c */
    public C20107d m57709c() {
        return this.f68386a;
    }

    /* renamed from: d */
    public int m57710d() {
        return this.f68388c;
    }

    /* renamed from: e */
    public boolean m57711e() {
        return this.f68390e;
    }

    /* renamed from: a */
    public void m57706a(@NonNull Date date) {
        int time = (int) ((date.getTime() - this.f68389d.getTime()) / 1000.0d);
        if (time <= 0) {
            time = 1;
        }
        try {
            this.f68386a.m57741b(time);
            this.f68390e = true;
        } catch (JSONException e14) {
            C20144g.m57928b(C20106c.f68391k, e14, "Unable to finalize event [%d]", Integer.valueOf(this.f68388c));
        }
    }

    @NonNull
    /* renamed from: a */
    public static C20105b m57703a(int i14, int i15, @NonNull Date date, @NonNull C20107d c20107d, boolean z14) {
        return new C20105b(Integer.valueOf(i14), i15, date, c20107d, z14);
    }

    @NonNull
    /* renamed from: a */
    public Date m57705a() {
        return this.f68389d;
    }

    /* renamed from: a */
    public void m57707a(boolean z14) {
        this.f68390e = z14;
    }
}
