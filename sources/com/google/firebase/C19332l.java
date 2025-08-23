package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* compiled from: FirebaseOptions.java */
/* renamed from: com.google.firebase.l */
/* loaded from: classes10.dex */
public final class C19332l {

    /* renamed from: a */
    public final String f63866a;

    /* renamed from: b */
    public final String f63867b;

    /* renamed from: c */
    public final String f63868c;

    /* renamed from: d */
    public final String f63869d;

    /* renamed from: e */
    public final String f63870e;

    /* renamed from: f */
    public final String f63871f;

    /* renamed from: g */
    public final String f63872g;

    public C19332l(@NonNull String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f63867b = str;
        this.f63866a = str2;
        this.f63868c = str3;
        this.f63869d = str4;
        this.f63870e = str5;
        this.f63871f = str6;
        this.f63872g = str7;
    }

    /* renamed from: a */
    public static C19332l m53349a(@NonNull Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new C19332l(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    @NonNull
    /* renamed from: b */
    public String m53350b() {
        return this.f63866a;
    }

    @NonNull
    /* renamed from: c */
    public String m53351c() {
        return this.f63867b;
    }

    /* renamed from: d */
    public String m53352d() {
        return this.f63870e;
    }

    /* renamed from: e */
    public String m53353e() {
        return this.f63872g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19332l)) {
            return false;
        }
        C19332l c19332l = (C19332l) obj;
        return Objects.equal(this.f63867b, c19332l.f63867b) && Objects.equal(this.f63866a, c19332l.f63866a) && Objects.equal(this.f63868c, c19332l.f63868c) && Objects.equal(this.f63869d, c19332l.f63869d) && Objects.equal(this.f63870e, c19332l.f63870e) && Objects.equal(this.f63871f, c19332l.f63871f) && Objects.equal(this.f63872g, c19332l.f63872g);
    }

    public int hashCode() {
        return Objects.hashCode(this.f63867b, this.f63866a, this.f63868c, this.f63869d, this.f63870e, this.f63871f, this.f63872g);
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f63867b).add("apiKey", this.f63866a).add("databaseUrl", this.f63868c).add("gcmSenderId", this.f63870e).add("storageBucket", this.f63871f).add("projectId", this.f63872g).toString();
    }
}
