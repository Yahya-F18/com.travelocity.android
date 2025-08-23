package com.expedia.bookings.utils;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PropertyMarketingTagInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyMarketingInfoInputUtils.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ+\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0007¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/utils/PropertyMarketingInfoInputUtils;", "", "<init>", "()V", "", "mctcValue", "Lma/w0;", "", "Lmd0/r13;", "mapMCTCToMarketingChannels", "(Ljava/lang/Integer;)Lma/w0;", "mctcValues", "mapMCTCListToMarketingChannels", "(Ljava/util/List;)Lma/w0;", "value", "", Element.JSON_PROPERTY_KEY, "mapToMarketingChannels", "(Ljava/lang/Integer;Ljava/lang/String;)Lma/w0;", "values", "(Ljava/util/List;Ljava/lang/String;)Lma/w0;", "Keys", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PropertyMarketingInfoInputUtils {
    public static final int $stable = 0;

    @NotNull
    public static final PropertyMarketingInfoInputUtils INSTANCE = new PropertyMarketingInfoInputUtils();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PropertyMarketingInfoInputUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/utils/PropertyMarketingInfoInputUtils$Keys;", "", Element.JSON_PROPERTY_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "MCTC_DEFAULT", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Keys {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Keys[] $VALUES;
        public static final Keys MCTC_DEFAULT = new Keys("MCTC_DEFAULT", 0, ShoppingDeeplinkValues.PARAMS_MCTC);

        @NotNull
        private final String key;

        private static final /* synthetic */ Keys[] $values() {
            return new Keys[]{MCTC_DEFAULT};
        }

        static {
            Keys[] keysArr$values = $values();
            $VALUES = keysArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(keysArr$values);
        }

        private Keys(String str, int i14, String str2) {
            this.key = str2;
        }

        @NotNull
        public static EnumEntries<Keys> getEntries() {
            return $ENTRIES;
        }

        public static Keys valueOf(String str) {
            return (Keys) Enum.valueOf(Keys.class, str);
        }

        public static Keys[] values() {
            return (Keys[]) $VALUES.clone();
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    private PropertyMarketingInfoInputUtils() {
    }

    public static /* synthetic */ AbstractC46506w0 mapToMarketingChannels$default(PropertyMarketingInfoInputUtils propertyMarketingInfoInputUtils, Integer num, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = Keys.MCTC_DEFAULT.getKey();
        }
        return propertyMarketingInfoInputUtils.mapToMarketingChannels(num, str);
    }

    @NotNull
    public final AbstractC46506w0<List<PropertyMarketingTagInput>> mapMCTCListToMarketingChannels(@NotNull List<Integer> mctcValues) {
        Intrinsics.checkNotNullParameter(mctcValues, "mctcValues");
        return mapToMarketingChannels$default(this, mctcValues, (String) null, 2, (Object) null);
    }

    @NotNull
    public final AbstractC46506w0<List<PropertyMarketingTagInput>> mapMCTCToMarketingChannels(Integer mctcValue) {
        return mapToMarketingChannels$default(this, C41062e.m123518e(mctcValue), (String) null, 2, (Object) null);
    }

    @NotNull
    public final AbstractC46506w0<List<PropertyMarketingTagInput>> mapToMarketingChannels(Integer value, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return mapToMarketingChannels(C41062e.m123518e(value), key);
    }

    public static /* synthetic */ AbstractC46506w0 mapToMarketingChannels$default(PropertyMarketingInfoInputUtils propertyMarketingInfoInputUtils, List list, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = Keys.MCTC_DEFAULT.getKey();
        }
        return propertyMarketingInfoInputUtils.mapToMarketingChannels((List<Integer>) list, str);
    }

    @NotNull
    public final AbstractC46506w0<List<PropertyMarketingTagInput>> mapToMarketingChannels(@NotNull List<Integer> values, @NotNull String key) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : values) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Integer num = (Integer) obj;
            PropertyMarketingTagInput propertyMarketingTagInput = num != null ? new PropertyMarketingTagInput(key, num.toString()) : null;
            if (propertyMarketingTagInput != null) {
                arrayList.add(propertyMarketingTagInput);
            }
            i14 = i15;
        }
        return arrayList.isEmpty() ? AbstractC46506w0.a.f186573b : AbstractC46506w0.INSTANCE.m146519c(arrayList);
    }
}
