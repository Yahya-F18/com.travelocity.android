package xi2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xi2.AbstractC83030i;

/* compiled from: PageStateModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\u0005R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0014"}, m122960d2 = {"Lxi2/g;", "", "Lxi2/i;", "state", "<init>", "(Lxi2/i;)V", "newState", "", "d", "Ln0/i1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "b", "()Ln0/i1;", "isGenericError", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isLoadingVisible", "Lxi2/d;", "errorData", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi2.g */
/* loaded from: classes2.dex */
public final class C83028g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isGenericError;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isLoadingVisible;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<ErrorData> errorData;

    public C83028g(@NotNull AbstractC83030i state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Boolean bool = Boolean.FALSE;
        this.isGenericError = C53513x2.m167685f(bool, null, 2, null);
        this.isLoadingVisible = C53513x2.m167685f(bool, null, 2, null);
        this.errorData = C53513x2.m167685f(null, null, 2, null);
        m262148d(state);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC53449i1<ErrorData> m262145a() {
        return this.errorData;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC53449i1<Boolean> m262146b() {
        return this.isGenericError;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53449i1<Boolean> m262147c() {
        return this.isLoadingVisible;
    }

    /* renamed from: d */
    public final void m262148d(@NotNull AbstractC83030i newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.errorData.setValue(null);
        if (newState instanceof AbstractC83030i.c) {
            this.isLoadingVisible.setValue(Boolean.TRUE);
            this.isGenericError.setValue(Boolean.FALSE);
            return;
        }
        if (newState instanceof AbstractC83030i.a) {
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.isLoadingVisible;
            Boolean bool = Boolean.FALSE;
            interfaceC53449i1.setValue(bool);
            this.isGenericError.setValue(bool);
            return;
        }
        if (!(newState instanceof AbstractC83030i.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        this.isLoadingVisible.setValue(Boolean.FALSE);
        this.isGenericError.setValue(Boolean.TRUE);
        AbstractC83030i.Error error = (AbstractC83030i.Error) newState;
        if (error.getErrorData() != null) {
            this.errorData.setValue(error.getErrorData());
        }
    }
}
