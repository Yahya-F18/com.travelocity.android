package com.expediagroup.egds.components.core.composables;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToast.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/g1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.components.core.composables.g1 */
/* loaded from: classes7.dex */
public final class EnumC18431g1 {

    /* renamed from: d */
    public static final EnumC18431g1 f56854d = new EnumC18431g1("LEFT", 0);

    /* renamed from: e */
    public static final EnumC18431g1 f56855e = new EnumC18431g1("INITIAL", 1);

    /* renamed from: f */
    public static final EnumC18431g1 f56856f = new EnumC18431g1("RIGHT", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC18431g1[] f56857g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f56858h;

    static {
        EnumC18431g1[] enumC18431g1ArrM45934a = m45934a();
        f56857g = enumC18431g1ArrM45934a;
        f56858h = EnumEntriesKt.m123683a(enumC18431g1ArrM45934a);
    }

    public EnumC18431g1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC18431g1[] m45934a() {
        return new EnumC18431g1[]{f56854d, f56855e, f56856f};
    }

    public static EnumC18431g1 valueOf(String str) {
        return (EnumC18431g1) Enum.valueOf(EnumC18431g1.class, str);
    }

    public static EnumC18431g1[] values() {
        return (EnumC18431g1[]) f56857g.clone();
    }
}
