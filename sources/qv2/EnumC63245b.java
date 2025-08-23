package qv2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RideShareSummaryModels.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lqv2/b;", "", "Lqv2/c;", "inputField", "<init>", "(Ljava/lang/String;ILqv2/c;)V", "d", "Lqv2/c;", "b", "()Lqv2/c;", "e", PhoneLaunchActivity.TAG, "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qv2.b */
/* loaded from: classes2.dex */
public final class EnumC63245b {

    /* renamed from: e */
    public static final EnumC63245b f252231e = new EnumC63245b("PICKUP_TYPEAHEAD", 0, EnumC63246c.f252237d);

    /* renamed from: f */
    public static final EnumC63245b f252232f = new EnumC63245b("DROP_OFF_TYPEAHEAD", 1, EnumC63246c.f252238e);

    /* renamed from: g */
    public static final EnumC63245b f252233g = new EnumC63245b(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2, null);

    /* renamed from: h */
    public static final /* synthetic */ EnumC63245b[] f252234h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f252235i;

    /* renamed from: d, reason: from kotlin metadata */
    public final EnumC63246c inputField;

    static {
        EnumC63245b[] enumC63245bArrM196663a = m196663a();
        f252234h = enumC63245bArrM196663a;
        f252235i = EnumEntriesKt.m123683a(enumC63245bArrM196663a);
    }

    public EnumC63245b(String str, int i14, EnumC63246c enumC63246c) {
        this.inputField = enumC63246c;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63245b[] m196663a() {
        return new EnumC63245b[]{f252231e, f252232f, f252233g};
    }

    public static EnumC63245b valueOf(String str) {
        return (EnumC63245b) Enum.valueOf(EnumC63245b.class, str);
    }

    public static EnumC63245b[] values() {
        return (EnumC63245b[]) f252234h.clone();
    }

    /* renamed from: b, reason: from getter */
    public final EnumC63246c getInputField() {
        return this.inputField;
    }
}
