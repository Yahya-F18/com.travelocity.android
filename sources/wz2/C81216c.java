package wz2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p616ta.AbstractC71950o;
import p616ta.AbstractC71951p;
import p698wa.C79036b;
import p698wa.C79037c;

/* compiled from: SkippableSqlNormalizedCacheFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwz2/c;", "Lta/p;", "Lwa/c;", "sqlNormalizedCacheFactory", "<init>", "(Lwa/c;)V", "Lwz2/b;", "d", "()Lwz2/b;", "b", "Lwa/c;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wz2.c */
/* loaded from: classes2.dex */
public final class C81216c extends AbstractC71951p {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C79037c sqlNormalizedCacheFactory;

    public C81216c(@NotNull C79037c sqlNormalizedCacheFactory) {
        Intrinsics.checkNotNullParameter(sqlNormalizedCacheFactory, "sqlNormalizedCacheFactory");
        this.sqlNormalizedCacheFactory = sqlNormalizedCacheFactory;
    }

    @Override // p616ta.AbstractC71951p
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C81215b mo224558b() {
        AbstractC71950o abstractC71950oMo224558b = this.sqlNormalizedCacheFactory.mo224558b();
        Intrinsics.m123813h(abstractC71950oMo224558b, "null cannot be cast to non-null type com.apollographql.apollo.cache.normalized.sql.SqlNormalizedCache");
        return new C81215b((C79036b) abstractC71950oMo224558b);
    }
}
