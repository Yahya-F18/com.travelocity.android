package com.p063eg.clickstream.dagger.modules;

import android.content.Context;
import com.p063eg.clickstream.dagger.scopes.ClickstreamScope;
import com.p063eg.clickstream.storage.FileStorage;
import com.p063eg.clickstream.storage.Persistence;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StorageModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\n"}, m122960d2 = {"Lcom/eg/clickstream/dagger/modules/StorageModule;", "", "()V", "persistentStorage", "Lcom/eg/clickstream/storage/Persistence;", "", "", "context", "Landroid/content/Context;", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class StorageModule {

    @NotNull
    public static final String CLICKSTREAM_CACHE_TTL = "ClickstreamCacheTtl";

    @NotNull
    public static final String CLICKSTREAM_PERSISTENCE = "ClickstreamPersistentStorage";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: StorageModule.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/dagger/modules/StorageModule$Companion;", "", "()V", "CLICKSTREAM_CACHE_TTL", "", "getCLICKSTREAM_CACHE_TTL$annotations", "CLICKSTREAM_PERSISTENCE", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Deprecated
        public static /* synthetic */ void getCLICKSTREAM_CACHE_TTL$annotations() {
        }
    }

    @ClickstreamScope
    @NotNull
    public final Persistence<Long, String> persistentStorage(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FileStorage("clickstream-events", context);
    }
}
