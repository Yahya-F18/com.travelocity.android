package rk0;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lrk0/a;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rk0.a */
/* loaded from: classes17.dex */
public final class EnumC65646a implements ComponentId {

    /* renamed from: e */
    public static final EnumC65646a f262913e = new EnumC65646a("BOOKING_FORM_PRODUCT_SUMMARY", 0, "product_summary");

    /* renamed from: f */
    public static final EnumC65646a f262914f = new EnumC65646a("BOOKING_FORM_PRICE_DETAIL", 1, "price_details");

    /* renamed from: g */
    public static final EnumC65646a f262915g = new EnumC65646a("BOOKING_FORM_SMARTFORM", 2, "smartform");

    /* renamed from: h */
    public static final EnumC65646a f262916h = new EnumC65646a("BOOKING_FORM_COLLAPSIBLE_SMARTFORM", 3, "smartform_collapsible");

    /* renamed from: i */
    public static final /* synthetic */ EnumC65646a[] f262917i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f262918j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    static {
        EnumC65646a[] enumC65646aArrM205268a = m205268a();
        f262917i = enumC65646aArrM205268a;
        f262918j = EnumEntriesKt.m123683a(enumC65646aArrM205268a);
    }

    public EnumC65646a(String str, int i14, String str2) {
        this.id = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC65646a[] m205268a() {
        return new EnumC65646a[]{f262913e, f262914f, f262915g, f262916h};
    }

    public static EnumC65646a valueOf(String str) {
        return (EnumC65646a) Enum.valueOf(EnumC65646a.class, str);
    }

    public static EnumC65646a[] values() {
        return (EnumC65646a[]) f262917i.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
