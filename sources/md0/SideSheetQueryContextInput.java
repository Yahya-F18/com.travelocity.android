package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SideSheetQueryContextInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\r¨\u0006\u001c"}, m122960d2 = {"Lmd0/ff3;", "", "", "Lmd0/t5;", "addOnRequested", "Lma/w0;", "", "isFirstLoad", "", "journeyContinuationId", "<init>", "(Ljava/util/List;Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ff3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SideSheetQueryContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EnumC50627t5> addOnRequested;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isFirstLoad;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String journeyContinuationId;

    /* JADX WARN: Multi-variable type inference failed */
    public SideSheetQueryContextInput(@NotNull List<? extends EnumC50627t5> addOnRequested, @NotNull AbstractC46506w0<Boolean> isFirstLoad, @NotNull String journeyContinuationId) {
        Intrinsics.checkNotNullParameter(addOnRequested, "addOnRequested");
        Intrinsics.checkNotNullParameter(isFirstLoad, "isFirstLoad");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        this.addOnRequested = addOnRequested;
        this.isFirstLoad = isFirstLoad;
        this.journeyContinuationId = journeyContinuationId;
    }

    @NotNull
    /* renamed from: a */
    public final List<EnumC50627t5> m149957a() {
        return this.addOnRequested;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m149959c() {
        return this.isFirstLoad;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SideSheetQueryContextInput)) {
            return false;
        }
        SideSheetQueryContextInput sideSheetQueryContextInput = (SideSheetQueryContextInput) other;
        return Intrinsics.m123810e(this.addOnRequested, sideSheetQueryContextInput.addOnRequested) && Intrinsics.m123810e(this.isFirstLoad, sideSheetQueryContextInput.isFirstLoad) && Intrinsics.m123810e(this.journeyContinuationId, sideSheetQueryContextInput.journeyContinuationId);
    }

    public int hashCode() {
        return (((this.addOnRequested.hashCode() * 31) + this.isFirstLoad.hashCode()) * 31) + this.journeyContinuationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SideSheetQueryContextInput(addOnRequested=" + this.addOnRequested + ", isFirstLoad=" + this.isFirstLoad + ", journeyContinuationId=" + this.journeyContinuationId + ")";
    }

    public /* synthetic */ SideSheetQueryContextInput(List list, AbstractC46506w0 abstractC46506w0, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str);
    }
}
