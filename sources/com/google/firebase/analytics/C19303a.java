package com.google.firebase.analytics;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR$\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006\u0018"}, m122960d2 = {"Lcom/google/firebase/analytics/a;", "", "<init>", "()V", "", "Lcom/google/firebase/analytics/FirebaseAnalytics$b;", "Lcom/google/firebase/analytics/FirebaseAnalytics$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "adPersonalization", "Lcom/google/firebase/analytics/FirebaseAnalytics$a;", "getAdPersonalization", "()Lcom/google/firebase/analytics/FirebaseAnalytics$a;", "b", "(Lcom/google/firebase/analytics/FirebaseAnalytics$a;)V", "adStorage", "getAdStorage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "adUserData", "getAdUserData", "d", "analyticsStorage", "getAnalyticsStorage", "e", "java.com.google.android.gmscore.integ.client.measurement_api_measurement_api"}, m122961k = 1, m122962mv = {2, 1, 0}, m122964xi = 48)
/* renamed from: com.google.firebase.analytics.a */
/* loaded from: classes10.dex */
public final class C19303a {

    /* renamed from: a */
    public FirebaseAnalytics.EnumC19301a f63823a;

    /* renamed from: b */
    public FirebaseAnalytics.EnumC19301a f63824b;

    /* renamed from: c */
    public FirebaseAnalytics.EnumC19301a f63825c;

    /* renamed from: d */
    public FirebaseAnalytics.EnumC19301a f63826d;

    @NotNull
    /* renamed from: a */
    public final Map<FirebaseAnalytics.EnumC19302b, FirebaseAnalytics.EnumC19301a> m53290a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FirebaseAnalytics.EnumC19301a enumC19301a = this.f63823a;
        if (enumC19301a != null) {
            linkedHashMap.put(FirebaseAnalytics.EnumC19302b.AD_STORAGE, enumC19301a);
        }
        FirebaseAnalytics.EnumC19301a enumC19301a2 = this.f63824b;
        if (enumC19301a2 != null) {
            linkedHashMap.put(FirebaseAnalytics.EnumC19302b.ANALYTICS_STORAGE, enumC19301a2);
        }
        FirebaseAnalytics.EnumC19301a enumC19301a3 = this.f63825c;
        if (enumC19301a3 != null) {
            linkedHashMap.put(FirebaseAnalytics.EnumC19302b.AD_USER_DATA, enumC19301a3);
        }
        FirebaseAnalytics.EnumC19301a enumC19301a4 = this.f63826d;
        if (enumC19301a4 != null) {
            linkedHashMap.put(FirebaseAnalytics.EnumC19302b.AD_PERSONALIZATION, enumC19301a4);
        }
        return linkedHashMap;
    }

    /* renamed from: b */
    public final void m53291b(FirebaseAnalytics.EnumC19301a enumC19301a) {
        this.f63826d = enumC19301a;
    }

    /* renamed from: c */
    public final void m53292c(FirebaseAnalytics.EnumC19301a enumC19301a) {
        this.f63823a = enumC19301a;
    }

    /* renamed from: d */
    public final void m53293d(FirebaseAnalytics.EnumC19301a enumC19301a) {
        this.f63825c = enumC19301a;
    }

    /* renamed from: e */
    public final void m53294e(FirebaseAnalytics.EnumC19301a enumC19301a) {
        this.f63824b = enumC19301a;
    }
}
