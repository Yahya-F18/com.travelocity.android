package kotlin;

import com.expedia.android.design.C9671R;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.wn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGStyleMapping.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"", "", "d", "(Ljava/lang/String;)I", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "b", "()Ljava/util/Map;", "themeStyleMap", "egcomponents_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c53.o */
/* loaded from: classes3.dex */
public final class C7550o {

    /* renamed from: a */
    @NotNull
    public static final Lazy f38871a = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: c53.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7550o.m31534c();
        }
    });

    /* compiled from: EGStyleMapping.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c53.o$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f38872a;

        static {
            int[] iArr = new int[wn3.values().length];
            try {
                iArr[wn3.f205542i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wn3.f205543j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wn3.f205545l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wn3.f205544k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[wn3.f205547n.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[wn3.f205556w.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[wn3.f205557x.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[wn3.f205558y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[wn3.f205559z.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[wn3.f205525B.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[wn3.f205526C.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[wn3.f205528E.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[wn3.f205530G.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[wn3.f205532I.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[wn3.f205534K.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[wn3.f205533J.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[wn3.f205541h.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            f38872a = iArr;
        }
    }

    /* renamed from: b */
    public static final Map<String, Integer> m31533b() {
        return (Map) f38871a.getValue();
    }

    /* renamed from: c */
    public static final Map m31534c() {
        int i14;
        wn3[] wn3VarArrValues = wn3.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (wn3 wn3Var : wn3VarArrValues) {
            switch (a.f38872a[wn3Var.ordinal()]) {
                case 1:
                    i14 = C9671R.style.UDSBadge_Deal_AddOn;
                    break;
                case 2:
                    i14 = C9671R.style.UDSBadge_Bundled;
                    break;
                case 3:
                    i14 = C9671R.style.UDSBadge_Deal_Member;
                    break;
                case 4:
                    i14 = C9671R.style.UDSBadge_Deal_Generic;
                    break;
                case 5:
                    i14 = C9671R.style.UDSBadge_FamilyFriendly;
                    break;
                case 6:
                    i14 = C9671R.style.UDSBadge_Loyalty_HighTier;
                    break;
                case 7:
                    i14 = C9671R.style.UDSBadge_Loyalty_LowTier;
                    break;
                case 8:
                    i14 = C9671R.style.UDSBadge_Loyalty_MiddleTier;
                    break;
                case 9:
                    i14 = C9671R.style.UDSBadge_Notification;
                    break;
                case 10:
                    i14 = C9671R.style.UDSBadge_Saved;
                    break;
                case 11:
                    i14 = C9671R.style.UDSBadge_Sponsored;
                    break;
                case 12:
                    i14 = C9671R.style.UDSBadge_Status_Positive;
                    break;
                case 13:
                    i14 = C9671R.style.UDSBadge_SupplierPromo;
                    break;
                case 14:
                    i14 = C9671R.style.UDSBadge_Viewed;
                    break;
                case 15:
                case 16:
                    i14 = C9671R.style.UDSBadge_Vip;
                    break;
                case 17:
                    i14 = C9671R.style.UDSBadge_Deal_Branded;
                    break;
                default:
                    i14 = C9671R.style.UDSBadge_Deal_Generic;
                    break;
            }
            Integer numValueOf = Integer.valueOf(i14);
            String lowerCase = wn3Var.getRawValue().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            linkedHashMap.put(lowerCase, numValueOf);
        }
        linkedHashMap.put("warning", Integer.valueOf(C9671R.style.UDSBadge_Status_Negative));
        linkedHashMap.put("positive", Integer.valueOf(C9671R.style.UDSBadge_Deal_Generic));
        linkedHashMap.put(UrlParamsAndKeys.tripParam, Integer.valueOf(C9671R.style.UDSBadge_Bundled));
        linkedHashMap.put("brand", Integer.valueOf(C9671R.style.UDSBadge_Bundled));
        return linkedHashMap;
    }

    /* renamed from: d */
    public static final int m31535d(String str) {
        String lowerCase;
        Map<String, Integer> mapM31533b = m31533b();
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return mapM31533b.getOrDefault(lowerCase, Integer.valueOf(C9671R.style.UDSBadge_Deal_Generic)).intValue();
    }
}
