package kotlin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VoiceToTextRecognizer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcz2/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cz2.b */
/* loaded from: classes2.dex */
public final class EnumC21011b {

    /* renamed from: d */
    public static final EnumC21011b f72485d = new EnumC21011b("AudioRecordingPermissionDenied", 0);

    /* renamed from: e */
    public static final EnumC21011b f72486e = new EnumC21011b("ListeningErrorOccurred", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC21011b[] f72487f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f72488g;

    static {
        EnumC21011b[] enumC21011bArrM61589a = m61589a();
        f72487f = enumC21011bArrM61589a;
        f72488g = EnumEntriesKt.m123683a(enumC21011bArrM61589a);
    }

    public EnumC21011b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21011b[] m61589a() {
        return new EnumC21011b[]{f72485d, f72486e};
    }

    public static EnumC21011b valueOf(String str) {
        return (EnumC21011b) Enum.valueOf(EnumC21011b.class, str);
    }

    public static EnumC21011b[] values() {
        return (EnumC21011b[]) f72487f.clone();
    }
}
