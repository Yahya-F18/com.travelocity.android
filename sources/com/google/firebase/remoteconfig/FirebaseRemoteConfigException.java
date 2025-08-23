package com.google.firebase.remoteconfig;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;

/* loaded from: classes10.dex */
public class FirebaseRemoteConfigException extends FirebaseException {

    /* renamed from: d */
    public final EnumC19407a f64111d;

    /* renamed from: com.google.firebase.remoteconfig.FirebaseRemoteConfigException$a */
    public enum EnumC19407a {
        UNKNOWN(0),
        CONFIG_UPDATE_STREAM_ERROR(1),
        CONFIG_UPDATE_MESSAGE_INVALID(2),
        CONFIG_UPDATE_NOT_FETCHED(3),
        CONFIG_UPDATE_UNAVAILABLE(4);


        /* renamed from: d */
        public final int f64118d;

        EnumC19407a(int i14) {
            this.f64118d = i14;
        }
    }

    public FirebaseRemoteConfigException(@NonNull String str) {
        super(str);
        this.f64111d = EnumC19407a.UNKNOWN;
    }

    public FirebaseRemoteConfigException(@NonNull String str, Throwable th4) {
        super(str, th4);
        this.f64111d = EnumC19407a.UNKNOWN;
    }

    public FirebaseRemoteConfigException(@NonNull String str, @NonNull EnumC19407a enumC19407a) {
        super(str);
        this.f64111d = enumC19407a;
    }

    public FirebaseRemoteConfigException(@NonNull String str, Throwable th4, @NonNull EnumC19407a enumC19407a) {
        super(str, th4);
        this.f64111d = enumC19407a;
    }
}
