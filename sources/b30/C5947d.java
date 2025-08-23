package b30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.bf1;
import md0.ef1;
import md0.hm3;
import md0.jm3;
import md0.k05;
import md0.l05;
import md0.pr4;
import md0.tq4;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43672r0;
import p405le.C43674s0;

/* compiled from: SponsoredContentVideoSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lb30/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__url", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__link", "e", "__thumbnail", PhoneLaunchActivity.TAG, "__firstQuartileAnalytics", "g", "__midpointAnalytics", "h", "__muteAnalytics", "i", "__thirdQuartileAnalytics", "j", "__unmuteAnalytics", "k", "__videoBufferingAnalytics", "l", "__videoCompleteAnalytics", "m", "__viewAnalytics", "n", "__verticalVideo", "o", "__horizontalVideo", "p", "__analytics1", "q", "__videoAnalyticsPayload", "r", "__audioDescriptions", "s", "__closedCaptions", "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b30.d */
/* loaded from: classes15.dex */
public final class C5947d {

    /* renamed from: a */
    @NotNull
    public static final C5947d f31162a = new C5947d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __url;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __link;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thumbnail;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __firstQuartileAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __midpointAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __muteAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thirdQuartileAnalytics;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __unmuteAnalytics;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __videoBufferingAnalytics;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __videoCompleteAnalytics;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewAnalytics;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __verticalVideo;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __horizontalVideo;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __videoAnalyticsPayload;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __audioDescriptions;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closedCaptions;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: u */
    public static final int f31182u;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("URI", C41063f.m123530q("ClipboardURI", "FBMessengerURI", "GenericURI", "GeoURI", "HttpURI", "MailToURI", "MobileAppURI", "RelativeURI", "SelfReferencedURI", "SMSToURI", "TelURI", "Uri", "WhatsappURI"));
        C43674s0 c43674s0 = C43674s0.f174879a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43674s0.m137110a()).m146494a());
        __url = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q2;
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q2).m146484c());
        __link = listM123518e;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("URI", C41063f.m123530q("ClipboardURI", "FBMessengerURI", "GenericURI", "GeoURI", "HttpURI", "MailToURI", "MobileAppURI", "RelativeURI", "SelfReferencedURI", "SMSToURI", "TelURI", "Uri", "WhatsappURI")).m146496c(c43674s0.m137110a()).m146494a());
        __thumbnail = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43672r0 c43672r0 = C43672r0.f174872a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c43672r0.m137108a()).m146494a());
        __firstQuartileAnalytics = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __midpointAnalytics = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __muteAnalytics = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __thirdQuartileAnalytics = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __unmuteAnalytics = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __videoBufferingAnalytics = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __videoCompleteAnalytics = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __viewAnalytics = listM123530q11;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("VideoResource", C41062e.m123518e("VideoResource"));
        C5949f c5949f = C5949f.f31186a;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c5949f.m26677a()).m146494a());
        __verticalVideo = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoResource", C41062e.m123518e("VideoResource")).m146496c(c5949f.m26677a()).m146494a());
        __horizontalVideo = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SponsoredContentVideoAnalytics", C41062e.m123518e("SponsoredContentVideoAnalytics")).m146496c(C5946c.f31145a.m26674a()).m146494a());
        __analytics1 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SponsoredVideoAnalyticsPayload", C41062e.m123518e("SponsoredVideoAnalyticsPayload")).m146496c(C5948e.f31183a.m26676a()).m146494a());
        __videoAnalyticsPayload = listM123530q15;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("VideoTextTrack", C41062e.m123518e("VideoTextTrack"));
        C5950g c5950g = C5950g.f31191a;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(c46499tM146484c4, aVar4.m146496c(c5950g.m26678a()).m146494a());
        __audioDescriptions = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VideoTextTrack", C41062e.m123518e("VideoTextTrack")).m146496c(c5950g.m26678a()).m146494a());
        __closedCaptions = listM123530q17;
        C46499t c46499tM146484c5 = new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("previewDuration", bf1.INSTANCE.m147782a()).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("videoAccessibility", companion.m149368a()).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("volumeButtonAccessibility", companion.m149368a()).m146484c();
        pr4.Companion companion3 = pr4.INSTANCE;
        C46499t c46499tM146484c9 = new C46499t.a("url", C46503v.m146498b(companion3.m155782a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("link", tq4.INSTANCE.m158733a()).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("thumbnail", C46503v.m146498b(companion3.m155782a())).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("firstQuartileAnalytics", companion2.m147017a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("midpointAnalytics", companion2.m147017a()).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("muteAnalytics", companion2.m147017a()).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("thirdQuartileAnalytics", companion2.m147017a()).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c16 = new C46499t.a("unmuteAnalytics", companion2.m147017a()).m146486e(listM123530q8).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a("videoBufferingAnalytics", companion2.m147017a()).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c18 = new C46499t.a("videoCompleteAnalytics", companion2.m147017a()).m146486e(listM123530q10).m146484c();
        C46499t c46499tM146484c19 = new C46499t.a("viewAnalytics", companion2.m147017a()).m146486e(listM123530q11).m146484c();
        k05.Companion companion4 = k05.INSTANCE;
        C46499t c46499tM146484c20 = new C46499t.a("verticalVideo", companion4.m152474a()).m146486e(listM123530q12).m146484c();
        C46499t c46499tM146484c21 = new C46499t.a("horizontalVideo", companion4.m152474a()).m146486e(listM123530q13).m146484c();
        C46499t c46499tM146484c22 = new C46499t.a("analytics", hm3.INSTANCE.m151142a()).m146486e(listM123530q14).m146484c();
        C46499t c46499tM146484c23 = new C46499t.a("videoAnalyticsPayload", jm3.INSTANCE.m152233a()).m146486e(listM123530q15).m146484c();
        l05.Companion companion5 = l05.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, c46499tM146484c16, c46499tM146484c17, c46499tM146484c18, c46499tM146484c19, c46499tM146484c20, c46499tM146484c21, c46499tM146484c22, c46499tM146484c23, new C46499t.a("audioDescriptions", C46503v.m146497a(C46503v.m146498b(companion5.m153019a()))).m146486e(listM123530q16).m146484c(), new C46499t.a("closedCaptions", C46503v.m146497a(C46503v.m146498b(companion5.m153019a()))).m146486e(listM123530q17).m146484c());
        f31182u = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m26675a() {
        return __root;
    }
}
