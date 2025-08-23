package w32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68178c;

/* compiled from: BagDetailsResultDataExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "Lw32/p;", "travelerData", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Z", "", "Lsb3/c;", "b", "(Ljava/lang/String;)Lsb3/c;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w32.b */
/* loaded from: classes19.dex */
public final class C78810b {
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m247474a(java.util.List<w32.TravelerData> r6) {
        /*
            r0 = 0
            if (r6 == 0) goto L8b
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r1 = r6 instanceof java.util.Collection
            if (r1 == 0) goto L14
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L14
            goto L89
        L14:
            java.util.Iterator r6 = r6.iterator()
        L18:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L89
            java.lang.Object r1 = r6.next()
            w32.p r1 = (w32.TravelerData) r1
            java.util.HashMap r2 = r1.m247540c()
            java.util.Collection r2 = r2.values()
            java.lang.String r3 = "<get-values>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r4 = r2 instanceof java.util.Collection
            if (r4 == 0) goto L41
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L41
            goto L56
        L41:
            java.util.Iterator r2 = r2.iterator()
        L45:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L56
            java.lang.Object r4 = r2.next()
            w32.k r4 = (w32.EnumC78819k) r4
            w32.k r5 = w32.EnumC78819k.f323455f
            if (r4 != r5) goto L88
            goto L45
        L56:
            java.util.HashMap r1 = r1.m247541d()
            java.util.Collection r1 = r1.values()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L71
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L71
            goto L18
        L71:
            java.util.Iterator r1 = r1.iterator()
        L75:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L18
            java.lang.Object r2 = r1.next()
            w32.q r2 = (w32.WeightSelectionData) r2
            int r2 = r2.getSelectedIndex()
            if (r2 <= 0) goto L88
            goto L75
        L88:
            return r0
        L89:
            r6 = 1
            return r6
        L8b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w32.C78810b.m247474a(java.util.List):boolean");
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC68178c m247475b(String str) {
        return Intrinsics.m123810e(str, "primary") ? EnumC68178c.f272728e : Intrinsics.m123810e(str, "secondary") ? EnumC68178c.f272727d : EnumC68178c.f272727d;
    }
}
