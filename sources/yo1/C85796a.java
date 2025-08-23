package yo1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import md0.kq4;
import org.jetbrains.annotations.NotNull;
import p671vh.NewMessageModuleQuery;
import p740xh.CheckoutSubscriptions;
import p740xh.MessageModuleDetails;
import p740xh.NewMessageModuleData;

/* compiled from: MessagingFallbackData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"Lyo1/a;", "", "<init>", "()V", "Lvh/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvh/b$b;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yo1.a */
/* loaded from: classes18.dex */
public final class C85796a {

    /* renamed from: a */
    @NotNull
    public static final C85796a f353853a = new C85796a();

    @NotNull
    /* renamed from: a */
    public final NewMessageModuleQuery.Data m269394a() {
        return new NewMessageModuleQuery.Data(new NewMessageModuleQuery.MessageModule("", new MessageModuleDetails(new MessageModuleDetails.MessageModuleData("", new NewMessageModuleData(C41063f.m123527n(), C41062e.m123518e(new NewMessageModuleData.CheckoutSubscription("", new CheckoutSubscriptions(C41062e.m123518e(new CheckoutSubscriptions.ActionPayload(kq4.f194504i)), "urn:expe:taxo:checkout:signal:operation-failed"))))))));
    }

    @NotNull
    /* renamed from: b */
    public final NewMessageModuleQuery.Data m269395b() {
        List listM123527n = C41063f.m123527n();
        kq4 kq4Var = kq4.f194504i;
        return new NewMessageModuleQuery.Data(new NewMessageModuleQuery.MessageModule("", new MessageModuleDetails(new MessageModuleDetails.MessageModuleData("", new NewMessageModuleData(listM123527n, C41063f.m123530q(new NewMessageModuleData.CheckoutSubscription("", new CheckoutSubscriptions(C41062e.m123518e(new CheckoutSubscriptions.ActionPayload(kq4Var)), "urn:expe:taxo:checkout:signal:abandon-booking")), new NewMessageModuleData.CheckoutSubscription("", new CheckoutSubscriptions(C41062e.m123518e(new CheckoutSubscriptions.ActionPayload(kq4Var)), "urn:expe:taxo:checkout:signal:payment-error")), new NewMessageModuleData.CheckoutSubscription("", new CheckoutSubscriptions(C41062e.m123518e(new CheckoutSubscriptions.ActionPayload(kq4Var)), "APPLE_PAY_JS_SESSION_CREATION_ERROR")), new NewMessageModuleData.CheckoutSubscription("", new CheckoutSubscriptions(C41062e.m123518e(new CheckoutSubscriptions.ActionPayload(kq4Var)), "CPM_TECHNICAL_ERROR"))))))));
    }

    @NotNull
    /* renamed from: c */
    public final NewMessageModuleQuery.Data m269396c() {
        return new NewMessageModuleQuery.Data(new NewMessageModuleQuery.MessageModule("", new MessageModuleDetails(new MessageModuleDetails.MessageModuleData("", new NewMessageModuleData(C41063f.m123527n(), C41062e.m123518e(new NewMessageModuleData.CheckoutSubscription("", new CheckoutSubscriptions(C41062e.m123518e(new CheckoutSubscriptions.ActionPayload(kq4.f194504i)), "urn:expe:taxo:checkout:signal:operation-failed"))))))));
    }
}
