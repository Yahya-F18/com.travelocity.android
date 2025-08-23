package androidx.compose.foundation;

import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.C26239a;

/* compiled from: Border.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/foundation/h;", "", "Landroidx/compose/ui/graphics/b1;", "imageBitmap", "Landroidx/compose/ui/graphics/d0;", "canvas", "Lf1/a;", "canvasDrawScope", "Landroidx/compose/ui/graphics/l1;", "borderPath", "<init>", "(Landroidx/compose/ui/graphics/b1;Landroidx/compose/ui/graphics/d0;Lf1/a;Landroidx/compose/ui/graphics/l1;)V", "g", "()Landroidx/compose/ui/graphics/l1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/graphics/b1;", "b", "Landroidx/compose/ui/graphics/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lf1/a;", "d", "Landroidx/compose/ui/graphics/l1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.h, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class BorderCache {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public InterfaceC3155b1 imageBitmap;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public InterfaceC3162d0 canvas;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public C26239a canvasDrawScope;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public InterfaceC3195l1 borderPath;

    public BorderCache() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderCache)) {
            return false;
        }
        BorderCache borderCache = (BorderCache) other;
        return Intrinsics.m123810e(this.imageBitmap, borderCache.imageBitmap) && Intrinsics.m123810e(this.canvas, borderCache.canvas) && Intrinsics.m123810e(this.canvasDrawScope, borderCache.canvasDrawScope) && Intrinsics.m123810e(this.borderPath, borderCache.borderPath);
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC3195l1 m7156g() {
        InterfaceC3195l1 interfaceC3195l1 = this.borderPath;
        if (interfaceC3195l1 != null) {
            return interfaceC3195l1;
        }
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        this.borderPath = interfaceC3195l1M13537a;
        return interfaceC3195l1M13537a;
    }

    public int hashCode() {
        InterfaceC3155b1 interfaceC3155b1 = this.imageBitmap;
        int iHashCode = (interfaceC3155b1 == null ? 0 : interfaceC3155b1.hashCode()) * 31;
        InterfaceC3162d0 interfaceC3162d0 = this.canvas;
        int iHashCode2 = (iHashCode + (interfaceC3162d0 == null ? 0 : interfaceC3162d0.hashCode())) * 31;
        C26239a c26239a = this.canvasDrawScope;
        int iHashCode3 = (iHashCode2 + (c26239a == null ? 0 : c26239a.hashCode())) * 31;
        InterfaceC3195l1 interfaceC3195l1 = this.borderPath;
        return iHashCode3 + (interfaceC3195l1 != null ? interfaceC3195l1.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BorderCache(imageBitmap=" + this.imageBitmap + ", canvas=" + this.canvas + ", canvasDrawScope=" + this.canvasDrawScope + ", borderPath=" + this.borderPath + ')';
    }

    public BorderCache(InterfaceC3155b1 interfaceC3155b1, InterfaceC3162d0 interfaceC3162d0, C26239a c26239a, InterfaceC3195l1 interfaceC3195l1) {
        this.imageBitmap = interfaceC3155b1;
        this.canvas = interfaceC3162d0;
        this.canvasDrawScope = c26239a;
        this.borderPath = interfaceC3195l1;
    }

    public /* synthetic */ BorderCache(InterfaceC3155b1 interfaceC3155b1, InterfaceC3162d0 interfaceC3162d0, C26239a c26239a, InterfaceC3195l1 interfaceC3195l1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : interfaceC3155b1, (i14 & 2) != 0 ? null : interfaceC3162d0, (i14 & 4) != 0 ? null : c26239a, (i14 & 8) != 0 ? null : interfaceC3195l1);
    }
}
