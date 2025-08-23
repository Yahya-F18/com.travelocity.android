package rk0;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutConfirmationId.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lrk0/b;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "e", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rk0.b */
/* loaded from: classes17.dex */
public final class EnumC65647b implements ComponentId {

    /* renamed from: e */
    public static final EnumC65647b f262920e = new EnumC65647b("BOOKING_CONFIRMATION", 0, "booking_confirmation");

    /* renamed from: f */
    public static final /* synthetic */ EnumC65647b[] f262921f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f262922g;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    static {
        EnumC65647b[] enumC65647bArrM205269a = m205269a();
        f262921f = enumC65647bArrM205269a;
        f262922g = EnumEntriesKt.m123683a(enumC65647bArrM205269a);
    }

    public EnumC65647b(String str, int i14, String str2) {
        this.id = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC65647b[] m205269a() {
        return new EnumC65647b[]{f262920e};
    }

    public static EnumC65647b valueOf(String str) {
        return (EnumC65647b) Enum.valueOf(EnumC65647b.class, str);
    }

    public static EnumC65647b[] values() {
        return (EnumC65647b[]) f262921f.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
