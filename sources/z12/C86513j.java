package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.qv0;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalLayoutGrid;
import y12.GridConfig;
import y12.GridInfo;
import y12.GridItem;

/* compiled from: GridMapper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Loo/r2;", "Ly12/x;", "b", "(Loo/r2;)Ly12/x;", "Loo/r2$a;", "Ly12/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loo/r2$a;)Ly12/z;", "", "Ly12/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly12/x;)Ljava/util/List;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z12.j */
/* loaded from: classes19.dex */
public final class C86513j {
    @NotNull
    /* renamed from: a */
    public static final List<GridInfo> m271487a(@NotNull GridConfig gridConfig) {
        Intrinsics.checkNotNullParameter(gridConfig, "<this>");
        List listM123516c = C41062e.m123516c();
        Iterator<T> it = gridConfig.m266433b().iterator();
        int i14 = 0;
        int i15 = 0;
        while (it.hasNext()) {
            int iM123974l = C41123b.m123974l(((GridItem) it.next()).getColSpan(), gridConfig.getColumns());
            int i16 = i15 + iM123974l;
            if (i16 <= gridConfig.getColumns()) {
                i14++;
                i15 = i16;
            } else {
                listM123516c.add(new GridInfo(i14, i15));
                i14 = 1;
                i15 = iM123974l;
            }
        }
        if (i14 != 0) {
            listM123516c.add(new GridInfo(i14, i15));
        }
        return C41062e.m123514a(listM123516c);
    }

    @NotNull
    /* renamed from: b */
    public static final GridConfig m271488b(@NotNull ExperimentalLayoutGrid experimentalLayoutGrid) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(experimentalLayoutGrid, "<this>");
        int columns = experimentalLayoutGrid.getColumns();
        qv0 spaceV2 = experimentalLayoutGrid.getSpaceV2();
        String rawValue = spaceV2 != null ? spaceV2.getRawValue() : null;
        if (rawValue == null) {
            rawValue = "";
        }
        List<ExperimentalLayoutGrid.GridItem> listM181733b = experimentalLayoutGrid.m181733b();
        if (listM181733b != null) {
            List<ExperimentalLayoutGrid.GridItem> list = listM181733b;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(m271489c((ExperimentalLayoutGrid.GridItem) it.next()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        return new GridConfig(columns, rawValue, listM123527n);
    }

    /* renamed from: c */
    public static final GridItem m271489c(ExperimentalLayoutGrid.GridItem gridItem) {
        return new GridItem(gridItem.getGridILayoutItem().getColSpan());
    }
}
