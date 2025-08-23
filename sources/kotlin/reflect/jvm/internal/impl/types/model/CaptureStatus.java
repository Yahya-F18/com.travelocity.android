package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeSystemContext.kt */
/* loaded from: classes11.dex */
public final class CaptureStatus {

    /* renamed from: d */
    public static final CaptureStatus f164048d = new CaptureStatus("FOR_SUBTYPING", 0);

    /* renamed from: e */
    public static final CaptureStatus f164049e = new CaptureStatus("FOR_INCORPORATION", 1);

    /* renamed from: f */
    public static final CaptureStatus f164050f = new CaptureStatus("FROM_EXPRESSION", 2);

    /* renamed from: g */
    public static final /* synthetic */ CaptureStatus[] f164051g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f164052h;

    static {
        CaptureStatus[] captureStatusArrM129919a = m129919a();
        f164051g = captureStatusArrM129919a;
        f164052h = EnumEntriesKt.m123683a(captureStatusArrM129919a);
    }

    public CaptureStatus(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ CaptureStatus[] m129919a() {
        return new CaptureStatus[]{f164048d, f164049e, f164050f};
    }

    public static CaptureStatus valueOf(String str) {
        return (CaptureStatus) Enum.valueOf(CaptureStatus.class, str);
    }

    public static CaptureStatus[] values() {
        return (CaptureStatus[]) f164051g.clone();
    }
}
