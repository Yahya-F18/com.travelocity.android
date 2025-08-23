package ag0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: TLVBlockType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, m122960d2 = {"Lag0/c;", "", "Lkotlin/UShort;", "rawValue", "<init>", "(Ljava/lang/String;IS)V", "d", "S", "i", "()S", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ag0.c */
/* loaded from: classes17.dex */
public enum EnumC0815c {
    VERSION_CODE(0),
    DATA(1);


    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final Map<UShort, EnumC0815c> f4028f;

    /* renamed from: d, reason: from kotlin metadata */
    public final short rawValue;

    /* compiled from: TLVBlockType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m122960d2 = {"Lag0/c$a;", "", "<init>", "()V", "Lkotlin/UShort;", "value", "Lag0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(S)Lag0/c;", "", "map", "Ljava/util/Map;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ag0.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC0815c m2658a(short value) {
            return (EnumC0815c) EnumC0815c.f4028f.get(UShort.m123062a(value));
        }

        public Companion() {
        }
    }

    static {
        EnumC0815c[] enumC0815cArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(enumC0815cArrValues.length), 16));
        for (EnumC0815c enumC0815c : enumC0815cArrValues) {
            linkedHashMap.put(UShort.m123062a(enumC0815c.rawValue), enumC0815c);
        }
        f4028f = linkedHashMap;
    }

    EnumC0815c(short s14) {
        this.rawValue = s14;
    }

    /* renamed from: i, reason: from getter */
    public final short getRawValue() {
        return this.rawValue;
    }
}
