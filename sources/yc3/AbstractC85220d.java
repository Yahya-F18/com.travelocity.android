package yc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPaymentTypeAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0006\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lyc3/d;", "", "Lyc3/c;", "dimens", "<init>", "(Lyc3/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyc3/c;", "()Lyc3/c;", "b", "Lyc3/d$a;", "Lyc3/d$b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yc3.d */
/* loaded from: classes7.dex */
public abstract class AbstractC85220d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGDSPaymentTypeDimens dimens;

    /* compiled from: EGDSPaymentTypeAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lyc3/d$a;", "Lyc3/d;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: yc3.d$a */
    public static final class a extends AbstractC85220d {

        /* renamed from: b */
        @NotNull
        public static final a f350839b = new a();

        public a() {
            super(new EGDSPaymentTypeDimens(C18376R.dimen.payment_type__large__sizing_height, C18376R.dimen.payment_type__large__sizing_width, C18376R.dimen.payment_type__corner_radius), null);
        }
    }

    /* compiled from: EGDSPaymentTypeAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lyc3/d$b;", "Lyc3/d;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: yc3.d$b */
    public static final class b extends AbstractC85220d {

        /* renamed from: b */
        @NotNull
        public static final b f350840b = new b();

        public b() {
            super(new EGDSPaymentTypeDimens(C18376R.dimen.payment_type__small__sizing_height, C18376R.dimen.payment_type__small__sizing_width, C18376R.dimen.payment_type__corner_radius), null);
        }
    }

    public /* synthetic */ AbstractC85220d(EGDSPaymentTypeDimens eGDSPaymentTypeDimens, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSPaymentTypeDimens);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSPaymentTypeDimens getDimens() {
        return this.dimens;
    }

    public AbstractC85220d(EGDSPaymentTypeDimens eGDSPaymentTypeDimens) {
        this.dimens = eGDSPaymentTypeDimens;
    }
}
