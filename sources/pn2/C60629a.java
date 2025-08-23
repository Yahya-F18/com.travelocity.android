package pn2;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: ProductAdaptExSignal.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB%\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0015"}, m122960d2 = {"Lpn2/a;", "Lvj0/c;", "", "", "campaignId", "componentTarget", "Lpn2/a$a;", "adaptExEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lpn2/a$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpn2/a$a;", "b", "()Ljava/lang/String;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpn2/a$a;", "getPayload", "()Ljava/lang/Object;", "payload", "topic", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pn2.a */
/* loaded from: classes2.dex */
public final class C60629a implements InterfaceC77834c<String, Object> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String campaignId;

    /* renamed from: b, reason: from kotlin metadata */
    public final String componentTarget;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final a adaptExEvent;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProductAdaptExSignal.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lpn2/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pn2.a$a */
    public static final class a {

        /* renamed from: d */
        public static final a f241022d = new a("ATTEMPT", 0);

        /* renamed from: e */
        public static final a f241023e = new a(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1);

        /* renamed from: f */
        public static final /* synthetic */ a[] f241024f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f241025g;

        static {
            a[] aVarArrM189316a = m189316a();
            f241024f = aVarArrM189316a;
            f241025g = EnumEntriesKt.m123683a(aVarArrM189316a);
        }

        public a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m189316a() {
            return new a[]{f241022d, f241023e};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f241024f.clone();
        }
    }

    public C60629a(@NotNull String campaignId, String str, @NotNull a adaptExEvent) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(adaptExEvent, "adaptExEvent");
        this.campaignId = campaignId;
        this.componentTarget = str;
        this.adaptExEvent = adaptExEvent;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final a getAdaptExEvent() {
        return this.adaptExEvent;
    }

    /* renamed from: b, reason: from getter */
    public final String getComponentTarget() {
        return this.componentTarget;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
    public String getTopic() {
        return this.campaignId;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    public Object getPayload() {
        return C41077t.m123594n(TuplesKt.m122991a("adatpExEvent", this.adaptExEvent), TuplesKt.m122991a("componentTarget", this.componentTarget));
    }
}
