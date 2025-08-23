package com.expedia.bookings.apollographql.type;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DeviceType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/DeviceType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", TypeaheadConstants.DEVICE, "APP_TABLET", "CHAT_APP", "DESKTOP", "MOBILE_PHONE", "MOBILE_TABLET", "VOICE_APP", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeviceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final DeviceType APP_PHONE = new DeviceType(TypeaheadConstants.DEVICE, 0, TypeaheadConstants.DEVICE);
    public static final DeviceType APP_TABLET = new DeviceType("APP_TABLET", 1, "APP_TABLET");
    public static final DeviceType CHAT_APP = new DeviceType("CHAT_APP", 2, "CHAT_APP");
    public static final DeviceType DESKTOP = new DeviceType("DESKTOP", 3, "DESKTOP");
    public static final DeviceType MOBILE_PHONE = new DeviceType("MOBILE_PHONE", 4, "MOBILE_PHONE");
    public static final DeviceType MOBILE_TABLET = new DeviceType("MOBILE_TABLET", 5, "MOBILE_TABLET");
    public static final DeviceType VOICE_APP = new DeviceType("VOICE_APP", 6, "VOICE_APP");
    public static final DeviceType UNKNOWN__ = new DeviceType("UNKNOWN__", 7, "UNKNOWN__");

    /* compiled from: DeviceType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/DeviceType$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/DeviceType;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/DeviceType;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/DeviceType;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<DeviceType> getKnownEntries() {
            return C41063f.m123530q(DeviceType.APP_PHONE, DeviceType.APP_TABLET, DeviceType.CHAT_APP, DeviceType.DESKTOP, DeviceType.MOBILE_PHONE, DeviceType.MOBILE_TABLET, DeviceType.VOICE_APP);
        }

        @NotNull
        public final C46474g0 getType() {
            return DeviceType.type;
        }

        @Deprecated
        @NotNull
        public final DeviceType[] knownValues() {
            return (DeviceType[]) getKnownEntries().toArray(new DeviceType[0]);
        }

        @NotNull
        public final DeviceType safeValueOf(@NotNull String rawValue) {
            DeviceType next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<DeviceType> it = DeviceType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            DeviceType deviceType = next;
            return deviceType == null ? DeviceType.UNKNOWN__ : deviceType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ DeviceType[] $values() {
        return new DeviceType[]{APP_PHONE, APP_TABLET, CHAT_APP, DESKTOP, MOBILE_PHONE, MOBILE_TABLET, VOICE_APP, UNKNOWN__};
    }

    static {
        DeviceType[] deviceTypeArr$values = $values();
        $VALUES = deviceTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(deviceTypeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("DeviceType", C41063f.m123530q(TypeaheadConstants.DEVICE, "APP_TABLET", "CHAT_APP", "DESKTOP", "MOBILE_PHONE", "MOBILE_TABLET", "VOICE_APP"));
    }

    private DeviceType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<DeviceType> getEntries() {
        return $ENTRIES;
    }

    public static DeviceType valueOf(String str) {
        return (DeviceType) Enum.valueOf(DeviceType.class, str);
    }

    public static DeviceType[] values() {
        return (DeviceType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
