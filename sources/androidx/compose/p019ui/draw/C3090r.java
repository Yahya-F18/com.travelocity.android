package androidx.compose.p019ui.draw;

import androidx.collection.C1764l0;
import androidx.collection.C1780t0;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p461o1.C56809a;

/* compiled from: DrawModifier.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\rR.\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/draw/r;", "Landroidx/compose/ui/graphics/x0;", "<init>", "()V", "Lg1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lg1/c;", "layer", "", "b", "(Lg1/c;)V", "d", "Landroidx/collection/l0;", "Landroidx/collection/l0;", "allocatedGraphicsLayers", "value", "Landroidx/compose/ui/graphics/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/ui/graphics/x0;", "e", "(Landroidx/compose/ui/graphics/x0;)V", "graphicsContext", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.draw.r */
/* loaded from: classes.dex */
public final class C3090r implements InterfaceC3241x0 {

    /* renamed from: a, reason: from kotlin metadata */
    public C1764l0<C28691c> allocatedGraphicsLayers;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC3241x0 graphicsContext;

    @Override // androidx.compose.p019ui.graphics.InterfaceC3241x0
    @NotNull
    /* renamed from: a */
    public C28691c mo12871a() {
        InterfaceC3241x0 interfaceC3241x0 = this.graphicsContext;
        if (!(interfaceC3241x0 != null)) {
            C56809a.m177183b("GraphicsContext not provided");
        }
        C28691c c28691cMo12871a = interfaceC3241x0.mo12871a();
        C1764l0<C28691c> c1764l0 = this.allocatedGraphicsLayers;
        if (c1764l0 == null) {
            this.allocatedGraphicsLayers = C1780t0.m6244b(c28691cMo12871a);
            return c28691cMo12871a;
        }
        c1764l0.m6144e(c28691cMo12871a);
        return c28691cMo12871a;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3241x0
    /* renamed from: b */
    public void mo12872b(@NotNull C28691c layer) {
        InterfaceC3241x0 interfaceC3241x0 = this.graphicsContext;
        if (interfaceC3241x0 != null) {
            interfaceC3241x0.mo12872b(layer);
        }
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC3241x0 getGraphicsContext() {
        return this.graphicsContext;
    }

    /* renamed from: d */
    public final void m12874d() {
        C1764l0<C28691c> c1764l0 = this.allocatedGraphicsLayers;
        if (c1764l0 != null) {
            Object[] objArr = c1764l0.content;
            int i14 = c1764l0._size;
            for (int i15 = 0; i15 < i14; i15++) {
                mo12872b((C28691c) objArr[i15]);
            }
            c1764l0.m6145f();
        }
    }

    /* renamed from: e */
    public final void m12875e(InterfaceC3241x0 interfaceC3241x0) {
        m12874d();
        this.graphicsContext = interfaceC3241x0;
    }
}
