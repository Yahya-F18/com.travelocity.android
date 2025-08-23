package com.expedia.flights.search.params;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.Strings;
import com.expedia.flights.C14424R;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightServiceClassType.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J \u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0007H\u0007J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0007¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightServiceClassType;", "", "<init>", "()V", "getCabinCodeResourceId", "", "seatClass", "", "getSeatClassText", "context", "Landroid/content/Context;", "isBasicEconomy", "", "getBookingCodeText", "bookingCode", "getSeatClassAndBookingCodeTextV2", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getCabinClassTrackCode", "mCabinClassPreference", "getMIDCabinClassRequestName", "cabinCode", "Lcom/expedia/flights/search/params/FlightServiceClassType$CabinCode;", "getCabinCodeForFlights", "cabinCodeParam", "getCabinCodeForRichContent", "CabinCode", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightServiceClassType {
    public static final int $stable = 0;

    @NotNull
    public static final FlightServiceClassType INSTANCE = new FlightServiceClassType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FlightServiceClassType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightServiceClassType$CabinCode;", "", "resId", "", "trackCode", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getResId", "()I", "getTrackCode", "()Ljava/lang/String;", Constants.DEFAULT_CABIN_CLASS, "BASIC_COACH", "PREMIUM_COACH", "BUSINESS", "FIRST", "MIXED", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CabinCode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CabinCode[] $VALUES;
        private final int resId;

        @NotNull
        private final String trackCode;
        public static final CabinCode COACH = new CabinCode(Constants.DEFAULT_CABIN_CLASS, 0, C14424R.string.cabin_code_coach, "E");
        public static final CabinCode BASIC_COACH = new CabinCode("BASIC_COACH", 1, C14424R.string.cabin_code_basic_economy, "BE");
        public static final CabinCode PREMIUM_COACH = new CabinCode("PREMIUM_COACH", 2, C14424R.string.cabin_code_premium_coach, "P");
        public static final CabinCode BUSINESS = new CabinCode("BUSINESS", 3, C14424R.string.cabin_code_business, "B");
        public static final CabinCode FIRST = new CabinCode("FIRST", 4, C14424R.string.cabin_code_first, "F");
        public static final CabinCode MIXED = new CabinCode("MIXED", 5, C14424R.string.cabin_code_mixed, "M");

        private static final /* synthetic */ CabinCode[] $values() {
            return new CabinCode[]{COACH, BASIC_COACH, PREMIUM_COACH, BUSINESS, FIRST, MIXED};
        }

        static {
            CabinCode[] cabinCodeArr$values = $values();
            $VALUES = cabinCodeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(cabinCodeArr$values);
        }

        private CabinCode(String str, int i14, int i15, String str2) {
            this.resId = i15;
            this.trackCode = str2;
        }

        @NotNull
        public static EnumEntries<CabinCode> getEntries() {
            return $ENTRIES;
        }

        public static CabinCode valueOf(String str) {
            return (CabinCode) Enum.valueOf(CabinCode.class, str);
        }

        public static CabinCode[] values() {
            return (CabinCode[]) $VALUES.clone();
        }

        public final int getResId() {
            return this.resId;
        }

        @NotNull
        public final String getTrackCode() {
            return this.trackCode;
        }
    }

    /* compiled from: FlightServiceClassType.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CabinCode.values().length];
            try {
                iArr[CabinCode.COACH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CabinCode.PREMIUM_COACH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CabinCode.BUSINESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CabinCode.FIRST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private FlightServiceClassType() {
    }

    @JvmStatic
    @NotNull
    public static final String getBookingCodeText(@NotNull Context context, @NotNull String bookingCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bookingCode, "bookingCode");
        return Strings.isNotEmpty(bookingCode) ? C37921a.m113653e(context.getResources().getString(C14424R.string.flight_booking_code_TEMPLATE)).m113662l("booking_code", bookingCode).m113657b().toString() : "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @JvmStatic
    @NotNull
    public static final String getCabinClassTrackCode(@NotNull String mCabinClassPreference) {
        Intrinsics.checkNotNullParameter(mCabinClassPreference, "mCabinClassPreference");
        switch (mCabinClassPreference.hashCode()) {
            case -364204096:
                if (mCabinClassPreference.equals("BUSINESS")) {
                    return CabinCode.BUSINESS.getTrackCode();
                }
                break;
            case -267582350:
                if (mCabinClassPreference.equals("PREMIUM_COACH")) {
                    return CabinCode.PREMIUM_COACH.getTrackCode();
                }
                break;
            case 64294010:
                if (mCabinClassPreference.equals(Constants.DEFAULT_CABIN_CLASS)) {
                    return CabinCode.COACH.getTrackCode();
                }
                break;
            case 66902672:
                if (mCabinClassPreference.equals("FIRST")) {
                    return CabinCode.FIRST.getTrackCode();
                }
                break;
        }
        throw new Resources.NotFoundException("Ran into unknown cabin code: " + mCabinClassPreference);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r2.equals("first") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r2.equals("coach") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r2.equals("premium_coach") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r2.equals("first_class") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        return com.expedia.flights.search.params.FlightServiceClassType.CabinCode.FIRST;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        if (r2.equals("premium economy") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0074, code lost:
    
        if (r2.equals("economy_premium") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007d, code lost:
    
        if (r2.equals("premium coach") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0082, code lost:
    
        return com.expedia.flights.search.params.FlightServiceClassType.CabinCode.PREMIUM_COACH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
    
        if (r2.equals("economy") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
    
        return com.expedia.flights.search.params.FlightServiceClassType.CabinCode.COACH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0025, code lost:
    
        if (r2.equals("first class") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (r2.equals("premium_economy") == false) goto L43;
     */
    @kotlin.jvm.JvmStatic
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.flights.search.params.FlightServiceClassType.CabinCode getCabinCodeForFlights(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            java.lang.String r0 = "cabinCodeParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r1 = "ENGLISH"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r2 = r2.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1911224770: goto L83;
                case -1808627311: goto L77;
                case -1512678058: goto L6e;
                case -1479333515: goto L65;
                case -1146830912: goto L59;
                case -705422551: goto L4d;
                case -4990798: goto L44;
                case 94831770: goto L3b;
                case 97440432: goto L32;
                case 943535190: goto L29;
                case 1785908232: goto L1f;
                default: goto L1d;
            }
        L1d:
            goto L8b
        L1f:
            java.lang.String r0 = "first class"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L56
            goto L8b
        L29:
            java.lang.String r0 = "premium_economy"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L80
            goto L8b
        L32:
            java.lang.String r0 = "first"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L56
            goto L8b
        L3b:
            java.lang.String r0 = "coach"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L8e
            goto L8b
        L44:
            java.lang.String r0 = "premium_coach"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L80
            goto L8b
        L4d:
            java.lang.String r0 = "first_class"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L56
            goto L8b
        L56:
            com.expedia.flights.search.params.FlightServiceClassType$CabinCode r2 = com.expedia.flights.search.params.FlightServiceClassType.CabinCode.FIRST
            return r2
        L59:
            java.lang.String r0 = "business"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L62
            goto L8b
        L62:
            com.expedia.flights.search.params.FlightServiceClassType$CabinCode r2 = com.expedia.flights.search.params.FlightServiceClassType.CabinCode.BUSINESS
            return r2
        L65:
            java.lang.String r0 = "premium economy"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L80
            goto L8b
        L6e:
            java.lang.String r0 = "economy_premium"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L80
            goto L8b
        L77:
            java.lang.String r0 = "premium coach"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L80
            goto L8b
        L80:
            com.expedia.flights.search.params.FlightServiceClassType$CabinCode r2 = com.expedia.flights.search.params.FlightServiceClassType.CabinCode.PREMIUM_COACH
            return r2
        L83:
            java.lang.String r0 = "economy"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L8e
        L8b:
            com.expedia.flights.search.params.FlightServiceClassType$CabinCode r2 = com.expedia.flights.search.params.FlightServiceClassType.CabinCode.COACH
            return r2
        L8e:
            com.expedia.flights.search.params.FlightServiceClassType$CabinCode r2 = com.expedia.flights.search.params.FlightServiceClassType.CabinCode.COACH
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.search.params.FlightServiceClassType.getCabinCodeForFlights(java.lang.String):com.expedia.flights.search.params.FlightServiceClassType$CabinCode");
    }

    @JvmStatic
    @NotNull
    public static final String getCabinCodeForRichContent(@NotNull String cabinCodeParam) {
        Intrinsics.checkNotNullParameter(cabinCodeParam, "cabinCodeParam");
        switch (cabinCodeParam.hashCode()) {
            case -1808627311:
                return !cabinCodeParam.equals("premium coach") ? "ECONOMY" : "PREMIUM_COACH";
            case -1146830912:
                return !cabinCodeParam.equals("business") ? "ECONOMY" : "BUSINESS";
            case 94831770:
                cabinCodeParam.equals("coach");
                return "ECONOMY";
            case 97440432:
                return !cabinCodeParam.equals("first") ? "ECONOMY" : "FIRST";
            default:
                return "ECONOMY";
        }
    }

    @JvmStatic
    @NotNull
    public static final String getMIDCabinClassRequestName(@NotNull CabinCode cabinCode) {
        Intrinsics.checkNotNullParameter(cabinCode, "cabinCode");
        int i14 = WhenMappings.$EnumSwitchMapping$0[cabinCode.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? "" : "first" : "business" : "premium coach" : "coach";
    }

    @JvmStatic
    @NotNull
    public static final String getSeatClassAndBookingCodeTextV2(@NotNull StringSource stringSource, @NotNull String seatClass, @NotNull String bookingCode) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(seatClass, "seatClass");
        Intrinsics.checkNotNullParameter(bookingCode, "bookingCode");
        return (Strings.isNotEmpty(seatClass) && Strings.isNotEmpty(bookingCode)) ? stringSource.fetchWithPhrase(C14424R.string.flight_seatclass_booking_code_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("seat_class", stringSource.fetch(INSTANCE.getCabinCodeResourceId(seatClass))), TuplesKt.m122991a("booking_code", bookingCode))) : "";
    }

    @JvmStatic
    @NotNull
    public static final String getSeatClassText(@NotNull Context context, @NotNull String seatClass, boolean isBasicEconomy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seatClass, "seatClass");
        return (!Strings.isNotEmpty(seatClass) || isBasicEconomy) ? Strings.isNotEmpty(seatClass) ? C37921a.m113653e(context.getResources().getString(C14424R.string.flight_seatclass_TEMPLATE)).m113662l("seat_class", context.getResources().getString(C14424R.string.cabin_code_basic_economy)).m113657b().toString() : "" : C37921a.m113653e(context.getResources().getString(C14424R.string.flight_seatclass_TEMPLATE)).m113662l("seat_class", context.getResources().getString(INSTANCE.getCabinCodeResourceId(seatClass))).m113657b().toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final int getCabinCodeResourceId(@NotNull String seatClass) {
        Intrinsics.checkNotNullParameter(seatClass, "seatClass");
        switch (seatClass.hashCode()) {
            case -1808627311:
                if (seatClass.equals("premium coach")) {
                    return CabinCode.PREMIUM_COACH.getResId();
                }
                break;
            case -1146830912:
                if (seatClass.equals("business")) {
                    return CabinCode.BUSINESS.getResId();
                }
                break;
            case 94831770:
                if (seatClass.equals("coach")) {
                    return CabinCode.COACH.getResId();
                }
                break;
            case 97440432:
                if (seatClass.equals("first")) {
                    return CabinCode.FIRST.getResId();
                }
                break;
            case 103910395:
                if (seatClass.equals("mixed")) {
                    return CabinCode.MIXED.getResId();
                }
                break;
        }
        throw new Resources.NotFoundException("Ran into unknown cabin code: " + seatClass);
    }
}
