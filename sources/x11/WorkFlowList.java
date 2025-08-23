package x11;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkFlowList.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0006¨\u0006\u0017"}, m122960d2 = {"Lx11/e;", "", "", "Lx11/f;", "workFlowList", "<init>", "([Lx11/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Lx11/f;", "getWorkFlowList", "()[Lx11/f;", "setWorkFlowList", "b", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x11.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class WorkFlowList {

    /* renamed from: c */
    public static final int f336657c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("work_flow_list")
    public WorkFlowListItem[] workFlowList;

    /* JADX WARN: Multi-variable type inference failed */
    public WorkFlowList() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WorkFlowList) && Intrinsics.m123810e(this.workFlowList, ((WorkFlowList) other).workFlowList);
    }

    public int hashCode() {
        WorkFlowListItem[] workFlowListItemArr = this.workFlowList;
        if (workFlowListItemArr == null) {
            return 0;
        }
        return Arrays.hashCode(workFlowListItemArr);
    }

    @NotNull
    public String toString() {
        return "WorkFlowList(workFlowList=" + Arrays.toString(this.workFlowList) + ")";
    }

    public WorkFlowList(WorkFlowListItem[] workFlowListItemArr) {
        this.workFlowList = workFlowListItemArr;
    }

    public /* synthetic */ WorkFlowList(WorkFlowListItem[] workFlowListItemArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : workFlowListItemArr);
    }
}
