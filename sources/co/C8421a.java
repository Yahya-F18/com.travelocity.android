package co;

import ao.C4962a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.af1;
import md0.bl0;
import md0.ef1;
import md0.fq0;
import md0.jq4;
import md0.kg0;
import md0.mg0;
import md0.tg0;
import md0.ug0;
import md0.vg0;
import org.jetbrains.annotations.NotNull;
import p288he.C31880d0;
import p288he.C31906j2;
import p405le.C43666o0;
import p405le.C43668p0;
import p710wn.C80067a;
import p710wn.C80068b;
import p710wn.C80069c;
import p782yn.C85764a;
import p782yn.C85765b;

/* compiled from: DirectFeedbackPageFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lco/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__subtitle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__elements", "d", "__footer", "e", "__action", PhoneLaunchActivity.TAG, "__commands", "g", "__displayConditions", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: co.a */
/* loaded from: classes14.dex */
public final class C8421a {

    /* renamed from: a */
    @NotNull
    public static final C8421a f42984a = new C8421a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subtitle;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __commands;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayConditions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f42992i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem"));
        C31906j2 c31906j2 = C31906j2.f119926a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31906j2.m94593a()).m146494a());
        __subtitle = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSErrorSummary", C41062e.m123518e("EGDSErrorSummary"));
        C31880d0 c31880d0 = C31880d0.f119840a;
        C46501u c46501uM146494a = aVar2.m146496c(c31880d0.m94567a()).m146494a();
        C46501u.a aVar3 = new C46501u.a("DirectFeedbackTextList", C41062e.m123518e("DirectFeedbackTextList"));
        C8424d c8424d = C8424d.f43003a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, c46501uM146494a, aVar3.m146496c(c8424d.m34354a()).m146494a(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(c31906j2.m94593a()).m146494a(), new C46501u.a("DirectFeedbackRadioGroup", C41062e.m123518e("DirectFeedbackRadioGroup")).m146496c(C85765b.f353755a.m269309a()).m146494a(), new C46501u.a("DirectFeedbackTextArea", C41062e.m123518e("DirectFeedbackTextArea")).m146496c(C8423c.f42997a.m34353a()).m146494a(), new C46501u.a("DirectFeedbackMultiSelectGroup", C41062e.m123518e("DirectFeedbackMultiSelectGroup")).m146496c(C85764a.f353750a.m269308a()).m146494a(), new C46501u.a("DirectFeedbackInputField", C41062e.m123518e("DirectFeedbackInputField")).m146496c(C4962a.f27070a.m23617a()).m146494a());
        __elements = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSErrorSummary", C41062e.m123518e("EGDSErrorSummary")).m146496c(c31880d0.m94567a()).m146494a(), new C46501u.a("DirectFeedbackTextList", C41062e.m123518e("DirectFeedbackTextList")).m146496c(c8424d.m34354a()).m146494a(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(c31906j2.m94593a()).m146494a());
        __footer = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DirectFeedbackOpenNextPageAction", C41062e.m123518e("DirectFeedbackOpenNextPageAction")).m146496c(C80067a.f330750a.m252885a()).m146494a(), new C46501u.a("DirectFeedbackOpenPreviousPageAction", C41062e.m123518e("DirectFeedbackOpenPreviousPageAction")).m146496c(C80068b.f330754a.m252886a()).m146494a(), new C46501u.a("DirectFeedbackSubmitFormAction", C41062e.m123518e("DirectFeedbackSubmitFormAction")).m146496c(C80069c.f330758a.m252887a()).m146494a());
        __action = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C43666o0.f174847a.m137102a()).m146494a(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(C43668p0.f174857a.m137104a()).m146494a(), new C46499t.a("action", jq4.INSTANCE.m152290a()).m146486e(listM123530q4).m146484c());
        __commands = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("conditionType", C46503v.m146498b(vg0.INSTANCE.m161164a())).m146484c(), new C46499t.a("expectedValue", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("fieldId", C46503v.m146498b(af1.INSTANCE.m147223a())).m146484c());
        __displayConditions = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("id", companion.m149368a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, fq0.INSTANCE.m150115a()).m146486e(listM123530q).m146484c(), new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(mg0.INSTANCE.m153840a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("footer", C46503v.m146497a(C46503v.m146498b(kg0.INSTANCE.m152700a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("commands", C46503v.m146497a(C46503v.m146498b(bl0.INSTANCE.m147853a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("commandOrientation", C46503v.m146498b(tg0.INSTANCE.m158571a())).m146484c(), new C46499t.a("displayConditions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ug0.INSTANCE.m159144a())))).m146486e(listM123530q6).m146484c());
        f42992i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m34351a() {
        return __root;
    }
}
