package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import p007a5.C0242b;
import p799z4.AbstractC86769a;

/* compiled from: com.google.android.gms:play-services-auth@@21.3.0 */
/* loaded from: classes10.dex */
final class zbv implements AbstractC86769a.a {
    final /* synthetic */ SignInHubActivity zba;

    public /* synthetic */ zbv(SignInHubActivity signInHubActivity, zbw zbwVar) {
        this.zba = signInHubActivity;
    }

    @Override // p799z4.AbstractC86769a.a
    public final C0242b onCreateLoader(int i14, Bundle bundle) {
        return new zbc(this.zba, GoogleApiClient.getAllClients());
    }

    @Override // p799z4.AbstractC86769a.a
    public final /* bridge */ /* synthetic */ void onLoadFinished(C0242b c0242b, Object obj) {
        SignInHubActivity signInHubActivity = this.zba;
        signInHubActivity.setResult(signInHubActivity.zbe, signInHubActivity.zbf);
        this.zba.finish();
    }

    @Override // p799z4.AbstractC86769a.a
    public final void onLoaderReset(C0242b c0242b) {
    }
}
