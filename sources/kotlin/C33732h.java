package kotlin;

import android.os.Bundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: NavAction.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\n\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Li7/h;", "", "", "destinationId", "Li7/d0;", "navOptions", "Landroid/os/Bundle;", "defaultArguments", "<init>", "(ILi7/d0;Landroid/os/Bundle;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "()I", "Li7/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Li7/d0;", "e", "(Li7/d0;)V", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "d", "(Landroid/os/Bundle;)V", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.h */
/* loaded from: classes12.dex */
public final class C33732h {

    /* renamed from: a, reason: from kotlin metadata */
    public final int destinationId;

    /* renamed from: b, reason: from kotlin metadata */
    public C33725d0 navOptions;

    /* renamed from: c, reason: from kotlin metadata */
    public Bundle defaultArguments;

    @JvmOverloads
    public C33732h(int i14, C33725d0 c33725d0, Bundle bundle) {
        this.destinationId = i14;
        this.navOptions = c33725d0;
        this.defaultArguments = bundle;
    }

    /* renamed from: a, reason: from getter */
    public final Bundle getDefaultArguments() {
        return this.defaultArguments;
    }

    /* renamed from: b, reason: from getter */
    public final int getDestinationId() {
        return this.destinationId;
    }

    /* renamed from: c, reason: from getter */
    public final C33725d0 getNavOptions() {
        return this.navOptions;
    }

    /* renamed from: d */
    public final void m100150d(Bundle bundle) {
        this.defaultArguments = bundle;
    }

    /* renamed from: e */
    public final void m100151e(C33725d0 c33725d0) {
        this.navOptions = c33725d0;
    }

    public /* synthetic */ C33732h(int i14, C33725d0 c33725d0, Bundle bundle, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? null : c33725d0, (i15 & 4) != 0 ? null : bundle);
    }
}
