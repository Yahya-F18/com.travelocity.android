package ji2;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.EGError;

/* compiled from: RewardsHubSignals.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lji2/d;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lji2/d$a;", "Lji2/d$b;", "Lji2/d$c;", "loyalty-signals_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ji2.d */
/* loaded from: classes18.dex */
public abstract class AbstractC36676d {

    /* compiled from: RewardsHubSignals.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lji2/d$a;", "Lji2/d;", "", "throwable", "", "Luz2/b;", "errors", "", "isNetworkError", "<init>", "(Ljava/lang/Throwable;Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Throwable;", "b", "()Ljava/lang/Throwable;", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "loyalty-signals_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ji2.d$a, reason: from toString */
    public static final /* data */ class ERROR extends AbstractC36676d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Throwable throwable;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<EGError> errors;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isNetworkError;

        public ERROR() {
            this(null, null, false, 7, null);
        }

        /* renamed from: a */
        public final List<EGError> m109595a() {
            return this.errors;
        }

        /* renamed from: b, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsNetworkError() {
            return this.isNetworkError;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ERROR)) {
                return false;
            }
            ERROR error = (ERROR) other;
            return Intrinsics.m123810e(this.throwable, error.throwable) && Intrinsics.m123810e(this.errors, error.errors) && this.isNetworkError == error.isNetworkError;
        }

        public int hashCode() {
            Throwable th4 = this.throwable;
            int iHashCode = (th4 == null ? 0 : th4.hashCode()) * 31;
            List<EGError> list = this.errors;
            return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.isNetworkError);
        }

        @NotNull
        public String toString() {
            return "ERROR(throwable=" + this.throwable + ", errors=" + this.errors + ", isNetworkError=" + this.isNetworkError + ")";
        }

        public /* synthetic */ ERROR(Throwable th4, List list, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : th4, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? false : z14);
        }

        public ERROR(Throwable th4, List<EGError> list, boolean z14) {
            super(null);
            this.throwable = th4;
            this.errors = list;
            this.isNetworkError = z14;
        }
    }

    /* compiled from: RewardsHubSignals.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lji2/d$b;", "Lji2/d;", "<init>", "()V", "loyalty-signals_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ji2.d$b */
    public static final class b extends AbstractC36676d {

        /* renamed from: a */
        @NotNull
        public static final b f140858a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: RewardsHubSignals.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lji2/d$c;", "Lji2/d;", "<init>", "()V", "loyalty-signals_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ji2.d$c */
    public static final class c extends AbstractC36676d {

        /* renamed from: a */
        @NotNull
        public static final c f140859a = new c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC36676d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC36676d() {
    }
}
