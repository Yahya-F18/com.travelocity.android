package ys1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p572rd.SavePublicProfileSettingsMutation;
import rz2.C66892f0;
import uz2.AbstractC76863d;

/* compiled from: ConnectionHubViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lys1/l;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lrd/b;", "savePublicProfileSettingsMutation", "", "q3", "(Lrd/b;)V", "Law3/e0;", "Lys1/l$a;", "d", "Law3/e0;", "_mutationResult", "Law3/s0;", "e", "Law3/s0;", "p3", "()Law3/s0;", "mutationResult", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ys1.l */
/* loaded from: classes18.dex */
public final class C86053l extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ConnectionHubMutationState> _mutationResult;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ConnectionHubMutationState> mutationResult;

    /* compiled from: ConnectionHubViewModel.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lys1/l$a;", "", "Luz2/d;", "Lrd/b$c;", "mutationResult", "<init>", "(Luz2/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/d;", "()Luz2/d;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ys1.l$a, reason: from toString */
    public static final /* data */ class ConnectionHubMutationState {

        /* renamed from: b */
        public static final int f354993b = AbstractC76863d.f311893d;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<SavePublicProfileSettingsMutation.Data> mutationResult;

        /* JADX WARN: Multi-variable type inference failed */
        public ConnectionHubMutationState() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC76863d<SavePublicProfileSettingsMutation.Data> m270218a() {
            return this.mutationResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConnectionHubMutationState) && Intrinsics.m123810e(this.mutationResult, ((ConnectionHubMutationState) other).mutationResult);
        }

        public int hashCode() {
            return this.mutationResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConnectionHubMutationState(mutationResult=" + this.mutationResult + ")";
        }

        public ConnectionHubMutationState(@NotNull AbstractC76863d<SavePublicProfileSettingsMutation.Data> mutationResult) {
            Intrinsics.checkNotNullParameter(mutationResult, "mutationResult");
            this.mutationResult = mutationResult;
        }

        public /* synthetic */ ConnectionHubMutationState(AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C86053l() {
        InterfaceC5597e0<ConnectionHubMutationState> interfaceC5597e0M25784a = C5629u0.m25784a(new ConnectionHubMutationState(null, 1, 0 == true ? 1 : 0));
        this._mutationResult = interfaceC5597e0M25784a;
        this.mutationResult = interfaceC5597e0M25784a;
    }

    /* renamed from: r3 */
    public static final Unit m270215r3(C86053l c86053l, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof AbstractC76863d.Success) && !(it instanceof AbstractC76863d.Error) && !(it instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        c86053l._mutationResult.setValue(new ConnectionHubMutationState(it));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<ConnectionHubMutationState> m270216p3() {
        return this.mutationResult;
    }

    /* renamed from: q3 */
    public final void m270217q3(@NotNull SavePublicProfileSettingsMutation savePublicProfileSettingsMutation) {
        Intrinsics.checkNotNullParameter(savePublicProfileSettingsMutation, "savePublicProfileSettingsMutation");
        C0083j.m233s3(C66892f0.m209686k(), savePublicProfileSettingsMutation, null, new Function1() { // from class: ys1.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C86053l.m270215r3(this.f354979d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
