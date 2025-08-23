package com.google.android.engage.service;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* loaded from: classes10.dex */
public class AppEngageException extends ApiException {
    public AppEngageException(int i14) {
        super(new Status(i14, m49525b(i14)));
        if (i14 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }

    /* renamed from: b */
    public static String m49525b(int i14) {
        return String.format(Locale.getDefault(), "App Engage Service Error: %d", Integer.valueOf(i14));
    }

    /* renamed from: a */
    public int m49526a() {
        return super.getStatusCode();
    }

    @Override // com.google.android.gms.common.api.ApiException
    public int getStatusCode() {
        return super.getStatusCode();
    }

    public AppEngageException(int i14, @NonNull String str) {
        super(new Status(i14, m49525b(i14) + "\n" + str));
        if (i14 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }
}
