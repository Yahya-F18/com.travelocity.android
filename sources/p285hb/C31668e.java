package p285hb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: WsMessage.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R'\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lhb/e;", "Lhb/d;", "", "", "", "payload", "<init>", "(Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "()Ljava/util/Map;", "b", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hb.e */
/* loaded from: classes12.dex */
public final class C31668e implements InterfaceC31667d {

    /* renamed from: a, reason: from kotlin metadata */
    public final Map<String, Object> payload;

    /* renamed from: b, reason: from kotlin metadata */
    public final String id;

    public C31668e(Map<String, ? extends Object> map) {
        this.payload = map;
    }

    /* renamed from: a */
    public final Map<String, Object> m94077a() {
        return this.payload;
    }

    @Override // p285hb.InterfaceC31667d
    public String getId() {
        return this.id;
    }
}
