package com.google.android.libraries.places.internal;

import io.ably.lib.util.AgentHeaderCreator;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;
import mm3.C52609q;
import mm3.C52614v;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbch extends zzaxf {

    /* renamed from: a */
    public static final /* synthetic */ int f61274a = 0;
    private static final boolean zza = zzavj.zza(zzbch.class.getClassLoader());

    @Override // com.google.android.libraries.places.internal.zzawz
    public final zzaxe zza(URI uri, zzawx zzawxVar) {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String str = (String) C52609q.m165297r(uri.getPath(), "targetPath");
        C52609q.m165292m(str.startsWith(AgentHeaderCreator.AGENT_DIVIDER), "the path component (%s) of the target (%s) must start with '/'", str, uri);
        return new zzbcg(uri.getAuthority(), str.substring(1), zzawxVar, zzbda.zzm, C52614v.m165328c(), zza);
    }

    @Override // com.google.android.libraries.places.internal.zzawz
    public final String zzb() {
        return "dns";
    }

    @Override // com.google.android.libraries.places.internal.zzaxf
    public final boolean zzc() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzaxf
    public final int zzd() {
        return 5;
    }

    @Override // com.google.android.libraries.places.internal.zzaxf
    public final Collection zze() {
        return Collections.singleton(InetSocketAddress.class);
    }
}
