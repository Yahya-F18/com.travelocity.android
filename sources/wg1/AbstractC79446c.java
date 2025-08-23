package wg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGResult.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0006\nB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m122960d2 = {"Lwg1/c;", "T", "", "data", "<init>", "(Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "b", "Lwg1/c$a;", "Lwg1/c$b;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wg1.c */
/* loaded from: classes17.dex */
public abstract class AbstractC79446c<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final T data;

    /* compiled from: EGResult.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lwg1/c$a;", "T", "Lwg1/c;", "data", "", "throwable", "", "Lwg1/a;", "errors", "<init>", "(Ljava/lang/Object;Ljava/lang/Throwable;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "d", "Ljava/util/List;", "getErrors", "()Ljava/util/List;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wg1.c$a, reason: from toString */
    public static final /* data */ class Error<T> extends AbstractC79446c<T> {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final T data;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Throwable throwable;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<EGError> errors;

        public /* synthetic */ Error(Object obj, Throwable th4, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, th4, (i14 & 4) != 0 ? null : list);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.data, error.data) && Intrinsics.m123810e(this.throwable, error.throwable) && Intrinsics.m123810e(this.errors, error.errors);
        }

        public int hashCode() {
            T t14 = this.data;
            int iHashCode = (((t14 == null ? 0 : t14.hashCode()) * 31) + this.throwable.hashCode()) * 31;
            List<EGError> list = this.errors;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Error(data=" + this.data + ", throwable=" + this.throwable + ", errors=" + this.errors + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(T t14, @NotNull Throwable throwable, List<EGError> list) {
            super(t14, null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.data = t14;
            this.throwable = throwable;
            this.errors = list;
        }
    }

    /* compiled from: EGResult.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B!\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lwg1/c$b;", "T", "Lwg1/c;", "data", "", "Lwg1/a;", "partialSuccessErrors", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "getPartialSuccessErrors", "()Ljava/util/List;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wg1.c$b, reason: from toString */
    public static final /* data */ class Success<T> extends AbstractC79446c<T> {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final T data;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<EGError> partialSuccessErrors;

        public Success(T t14, List<EGError> list) {
            super(t14, null);
            this.data = t14;
            this.partialSuccessErrors = list;
        }

        /* renamed from: a */
        public T m250559a() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.data, success.data) && Intrinsics.m123810e(this.partialSuccessErrors, success.partialSuccessErrors);
        }

        public int hashCode() {
            T t14 = this.data;
            int iHashCode = (t14 == null ? 0 : t14.hashCode()) * 31;
            List<EGError> list = this.partialSuccessErrors;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Success(data=" + this.data + ", partialSuccessErrors=" + this.partialSuccessErrors + ")";
        }
    }

    public /* synthetic */ AbstractC79446c(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    public AbstractC79446c(T t14) {
        this.data = t14;
    }
}
