package kotlin;

import androidx.compose.foundation.layout.C2008g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: ArrangementExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0013\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001b\u0010\t\u001a\u00020\u0005*\u00020\u00048F¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0001\u0010\u0006¨\u0006\n"}, m122960d2 = {"zv1/a$a", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzv1/a$a;", "lastToBottomArrangement", "Landroidx/compose/foundation/layout/g;", "Landroidx/compose/foundation/layout/g$m;", "(Landroidx/compose/foundation/layout/g;)Landroidx/compose/foundation/layout/g$m;", "getLastToBottom$annotations", "(Landroidx/compose/foundation/layout/g;)V", "LastToBottom", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv1.a */
/* loaded from: classes18.dex */
public final class C88640a {

    /* renamed from: a */
    @NotNull
    public static final a f366710a = new a();

    /* compiled from: ArrangementExtensions.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"zv1/a$a", "Landroidx/compose/foundation/layout/g$m;", "Ll2/d;", "", "totalSize", "", "sizes", "outPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;I[I[I)V", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zv1.a$a */
    public static final class a implements C2008g.m {
        @Override // androidx.compose.foundation.layout.C2008g.m
        /* renamed from: c */
        public void mo7443c(InterfaceC42755d interfaceC42755d, int i14, int[] sizes, int[] outPositions) {
            Intrinsics.checkNotNullParameter(interfaceC42755d, "<this>");
            Intrinsics.checkNotNullParameter(sizes, "sizes");
            Intrinsics.checkNotNullParameter(outPositions, "outPositions");
            int length = sizes.length;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i15 < length) {
                int i18 = sizes[i15];
                int i19 = i16 + 1;
                if (i16 == ArraysKt___ArraysKt.m123247b0(sizes)) {
                    outPositions[i16] = i14 - i18;
                } else {
                    outPositions[i16] = i17;
                    i17 += i18;
                }
                i15++;
                i16 = i19;
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C2008g.m m278520a(@NotNull C2008g c2008g) {
        Intrinsics.checkNotNullParameter(c2008g, "<this>");
        return f366710a;
    }
}
