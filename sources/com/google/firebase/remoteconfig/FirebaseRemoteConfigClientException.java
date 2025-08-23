package com.google.firebase.remoteconfig;

import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;

/* loaded from: classes10.dex */
public class FirebaseRemoteConfigClientException extends FirebaseRemoteConfigException {
    public FirebaseRemoteConfigClientException(@NonNull String str) {
        super(str);
    }

    public FirebaseRemoteConfigClientException(@NonNull String str, Throwable th4) {
        super(str, th4);
    }

    public FirebaseRemoteConfigClientException(@NonNull String str, @NonNull FirebaseRemoteConfigException.EnumC19407a enumC19407a) {
        super(str, enumC19407a);
    }

    public FirebaseRemoteConfigClientException(@NonNull String str, Throwable th4, @NonNull FirebaseRemoteConfigException.EnumC19407a enumC19407a) {
        super(str, th4, enumC19407a);
    }
}
