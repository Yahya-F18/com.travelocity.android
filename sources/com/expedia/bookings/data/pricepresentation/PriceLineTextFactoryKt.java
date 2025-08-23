package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.apollographql.type.TextTheme;
import com.expedia.bookings.apollographql.type.TextWeight;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceLineTextFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/sn3;", "theme", "Lcom/expedia/bookings/apollographql/type/TextTheme;", "getTextThemeType", "(Lmd0/sn3;)Lcom/expedia/bookings/apollographql/type/TextTheme;", "getGraphQlThemeType", "(Lcom/expedia/bookings/apollographql/type/TextTheme;)Lmd0/sn3;", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "Lcom/expedia/bookings/apollographql/type/TextWeight;", "getTextWeightType", "(Lmd0/tn3;)Lcom/expedia/bookings/apollographql/type/TextWeight;", "getGraphQlWeightType", "(Lcom/expedia/bookings/apollographql/type/TextWeight;)Lmd0/tn3;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PriceLineTextFactoryKt {

    /* compiled from: PriceLineTextFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[sn3.values().length];
            try {
                iArr[sn3.f200933j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sn3.f200934k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sn3.f200935l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sn3.f200936m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TextTheme.values().length];
            try {
                iArr2[TextTheme.NEGATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TextTheme.POSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TextTheme.PRIMARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TextTheme.SECONDARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[tn3.values().length];
            try {
                iArr3[tn3.f201664g.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[tn3.f201665h.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[tn3.f201666i.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[TextWeight.values().length];
            try {
                iArr4[TextWeight.BOLD.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[TextWeight.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[TextWeight.REGULAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    @NotNull
    public static final sn3 getGraphQlThemeType(@NotNull TextTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        int i14 = WhenMappings.$EnumSwitchMapping$1[theme.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? sn3.f200937n : sn3.f200936m : sn3.f200935l : sn3.f200934k : sn3.f200933j;
    }

    @NotNull
    public static final tn3 getGraphQlWeightType(@NotNull TextWeight weight) {
        Intrinsics.checkNotNullParameter(weight, "weight");
        int i14 = WhenMappings.$EnumSwitchMapping$3[weight.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? tn3.f201667j : tn3.f201666i : tn3.f201665h : tn3.f201664g;
    }

    @NotNull
    public static final TextTheme getTextThemeType(@NotNull sn3 theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        int i14 = WhenMappings.$EnumSwitchMapping$0[theme.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? TextTheme.UNKNOWN__ : TextTheme.SECONDARY : TextTheme.PRIMARY : TextTheme.POSITIVE : TextTheme.NEGATIVE;
    }

    @NotNull
    public static final TextWeight getTextWeightType(@NotNull tn3 weight) {
        Intrinsics.checkNotNullParameter(weight, "weight");
        int i14 = WhenMappings.$EnumSwitchMapping$2[weight.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? TextWeight.UNKNOWN__ : TextWeight.REGULAR : TextWeight.MEDIUM : TextWeight.BOLD;
    }
}
