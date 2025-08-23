package androidx.compose.foundation.lazy.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntervalList.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0001\rJ\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0004\u001a\u00020\u0003H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0001\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/c;", "T", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Landroidx/compose/foundation/lazy/layout/c$a;", "get", "(I)Landroidx/compose/foundation/lazy/layout/c$a;", "fromIndex", "toIndex", "Lkotlin/Function1;", "", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILkotlin/jvm/functions/Function1;)V", "getSize", "()I", "size", "Landroidx/compose/foundation/lazy/layout/n0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.c */
/* loaded from: classes.dex */
public interface InterfaceC2153c<T> {

    /* compiled from: IntervalList.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B!\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/c$a;", "T", "", "", "startIndex", "size", "value", "<init>", "(IILjava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.c$a */
    public static final class a<T> {

        /* renamed from: a, reason: from kotlin metadata */
        public final int startIndex;

        /* renamed from: b, reason: from kotlin metadata */
        public final int size;

        /* renamed from: c, reason: from kotlin metadata */
        public final T value;

        public a(int i14, int i15, T t14) {
            this.startIndex = i14;
            this.size = i15;
            this.value = t14;
            if (i14 < 0) {
                throw new IllegalArgumentException(("startIndex should be >= 0, but was " + i14).toString());
            }
            if (i15 > 0) {
                return;
            }
            throw new IllegalArgumentException(("size should be >0, but was " + i15).toString());
        }

        /* renamed from: a, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* renamed from: b, reason: from getter */
        public final int getStartIndex() {
            return this.startIndex;
        }

        /* renamed from: c */
        public final T m8020c() {
            return this.value;
        }
    }

    /* renamed from: a */
    void mo8017a(int fromIndex, int toIndex, @NotNull Function1<? super a<? extends T>, Unit> block);

    @NotNull
    a<T> get(int index);

    int getSize();
}
