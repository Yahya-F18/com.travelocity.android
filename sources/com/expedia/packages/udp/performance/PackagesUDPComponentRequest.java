package com.expedia.packages.udp.performance;

import com.expedia.bookings.androidcommon.performance.ComponentRequest;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackagesUDPComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/udp/performance/PackagesUDPComponentRequest;", "Lcom/expedia/bookings/androidcommon/performance/ComponentRequest;", "", "requestName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PACKAGE_DETAILS_REQUEST", "PACKAGE_LODGING_PRODUCT_CARD_REQUEST", ReqResponseLog.KEY_REQUEST, "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesUDPComponentRequest implements ComponentRequest {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackagesUDPComponentRequest[] $VALUES;
    public static final PackagesUDPComponentRequest PACKAGE_DETAILS_REQUEST = new PackagesUDPComponentRequest("PACKAGE_DETAILS_REQUEST", 0, "packageDetails");
    public static final PackagesUDPComponentRequest PACKAGE_LODGING_PRODUCT_CARD_REQUEST = new PackagesUDPComponentRequest("PACKAGE_LODGING_PRODUCT_CARD_REQUEST", 1, "LodgingProductCard");

    @NotNull
    private final String requestName;

    private static final /* synthetic */ PackagesUDPComponentRequest[] $values() {
        return new PackagesUDPComponentRequest[]{PACKAGE_DETAILS_REQUEST, PACKAGE_LODGING_PRODUCT_CARD_REQUEST};
    }

    static {
        PackagesUDPComponentRequest[] packagesUDPComponentRequestArr$values = $values();
        $VALUES = packagesUDPComponentRequestArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packagesUDPComponentRequestArr$values);
    }

    private PackagesUDPComponentRequest(String str, int i14, String str2) {
        this.requestName = str2;
    }

    @NotNull
    public static EnumEntries<PackagesUDPComponentRequest> getEntries() {
        return $ENTRIES;
    }

    public static PackagesUDPComponentRequest valueOf(String str) {
        return (PackagesUDPComponentRequest) Enum.valueOf(PackagesUDPComponentRequest.class, str);
    }

    public static PackagesUDPComponentRequest[] values() {
        return (PackagesUDPComponentRequest[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentRequest
    @NotNull
    /* renamed from: request, reason: from getter */
    public String getRequestName() {
        return this.requestName;
    }
}
