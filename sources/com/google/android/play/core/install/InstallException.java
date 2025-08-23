package com.google.android.play.core.install;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import em3.C25175a;
import java.util.Locale;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes10.dex */
public class InstallException extends ApiException {
    public InstallException(int i14) {
        super(new Status(i14, String.format(Locale.getDefault(), "Install Error(%d): %s", Integer.valueOf(i14), C25175a.m74844a(i14))));
        if (i14 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }
}
