package ma2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001d\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m122960d2 = {"Lma2/u;", "Lvj0/c;", "", "", "topic", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "Lma2/a;", "Lma2/b;", "Lma2/e;", "Lma2/g;", "Lma2/h;", "Lma2/i;", "Lma2/p;", "Lma2/q;", "Lma2/r;", "Lma2/t;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.u */
/* loaded from: classes19.dex */
public abstract class AbstractC46536u implements InterfaceC77834c<String, Object> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String topic;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object payload;

    public /* synthetic */ AbstractC46536u(String str, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, obj);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTopic() {
        return this.topic;
    }

    public AbstractC46536u(String str, Object obj) {
        this.topic = str;
        this.payload = obj;
    }
}
