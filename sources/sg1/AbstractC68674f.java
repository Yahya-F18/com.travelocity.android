package sg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SecurePaymentFieldInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, m122960d2 = {"Lsg1/f;", "", "", "fieldName", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFieldName", "()Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsg1/f$a;", "Lsg1/f$b;", "Lsg1/f$c;", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sg1.f */
/* loaded from: classes17.dex */
public abstract class AbstractC68674f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String fieldName;

    /* compiled from: SecurePaymentFieldInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lsg1/f$a;", "Lsg1/f;", "", "fieldName", "", "isValid", "<init>", "(Ljava/lang/String;Z)V", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sg1.f$a */
    public static final class a extends AbstractC68674f {

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isValid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String fieldName, boolean z14) {
            super(fieldName, null);
            Intrinsics.checkNotNullParameter(fieldName, "fieldName");
            this.isValid = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsValid() {
            return this.isValid;
        }
    }

    /* compiled from: SecurePaymentFieldInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lsg1/f$b;", "Lsg1/f;", "", "fieldName", "<init>", "(Ljava/lang/String;)V", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sg1.f$b */
    public static final class b extends AbstractC68674f {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String fieldName) {
            super(fieldName, null);
            Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        }
    }

    /* compiled from: SecurePaymentFieldInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lsg1/f$c;", "Lsg1/f;", "", "fieldName", "<init>", "(Ljava/lang/String;)V", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sg1.f$c */
    public static final class c extends AbstractC68674f {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String fieldName) {
            super(fieldName, null);
            Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        }
    }

    public /* synthetic */ AbstractC68674f(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public AbstractC68674f(String str) {
        this.fieldName = str;
    }
}
