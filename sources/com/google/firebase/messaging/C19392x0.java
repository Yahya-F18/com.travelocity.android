package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import java.util.regex.Pattern;

/* compiled from: TopicOperation.java */
/* renamed from: com.google.firebase.messaging.x0 */
/* loaded from: classes10.dex */
public final class C19392x0 {

    /* renamed from: d */
    public static final Pattern f64043d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* renamed from: a */
    public final String f64044a;

    /* renamed from: b */
    public final String f64045b;

    /* renamed from: c */
    public final String f64046c;

    public C19392x0(String str, String str2) {
        this.f64044a = m53629d(str2, str);
        this.f64045b = str;
        this.f64046c = str + "!" + str2;
    }

    /* renamed from: a */
    public static C19392x0 m53628a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new C19392x0(strArrSplit[0], strArrSplit[1]);
    }

    @NonNull
    /* renamed from: d */
    public static String m53629d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f64043d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    /* renamed from: b */
    public String m53630b() {
        return this.f64045b;
    }

    /* renamed from: c */
    public String m53631c() {
        return this.f64044a;
    }

    /* renamed from: e */
    public String m53632e() {
        return this.f64046c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19392x0)) {
            return false;
        }
        C19392x0 c19392x0 = (C19392x0) obj;
        return this.f64044a.equals(c19392x0.f64044a) && this.f64045b.equals(c19392x0.f64045b);
    }

    public int hashCode() {
        return Objects.hashCode(this.f64045b, this.f64044a);
    }
}
