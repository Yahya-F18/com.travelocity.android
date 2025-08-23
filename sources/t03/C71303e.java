package t03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v03.EventData;

/* compiled from: ULEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lt03/e;", "Lt03/k;", "Lv03/l;", "event", "<init>", "(Lv03/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv03/l;", "()Lv03/l;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.e */
/* loaded from: classes3.dex */
public class C71303e implements InterfaceC71309k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EventData event;

    public C71303e(@NotNull EventData event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EventData getEvent() {
        return this.event;
    }
}
