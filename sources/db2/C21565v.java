package db2;

import android.util.Log;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;
import uz2.AbstractC76863d;

/* compiled from: TripsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"T", "", "type", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/Object;", "R", "Luz2/d;", "Lkotlin/Function1;", "map", "b", "(Luz2/d;Lkotlin/jvm/functions/Function1;)Luz2/d;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db2.v */
/* loaded from: classes19.dex */
public final class C21565v {
    /* renamed from: a */
    public static final <T> T m63341a(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Log.d("TripsSharedUIMigration", type + " hasn't been migrated to Shared UI yet");
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final <T, R> AbstractC76863d<R> m63342b(@NotNull AbstractC76863d<? extends T> abstractC76863d, @NotNull Function1<? super T, ? extends R> map) {
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            InterfaceC0005a.c cVar = (Object) ((AbstractC76863d.Loading) abstractC76863d).mo240752a();
            return new AbstractC76863d.Loading(cVar != null ? map.invoke(cVar) : null, null, 2, null);
        }
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            return new AbstractC76863d.Success(map.invoke((Object) ((AbstractC76863d.Success) abstractC76863d).mo240752a()), false, null, null, 14, null);
        }
        if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
        InterfaceC0005a.c cVar2 = (Object) error.mo240752a();
        return new AbstractC76863d.Error(cVar2 != null ? map.invoke(cVar2) : null, error.getThrowable(), null, null, 12, null);
    }
}
