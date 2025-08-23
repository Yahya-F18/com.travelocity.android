package sw3;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Json.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsw3/b;", UrlParamsAndKeys.originKey, "Lkotlin/Function1;", "Lsw3/e;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsw3/b;Lkotlin/jvm/functions/Function1;)Lsw3/b;", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw3.v */
/* loaded from: classes11.dex */
public final class C70127v {
    @NotNull
    /* renamed from: a */
    public static final AbstractC70099b m218835a(@NotNull AbstractC70099b from, @NotNull Function1<? super C70105e, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        C70105e c70105e = new C70105e(from);
        builderAction.invoke(c70105e);
        return new C70126u(c70105e.m218763a(), c70105e.getSerializersModule());
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC70099b m218836b(AbstractC70099b abstractC70099b, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC70099b = AbstractC70099b.INSTANCE;
        }
        return m218835a(abstractC70099b, function1);
    }
}
