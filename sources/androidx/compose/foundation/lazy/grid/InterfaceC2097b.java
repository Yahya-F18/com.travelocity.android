package androidx.compose.foundation.lazy.grid;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: LazyGridDsl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0002\u0007\tJ)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/b;", "", "Ll2/d;", "", "availableSize", "spacing", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;II)Ljava/util/List;", "b", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.grid.b */
/* loaded from: classes.dex */
public interface InterfaceC2097b {

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/b$a;", "Landroidx/compose/foundation/lazy/grid/b;", "Ll2/h;", "minSize", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/d;", "", "availableSize", "spacing", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;II)Ljava/util/List;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.grid.b$a */
    public static final class a implements InterfaceC2097b {

        /* renamed from: a, reason: from kotlin metadata */
        public final float minSize;

        public /* synthetic */ a(float f14, DefaultConstructorMarker defaultConstructorMarker) {
            this(f14);
        }

        @Override // androidx.compose.foundation.lazy.grid.InterfaceC2097b
        @NotNull
        /* renamed from: a */
        public List<Integer> mo7814a(@NotNull InterfaceC42755d interfaceC42755d, int i14, int i15) {
            return C2109h.m7852c(i14, Math.max((i14 + i15) / (interfaceC42755d.mo6757S0(this.minSize) + i15), 1), i15);
        }

        public boolean equals(Object other) {
            return (other instanceof a) && C42759h.m134764r(this.minSize, ((a) other).minSize);
        }

        public int hashCode() {
            return C42759h.m134765t(this.minSize);
        }

        public a(float f14) {
            this.minSize = f14;
            if (C42759h.m134761m(f14, C42759h.m134762p(0)) > 0) {
                return;
            }
            throw new IllegalArgumentException(("Provided min size " + ((Object) C42759h.m134766u(f14)) + " should be larger than zero.").toString());
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/b$b;", "Landroidx/compose/foundation/lazy/grid/b;", "", "count", "<init>", "(I)V", "Ll2/d;", "availableSize", "spacing", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;II)Ljava/util/List;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.grid.b$b */
    public static final class b implements InterfaceC2097b {

        /* renamed from: a, reason: from kotlin metadata */
        public final int count;

        public b(int i14) {
            this.count = i14;
            if (i14 > 0) {
                return;
            }
            throw new IllegalArgumentException(("Provided count " + i14 + " should be larger than zero").toString());
        }

        @Override // androidx.compose.foundation.lazy.grid.InterfaceC2097b
        @NotNull
        /* renamed from: a */
        public List<Integer> mo7814a(@NotNull InterfaceC42755d interfaceC42755d, int i14, int i15) {
            return C2109h.m7852c(i14, this.count, i15);
        }

        public boolean equals(Object other) {
            return (other instanceof b) && this.count == ((b) other).count;
        }

        public int hashCode() {
            return -this.count;
        }
    }

    @NotNull
    /* renamed from: a */
    List<Integer> mo7814a(@NotNull InterfaceC42755d interfaceC42755d, int i14, int i15);
}
