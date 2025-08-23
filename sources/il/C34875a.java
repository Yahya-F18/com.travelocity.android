package il;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50918ul;
import md0.C51324wk;
import md0.bl0;
import md0.bz4;
import md0.ef1;
import md0.le1;
import md0.me1;
import md0.nf2;
import md0.v33;
import md0.y43;
import md0.z43;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpdateNotificationQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lil/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__header", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__body", "d", "__onUIPrimaryButton", "e", "__button", PhoneLaunchActivity.TAG, "__updateButton", "g", "__onUITertiaryButton", "h", "__button1", "i", "__closeButton", "j", "__onRecommendedUpdateExperience", "k", "__header1", "l", "__body1", "m", "__onUIPrimaryButton1", "n", "__button2", "o", "__updateButton1", "p", "__onForceUpdateExperience", "q", "__appUpgradeNotification", "r", "__notification", "s", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: il.a */
/* loaded from: classes13.dex */
public final class C34875a {

    /* renamed from: a */
    @NotNull
    public static final C34875a f132891a = new C34875a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUIPrimaryButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updateButton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUITertiaryButton;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button1;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onRecommendedUpdateExperience;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUIPrimaryButton1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button2;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updateButton1;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onForceUpdateExperience;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __appUpgradeNotification;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __notification;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __header = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __body = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("primary", companion.m149368a()).m146484c());
        __onUIPrimaryButton = listM123518e3;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(listM123518e3).m146494a());
        __button = listM123530q;
        bl0.Companion companion2 = bl0.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("button", C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q).m146484c();
        C51324wk.Companion companion3 = C51324wk.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, new C46499t.a("clickStreamAnalytics", C46503v.m146498b(companion3.m161773a())).m146484c());
        __updateButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __onUITertiaryButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(listM123530q3).m146494a());
        __button1 = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q4).m146484c(), new C46499t.a("clickStreamAnalytics", C46503v.m146498b(companion3.m161773a())).m146484c());
        __closeButton = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("header", C46503v.m146498b(z43.INSTANCE.m163224a())).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("body", C46503v.m146498b(y43.INSTANCE.m162658a())).m146486e(listM123518e2).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("impressionAnalytics", C46503v.m146498b(companion3.m161773a())).m146484c();
        C50918ul.Companion companion4 = C50918ul.INSTANCE;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("updateButton", C46503v.m146498b(companion4.m159206a())).m146486e(listM123530q2).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_CLOSE_BUTTON, C46503v.m146498b(companion4.m159206a())).m146486e(listM123530q5).m146484c());
        __onRecommendedUpdateExperience = listM123530q6;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __header1 = listM123518e4;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __body1 = listM123518e5;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("primary", companion.m149368a()).m146484c());
        __onUIPrimaryButton1 = listM123518e6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(listM123518e6).m146494a());
        __button2 = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q7).m146484c(), new C46499t.a("clickStreamAnalytics", C46503v.m146498b(companion3.m161773a())).m146484c());
        __updateButton1 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("header", C46503v.m146498b(me1.INSTANCE.m153813a())).m146486e(listM123518e4).m146484c(), new C46499t.a("body", C46503v.m146498b(le1.INSTANCE.m153229a())).m146486e(listM123518e5).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(companion3.m161773a())).m146484c(), new C46499t.a("updateButton", C46503v.m146498b(companion4.m159206a())).m146486e(listM123530q8).m146484c());
        __onForceUpdateExperience = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RecommendedUpdateExperience", C41062e.m123518e("RecommendedUpdateExperience")).m146496c(listM123530q6).m146494a(), new C46501u.a("ForceUpdateExperience", C41062e.m123518e("ForceUpdateExperience")).m146496c(listM123530q9).m146494a());
        __appUpgradeNotification = listM123530q10;
        List<AbstractC46511z> listM123518e7 = C41062e.m123518e(new C46499t.a("appUpgradeNotification", bz4.INSTANCE.m148060a()).m146486e(listM123530q10).m146484c());
        __notification = listM123518e7;
        __root = C41062e.m123518e(new C46499t.a("notification", C46503v.m146498b(nf2.INSTANCE.m154384a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160724h6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e7).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m104336a() {
        return __root;
    }
}
