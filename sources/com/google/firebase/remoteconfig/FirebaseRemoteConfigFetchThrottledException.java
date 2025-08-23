package com.google.firebase.remoteconfig;

/* loaded from: classes10.dex */
public class FirebaseRemoteConfigFetchThrottledException extends FirebaseRemoteConfigException {

    /* renamed from: e */
    public final long f64119e;

    public FirebaseRemoteConfigFetchThrottledException(long j14) {
        this("Fetch was throttled.", j14);
    }

    public FirebaseRemoteConfigFetchThrottledException(String str, long j14) {
        super(str);
        this.f64119e = j14;
    }
}
