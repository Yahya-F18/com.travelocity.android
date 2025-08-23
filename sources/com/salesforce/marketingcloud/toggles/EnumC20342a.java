package com.salesforce.marketingcloud.toggles;

import com.expedia.bookings.utils.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.salesforce.marketingcloud.toggles.a */
/* loaded from: classes11.dex */
public final class EnumC20342a {

    /* renamed from: a */
    public static final EnumC20342a f69624a = new EnumC20342a("UNKNOWN", 0);

    /* renamed from: b */
    public static final EnumC20342a f69625b = new EnumC20342a("ENABLED", 1);

    /* renamed from: c */
    public static final EnumC20342a f69626c = new EnumC20342a(Constants.AMENITY_STATE_DISABLED, 2);

    /* renamed from: d */
    private static final /* synthetic */ EnumC20342a[] f69627d;

    /* renamed from: e */
    private static final /* synthetic */ EnumEntries f69628e;

    static {
        EnumC20342a[] enumC20342aArrM58992a = m58992a();
        f69627d = enumC20342aArrM58992a;
        f69628e = EnumEntriesKt.m123683a(enumC20342aArrM58992a);
    }

    private EnumC20342a(String str, int i14) {
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC20342a[] m58992a() {
        return new EnumC20342a[]{f69624a, f69625b, f69626c};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC20342a> m58993b() {
        return f69628e;
    }

    public static EnumC20342a valueOf(String str) {
        return (EnumC20342a) Enum.valueOf(EnumC20342a.class, str);
    }

    public static EnumC20342a[] values() {
        return (EnumC20342a[]) f69627d.clone();
    }
}
