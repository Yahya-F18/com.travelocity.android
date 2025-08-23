package com.expedia.bookings.merchandising;

import com.expedia.bookings.merchandising.data.OfferType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.w43;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferTypeConverter.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/merchandising/OfferTypeConverterImpl;", "Lcom/expedia/bookings/merchandising/OfferTypeConverter;", "<init>", "()V", "Lmd0/w43;", "type", "Lcom/expedia/bookings/merchandising/data/OfferType;", "offerType", "(Lmd0/w43;)Lcom/expedia/bookings/merchandising/data/OfferType;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OfferTypeConverterImpl implements OfferTypeConverter {

    @NotNull
    public static final OfferTypeConverterImpl INSTANCE = new OfferTypeConverterImpl();

    /* compiled from: OfferTypeConverter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[w43.values().length];
            try {
                iArr[w43.f205245g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w43.f205246h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w43.f205247i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w43.f205248j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private OfferTypeConverterImpl() {
    }

    @Override // com.expedia.bookings.merchandising.OfferTypeConverter
    @NotNull
    public OfferType offerType(@NotNull w43 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i14 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i14 == 1) {
            return OfferType.BESPOKE;
        }
        if (i14 == 2) {
            return OfferType.DESTINATION;
        }
        if (i14 == 3) {
            return OfferType.PRODUCT;
        }
        if (i14 == 4) {
            return OfferType.DESTINATION;
        }
        throw new NoWhenBranchMatchedException();
    }
}
