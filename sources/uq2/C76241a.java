package uq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import i21.ImageGalleryOpened;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import zw0.CompareFeaturesCardPresented;
import zw0.Event;
import zw0.Experience;

/* compiled from: ShoppingCompareTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a;\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aE\u0010\n\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ltz2/v;", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "eventCategory", "eventName", "pageName", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "actionLocation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "shopping-compare_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq2.a */
/* loaded from: classes2.dex */
public final class C76241a {
    /* renamed from: a */
    public static final void m238847a(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String eventType, @NotNull String eventCategory, @NotNull String eventName, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, CompareFeaturesCardPresented.INSTANCE.m278994a(new Event(eventType, eventCategory, eventName, null, null, null, 56, null), new Experience(pageName)).m278993a(), null, 2, null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m238848b(InterfaceC74590v interfaceC74590v, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Impression";
        }
        if ((i14 & 2) != 0) {
            str2 = "property_comparison";
        }
        if ((i14 & 4) != 0) {
            str3 = "compare_features_card.presented";
        }
        if ((i14 & 8) != 0) {
            str4 = "Shopping Compare";
        }
        m238847a(interfaceC74590v, str, str2, str3, str4);
    }

    /* renamed from: c */
    public static final void m238849c(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String eventType, @NotNull String eventCategory, @NotNull String eventName, @NotNull String pageName, @NotNull String actionLocation) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        InterfaceC74590v.a.m234668b(interfaceC74590v, ImageGalleryOpened.INSTANCE.m99615a(new i21.Event(eventType, eventCategory, eventName, null, actionLocation, null, 40, null), new i21.Experience(pageName)).m99614a(), null, 2, null);
    }

    /* renamed from: d */
    public static /* synthetic */ void m238850d(InterfaceC74590v interfaceC74590v, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Interaction";
        }
        if ((i14 & 2) != 0) {
            str2 = "property_comparison";
        }
        if ((i14 & 4) != 0) {
            str3 = "image_gallery.opened";
        }
        if ((i14 & 8) != 0) {
            str4 = "Shopping Compare";
        }
        if ((i14 & 16) != 0) {
            str5 = "compare-modal";
        }
        String str6 = str5;
        String str7 = str3;
        String str8 = str;
        m238849c(interfaceC74590v, str8, str2, str7, str4, str6);
    }
}
