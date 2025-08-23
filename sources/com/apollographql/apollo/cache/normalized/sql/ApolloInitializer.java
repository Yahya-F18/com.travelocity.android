package com.apollographql.apollo.cache.normalized.sql;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p039b8.InterfaceC6142a;

/* compiled from: ApolloInitializer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/apollographql/apollo/cache/normalized/sql/ApolloInitializer;", "Lb8/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)V", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ApolloInitializer implements InterfaceC6142a<Unit> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static Context f43801b;

    /* compiled from: ApolloInitializer.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/apollographql/apollo/cache/normalized/sql/ApolloInitializer$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext$apollo_normalized_cache_sqlite_release", "()Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)V", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.apollographql.apollo.cache.normalized.sql.ApolloInitializer$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m35000a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            ApolloInitializer.f43801b = context;
        }

        public Companion() {
        }
    }

    /* renamed from: a */
    public void m34999a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        INSTANCE.m35000a(context);
    }

    @Override // p039b8.InterfaceC6142a
    public /* bridge */ /* synthetic */ Unit create(Context context) {
        m34999a(context);
        return Unit.f159932a;
    }

    @Override // p039b8.InterfaceC6142a
    @NotNull
    public List<Class<? extends InterfaceC6142a<?>>> dependencies() {
        return new ArrayList();
    }
}
