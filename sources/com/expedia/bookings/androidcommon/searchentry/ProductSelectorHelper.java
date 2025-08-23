package com.expedia.bookings.androidcommon.searchentry;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSelectorHelper.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorHelper;", "", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "<init>", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "", "isExpedia", "()Z", "", "token", "Lmd0/s73;", "type", "overrideIconTokenIfShould", "(Ljava/lang/String;Lmd0/s73;)Ljava/lang/String;", "overrideIconToken", "(Lmd0/s73;)Ljava/lang/String;", "", "overrideIntIconToken", "(Lmd0/s73;)I", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ProductSelectorHelper {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    /* compiled from: ProductSelectorHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[s73.values().length];
            try {
                iArr[s73.f199654l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s73.f199653k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s73.f199650h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[s73.f199649g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[s73.f199655m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[s73.f199651i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ProductSelectorHelper(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.buildConfigProvider = buildConfigProvider;
    }

    private final boolean isExpedia() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "expedia");
    }

    @NotNull
    public final String overrideIconToken(@NotNull s73 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
        }
        return "ic_lob_light_stays_bed";
    }

    @NotNull
    public final String overrideIconTokenIfShould(@NotNull String token, @NotNull s73 type) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(type, "type");
        return isExpedia() ? overrideIconToken(type) : token;
    }

    public final int overrideIntIconToken(@NotNull s73 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return C10001R.drawable.ic_lob_light_stays_bed;
            case 2:
                return C10001R.drawable.ic_lob_light_flights;
            case 3:
                return C10001R.drawable.ic_lob_light_cars;
            case 4:
                return C10001R.drawable.ic_lob_light_things_to_do;
            case 5:
                return C10001R.drawable.ic_lob_light_packages_lobs;
            case 6:
                return C10001R.drawable.ic_lob_light_cruises;
            default:
                return C10001R.drawable.ic_lob_light_stays_bed;
        }
    }
}
