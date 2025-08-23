package gs2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: SponsoredContentSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n\u0082\u0001\u0001\r¨\u0006\u000e"}, m122960d2 = {"Lgs2/j;", "Lvj0/c;", "", "topic", "payload", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getTopic", "()Ljava/lang/Object;", "b", "getPayload", "Lgs2/c;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gs2.j */
/* loaded from: classes2.dex */
public abstract class AbstractC30630j implements InterfaceC77834c<Object, Object> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object topic;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object payload;

    public /* synthetic */ AbstractC30630j(Object obj, Object obj2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, obj2);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    public Object getTopic() {
        return this.topic;
    }

    public AbstractC30630j(Object obj, Object obj2) {
        this.topic = obj;
        this.payload = obj2;
    }

    public /* synthetic */ AbstractC30630j(Object obj, Object obj2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? Unit.f159932a : obj, obj2, null);
    }
}
