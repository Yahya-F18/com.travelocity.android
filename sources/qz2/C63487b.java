package qz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p197e2.C23846d;
import p724x1.C81407g0;

/* compiled from: EnumMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "From", "To", "Ljava/lang/Class;", "newEnumClass", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Enum;Ljava/lang/Class;)Ljava/lang/Enum;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qz2.b */
/* loaded from: classes2.dex */
public final class C63487b {
    /* renamed from: a */
    public static final <From extends Enum<From>, To extends Enum<To>> To m197654a(@NotNull Enum<From> r74, @NotNull Class<To> newEnumClass) {
        Intrinsics.checkNotNullParameter(r74, "<this>");
        Intrinsics.checkNotNullParameter(newEnumClass, "newEnumClass");
        To[] enumConstants = newEnumClass.getEnumConstants();
        if (enumConstants != null) {
            for (To to4 : enumConstants) {
                String strName = to4.name();
                C23846d.Companion companion = C23846d.INSTANCE;
                if (Intrinsics.m123810e(C81407g0.m257590a(strName, companion.m70119a()), C81407g0.m257590a(r74.name(), companion.m70119a()))) {
                    return to4;
                }
            }
        }
        return null;
    }
}
