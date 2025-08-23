package eu1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ApplicationButtonType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Leu1/a;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eu1.a */
/* loaded from: classes18.dex */
public final class EnumC25702a {

    /* renamed from: e */
    public static final EnumC25702a f92913e = new EnumC25702a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, 0, ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE);

    /* renamed from: f */
    public static final EnumC25702a f92914f = new EnumC25702a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, 1, ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE);

    /* renamed from: g */
    public static final EnumC25702a f92915g = new EnumC25702a("UISecondaryButton", 2, "UISecondaryButton");

    /* renamed from: h */
    public static final /* synthetic */ EnumC25702a[] f92916h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f92917i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC25702a[] enumC25702aArrM76326a = m76326a();
        f92916h = enumC25702aArrM76326a;
        f92917i = EnumEntriesKt.m123683a(enumC25702aArrM76326a);
    }

    public EnumC25702a(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC25702a[] m76326a() {
        return new EnumC25702a[]{f92913e, f92914f, f92915g};
    }

    public static EnumC25702a valueOf(String str) {
        return (EnumC25702a) Enum.valueOf(EnumC25702a.class, str);
    }

    public static EnumC25702a[] values() {
        return (EnumC25702a[]) f92916h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
