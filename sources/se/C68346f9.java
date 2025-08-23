package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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
import md0.ef1;
import md0.fq0;
import md0.sg2;
import md0.vg2;
import md0.xl0;
import md0.xq4;
import org.jetbrains.annotations.NotNull;
import p288he.C31906j2;
import p405le.C43643d;
import p405le.C43666o0;

/* compiled from: OffersInquiryFormLayoutSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lse/f9;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__submitButton", "d", "__formInput", "e", "__disclaimer", PhoneLaunchActivity.TAG, "__bookNowMessaging", "g", "__datePicker", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.f9 */
/* loaded from: classes13.dex */
public final class C68346f9 {

    /* renamed from: a */
    @NotNull
    public static final C68346f9 f273646a = new C68346f9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __submitButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __formInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookNowMessaging;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __datePicker;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f273654i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C43666o0.f174847a.m137102a()).m146494a());
        __submitButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("OffersInquiryFormInputElement", C41063f.m123530q("EGDSBasicCheckBox", "EGDSBasicSelect", "EGDSTextAreaInputField", "EGDSTextInputField", "OffersInquiryPhoneInputField")).m146496c(C68320d9.f273498a.m214228a()).m146494a());
        __formInput = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(C31906j2.f119926a.m94593a()).m146494a());
        __disclaimer = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("OffersInquiryFormBookNowMessaging", C41062e.m123518e("OffersInquiryFormBookNowMessaging")).m146496c(C68294b9.f273371a.m214202a()).m146494a());
        __bookNowMessaging = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSDateRangePicker", C41062e.m123518e("EGDSDateRangePicker")).m146496c(C68513s7.f274505a.m214421a()).m146494a());
        __datePicker = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("header", companion.m149368a()).m146484c(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q).m146484c(), new C46499t.a("submitButton", xq4.INSTANCE.m162441a()).m146486e(listM123530q2).m146484c(), new C46499t.a("formInput", C46503v.m146497a(C46503v.m146498b(vg2.INSTANCE.m161169a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("disclaimer", C46503v.m146497a(C46503v.m146498b(fq0.INSTANCE.m150115a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("bookNowMessaging", sg2.INSTANCE.m157991a()).m146486e(listM123530q5).m146484c(), new C46499t.a("datePicker", xl0.INSTANCE.m162361a()).m146486e(listM123530q6).m146484c(), new C46499t.a("footer", companion.m149368a()).m146484c());
        f273654i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214254a() {
        return __root;
    }
}
