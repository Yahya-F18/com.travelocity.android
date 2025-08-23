package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jd3.C36532o;
import jd3.CellTemplate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TierProgressionTableMapper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lgo2/l;", "", "", "Ljd3/o;", "tableData", "Ljd3/c;", "cellTemplates", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go2.l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TierProgressionTable {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<C36532o> tableData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CellTemplate> cellTemplates;

    public TierProgressionTable(@NotNull List<C36532o> tableData, @NotNull List<CellTemplate> cellTemplates) {
        Intrinsics.checkNotNullParameter(tableData, "tableData");
        Intrinsics.checkNotNullParameter(cellTemplates, "cellTemplates");
        this.tableData = tableData;
        this.cellTemplates = cellTemplates;
    }

    @NotNull
    /* renamed from: a */
    public final List<CellTemplate> m91050a() {
        return this.cellTemplates;
    }

    @NotNull
    /* renamed from: b */
    public final List<C36532o> m91051b() {
        return this.tableData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TierProgressionTable)) {
            return false;
        }
        TierProgressionTable tierProgressionTable = (TierProgressionTable) other;
        return Intrinsics.m123810e(this.tableData, tierProgressionTable.tableData) && Intrinsics.m123810e(this.cellTemplates, tierProgressionTable.cellTemplates);
    }

    public int hashCode() {
        return (this.tableData.hashCode() * 31) + this.cellTemplates.hashCode();
    }

    @NotNull
    public String toString() {
        return "TierProgressionTable(tableData=" + this.tableData + ", cellTemplates=" + this.cellTemplates + ")";
    }
}
