package com.android.volley;

import android.content.Intent;
import p376ka.C38987h;

/* loaded from: classes12.dex */
public class AuthFailureError extends VolleyError {

    /* renamed from: f */
    public Intent f43763f;

    public AuthFailureError() {
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f43763f != null ? "User needs to (re)enter credentials." : super.getMessage();
    }

    public AuthFailureError(C38987h c38987h) {
        super(c38987h);
    }
}
