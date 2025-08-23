package androidx.compose.material;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC53508w1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnackbarHost.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR.\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/material/j1;", "T", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "d", "(Ljava/lang/Object;)V", "current", "", "Landroidx/compose/material/i1;", "b", "Ljava/util/List;", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "items", "Ln0/w1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/w1;", "()Ln0/w1;", "e", "(Ln0/w1;)V", "scope", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.j1 */
/* loaded from: classes.dex */
public final class C2762j1<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public Object current = new Object();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<FadeInFadeOutAnimationItem<T>> items = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC53508w1 scope;

    /* renamed from: a, reason: from getter */
    public final Object getCurrent() {
        return this.current;
    }

    @NotNull
    /* renamed from: b */
    public final List<FadeInFadeOutAnimationItem<T>> m10893b() {
        return this.items;
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC53508w1 getScope() {
        return this.scope;
    }

    /* renamed from: d */
    public final void m10895d(Object obj) {
        this.current = obj;
    }

    /* renamed from: e */
    public final void m10896e(InterfaceC53508w1 interfaceC53508w1) {
        this.scope = interfaceC53508w1;
    }
}
