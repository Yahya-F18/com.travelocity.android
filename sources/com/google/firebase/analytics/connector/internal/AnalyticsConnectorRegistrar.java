package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import do3.InterfaceC22840d;
import dp3.C22895h;
import en3.C25293b;
import en3.InterfaceC25292a;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
@Keep
@KeepForSdk
/* loaded from: classes10.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    @KeepForSdk
    public List<C32502c<?>> getComponents() {
        return Arrays.asList(C32502c.m96209e(InterfaceC25292a.class).m96224b(C32516q.m96277l(FirebaseApp.class)).m96224b(C32516q.m96277l(Context.class)).m96224b(C32516q.m96277l(InterfaceC22840d.class)).m96228f(new InterfaceC32506g() { // from class: fn3.a
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return C25293b.m75067h((FirebaseApp) interfaceC32503d.mo96197a(FirebaseApp.class), (Context) interfaceC32503d.mo96197a(Context.class), (InterfaceC22840d) interfaceC32503d.mo96197a(InterfaceC22840d.class));
            }
        }).m96227e().m96226d(), C22895h.m67060b("fire-analytics", "22.2.0"));
    }
}
