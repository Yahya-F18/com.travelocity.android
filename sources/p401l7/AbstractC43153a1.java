package p401l7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41399e;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewportHint.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0013\u0016B)\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u0012\u0082\u0001\u0002\u0018\u0019¨\u0006\u001a"}, m122960d2 = {"Ll7/a1;", "", "", "presentedItemsBefore", "presentedItemsAfter", "originalPageOffsetFirst", "originalPageOffsetLast", "<init>", "(IIII)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ll7/w;", "loadType", "e", "(Ll7/w;)I", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll7/a1$a;", "Ll7/a1$b;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.a1 */
/* loaded from: classes12.dex */
public abstract class AbstractC43153a1 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int presentedItemsBefore;

    /* renamed from: b, reason: from kotlin metadata */
    public final int presentedItemsAfter;

    /* renamed from: c, reason: from kotlin metadata */
    public final int originalPageOffsetFirst;

    /* renamed from: d, reason: from kotlin metadata */
    public final int originalPageOffsetLast;

    /* compiled from: ViewportHint.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u0019"}, m122960d2 = {"Ll7/a1$a;", "Ll7/a1;", "", "pageOffset", "indexInPage", "presentedItemsBefore", "presentedItemsAfter", "originalPageOffsetFirst", "originalPageOffsetLast", "<init>", "(IIIIII)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "I", "g", PhoneLaunchActivity.TAG, "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.a1$a */
    public static final class a extends AbstractC43153a1 {

        /* renamed from: e, reason: from kotlin metadata */
        public final int pageOffset;

        /* renamed from: f, reason: from kotlin metadata */
        public final int indexInPage;

        public a(int i14, int i15, int i16, int i17, int i18, int i19) {
            super(i16, i17, i18, i19, null);
            this.pageOffset = i14;
            this.indexInPage = i15;
        }

        @Override // p401l7.AbstractC43153a1
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return this.pageOffset == aVar.pageOffset && this.indexInPage == aVar.indexInPage && getPresentedItemsBefore() == aVar.getPresentedItemsBefore() && getPresentedItemsAfter() == aVar.getPresentedItemsAfter() && getOriginalPageOffsetFirst() == aVar.getOriginalPageOffsetFirst() && getOriginalPageOffsetLast() == aVar.getOriginalPageOffsetLast();
        }

        /* renamed from: f, reason: from getter */
        public final int getIndexInPage() {
            return this.indexInPage;
        }

        /* renamed from: g, reason: from getter */
        public final int getPageOffset() {
            return this.pageOffset;
        }

        @Override // p401l7.AbstractC43153a1
        public int hashCode() {
            return super.hashCode() + Integer.hashCode(this.pageOffset) + Integer.hashCode(this.indexInPage);
        }

        @NotNull
        public String toString() {
            return C41399e.m130389h("ViewportHint.Access(\n            |    pageOffset=" + this.pageOffset + ",\n            |    indexInPage=" + this.indexInPage + ",\n            |    presentedItemsBefore=" + getPresentedItemsBefore() + ",\n            |    presentedItemsAfter=" + getPresentedItemsAfter() + ",\n            |    originalPageOffsetFirst=" + getOriginalPageOffsetFirst() + ",\n            |    originalPageOffsetLast=" + getOriginalPageOffsetLast() + ",\n            |)", null, 1, null);
        }
    }

    /* compiled from: ViewportHint.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ll7/a1$b;", "Ll7/a1;", "", "presentedItemsBefore", "presentedItemsAfter", "originalPageOffsetFirst", "originalPageOffsetLast", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.a1$b */
    public static final class b extends AbstractC43153a1 {
        public b(int i14, int i15, int i16, int i17) {
            super(i14, i15, i16, i17, null);
        }

        @NotNull
        public String toString() {
            return C41399e.m130389h("ViewportHint.Initial(\n            |    presentedItemsBefore=" + getPresentedItemsBefore() + ",\n            |    presentedItemsAfter=" + getPresentedItemsAfter() + ",\n            |    originalPageOffsetFirst=" + getOriginalPageOffsetFirst() + ",\n            |    originalPageOffsetLast=" + getOriginalPageOffsetLast() + ",\n            |)", null, 1, null);
        }
    }

    /* compiled from: ViewportHint.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.a1$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172143a;

        static {
            int[] iArr = new int[EnumC43196w.values().length];
            try {
                iArr[EnumC43196w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43196w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43196w.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f172143a = iArr;
        }
    }

    public /* synthetic */ AbstractC43153a1(int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, i16, i17);
    }

    /* renamed from: a, reason: from getter */
    public final int getOriginalPageOffsetFirst() {
        return this.originalPageOffsetFirst;
    }

    /* renamed from: b, reason: from getter */
    public final int getOriginalPageOffsetLast() {
        return this.originalPageOffsetLast;
    }

    /* renamed from: c, reason: from getter */
    public final int getPresentedItemsAfter() {
        return this.presentedItemsAfter;
    }

    /* renamed from: d, reason: from getter */
    public final int getPresentedItemsBefore() {
        return this.presentedItemsBefore;
    }

    /* renamed from: e */
    public final int m136064e(@NotNull EnumC43196w loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i14 = c.f172143a[loadType.ordinal()];
        if (i14 == 1) {
            throw new IllegalArgumentException("Cannot get presentedItems for loadType: REFRESH");
        }
        if (i14 == 2) {
            return this.presentedItemsBefore;
        }
        if (i14 == 3) {
            return this.presentedItemsAfter;
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbstractC43153a1)) {
            return false;
        }
        AbstractC43153a1 abstractC43153a1 = (AbstractC43153a1) other;
        return this.presentedItemsBefore == abstractC43153a1.presentedItemsBefore && this.presentedItemsAfter == abstractC43153a1.presentedItemsAfter && this.originalPageOffsetFirst == abstractC43153a1.originalPageOffsetFirst && this.originalPageOffsetLast == abstractC43153a1.originalPageOffsetLast;
    }

    public int hashCode() {
        return Integer.hashCode(this.presentedItemsBefore) + Integer.hashCode(this.presentedItemsAfter) + Integer.hashCode(this.originalPageOffsetFirst) + Integer.hashCode(this.originalPageOffsetLast);
    }

    public AbstractC43153a1(int i14, int i15, int i16, int i17) {
        this.presentedItemsBefore = i14;
        this.presentedItemsAfter = i15;
        this.originalPageOffsetFirst = i16;
        this.originalPageOffsetLast = i17;
    }
}
