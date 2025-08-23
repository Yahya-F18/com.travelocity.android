package ji2;

import com.apollographql.apollo.exception.ApolloNetworkException;
import com.apollographql.apollo.exception.OfflineException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ji2.AbstractC36676d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: RewardsHubSignals.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Luz2/d;", "Lji2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luz2/d;)Lji2/d;", "loyalty-signals_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ji2.h */
/* loaded from: classes18.dex */
public final class C36680h {
    @NotNull
    /* renamed from: a */
    public static final AbstractC36676d m109603a(@NotNull AbstractC76863d<?> abstractC76863d) {
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
            return new AbstractC36676d.ERROR(error.getThrowable(), error.m240754c(), (error.getThrowable() instanceof ApolloNetworkException) || (error.getThrowable() instanceof OfflineException));
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            return AbstractC36676d.b.f140858a;
        }
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            return AbstractC36676d.c.f140859a;
        }
        throw new NoWhenBranchMatchedException();
    }
}
