package vz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Batching.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lvz2/e;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvz2/e$a;", "Lvz2/e$b;", "Lvz2/e$c;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vz2.e */
/* loaded from: classes2.dex */
public abstract class AbstractC78634e {

    /* renamed from: a */
    public static final int f322198a = 0;

    /* compiled from: Batching.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lvz2/e$a;", "Lvz2/e;", "<init>", "()V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vz2.e$a */
    public static final class a extends AbstractC78634e {

        /* renamed from: b */
        @NotNull
        public static final a f322199b = new a();

        /* renamed from: c */
        public static final int f322200c = 0;

        public a() {
            super(null);
        }
    }

    /* compiled from: Batching.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lvz2/e$b;", "Lvz2/e;", "<init>", "()V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vz2.e$b */
    public static final class b extends AbstractC78634e {

        /* renamed from: b */
        @NotNull
        public static final b f322201b = new b();

        /* renamed from: c */
        public static final int f322202c = 0;

        public b() {
            super(null);
        }
    }

    /* compiled from: Batching.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lvz2/e$c;", "Lvz2/e;", "", "batchKey", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vz2.e$c, reason: from toString */
    public static final /* data */ class Key extends AbstractC78634e {

        /* renamed from: c */
        public static final int f322203c = 0;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String batchKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Key(@NotNull String batchKey) {
            super(null);
            Intrinsics.checkNotNullParameter(batchKey, "batchKey");
            this.batchKey = batchKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getBatchKey() {
            return this.batchKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Key) && Intrinsics.m123810e(this.batchKey, ((Key) other).batchKey);
        }

        public int hashCode() {
            return this.batchKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Key(batchKey=" + this.batchKey + ")";
        }
    }

    public /* synthetic */ AbstractC78634e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC78634e() {
    }
}
