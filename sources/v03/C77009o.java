package v03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickStreamAnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u0006\u0010\t¨\u0006\r"}, m122960d2 = {"Lv03/o;", "", "<init>", "()V", "", "", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "signInElementIDs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "signUpElementIDs", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.o */
/* loaded from: classes3.dex */
public final class C77009o {

    /* renamed from: a */
    @NotNull
    public static final C77009o f312778a = new C77009o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> signInElementIDs = C41063f.m123530q("confirm-account", "confirm-password");

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<String> signUpElementIDs = C41063f.m123530q("confirm-account", "one-identity-welcome", "beta-consent", "one-identity-username-details", "create-password");

    @NotNull
    /* renamed from: a */
    public final List<String> m241393a() {
        return signInElementIDs;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m241394b() {
        return signUpElementIDs;
    }
}
