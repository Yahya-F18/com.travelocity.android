package b92;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e92.EnumC24347c;
import e92.InsuranceTrackingData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechClickstreamClientPayload.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R&\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00040\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lb92/b;", "", "<init>", "()V", "Le92/b;", "b", "Le92/b;", "MODULE_PRESENTED_CLIENT_PAYLOAD", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "MODULE_FAILED_CLIENT_PAYLOAD", "d", "RESIDENCY_SELECTED_CLIENT_PAYLOAD", "e", "LINK_SELECTED_CLIENT_PAYLOAD", PhoneLaunchActivity.TAG, "OPTION_SELECTED_CLIENT_PAYLOAD", "g", "OPTION_SELECTION_FAILED_CLIENT_PAYLOAD", "h", "RESIDENCY_SELECTION_FAILED_CLIENT_PAYLOAD", "i", "VALIDATION_FAILED_CLIENT_PAYLOAD", "j", "BOOKING_FAILED_CLIENT_PAYLOAD", "", "", "k", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "insuranceTrackingClientPayload", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b92.b */
/* loaded from: classes19.dex */
public final class C6247b {

    /* renamed from: a */
    @NotNull
    public static final C6247b f32496a = new C6247b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData MODULE_PRESENTED_CLIENT_PAYLOAD;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData MODULE_FAILED_CLIENT_PAYLOAD;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData RESIDENCY_SELECTED_CLIENT_PAYLOAD;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData LINK_SELECTED_CLIENT_PAYLOAD;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData OPTION_SELECTED_CLIENT_PAYLOAD;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData OPTION_SELECTION_FAILED_CLIENT_PAYLOAD;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData RESIDENCY_SELECTION_FAILED_CLIENT_PAYLOAD;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData VALIDATION_FAILED_CLIENT_PAYLOAD;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final InsuranceTrackingData BOOKING_FAILED_CLIENT_PAYLOAD;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, InsuranceTrackingData> insuranceTrackingClientPayload;

    /* renamed from: l */
    public static final int f32507l;

    static {
        InsuranceTrackingData insuranceTrackingData = new InsuranceTrackingData(EnumC24347c.f86501e.getValue(), null, null, 6, null);
        MODULE_PRESENTED_CLIENT_PAYLOAD = insuranceTrackingData;
        InsuranceTrackingData insuranceTrackingData2 = new InsuranceTrackingData(EnumC24347c.f86502f.getValue(), null, null, 6, null);
        MODULE_FAILED_CLIENT_PAYLOAD = insuranceTrackingData2;
        InsuranceTrackingData insuranceTrackingData3 = new InsuranceTrackingData(EnumC24347c.f86503g.getValue(), null, null, 6, null);
        RESIDENCY_SELECTED_CLIENT_PAYLOAD = insuranceTrackingData3;
        InsuranceTrackingData insuranceTrackingData4 = new InsuranceTrackingData(EnumC24347c.f86504h.getValue(), null, null, 6, null);
        LINK_SELECTED_CLIENT_PAYLOAD = insuranceTrackingData4;
        InsuranceTrackingData insuranceTrackingData5 = new InsuranceTrackingData(EnumC24347c.f86505i.getValue(), null, null, 6, null);
        OPTION_SELECTED_CLIENT_PAYLOAD = insuranceTrackingData5;
        InsuranceTrackingData insuranceTrackingData6 = new InsuranceTrackingData(EnumC24347c.f86506j.getValue(), null, null, 6, null);
        OPTION_SELECTION_FAILED_CLIENT_PAYLOAD = insuranceTrackingData6;
        InsuranceTrackingData insuranceTrackingData7 = new InsuranceTrackingData(EnumC24347c.f86507k.getValue(), null, null, 6, null);
        RESIDENCY_SELECTION_FAILED_CLIENT_PAYLOAD = insuranceTrackingData7;
        InsuranceTrackingData insuranceTrackingData8 = new InsuranceTrackingData(EnumC24347c.f86508l.getValue(), null, null, 6, null);
        VALIDATION_FAILED_CLIENT_PAYLOAD = insuranceTrackingData8;
        InsuranceTrackingData insuranceTrackingData9 = new InsuranceTrackingData(EnumC24347c.f86509m.getValue(), null, null, 6, null);
        BOOKING_FAILED_CLIENT_PAYLOAD = insuranceTrackingData9;
        insuranceTrackingClientPayload = C41077t.m123594n(new Pair(insuranceTrackingData.getEventName(), insuranceTrackingData), new Pair(insuranceTrackingData2.getEventName(), insuranceTrackingData2), new Pair(insuranceTrackingData3.getEventName(), insuranceTrackingData3), new Pair(insuranceTrackingData4.getEventName(), insuranceTrackingData4), new Pair(insuranceTrackingData5.getEventName(), insuranceTrackingData5), new Pair(insuranceTrackingData6.getEventName(), insuranceTrackingData6), new Pair(insuranceTrackingData7.getEventName(), insuranceTrackingData7), new Pair(insuranceTrackingData8.getEventName(), insuranceTrackingData8), new Pair(insuranceTrackingData9.getEventName(), insuranceTrackingData9));
        f32507l = 8;
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, InsuranceTrackingData> m27485a() {
        return insuranceTrackingClientPayload;
    }
}
