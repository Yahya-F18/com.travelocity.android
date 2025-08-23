package mj2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "resource", "Ltp1/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ltp1/x0;", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mj2.n */
/* loaded from: classes2.dex */
public final class C52338n {
    /* renamed from: a */
    public static final OneKeyLoyaltyEvent m164600a(@NotNull String resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (StringsKt.m130301U(resource, "/createaccount", false, 2, null) || StringsKt.m130301U(resource, "/signup", false, 2, null)) {
            return new OneKeyLoyaltyEvent("/createaccount", null, 2, null);
        }
        if (StringsKt.m130301U(resource, "/login", false, 2, null) || StringsKt.m130301U(resource, "/signin", false, 2, null)) {
            return new OneKeyLoyaltyEvent("/signin", null, 2, null);
        }
        return null;
    }
}
