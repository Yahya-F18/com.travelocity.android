package com.google.firebase.remoteconfig;

import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;

/* loaded from: classes10.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {

    /* renamed from: e */
    public final int f64120e;

    public FirebaseRemoteConfigServerException(int i14, @NonNull String str) {
        super(str);
        this.f64120e = i14;
    }

    /* renamed from: a */
    public int m53725a() {
        return this.f64120e;
    }

    public FirebaseRemoteConfigServerException(int i14, @NonNull String str, Throwable th4) {
        super(str, th4);
        this.f64120e = i14;
    }

    public FirebaseRemoteConfigServerException(@NonNull String str, @NonNull FirebaseRemoteConfigException.EnumC19407a enumC19407a) {
        super(str, enumC19407a);
        this.f64120e = -1;
    }

    public FirebaseRemoteConfigServerException(int i14, @NonNull String str, @NonNull FirebaseRemoteConfigException.EnumC19407a enumC19407a) {
        super(str, enumC19407a);
        this.f64120e = i14;
    }
}
