package kn3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ip3.AbstractC35305d;
import ip3.AbstractC35306e;
import ip3.InterfaceC35307f;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pn3.AbstractC60639j;
import pn3.C60645p;

/* compiled from: CrashlyticsRemoteConfigListener.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lkn3/e;", "Lip3/f;", "Lpn3/p;", "userMetadata", "<init>", "(Lpn3/p;)V", "Lip3/e;", "rolloutsState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lip3/e;)V", "Lpn3/p;", "com.google.firebase-firebase-crashlytics"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kn3.e */
/* loaded from: classes10.dex */
public final class C40946e implements InterfaceC35307f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C60645p userMetadata;

    public C40946e(@NotNull C60645p userMetadata) {
        Intrinsics.checkNotNullParameter(userMetadata, "userMetadata");
        this.userMetadata = userMetadata;
    }

    @Override // ip3.InterfaceC35307f
    /* renamed from: a */
    public void mo105558a(@NotNull AbstractC35306e rolloutsState) {
        Intrinsics.checkNotNullParameter(rolloutsState, "rolloutsState");
        C60645p c60645p = this.userMetadata;
        Set<AbstractC35305d> setMo105555b = rolloutsState.mo105555b();
        Intrinsics.checkNotNullExpressionValue(setMo105555b, "rolloutsState.rolloutAssignments");
        Set<AbstractC35305d> set = setMo105555b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(set, 10));
        for (AbstractC35305d abstractC35305d : set) {
            arrayList.add(AbstractC60639j.m189393b(abstractC35305d.mo105546d(), abstractC35305d.mo105544b(), abstractC35305d.mo105545c(), abstractC35305d.mo105548f(), abstractC35305d.mo105547e()));
        }
        c60645p.m189416r(arrayList);
        C40948g.m122788f().m122790b("Updated Crashlytics Rollout State");
    }
}
