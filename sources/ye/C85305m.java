package ye;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.mm2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentLinkSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lye/m;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ye.m */
/* loaded from: classes13.dex */
public final class C85305m {

    /* renamed from: a */
    @NotNull
    public static final C85305m f352035a = new C85305m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f352038d;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentAction", C41063f.m123530q("PaymentApplyErrorMessageFallbackAction", "PaymentGiftCardApplyAction", "PaymentGiftCardClearAction", "PaymentGiftCardRemoveAction", "PaymentHideChallengeSheetAction", "PaymentHideGiftCardSheetAction", "PaymentHideHelpSheetAction", "PaymentHideWarningSheetAction", "PaymentMethodSwitchAction", "PaymentNavigateToExternalLink", "PaymentPublishAnalyticsAction", "PaymentPublishSignalAction", "PaymentShowDialogAction", "PaymentShowErrorMessageAction", "PaymentShowGiftCardSheetAction", "PaymentShowHelpSheetAction", "PaymentShowToastMessageAction", "PaymentShowWarningAction", "PaymentShowWarningSheetAction")).m146496c(C85296d.f351984a.m268082a()).m146494a());
        __action = listM123530q;
        __root = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("action", mm2.INSTANCE.m153925a()).m146486e(listM123530q).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c());
        f352038d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m268091a() {
        return __root;
    }
}
