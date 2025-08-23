package z92;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nu.InsurtechPrimingCardClickStreamEvent;
import org.jetbrains.annotations.NotNull;
import u71.Event;
import u71.Experience;
import u71.PrimingCardPresented;

/* compiled from: InsurtechPrimingCardTracking.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lnu/v1;", "Lu71/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnu/v1;)Lu71/c;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z92.i */
/* loaded from: classes19.dex */
public final class C86962i {
    @NotNull
    /* renamed from: a */
    public static final PrimingCardPresented m272942a(@NotNull InsurtechPrimingCardClickStreamEvent insurtechPrimingCardClickStreamEvent) {
        Intrinsics.checkNotNullParameter(insurtechPrimingCardClickStreamEvent, "<this>");
        return PrimingCardPresented.INSTANCE.m235252a(new Event(insurtechPrimingCardClickStreamEvent.getEventType(), insurtechPrimingCardClickStreamEvent.getEventCategory(), insurtechPrimingCardClickStreamEvent.getEventName(), insurtechPrimingCardClickStreamEvent.getEventVersion(), insurtechPrimingCardClickStreamEvent.getActionLocation(), null, 32, null), new Experience("Search Result", null, 2, null)).m235251a();
    }
}
