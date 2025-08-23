package p616ta;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedCacheFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lta/p;", "", "<init>", "()V", "Lta/o;", "b", "()Lta/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "factory", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lta/p;)Lta/p;", "Lta/p;", "nextFactory", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ta.p */
/* loaded from: classes12.dex */
public abstract class AbstractC71951p {

    /* renamed from: a, reason: from kotlin metadata */
    public AbstractC71951p nextFactory;

    @NotNull
    /* renamed from: a */
    public final AbstractC71951p m224562a(@NotNull AbstractC71951p factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        AbstractC71951p abstractC71951p = this;
        while (true) {
            AbstractC71951p abstractC71951p2 = abstractC71951p.nextFactory;
            if (abstractC71951p2 == null) {
                abstractC71951p.nextFactory = factory;
                return this;
            }
            Intrinsics.m123812g(abstractC71951p2);
            abstractC71951p = abstractC71951p2;
        }
    }

    @NotNull
    /* renamed from: b */
    public abstract AbstractC71950o mo224558b();

    @NotNull
    /* renamed from: c */
    public final AbstractC71950o m224563c() {
        AbstractC71951p abstractC71951p = this.nextFactory;
        return abstractC71951p != null ? mo224558b().m224560d(abstractC71951p.m224563c()) : mo224558b();
    }
}
