package lt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eu1.EnumC25702a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ButtonExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "Lxb3/h;", "buttonSize", "Lxb3/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lxb3/h;)Lxb3/k;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt1.c */
/* loaded from: classes18.dex */
public final class C45270c {
    @NotNull
    /* renamed from: a */
    public static final AbstractC82441k m142985a(@NotNull String str, @NotNull EnumC82438h buttonSize) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(buttonSize, "buttonSize");
        return Intrinsics.m123810e(str, EnumC25702a.f92913e.getRawValue()) ? AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, 0, buttonSize, null, 4, null) : Intrinsics.m123810e(str, EnumC25702a.f92914f.getRawValue()) ? AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, 5, buttonSize, null, 4, null) : Intrinsics.m123810e(str, EnumC25702a.f92915g.getRawValue()) ? AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, 1, buttonSize, null, 4, null) : new AbstractC82441k.Primary(buttonSize);
    }
}
