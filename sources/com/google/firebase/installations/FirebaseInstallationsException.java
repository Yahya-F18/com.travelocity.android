package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;

/* loaded from: classes10.dex */
public class FirebaseInstallationsException extends FirebaseException {

    /* renamed from: d */
    @NonNull
    public final EnumC19321a f63840d;

    /* renamed from: com.google.firebase.installations.FirebaseInstallationsException$a */
    public enum EnumC19321a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public FirebaseInstallationsException(@NonNull EnumC19321a enumC19321a) {
        this.f63840d = enumC19321a;
    }

    public FirebaseInstallationsException(@NonNull String str, @NonNull EnumC19321a enumC19321a) {
        super(str);
        this.f63840d = enumC19321a;
    }
}
