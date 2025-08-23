package xh3;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HUDComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lxh3/a;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "e", "shared-heads-up_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xh3.a */
/* loaded from: classes7.dex */
public final class EnumC83014a implements ComponentId {

    /* renamed from: e */
    public static final EnumC83014a f342598e = new EnumC83014a("GENERIC_HEADSUP", 0, "generic_headsup");

    /* renamed from: f */
    public static final /* synthetic */ EnumC83014a[] f342599f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f342600g;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    static {
        EnumC83014a[] enumC83014aArrM262060a = m262060a();
        f342599f = enumC83014aArrM262060a;
        f342600g = EnumEntriesKt.m123683a(enumC83014aArrM262060a);
    }

    public EnumC83014a(String str, int i14, String str2) {
        this.id = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC83014a[] m262060a() {
        return new EnumC83014a[]{f342598e};
    }

    public static EnumC83014a valueOf(String str) {
        return (EnumC83014a) Enum.valueOf(EnumC83014a.class, str);
    }

    public static EnumC83014a[] values() {
        return (EnumC83014a[]) f342599f.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
