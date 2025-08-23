package androidx.compose.p019ui.graphics;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidPathMeasure.android.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/graphics/o;", "Landroidx/compose/ui/graphics/o1;", "Landroid/graphics/PathMeasure;", "internalPathMeasure", "<init>", "(Landroid/graphics/PathMeasure;)V", "", "startDistance", "stopDistance", "Landroidx/compose/ui/graphics/l1;", "destination", "", "startWithMoveTo", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFLandroidx/compose/ui/graphics/l1;Z)Z", "path", "forceClosed", "", "b", "(Landroidx/compose/ui/graphics/l1;Z)V", "Landroid/graphics/PathMeasure;", "getLength", "()F", "length", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.o */
/* loaded from: classes.dex */
public final class C3205o implements InterfaceC3207o1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PathMeasure internalPathMeasure;

    public C3205o(@NotNull PathMeasure pathMeasure) {
        this.internalPathMeasure = pathMeasure;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3207o1
    /* renamed from: a */
    public boolean mo13516a(float startDistance, float stopDistance, @NotNull InterfaceC3195l1 destination, boolean startWithMoveTo) {
        PathMeasure pathMeasure = this.internalPathMeasure;
        if (destination instanceof C3193l) {
            return pathMeasure.getSegment(startDistance, stopDistance, ((C3193l) destination).getInternalPath(), startWithMoveTo);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3207o1
    /* renamed from: b */
    public void mo13517b(InterfaceC3195l1 path, boolean forceClosed) {
        Path internalPath;
        PathMeasure pathMeasure = this.internalPathMeasure;
        if (path == null) {
            internalPath = null;
        } else {
            if (!(path instanceof C3193l)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            internalPath = ((C3193l) path).getInternalPath();
        }
        pathMeasure.setPath(internalPath, forceClosed);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3207o1
    public float getLength() {
        return this.internalPathMeasure.getLength();
    }
}
