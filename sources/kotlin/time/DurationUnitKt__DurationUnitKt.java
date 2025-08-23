package kotlin.time;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DurationUnit.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u000b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lkotlin/time/DurationUnit;", "", "g", "(Lkotlin/time/DurationUnit;)Ljava/lang/String;", "shortName", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lkotlin/time/DurationUnit;", "", "isoChar", "", "isTimeComponent", "e", "(CZ)Lkotlin/time/DurationUnit;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/time/DurationUnitKt")
/* loaded from: classes11.dex */
public class DurationUnitKt__DurationUnitKt extends DurationUnitKt__DurationUnitJvmKt {

    /* compiled from: DurationUnit.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f164542a;

        static {
            int[] iArr = new int[DurationUnit.values().length];
            try {
                iArr[DurationUnit.f164531e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DurationUnit.f164532f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DurationUnit.f164533g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DurationUnit.f164534h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DurationUnit.f164535i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DurationUnit.f164536j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DurationUnit.f164537k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f164542a = iArr;
        }
    }

    @SinceKotlin
    @NotNull
    /* renamed from: e */
    public static final DurationUnit m130516e(char c14, boolean z14) {
        if (!z14) {
            if (c14 == 'D') {
                return DurationUnit.f164537k;
            }
            throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + c14);
        }
        if (c14 == 'H') {
            return DurationUnit.f164536j;
        }
        if (c14 == 'M') {
            return DurationUnit.f164535i;
        }
        if (c14 == 'S') {
            return DurationUnit.f164534h;
        }
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + c14);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: f */
    public static final DurationUnit m130517f(@NotNull String shortName) {
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        int iHashCode = shortName.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 115) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 3525) {
                                if (iHashCode == 3742 && shortName.equals(OTCCPAGeolocationConstants.f65053US)) {
                                    return DurationUnit.f164532f;
                                }
                            } else if (shortName.equals("ns")) {
                                return DurationUnit.f164531e;
                            }
                        } else if (shortName.equals("ms")) {
                            return DurationUnit.f164533g;
                        }
                    } else if (shortName.equals("s")) {
                        return DurationUnit.f164534h;
                    }
                } else if (shortName.equals("m")) {
                    return DurationUnit.f164535i;
                }
            } else if (shortName.equals("h")) {
                return DurationUnit.f164536j;
            }
        } else if (shortName.equals("d")) {
            return DurationUnit.f164537k;
        }
        throw new IllegalArgumentException("Unknown duration unit short name: " + shortName);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: g */
    public static final String m130518g(@NotNull DurationUnit durationUnit) {
        Intrinsics.checkNotNullParameter(durationUnit, "<this>");
        switch (WhenMappings.f164542a[durationUnit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return OTCCPAGeolocationConstants.f65053US;
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "m";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new IllegalStateException(("Unknown unit: " + durationUnit).toString());
        }
    }
}
