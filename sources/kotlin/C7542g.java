package kotlin;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.C4702h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCItemDifCallback.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\b\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0017¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lc53/g;", "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "<init>", "()V", "oldItem", "newItem", "", "b", "(Lj23/d;Lj23/d;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.g */
/* loaded from: classes3.dex */
public final class C7542g extends C4702h.f<AbstractC36062d<?>> {

    /* renamed from: a */
    @NotNull
    public static final C7542g f38866a = new C7542g();

    @Override // androidx.recyclerview.widget.C4702h.f
    @SuppressLint({"DiffUtilEquals"})
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(@NotNull AbstractC36062d<?> oldItem, @NotNull AbstractC36062d<?> newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.m123810e(oldItem.getViewModel(), newItem.getViewModel());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    @Override // androidx.recyclerview.widget.C4702h.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull j23.AbstractC36062d<?> r4, @org.jetbrains.annotations.NotNull j23.AbstractC36062d<?> r5) {
        /*
            Method dump skipped, instructions count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7542g.areItemsTheSame(j23.d, j23.d):boolean");
    }
}
