package ur1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg1.Banner;
import org.jetbrains.annotations.NotNull;
import ur1.AbstractC76270q;

/* compiled from: ErrorType.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Llg1/h;", "Lkotlin/Function0;", "", "tryAgainAction", "Lur1/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llg1/h;Lkotlin/jvm/functions/Function0;)Lur1/q;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ur1.r */
/* loaded from: classes18.dex */
public final class C76271r {
    @NotNull
    /* renamed from: a */
    public static final AbstractC76270q m238952a(Banner banner, @NotNull Function0<Unit> tryAgainAction) {
        Intrinsics.checkNotNullParameter(tryAgainAction, "tryAgainAction");
        return banner == null ? new AbstractC76270q.a(0, 0, tryAgainAction, 3, null) : new AbstractC76270q.b(banner.getTitle(), 0, tryAgainAction, 2, null);
    }
}
