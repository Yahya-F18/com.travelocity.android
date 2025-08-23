package p253fy;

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
import md0.dg0;
import md0.ef1;
import md0.es4;
import md0.gv4;
import md0.gw4;
import md0.ht4;
import md0.mt4;
import md0.nv4;
import md0.os4;
import md0.qs4;
import md0.ss4;
import md0.sv4;
import md0.ur4;
import md0.ze1;
import org.jetbrains.annotations.NotNull;
import p646um.C76017m1;
import p646um.C76037r1;

/* compiled from: UniversalProfileAvatarChangeComponentFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lfy/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__avatar", "d", "__cameraAccess", "e", "__photoAccess", PhoneLaunchActivity.TAG, "__appPermission", "g", "__analytics1", "h", "__action", "i", "__choosePhotoButton", "j", "__choosePhotoSheet", "k", "__errorSummary", "l", "__acceptedFileFormatsValidation", "m", "__errorSummary1", "n", "__minFileSizeValidation", "o", "__imageDimensions", "p", "__errorSummary2", "q", "__minImageDimensionsValidation", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fy.g */
/* loaded from: classes15.dex */
public final class C28509g {

    /* renamed from: a */
    @NotNull
    public static final C28509g f105755a = new C28509g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __avatar;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cameraAccess;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __photoAccess;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __appPermission;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics1;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __choosePhotoButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __choosePhotoSheet;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorSummary;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __acceptedFileFormatsValidation;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorSummary1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __minFileSizeValidation;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __imageDimensions;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorSummary2;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __minImageDimensionsValidation;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: s */
    public static final int f105773s;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileImpressionAnalyticEvent", C41062e.m123518e("UniversalProfileImpressionAnalyticEvent")).m146496c(C76017m1.f308089a.m238090a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileAvatar", C41062e.m123518e("UniversalProfileAvatar")).m146496c(C28512j.f105795a.m84951a()).m146494a());
        __avatar = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("UniversalProfileDialog", C41062e.m123518e("UniversalProfileDialog"));
        C28526x c28526x = C28526x.f105864a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c28526x.m84965a()).m146494a());
        __cameraAccess = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileDialog", C41062e.m123518e("UniversalProfileDialog")).m146496c(c28526x.m84965a()).m146494a());
        __photoAccess = listM123530q4;
        gv4.Companion companion2 = gv4.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("cameraAccess", C46503v.m146498b(companion2.m150745a())).m146486e(listM123530q3).m146484c(), new C46499t.a("photoAccess", C46503v.m146498b(companion2.m150745a())).m146486e(listM123530q4).m146484c());
        __appPermission = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileInteractionAnalyticEvent", C41062e.m123518e("UniversalProfileInteractionAnalyticEvent")).m146496c(C76037r1.f308194a.m238110a()).m146494a());
        __analytics1 = listM123530q6;
        os4.Companion companion3 = os4.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m155200a())))).m146486e(listM123530q6).m146484c());
        __action = listM123518e;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileButton", C41062e.m123518e("UniversalProfileButton")).m146496c(C28514l.f105806a.m84953a()).m146494a(), new C46499t.a("action", C46503v.m146498b(es4.INSTANCE.m149594a())).m146486e(listM123518e).m146484c());
        __choosePhotoButton = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileChoosePhotoSheet", C41062e.m123518e("UniversalProfileChoosePhotoSheet")).m146496c(C28516n.f105818a.m84955a()).m146494a());
        __choosePhotoSheet = listM123530q8;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("UniversalProfileErrorSummary", C41062e.m123518e("UniversalProfileErrorSummary"));
        C28528z c28528z = C28528z.f105876a;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c28528z.m84967a()).m146494a());
        __errorSummary = listM123530q9;
        C46499t c46499tM146484c3 = new C46499t.a("fileFormats", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c();
        nv4.Companion companion4 = nv4.INSTANCE;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("errorSummary", C46503v.m146498b(companion4.m154696a())).m146486e(listM123530q9).m146484c());
        __acceptedFileFormatsValidation = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileErrorSummary", C41062e.m123518e("UniversalProfileErrorSummary")).m146496c(c28528z.m84967a()).m146494a());
        __errorSummary1 = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("sizeInMb", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c(), new C46499t.a("errorSummary", C46503v.m146498b(companion4.m154696a())).m146486e(listM123530q11).m146484c());
        __minFileSizeValidation = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Dimensions", C41062e.m123518e("Dimensions")).m146496c(C28499a.f105715a.m84938a()).m146494a());
        __imageDimensions = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileErrorSummary", C41062e.m123518e("UniversalProfileErrorSummary")).m146496c(c28528z.m84967a()).m146494a());
        __errorSummary2 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("imageDimensions", C46503v.m146498b(dg0.INSTANCE.m148837a())).m146486e(listM123530q13).m146484c(), new C46499t.a("errorSummary", C46503v.m146498b(companion4.m154696a())).m146486e(listM123530q14).m146484c());
        __minImageDimensionsValidation = listM123530q15;
        __root = C41063f.m123530q(new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m155200a())))).m146486e(listM123530q).m146484c(), new C46499t.a("avatar", C46503v.m146498b(ss4.INSTANCE.m158185a())).m146486e(listM123530q2).m146484c(), new C46499t.a("appPermission", C46503v.m146498b(qs4.INSTANCE.m156375a())).m146486e(listM123530q5).m146484c(), new C46499t.a("choosePhotoButton", C46503v.m146498b(ht4.INSTANCE.m151251a())).m146486e(listM123530q7).m146484c(), new C46499t.a("choosePhotoSheet", mt4.INSTANCE.m154067a()).m146486e(listM123530q8).m146484c(), new C46499t.a("acceptedFileFormatsValidation", C46503v.m146498b(ur4.INSTANCE.m159339a())).m146486e(listM123530q10).m146484c(), new C46499t.a("minFileSizeValidation", sv4.INSTANCE.m158231a()).m146486e(listM123530q12).m146484c(), new C46499t.a("minImageDimensionsValidation", C46503v.m146498b(gw4.INSTANCE.m150758a())).m146486e(listM123530q15).m146484c());
        f105773s = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m84948a() {
        return __root;
    }
}
