package androidx.compose.material3.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnchoredDraggable.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\b\u001a\u00020\u0007*\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0004\b\b\u0010\tR&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/material3/internal/i;", "T", "", "<init>", "()V", "", "position", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;F)V", "", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "anchors", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.internal.i */
/* loaded from: classes.dex */
public final class C2958i<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<T, Float> anchors = new LinkedHashMap();

    /* renamed from: a */
    public final void m11857a(T t14, float f14) {
        this.anchors.put(t14, Float.valueOf(f14));
    }

    @NotNull
    /* renamed from: b */
    public final Map<T, Float> m11858b() {
        return this.anchors;
    }
}
