package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77029n;

/* compiled from: Comparisons.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"<anonymous>", "", "T", "K", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.w */
/* loaded from: classes.dex */
public final class C3541w<T> implements Comparator {

    /* renamed from: d */
    public final /* synthetic */ Comparator f19830d;

    /* renamed from: e */
    public final /* synthetic */ Comparator f19831e;

    public C3541w(Comparator comparator, Comparator comparator2) {
        this.f19830d = comparator;
        this.f19831e = comparator2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t14, T t15) {
        int iCompare = this.f19830d.compare(t14, t15);
        return iCompare != 0 ? iCompare : this.f19831e.compare(((C77029n) t14).getLayoutNode(), ((C77029n) t15).getLayoutNode());
    }
}
