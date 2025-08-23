package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljd3/v;", "", "<init>", "()V", "Ljd3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd3/b;", "()Ljd3/b;", "b", "(Ljd3/b;)V", "position", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.v */
/* loaded from: classes7.dex */
public abstract class AbstractC36539v {

    /* renamed from: a, reason: from kotlin metadata */
    public CellPosition position;

    @NotNull
    /* renamed from: a */
    public final CellPosition m109173a() {
        CellPosition cellPosition = this.position;
        if (cellPosition != null) {
            return cellPosition;
        }
        Intrinsics.m123828w("position");
        return null;
    }

    /* renamed from: b */
    public final void m109174b(@NotNull CellPosition cellPosition) {
        Intrinsics.checkNotNullParameter(cellPosition, "<set-?>");
        this.position = cellPosition;
    }
}
