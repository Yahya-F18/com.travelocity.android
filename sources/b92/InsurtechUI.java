package b92;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f92.EnumC26617b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p518pu.InsuranceQuery;
import uz2.AbstractC76863d;

/* compiled from: InsurtechUI.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lb92/f;", "", "Luz2/d;", "Lpu/a$f;", "result", "Lf92/b;", "dataSource", "<init>", "(Luz2/d;Lf92/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/d;", "b", "()Luz2/d;", "Lf92/b;", "()Lf92/b;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b92.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class InsurtechUI {

    /* renamed from: c */
    public static final int f32516c = AbstractC76863d.f311893d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC76863d<InsuranceQuery.Data> result;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC26617b dataSource;

    public InsurtechUI(@NotNull AbstractC76863d<InsuranceQuery.Data> result, @NotNull EnumC26617b dataSource) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.result = result;
        this.dataSource = dataSource;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC26617b getDataSource() {
        return this.dataSource;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC76863d<InsuranceQuery.Data> m27497b() {
        return this.result;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechUI)) {
            return false;
        }
        InsurtechUI insurtechUI = (InsurtechUI) other;
        return Intrinsics.m123810e(this.result, insurtechUI.result) && this.dataSource == insurtechUI.dataSource;
    }

    public int hashCode() {
        return (this.result.hashCode() * 31) + this.dataSource.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsurtechUI(result=" + this.result + ", dataSource=" + this.dataSource + ")";
    }
}
