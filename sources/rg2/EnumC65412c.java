package rg2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProminentRoomScore.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lrg2/c;", "", "", "tag", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rg2.c */
/* loaded from: classes19.dex */
public final class EnumC65412c {

    /* renamed from: e */
    public static final EnumC65412c f262192e = new EnumC65412c("PROMINENT_ROOM_SCORE_DETAILS", 0, "prominent_room_score");

    /* renamed from: f */
    public static final EnumC65412c f262193f = new EnumC65412c("PROMINENT_ROOM_SCORE_GUEST_RATING", 1, "prominent_room_score_guest_rating");

    /* renamed from: g */
    public static final EnumC65412c f262194g = new EnumC65412c("PROMINENT_ROOM_SCORE_PRIMARY", 2, "score_header_primary");

    /* renamed from: h */
    public static final EnumC65412c f262195h = new EnumC65412c("PROMINENT_ROOM_SCORE_REVIEW", 3, "score_review");

    /* renamed from: i */
    public static final /* synthetic */ EnumC65412c[] f262196i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f262197j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    static {
        EnumC65412c[] enumC65412cArrM204663a = m204663a();
        f262196i = enumC65412cArrM204663a;
        f262197j = EnumEntriesKt.m123683a(enumC65412cArrM204663a);
    }

    public EnumC65412c(String str, int i14, String str2) {
        this.tag = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC65412c[] m204663a() {
        return new EnumC65412c[]{f262192e, f262193f, f262194g, f262195h};
    }

    public static EnumC65412c valueOf(String str) {
        return (EnumC65412c) Enum.valueOf(EnumC65412c.class, str);
    }

    public static EnumC65412c[] values() {
        return (EnumC65412c[]) f262196i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTag() {
        return this.tag;
    }
}
