package w13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValidationResult.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lw13/h;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lw13/h$a;", "Lw13/h$b;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: w13.h */
/* loaded from: classes3.dex */
public abstract class AbstractC78679h {

    /* compiled from: ValidationResult.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lw13/h$a;", "Lw13/h;", "", "errorMessage", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: w13.h$a */
    public static final class a extends AbstractC78679h {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String errorMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    /* compiled from: ValidationResult.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lw13/h$b;", "Lw13/h;", "<init>", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: w13.h$b */
    public static final class b extends AbstractC78679h {

        /* renamed from: a */
        @NotNull
        public static final b f322605a = new b();

        public b() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC78679h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC78679h() {
    }
}
