package ls1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lg1.Banner;
import ls1.AbstractC45137a;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: CommunicationCenterSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0014\u0010\f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lls1/h;", "Lvj0/c;", "Lls1/a$g;", "Llg1/h;", "payload", "<init>", "(Llg1/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llg1/h;", "()Llg1/h;", "b", "()Lls1/a$g;", "topic", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ls1.h */
/* loaded from: classes18.dex */
public final class C45144h implements InterfaceC77834c<AbstractC45137a.g, Banner> {

    /* renamed from: a, reason: from kotlin metadata */
    public final Banner payload;

    /* JADX WARN: Multi-variable type inference failed */
    public C45144h() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // vj0.InterfaceC77834c
    /* renamed from: a, reason: from getter */
    public Banner getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC45137a.g getTopic() {
        return AbstractC45137a.g.f181397a;
    }

    public C45144h(Banner banner) {
        this.payload = banner;
    }

    public /* synthetic */ C45144h(Banner banner, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : banner);
    }
}
