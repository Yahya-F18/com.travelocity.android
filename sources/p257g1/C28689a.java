package p257g1;

import androidx.collection.C1770o0;
import androidx.collection.C1792z0;
import androidx.compose.p019ui.graphics.C3167e1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChildLayerDependenciesTracker.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lg1/a;", "", "<init>", "()V", "Lg1/c;", "graphicsLayer", "", "i", "(Lg1/c;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lg1/c;", "dependency", "b", "oldDependency", "Landroidx/collection/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/collection/o0;", "dependenciesSet", "d", "oldDependenciesSet", "e", "Z", "trackingInProgress", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g1.a */
/* loaded from: classes.dex */
public final class C28689a {

    /* renamed from: a, reason: from kotlin metadata */
    public C28691c dependency;

    /* renamed from: b, reason: from kotlin metadata */
    public C28691c oldDependency;

    /* renamed from: c, reason: from kotlin metadata */
    public C1770o0<C28691c> dependenciesSet;

    /* renamed from: d, reason: from kotlin metadata */
    public C1770o0<C28691c> oldDependenciesSet;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean trackingInProgress;

    /* renamed from: i */
    public final boolean m85454i(@NotNull C28691c graphicsLayer) {
        if (!this.trackingInProgress) {
            C3167e1.m13275a("Only add dependencies during a tracking");
        }
        C1770o0<C28691c> c1770o0 = this.dependenciesSet;
        if (c1770o0 != null) {
            Intrinsics.m123812g(c1770o0);
            c1770o0.m6185h(graphicsLayer);
        } else if (this.dependency != null) {
            C1770o0<C28691c> c1770o0M6303a = C1792z0.m6303a();
            C28691c c28691c = this.dependency;
            Intrinsics.m123812g(c28691c);
            c1770o0M6303a.m6185h(c28691c);
            c1770o0M6303a.m6185h(graphicsLayer);
            this.dependenciesSet = c1770o0M6303a;
            this.dependency = null;
        } else {
            this.dependency = graphicsLayer;
        }
        C1770o0<C28691c> c1770o02 = this.oldDependenciesSet;
        if (c1770o02 != null) {
            Intrinsics.m123812g(c1770o02);
            return !c1770o02.m6201x(graphicsLayer);
        }
        if (this.oldDependency != graphicsLayer) {
            return true;
        }
        this.oldDependency = null;
        return false;
    }
}
