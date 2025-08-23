package com.expedia.profile.common;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UrlPathProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/profile/common/UrlPathProvider;", "", "<init>", "()V", "getPath", "", "url", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UrlPathProvider {
    public static final int $stable = 0;

    @NotNull
    public static final UrlPathProvider INSTANCE = new UrlPathProvider();

    private UrlPathProvider() {
    }

    @NotNull
    public final String getPath(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            url = new URL(url).getPath();
        } catch (Exception unused) {
        }
        Intrinsics.m123812g(url);
        return StringsKt.m130308X0(url, '/', false, 2, null) ? C41407m.m130422A1(url, 1) : url;
    }
}
