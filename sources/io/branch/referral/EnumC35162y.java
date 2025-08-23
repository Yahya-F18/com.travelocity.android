package io.branch.referral;

/* compiled from: Defines.java */
/* renamed from: io.branch.referral.y */
/* loaded from: classes11.dex */
public enum EnumC35162y {
    GetURL("v1/url"),
    GetApp("v1/app-link-settings"),
    RegisterInstall("v1/install"),
    RegisterOpen("v1/open"),
    ContentEvent("v1/content-events"),
    TrackStandardEvent("v2/event/standard"),
    TrackCustomEvent("v2/event/custom"),
    GetLATD("v1/cpid/latd"),
    QRCode("v1/qr-code");


    /* renamed from: d */
    public final String f134161d;

    EnumC35162y(String str) {
        this.f134161d = str;
    }

    /* renamed from: b */
    public String m105257b() {
        return this.f134161d;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f134161d;
    }
}
