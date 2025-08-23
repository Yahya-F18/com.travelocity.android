package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightClassType.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/FlightClassType;", "", "<init>", "()V", "getCabinClass", "", "seatClass", "CabinCode", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightClassType {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FlightClassType.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/FlightClassType$CabinCode;", "", "cabinClassCode", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCabinClassCode", "()Ljava/lang/String;", Constants.DEFAULT_CABIN_CLASS, "PREMIUM_COACH", "BUSINESS", "FIRST", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CabinCode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CabinCode[] $VALUES;

        @NotNull
        private final String cabinClassCode;
        public static final CabinCode COACH = new CabinCode(Constants.DEFAULT_CABIN_CLASS, 0, Constants.PROMOTION_ID);
        public static final CabinCode PREMIUM_COACH = new CabinCode("PREMIUM_COACH", 1, "5");
        public static final CabinCode BUSINESS = new CabinCode("BUSINESS", 2, "2");
        public static final CabinCode FIRST = new CabinCode("FIRST", 3, "1");

        private static final /* synthetic */ CabinCode[] $values() {
            return new CabinCode[]{COACH, PREMIUM_COACH, BUSINESS, FIRST};
        }

        static {
            CabinCode[] cabinCodeArr$values = $values();
            $VALUES = cabinCodeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(cabinCodeArr$values);
        }

        private CabinCode(String str, int i14, String str2) {
            this.cabinClassCode = str2;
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

        @NotNull
        public final String getCabinClassCode() {
            return this.cabinClassCode;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r1.equals("premium_economy") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r1.equals("first") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r1.equals("coach") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        if (r1.equals("premium_coach") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r1.equals("premium") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
    
        if (r1.equals("first_class") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        return com.expedia.bookings.utils.FlightClassType.CabinCode.FIRST.getCabinClassCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
    
        if (r1.equals("premium economy") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0073, code lost:
    
        if (r1.equals("economy_premium") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007c, code lost:
    
        if (r1.equals("premium coach") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0085, code lost:
    
        return com.expedia.bookings.utils.FlightClassType.CabinCode.PREMIUM_COACH.getCabinClassCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008c, code lost:
    
        if (r1.equals("economy") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
    
        return com.expedia.bookings.utils.FlightClassType.CabinCode.COACH.getCabinClassCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r1.equals("first class") == false) goto L50;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getCabinClass(java.lang.String r1) {
        /*
            r0 = this;
            if (r1 == 0) goto L96
            int r0 = r1.hashCode()
            switch(r0) {
                case -1911224770: goto L86;
                case -1808627311: goto L76;
                case -1512678058: goto L6d;
                case -1479333515: goto L64;
                case -1146830912: goto L54;
                case -705422551: goto L44;
                case -318452137: goto L3b;
                case -4990798: goto L32;
                case 94831770: goto L29;
                case 97440432: goto L1f;
                case 943535190: goto L15;
                case 1785908232: goto Lb;
                default: goto L9;
            }
        L9:
            goto L96
        Lb:
            java.lang.String r0 = "first class"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4d
            goto L96
        L15:
            java.lang.String r0 = "premium_economy"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7f
            goto L96
        L1f:
            java.lang.String r0 = "first"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4d
            goto L96
        L29:
            java.lang.String r0 = "coach"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8f
            goto L96
        L32:
            java.lang.String r0 = "premium_coach"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7f
            goto L96
        L3b:
            java.lang.String r0 = "premium"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7f
            goto L96
        L44:
            java.lang.String r0 = "first_class"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4d
            goto L96
        L4d:
            com.expedia.bookings.utils.FlightClassType$CabinCode r0 = com.expedia.bookings.utils.FlightClassType.CabinCode.FIRST
            java.lang.String r0 = r0.getCabinClassCode()
            return r0
        L54:
            java.lang.String r0 = "business"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5d
            goto L96
        L5d:
            com.expedia.bookings.utils.FlightClassType$CabinCode r0 = com.expedia.bookings.utils.FlightClassType.CabinCode.BUSINESS
            java.lang.String r0 = r0.getCabinClassCode()
            return r0
        L64:
            java.lang.String r0 = "premium economy"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7f
            goto L96
        L6d:
            java.lang.String r0 = "economy_premium"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7f
            goto L96
        L76:
            java.lang.String r0 = "premium coach"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7f
            goto L96
        L7f:
            com.expedia.bookings.utils.FlightClassType$CabinCode r0 = com.expedia.bookings.utils.FlightClassType.CabinCode.PREMIUM_COACH
            java.lang.String r0 = r0.getCabinClassCode()
            return r0
        L86:
            java.lang.String r0 = "economy"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8f
            goto L96
        L8f:
            com.expedia.bookings.utils.FlightClassType$CabinCode r0 = com.expedia.bookings.utils.FlightClassType.CabinCode.COACH
            java.lang.String r0 = r0.getCabinClassCode()
            return r0
        L96:
            com.expedia.bookings.utils.FlightClassType$CabinCode r0 = com.expedia.bookings.utils.FlightClassType.CabinCode.COACH
            java.lang.String r0 = r0.getCabinClassCode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.FlightClassType.getCabinClass(java.lang.String):java.lang.String");
    }
}
