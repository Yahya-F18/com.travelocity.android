package ps1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AttachmentUploadResponse.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lps1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ps1.c */
/* loaded from: classes18.dex */
public final class EnumC60919c {

    /* renamed from: d */
    public static final EnumC60919c f242483d = new EnumC60919c("PENDING", 0);

    /* renamed from: e */
    public static final EnumC60919c f242484e = new EnumC60919c("AVAILABLE", 1);

    /* renamed from: f */
    public static final EnumC60919c f242485f = new EnumC60919c("REQUESTED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC60919c[] f242486g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f242487h;

    static {
        EnumC60919c[] enumC60919cArrM190300a = m190300a();
        f242486g = enumC60919cArrM190300a;
        f242487h = EnumEntriesKt.m123683a(enumC60919cArrM190300a);
    }

    public EnumC60919c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC60919c[] m190300a() {
        return new EnumC60919c[]{f242483d, f242484e, f242485f};
    }

    public static EnumC60919c valueOf(String str) {
        return (EnumC60919c) Enum.valueOf(EnumC60919c.class, str);
    }

    public static EnumC60919c[] values() {
        return (EnumC60919c[]) f242486g.clone();
    }
}
