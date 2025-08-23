package com.quantummetric.instrument.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.quantummetric.instrument.BuildConfig;
import java.util.Date;
import org.json.JSONArray;

/* renamed from: com.quantummetric.instrument.internal.c */
/* loaded from: classes11.dex */
public final class C19959c implements InterfaceC19992dd {

    /* renamed from: a */
    private final String f67083a;

    /* renamed from: b */
    private final String f67084b;

    /* renamed from: c */
    private final String f67085c;

    /* renamed from: d */
    private final String f67086d;

    /* renamed from: e */
    private final String f67087e;

    public C19959c(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f67083a = packageInfo != null ? packageInfo.versionName : "";
            this.f67084b = packageInfo != null ? Integer.toString(packageInfo.versionCode) : "";
            this.f67085c = packageInfo != null ? packageInfo.packageName : "";
            this.f67086d = C20037n.f67950a;
            this.f67087e = m56567a(context);
        } catch (PackageManager.NameNotFoundException e14) {
            throw new RuntimeException(e14);
        }
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: a */
    public final String mo56568a() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: b */
    public final String mo56569b() {
        return Integer.toString(BuildConfig.VERSION_CODE);
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: c */
    public final String mo56570c() {
        return BuildConfig.GIT_HASH;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: d */
    public final String mo56571d() {
        return BuildConfig.GIT_TIME;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: e */
    public final String mo56572e() {
        return C20037n.f67951b ? this.f67086d : BuildConfig.VERSION_NAME;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: f */
    public final String mo56573f() {
        return "6ea8315c " + new Date(Long.parseLong(BuildConfig.GIT_TIME) * 1000).toString() + " release";
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: g */
    public final String mo56574g() {
        return this.f67086d;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: h */
    public final String mo56575h() {
        return this.f67083a;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: i */
    public final String mo56576i() {
        return this.f67084b;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: j */
    public final String mo56577j() {
        return this.f67085c;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: k */
    public final String mo56578k() {
        return this.f67087e;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19992dd
    /* renamed from: l */
    public final JSONArray mo56579l() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);
        if (!C20020ed.m57232b(C20037n.f67950a)) {
            jSONArray.put(PhoneLaunchActivity.TAG);
        }
        return jSONArray;
    }

    /* renamed from: a */
    private static String m56567a(Context context) {
        String string;
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            string = applicationInfo.labelRes == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getApplicationContext().getString(applicationInfo.labelRes);
        } catch (Exception unused) {
            string = "";
        }
        return string.matches("^[a-zA-Z_0-9 \\- \\! \\( \\) \\? \\:]*") ? string : "App";
    }
}
