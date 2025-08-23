package ic3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ScrollDirection.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lic3/b;", "", "", "movementFactor", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ic3.b */
/* loaded from: classes7.dex */
public final class EnumC34050b {

    /* renamed from: e */
    public static final EnumC34050b f129300e = new EnumC34050b("FORWARD", 0, 1);

    /* renamed from: f */
    public static final EnumC34050b f129301f = new EnumC34050b("BACKWARD", 1, -1);

    /* renamed from: g */
    public static final /* synthetic */ EnumC34050b[] f129302g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f129303h;

    /* renamed from: d, reason: from kotlin metadata */
    public final int movementFactor;

    static {
        EnumC34050b[] enumC34050bArrM101401a = m101401a();
        f129302g = enumC34050bArrM101401a;
        f129303h = EnumEntriesKt.m123683a(enumC34050bArrM101401a);
    }

    public EnumC34050b(String str, int i14, int i15) {
        this.movementFactor = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC34050b[] m101401a() {
        return new EnumC34050b[]{f129300e, f129301f};
    }

    public static EnumC34050b valueOf(String str) {
        return (EnumC34050b) Enum.valueOf(EnumC34050b.class, str);
    }

    public static EnumC34050b[] values() {
        return (EnumC34050b[]) f129302g.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getMovementFactor() {
        return this.movementFactor;
    }
}
