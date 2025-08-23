package ab3;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import jd3.CellPosition;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TableAccessibilityHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\f\u001a\u00020\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\n\"\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroid/content/Context;", "context", "Ljd3/b;", "cellPosition", "", "b", "(Landroid/content/Context;Ljd3/b;)Ljava/lang/String;", "header", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ljava/lang/String;Ljd3/b;)Ljava/lang/String;", "", "strings", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([Ljava/lang/String;)Ljava/lang/String;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ab3.h */
/* loaded from: classes7.dex */
public final class C0437h {
    @NotNull
    /* renamed from: a */
    public static final String m1298a(@NotNull String... strings) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        return ArraysKt___ArraysKt.m123285w0(strings, null, null, null, 0, null, null, 63, null);
    }

    @NotNull
    /* renamed from: b */
    public static final String m1299b(@NotNull Context context, @NotNull CellPosition cellPosition) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cellPosition, "cellPosition");
        return C37921a.m113651c(context, C18376R.string.accessibility_cont_desc_table_cell_suffix_TEMPLATE).m113661k("columnindex", cellPosition.getColumnIndex() + 1).m113661k("columncount", cellPosition.getColumnCount()).m113661k("rowindex", cellPosition.getRowIndex() + 1).m113661k("rowcount", cellPosition.getRowCount()).m113657b().toString();
    }

    @NotNull
    /* renamed from: c */
    public static final String m1300c(@NotNull Context context, @NotNull String header, @NotNull CellPosition cellPosition) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(cellPosition, "cellPosition");
        return C37921a.m113651c(context, C18376R.string.accessibility_cont_desc_table_header_suffix_TEMPLATE).m113662l("headername", header).m113661k("columnindex", cellPosition.getColumnIndex() + 1).m113661k("columncount", cellPosition.getColumnCount()).m113657b().toString();
    }
}
