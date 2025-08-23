package com.expedia.bookings.p082lx.dependency;

import androidx.view.ComponentActivity;
import com.expedia.bookings.dagger.AppComponent;
import com.expedia.bookings.dagger.LXComponent;
import com.expedia.bookings.p082lx.dependency.LXDependencyResolvers;
import com.expedia.bookings.p082lx.infosite.LXInfositeDependencyResolver;
import com.expedia.bookings.p082lx.infosite.NewLXInfositeDependencyResolver;
import com.expedia.bookings.p082lx.search.LXSearchDependencyResolver;
import com.expedia.bookings.p082lx.searchresults.LXFilterDependencyResolver;
import com.expedia.bookings.p082lx.searchresults.LXResultsDependencyResolver;
import com.expedia.bookings.utils.DependencyResolver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXDependencyResolvers.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/lx/dependency/LXDependencyResolvers;", "", "appComponent", "Lcom/expedia/bookings/dagger/AppComponent;", "<init>", "(Lcom/expedia/bookings/dagger/AppComponent;)V", "lxComponent", "Lcom/expedia/bookings/dagger/LXComponent;", "resolvers", "", "Lcom/expedia/bookings/utils/DependencyResolver;", "Landroidx/activity/ComponentActivity;", "getResolvers", "()[Lcom/expedia/bookings/utils/DependencyResolver;", "resolvers$delegate", "Lkotlin/Lazy;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXDependencyResolvers {
    public static final int $stable = 8;

    @NotNull
    private final LXComponent lxComponent;

    /* renamed from: resolvers$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy resolvers;

    public LXDependencyResolvers(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.lxComponent = appComponent.provideLXComponentFactory().create();
        this.resolvers = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: s63.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXDependencyResolvers.resolvers_delegate$lambda$0(this.f271928d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DependencyResolver[] resolvers_delegate$lambda$0(LXDependencyResolvers lXDependencyResolvers) {
        return new DependencyResolver[]{new LXDependencyResolver(lXDependencyResolvers.lxComponent), new LXInfositeDependencyResolver(lXDependencyResolvers.lxComponent), new LXResultsDependencyResolver(lXDependencyResolvers.lxComponent), new LXSearchDependencyResolver(lXDependencyResolvers.lxComponent), new LXFilterDependencyResolver(lXDependencyResolvers.lxComponent), new NewLXInfositeDependencyResolver(lXDependencyResolvers.lxComponent)};
    }

    @NotNull
    public final DependencyResolver<? extends ComponentActivity>[] getResolvers() {
        return (DependencyResolver[]) this.resolvers.getValue();
    }
}
