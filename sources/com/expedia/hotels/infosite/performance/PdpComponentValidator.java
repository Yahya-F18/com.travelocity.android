package com.expedia.hotels.infosite.performance;

import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46502u0;
import mo.RandomAccessOneQuery;

/* compiled from: PdpComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/hotels/infosite/performance/PdpComponentValidator;", "Lcom/expedia/bookings/androidcommon/performance/KeyComponentValidator;", "<init>", "()V", "GuestChoiceV2Validator", "Lcom/expedia/hotels/infosite/performance/PdpComponentValidator$GuestChoiceV2Validator;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class PdpComponentValidator implements KeyComponentValidator {
    public static final int $stable = 0;

    /* compiled from: PdpComponentId.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/hotels/infosite/performance/PdpComponentValidator$GuestChoiceV2Validator;", "Lcom/expedia/hotels/infosite/performance/PdpComponentValidator;", "<init>", "()V", "Lma/u0$a;", "D", "Lma/u0;", "operation", "", "isValid", "(Lma/u0;)Z", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class GuestChoiceV2Validator extends PdpComponentValidator {
        public static final int $stable = 0;

        public GuestChoiceV2Validator() {
            super(null);
        }

        @Override // com.expedia.bookings.androidcommon.performance.KeyComponentValidator
        public <D extends InterfaceC46502u0.a> boolean isValid(InterfaceC46502u0<D> operation) {
            if (operation instanceof RandomAccessOneQuery) {
                return Intrinsics.m123810e(((RandomAccessOneQuery) operation).getFeatureId(), "guest-choice-v2");
            }
            return false;
        }
    }

    public /* synthetic */ PdpComponentValidator(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PdpComponentValidator() {
    }
}
