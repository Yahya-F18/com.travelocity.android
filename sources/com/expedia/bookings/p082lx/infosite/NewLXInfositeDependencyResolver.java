package com.expedia.bookings.p082lx.infosite;

import com.expedia.bookings.dagger.LXComponent;
import com.expedia.bookings.utils.DependencyResolver;
import com.expedia.p125lx.infosite.view.NewLXInfositeActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewLXInfositeDependencyResolver.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/lx/infosite/NewLXInfositeDependencyResolver;", "Lcom/expedia/bookings/utils/DependencyResolver;", "Lcom/expedia/lx/infosite/view/NewLXInfositeActivity;", "lxComponent", "Lcom/expedia/bookings/dagger/LXComponent;", "<init>", "(Lcom/expedia/bookings/dagger/LXComponent;)V", "activityClass", "Ljava/lang/Class;", "getActivityClass", "()Ljava/lang/Class;", "resolveDependenciesFor", "", "activity", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NewLXInfositeDependencyResolver extends DependencyResolver<NewLXInfositeActivity> {
    public static final int $stable = 8;

    @NotNull
    private final Class<NewLXInfositeActivity> activityClass;

    @NotNull
    private final LXComponent lxComponent;

    public NewLXInfositeDependencyResolver(@NotNull LXComponent lxComponent) {
        Intrinsics.checkNotNullParameter(lxComponent, "lxComponent");
        this.lxComponent = lxComponent;
        this.activityClass = NewLXInfositeActivity.class;
    }

    @Override // com.expedia.bookings.utils.DependencyResolver
    @NotNull
    public Class<NewLXInfositeActivity> getActivityClass() {
        return this.activityClass;
    }

    @Override // com.expedia.bookings.utils.DependencyResolver
    public void resolveDependenciesFor(@NotNull NewLXInfositeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.setViewModel(this.lxComponent.lxInfositeActivityVMProvider().getNewViewModel());
    }
}
