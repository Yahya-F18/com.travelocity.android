package p401l7;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CombinedLoadStates.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ll7/g;", "", "Ll7/u;", "refresh", "prepend", "append", "Ll7/v;", "source", "mediator", "<init>", "(Ll7/u;Ll7/u;Ll7/u;Ll7/v;Ll7/v;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/u;", "d", "()Ll7/u;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll7/v;", "e", "()Ll7/v;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.g, reason: from toString */
/* loaded from: classes12.dex */
public final class CombinedLoadStates {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC43192u refresh;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC43192u prepend;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC43192u append;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final LoadStates source;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LoadStates mediator;

    public CombinedLoadStates(@NotNull AbstractC43192u refresh, @NotNull AbstractC43192u prepend, @NotNull AbstractC43192u append, @NotNull LoadStates source, LoadStates loadStates) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        Intrinsics.checkNotNullParameter(source, "source");
        this.refresh = refresh;
        this.prepend = prepend;
        this.append = append;
        this.source = source;
        this.mediator = loadStates;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC43192u getAppend() {
        return this.append;
    }

    /* renamed from: b, reason: from getter */
    public final LoadStates getMediator() {
        return this.mediator;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC43192u getPrepend() {
        return this.prepend;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC43192u getRefresh() {
        return this.refresh;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final LoadStates getSource() {
        return this.source;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(CombinedLoadStates.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type androidx.paging.CombinedLoadStates");
        CombinedLoadStates combinedLoadStates = (CombinedLoadStates) other;
        return Intrinsics.m123810e(this.refresh, combinedLoadStates.refresh) && Intrinsics.m123810e(this.prepend, combinedLoadStates.prepend) && Intrinsics.m123810e(this.append, combinedLoadStates.append) && Intrinsics.m123810e(this.source, combinedLoadStates.source) && Intrinsics.m123810e(this.mediator, combinedLoadStates.mediator);
    }

    public int hashCode() {
        int iHashCode = ((((((this.refresh.hashCode() * 31) + this.prepend.hashCode()) * 31) + this.append.hashCode()) * 31) + this.source.hashCode()) * 31;
        LoadStates loadStates = this.mediator;
        return iHashCode + (loadStates != null ? loadStates.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CombinedLoadStates(refresh=" + this.refresh + ", prepend=" + this.prepend + ", append=" + this.append + ", source=" + this.source + ", mediator=" + this.mediator + ')';
    }

    public /* synthetic */ CombinedLoadStates(AbstractC43192u abstractC43192u, AbstractC43192u abstractC43192u2, AbstractC43192u abstractC43192u3, LoadStates loadStates, LoadStates loadStates2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC43192u, abstractC43192u2, abstractC43192u3, loadStates, (i14 & 16) != 0 ? null : loadStates2);
    }
}
