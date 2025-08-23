package androidx.compose.p019ui.platform;

import androidx.collection.AbstractC1769o;
import androidx.collection.C1752f0;
import androidx.collection.C1775r;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77026k;
import p659v1.C77029n;

/* compiled from: SemanticsUtils.android.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/platform/l2;", "", "Lv1/n;", "semanticsNode", "Landroidx/collection/o;", "Landroidx/compose/ui/platform/m2;", "currentSemanticsNodes", "<init>", "(Lv1/n;Landroidx/collection/o;)V", "Lv1/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv1/k;", "b", "()Lv1/k;", "unmergedConfig", "Landroidx/collection/f0;", "Landroidx/collection/f0;", "()Landroidx/collection/f0;", "children", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.l2 */
/* loaded from: classes.dex */
public final class C3494l2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C77026k unmergedConfig;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C1752f0 children = C1775r.m6229b();

    public C3494l2(@NotNull C77029n c77029n, @NotNull AbstractC1769o<C3499m2> abstractC1769o) {
        this.unmergedConfig = c77029n.getUnmergedConfig();
        List<C77029n> listM241522t = c77029n.m241522t();
        int size = listM241522t.size();
        for (int i14 = 0; i14 < size; i14++) {
            C77029n c77029n2 = listM241522t.get(i14);
            if (abstractC1769o.m6178a(c77029n2.getId())) {
                this.children.m6051f(c77029n2.getId());
            }
        }
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C1752f0 getChildren() {
        return this.children;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C77026k getUnmergedConfig() {
        return this.unmergedConfig;
    }
}
