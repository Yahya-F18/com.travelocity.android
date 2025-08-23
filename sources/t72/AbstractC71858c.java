package t72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.identity.atos.ATOError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.IdentityAccountTakeOverInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ATOSources.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lt72/c;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt72/c$a;", "Lt72/c$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t72.c */
/* loaded from: classes19.dex */
public abstract class AbstractC71858c {

    /* compiled from: ATOSources.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lt72/c$a;", "Lt72/c;", "", "Lcom/eg/shareduicomponents/identity/atos/ATOError;", "errors", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.c$a, reason: from toString */
    public static final /* data */ class ATOErrorResult extends AbstractC71858c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ATOError> errors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ATOErrorResult(@NotNull List<? extends ATOError> errors) {
            super(null);
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.errors = errors;
        }

        @NotNull
        /* renamed from: a */
        public final List<ATOError> m224255a() {
            return this.errors;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ATOErrorResult) && Intrinsics.m123810e(this.errors, ((ATOErrorResult) other).errors);
        }

        public int hashCode() {
            return this.errors.hashCode();
        }

        @NotNull
        public String toString() {
            return "ATOErrorResult(errors=" + this.errors + ")";
        }
    }

    /* compiled from: ATOSources.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lt72/c$b;", "Lt72/c;", "", "Lmd0/yh1;", "atos", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.c$b, reason: from toString */
    public static final /* data */ class ATOSuccessResult extends AbstractC71858c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<IdentityAccountTakeOverInput> atos;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ATOSuccessResult(@NotNull List<IdentityAccountTakeOverInput> atos) {
            super(null);
            Intrinsics.checkNotNullParameter(atos, "atos");
            this.atos = atos;
        }

        @NotNull
        /* renamed from: a */
        public final List<IdentityAccountTakeOverInput> m224256a() {
            return this.atos;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ATOSuccessResult) && Intrinsics.m123810e(this.atos, ((ATOSuccessResult) other).atos);
        }

        public int hashCode() {
            return this.atos.hashCode();
        }

        @NotNull
        public String toString() {
            return "ATOSuccessResult(atos=" + this.atos + ")";
        }
    }

    public /* synthetic */ AbstractC71858c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC71858c() {
    }
}
