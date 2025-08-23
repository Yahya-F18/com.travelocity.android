package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUILineOfBusinessDomain.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/xx1;", "Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", "toSDUILineOfBusiness", "(Lmd0/xx1;)Lcom/expedia/bookings/data/sdui/SDUILineOfBusinessDomain;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUILineOfBusinessDomainKt {

    /* compiled from: SDUILineOfBusinessDomain.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[xx1.values().length];
            try {
                iArr[xx1.f206403g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xx1.f206404h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xx1.f206405i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xx1.f206406j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[xx1.f206407k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[xx1.f206408l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[xx1.f206409m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[xx1.f206410n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[xx1.f206411o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[xx1.f206412p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUILineOfBusinessDomain toSDUILineOfBusiness(@NotNull xx1 xx1Var) {
        Intrinsics.checkNotNullParameter(xx1Var, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[xx1Var.ordinal()]) {
            case 1:
                return SDUILineOfBusinessDomain.ACTIVITIES;
            case 2:
                return SDUILineOfBusinessDomain.CAR;
            case 3:
                return SDUILineOfBusinessDomain.CRUISES;
            case 4:
                return SDUILineOfBusinessDomain.FLIGHT;
            case 5:
                return SDUILineOfBusinessDomain.GROUNDTRANSFERS;
            case 6:
                return SDUILineOfBusinessDomain.LODGING;
            case 7:
                return SDUILineOfBusinessDomain.PACKAGES;
            case 8:
                return SDUILineOfBusinessDomain.RAILS;
            case 9:
                return SDUILineOfBusinessDomain.UNCLASSIFIED;
            case 10:
                return SDUILineOfBusinessDomain.UNKNOWN__;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
