package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingQuickAccessFilterBar.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lhr2/w0;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lhr2/w0$a;", "Lhr2/w0$b;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr2.w0 */
/* loaded from: classes2.dex */
public abstract class AbstractC32877w0 {

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lhr2/w0$a;", "Lhr2/w0;", "<init>", "()V", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.w0$a */
    public static final class a extends AbstractC32877w0 {

        /* renamed from: a */
        @NotNull
        public static final a f123915a = new a();

        public a() {
            super(null);
        }
    }

    /* compiled from: ShoppingQuickAccessFilterBar.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhr2/w0$b;", "Lhr2/w0;", "Lma/w0;", "Lmd0/ge3;", "newSearchCriteriaInput", "<init>", "(Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.w0$b */
    public static final class b extends AbstractC32877w0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AbstractC46506w0<ShoppingSearchCriteriaInput> newSearchCriteriaInput;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> newSearchCriteriaInput) {
            super(null);
            Intrinsics.checkNotNullParameter(newSearchCriteriaInput, "newSearchCriteriaInput");
            this.newSearchCriteriaInput = newSearchCriteriaInput;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC46506w0<ShoppingSearchCriteriaInput> m97593a() {
            return this.newSearchCriteriaInput;
        }
    }

    public /* synthetic */ AbstractC32877w0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC32877w0() {
    }
}
