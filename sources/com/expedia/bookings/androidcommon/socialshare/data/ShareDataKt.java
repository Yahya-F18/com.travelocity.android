package com.expedia.bookings.androidcommon.socialshare.data;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "Lmd0/xx1;", "toLineOfBusinessDomain", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Lmd0/xx1;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ShareDataKt {

    /* compiled from: ShareData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.CRUISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineOfBusiness.GROUND_TRANSFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineOfBusiness.PACKAGES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LineOfBusiness.FLIGHTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final xx1 toLineOfBusinessDomain(@NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()]) {
            case 1:
                return xx1.f206404h;
            case 2:
                return xx1.f206405i;
            case 3:
                return xx1.f206407k;
            case 4:
                return xx1.f206408l;
            case 5:
                return xx1.f206409m;
            case 6:
                return xx1.f206406j;
            default:
                return xx1.f206412p;
        }
    }
}
